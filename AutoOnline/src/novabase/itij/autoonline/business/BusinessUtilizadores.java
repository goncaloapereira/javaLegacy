package novabase.itij.autoonline.business;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import novabase.itij.autoonline.data.Conservatoria;
import novabase.itij.autoonline.data.Utilizadores;

import org.apache.cayenne.DataObject;
import org.apache.cayenne.exp.Expression;
import org.apache.cayenne.exp.ExpressionFactory;
import org.apache.cayenne.query.SelectQuery;
import org.apache.log4j.Logger;

import application.properties.Constants;
import autoonline.chave.OperacoesChave;
import autoonline.codigos.Utilizador;
import autoonline.exception.AutoOnlineException;

public class BusinessUtilizadores extends BusinessCommon {

	private static Logger logger = Logger.getLogger(BusinessUtilizadores.class);
	
	/**
	 * 
	 */
	public BusinessUtilizadores() {
		super();
	}
	
	/**
	 * 
	 * @param newUtilizador
	 */
	public BusinessUtilizadores(String utilizador) {
		super(utilizador);
	}
	
	/**
	 * @param obj
	 * @param ctxt
	 */
	private void cleanContextForDataObject(DataObject obj) {
		
		try {
			if(obj.getObjectId() != null) {

				List<DataObject> l = new ArrayList<DataObject>();
				l.add(obj);
				ctx.unregisterObjects(l);
			}
			
		} catch (RuntimeException e) {
			logger.info(e.getMessage(), e);
		}
		 
	}
		
	@SuppressWarnings("unchecked")
	public ArrayList<Utilizadores> obtemListaUtilizadores(String codConservatoria, String perfil) throws AutoOnlineException{

		ArrayList<Utilizadores> result = new ArrayList<Utilizadores>();
		
		Expression qualifier = ExpressionFactory.matchExp(Utilizadores.COD_CONSERVATORIA_PROPERTY, codConservatoria);
		if(perfil.equals(Constants.PERFIL_ADMIN)) {
			qualifier = qualifier.andExp(ExpressionFactory.matchExp(Utilizadores.PERFIL_PROPERTY, null));
			qualifier = qualifier.andExp(ExpressionFactory.matchExp(Utilizadores.ESTADO_PROPERTY, "A"));
		}		
		SelectQuery select = new SelectQuery(Utilizadores.class, qualifier);
		
		List<Utilizadores> pedidos = ctx.performQuery(select);
		result.addAll(pedidos);
		
		return result;		
	}
	
	public Utilizadores obtemDetalheUtilizador(String login) throws AutoOnlineException{

		Expression exp = Expression.fromString(Utilizadores.LOGIN_PROPERTY + "  likeIgnoreCase '"+login.toUpperCase()+"'");
		SelectQuery query = new SelectQuery(Utilizadores.class, exp);
			
		return (Utilizadores) ctx.performQuery(query).get(0);
	}
	
	/**
	 * Método responsável por alterar a informação de um utilizador e da entidade (caso seja o responsavel da mesma)
	 */
	public String alteraDetalheUtilizador(Utilizadores utilizador, String passwordActual, String novaPassword) throws AutoOnlineException{
		OperacoesChave op = new OperacoesChave();
		
		try{
			if(!novaPassword.equals("")){
				if(utilizador!=null && !op.decryptDES(utilizador.getPassword()).equals(passwordActual)){
					return "Password actual inválida.";
				
				} else {
					utilizador.setPassword(op.encryptDES(novaPassword));
				}
			}
			
			utilizador.setAlteradoEm(now);
			utilizador.setAlteradoPor(utilizador.getLogin());
			
			ctx.commitChanges();
			
			if (!novaPassword.equals(""))
			{
				return "OK";
			}
			
			return "Dados alterados com sucesso";
		
		} catch(Exception e){
			ctx.rollbackChanges();
			logger.error("[alteraDetalheUtilizador] login:"+utilizador.getLogin()+" "+e, e.getCause());
			return "Não foi possivel realizar a alteração dos dados";
		}
	}
	
	/**
	 * Método responsável por alterar a informação de um utilizador
	 */
	public String alteraUtilizador(Utilizadores utilizador, String login) throws AutoOnlineException
	{	
		try{
			utilizador.setAlteradoEm(now);
			utilizador.setAlteradoPor(login);
			
			ctx.commitChanges();
			
			return "Dados alterados com sucesso";
		} catch(Exception e){
			ctx.rollbackChanges();
			logger.error("[alteraUtilizador] login:"+utilizador.getLogin()+" "+e, e.getCause());
			return "Não foi possivel realizar a alteração dos dados";
		}
	}

	
	
	/**
	 * Método responsável por criar utilizadores da entidade
	 */
	@SuppressWarnings("unchecked")
	public String criaUtilizador(Utilizadores utilizador, String criadoPor) throws AutoOnlineException{
		String result="";
		OperacoesChave op = new OperacoesChave();
		
		try{			
			Expression exp = Expression.fromString(Utilizadores.LOGIN_PROPERTY + " likeIgnoreCase '"+utilizador.getLogin().toUpperCase()+"'");
			
			SelectQuery query = new SelectQuery(Utilizadores.class, exp);
			
			List<Utilizadores> list = ctx.performQuery(query);
			
			if(list != null && list.size() > 0) {
				return "Código de utilizador já atribuído.";
			}
			
			Date now = new Date();
			utilizador.setLogin(utilizador.getLogin().toUpperCase().replace("'","''"));
			utilizador.setPassword(op.encryptDES(utilizador.getPassword()));
			utilizador.setNome(utilizador.getNome().replace("'","''"));
			utilizador.setEstado("A");
			utilizador.setCriadoEm(now);
			utilizador.setCriadoPor(criadoPor);
			utilizador.setAlteradoEm(now);
			utilizador.setAlteradoPor(criadoPor);
			
			cleanContextForDataObject(utilizador);			
			ctx.registerNewObject(utilizador);
			
			ctx.commitChanges();
			
			return result;
		
		} catch(Exception e){
			ctx.rollbackChanges();
			logger.error("[criaUtilizador] login:"+utilizador.getLogin()+" criadoPor:"+criadoPor+" "+e, e.getCause());
			throw new AutoOnlineException(e.toString());
		}
	}
	
	/**
	 * Método responsável por eliminar utilizadores
	 */
	@SuppressWarnings("unchecked")
	public String apagaUtilizador(String codUtil, String apagadoPor) throws AutoOnlineException{
				
		try {			
			Expression exp = Expression.fromString(Utilizadores.LOGIN_PROPERTY + " likeIgnoreCase '"+codUtil.toUpperCase()+"'");			
			SelectQuery query = new SelectQuery(Utilizadores.class, exp);
			
			List<Utilizadores> list = ctx.performQuery(query);
			
			if(list != null && list.size() > 0) {
				Utilizadores u = list.get(0);
				u.setEstado("I");
				u.setAlteradoEm(new Date());
				u.setAlteradoPor(apagadoPor);
				
				ctx.commitChanges();
			}			
			return "";
		
		} catch(Exception e){
			ctx.rollbackChanges();
			logger.error("[apagaUtilizador] login:"+codUtil+" apagadoPor:"+apagadoPor+" "+e, e.getCause());
			throw new AutoOnlineException(e.toString());
		}
	}	
	
	/**
	 * Método responsável por fazer reset da password dos utilizadores
	 */
	@SuppressWarnings("unchecked")
	public void resetPasswordUtilizador(String codUtil, String alteradoPor) throws AutoOnlineException{
			
		OperacoesChave op = new OperacoesChave();
		
		try {			
			Expression exp = Expression.fromString(Utilizadores.LOGIN_PROPERTY + " likeIgnoreCase '"+codUtil.toUpperCase()+"'");			
			SelectQuery query = new SelectQuery(Utilizadores.class, exp);
			
			List<Utilizadores> list = ctx.performQuery(query);
			
			if(list != null && list.size() > 0) {
				Utilizadores u = list.get(0);
				u.setPassword(op.encryptDES(codUtil));
				u.setAlteradoEm(new Date());
				u.setAlteradoPor(alteradoPor);
				
				ctx.commitChanges();
			}
		
		} catch(Exception e){
			ctx.rollbackChanges();
			logger.error("[resetPasswordUtilizador] login:"+codUtil+" alteradoPor:"+alteradoPor+" "+e, e.getCause());
			throw new AutoOnlineException(e.toString());
		}
	}
	
	/**
	 * Método responsável por fazer reset da password dos utilizadores
	 */
	@SuppressWarnings("unchecked")
	public void atribuiPerfilAdmin(String codUtil, String alteradoPor) throws AutoOnlineException
	{		
		try {			
			Expression exp = Expression.fromString(Utilizadores.LOGIN_PROPERTY + " likeIgnoreCase '"+codUtil.toUpperCase()+"'");			
			SelectQuery query = new SelectQuery(Utilizadores.class, exp);
			
			List<Utilizadores> list = ctx.performQuery(query);
			
			if(list != null && list.size() > 0) {
				Utilizadores u = list.get(0);
				u.setPerfil(Constants.PERFIL_ADMIN);
				u.setAlteradoEm(new Date());
				u.setAlteradoPor(alteradoPor);
				
				ctx.commitChanges();
			}
		
		} catch(Exception e){
			ctx.rollbackChanges();
			logger.error("[atribuiPerfilAdmin] login:"+codUtil+" alteradoPor:"+alteradoPor+" "+e, e.getCause());
			throw new AutoOnlineException(e.toString());
		}
	}
	
	/**
	 * Método responsável por validar o login e password de um utilizador
	 */
	@SuppressWarnings("unchecked")
	public Utilizador executaLogin(String login, String password, int coneccao) throws AutoOnlineException{
		
		Utilizador utilizador = new Utilizador();
		OperacoesChave op = new OperacoesChave();
	
		Expression exp = Expression.fromString(Utilizadores.LOGIN_PROPERTY + " likeIgnoreCase '"+login+"'");
		SelectQuery query = new SelectQuery(Utilizadores.class, exp);
		
		List<Utilizadores> list = ctx.performQuery(query);
		
		if(list != null && list.size() > 0) {
			Utilizadores u = list.get(0);
			if(u.getEstado().equals("A"))
			{
				if(op.decryptDES(u.getPassword()).equals(password)){
					utilizador.setCodUtilizador(u.getLogin());
					utilizador.setDataLogin(new Date().toString());
					utilizador.setPerfil(u.getPerfil());
					utilizador.setPassword(op.decryptDES(u.getPassword()));
					
					// Introduz data do último acesso
					u.setUltimoAcessoEm(new Date());
					ctx.commitChanges();
					
					exp = ExpressionFactory.matchExp(Conservatoria.CODIGO_PROPERTY, u.getCodConservatoria());				
					query = new SelectQuery(Conservatoria.class, exp);
					List<Conservatoria> list1 = ctx.performQuery(query);
					
					if(list1 != null && list1.size() > 0) {
						Conservatoria conserv = list1.get(0);
						utilizador.setAcedeArquivo(conserv.getArquivo().toString());
					}					
					
					if(Constants.PERFIL_SUPERADMIN.equals(utilizador.getPerfil())){
						utilizador.setCodEntidade("admin");
						utilizador.setAcedeArquivo("1");
					}else if(Constants.PERFIL_IMTT.equals(utilizador.getPerfil())){
						utilizador.setCodEntidade("IMTT");
						utilizador.setAcedeArquivo("1");
					}else{
						utilizador.setCodEntidade(u.getCodConservatoria());
					}
					
				} else {
//					logger.error("[executaLogin] login:"+login+" password:"+password+" Utilizador/Password inválidos");
					throw new AutoOnlineException("error.message64");
				}
			} else {
				logger.error("[executaLogin] login:"+login+" password:"+password+" Utilizador inactivo");
				throw new AutoOnlineException("error.message65");
			}
		} else {
//			logger.error("[executaLogin] login:"+login+" password:"+password+" Utilizador/Password inválidos");
			throw new AutoOnlineException("error.message64");
		}
			
		return utilizador;
	}	
	
	public static void main(String[] args) {
		/*BasicConfigurator.configure();
		DataContext ctx = DataContext.createDataContext();
		Expression qualifier = ExpressionFactory.matchExp(VoPedidosRegisto.NUM_PEDIDO_PROPERTY, "1552/2008");
		SelectQuery query = new SelectQuery(VoPedidosRegisto.class, qualifier);
		
		List<VoPedidosRegisto> list = ctx.performQuery(query);
		
		String codConservatoria;
		try {
			codConservatoria = BusinessUtilizadores.distribuiPedidoAConservatoria("1552/2008", ctx);
		} catch (AutoOnlineException e) {
			e.printStackTrace();
			return;
		}
		
		System.out.println("Conservatoria: " + codConservatoria);

		if(codConservatoria != null) {
			for (Iterator iterator = list.iterator(); iterator.hasNext();) {
				VoPedidosRegisto voPedidosRegisto = (VoPedidosRegisto) iterator
						.next();
				
				voPedidosRegisto.setCodConservatoria(codConservatoria);
			}
			
			ctx.commitChanges();
		}*/
		
	}

}
