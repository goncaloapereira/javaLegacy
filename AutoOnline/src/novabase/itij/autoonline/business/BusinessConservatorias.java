package novabase.itij.autoonline.business;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import novabase.itij.autoonline.data.Conservatoria;
import novabase.itij.autoonline.data.Distribuicao;
import novabase.itij.autoonline.data.Feriados;

import org.apache.cayenne.DataObject;
import org.apache.cayenne.exp.Expression;
import org.apache.cayenne.exp.ExpressionFactory;
import org.apache.cayenne.query.SelectQuery;
import org.apache.log4j.Logger;

import application.properties.Constants;
import autoonline.exception.AutoOnlineException;

public class BusinessConservatorias extends BusinessCommon {

	private static Logger logger = Logger.getLogger(BusinessConservatorias.class);
	
	public BusinessConservatorias() {
		super();
	}
	
	public BusinessConservatorias(String utilizador) {
		super(utilizador);
	}
	
	/**
	 * 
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
	
	/**
	 * Obtém as conservatorias da tabela de entidades
	 */
	public ArrayList<Conservatoria> obtemConservatorias() throws AutoOnlineException {
		
		return obtemConservatorias(null);
		
	}	
	
	@SuppressWarnings("unchecked")
	public ArrayList<Conservatoria> obtemConservatorias(String codigo) throws AutoOnlineException {
		
		ArrayList<Conservatoria> result = new ArrayList<Conservatoria>();
		
		Expression qualifier = ExpressionFactory.matchExp(Conservatoria.ESTADO_PROPERTY, "A");
		if(codigo!=null){
			qualifier = qualifier.andExp(ExpressionFactory.matchExp(Conservatoria.CODIGO_PROPERTY, codigo));
		}

		SelectQuery select = new SelectQuery(Conservatoria.class, qualifier);
		select.addOrdering(Conservatoria.ORDENACAO_PROPERTY, true);
		
		List<Conservatoria> conservatorias = ctx.performQuery(select);
		result.addAll(conservatorias);
		
		return result;
	}
	
	public void actualizaConservatoria(Conservatoria conservatoria, String feriadoAnterior, String login) throws AutoOnlineException{
		
		try{			
			conservatoria.setAlteradoEm(now);
			conservatoria.setAlteradoPor(login);
			
			ctx.commitChanges();
		
		} catch(Exception e){
			ctx.rollbackChanges();
			logger.error("[actualizaConservatoria] conservatoria:"+conservatoria.getNome()+" login:"+login+" "+e, e.getCause());
		}
	}
	
	@SuppressWarnings("unchecked")
	public String criaConservatoria(Conservatoria novaConservatoria, Feriados novoFeriado, String login) throws AutoOnlineException {
		
		try{			
			Expression qualifier = ExpressionFactory.matchExp(Conservatoria.CODIGO_PROPERTY, novaConservatoria.getCodigo());
			SelectQuery query = new SelectQuery(Conservatoria.class, qualifier);
			List<Conservatoria> conservatorias = ctx.performQuery(query);
			
			if(conservatorias.size()>0){
				return "O código já existe. Por favor, altere o código da Conservatória.";
			}
			
			novaConservatoria.setCriadoEm(new Date());
			novaConservatoria.setCriadoPor(login);
			novaConservatoria.setAlteradoEm(new Date());
			novaConservatoria.setAlteradoPor(login);
			novaConservatoria.setEstado("A");
						
			cleanContextForDataObject(novaConservatoria);
			ctx.registerNewObject(novaConservatoria);
			
			//inserir o feriado local na tabela de feriados
			novoFeriado.setCriadoEm(new Date());
			novoFeriado.setCriadoPor(login);
			novoFeriado.setAlteradoEm(new Date());
			novoFeriado.setAlteradoPor(login);
			
			cleanContextForDataObject(novoFeriado);
			ctx.registerNewObject(novoFeriado);
			novaConservatoria.addToToFeriados(novoFeriado);
			
			//inserir conservatoria na tabela de distribuicao
			String[] tiposPedido = new String[]{Constants.TIPO_COMPRAVENDA,Constants.TIPO_TRANSITORIO,Constants.TIPO_PENHORA,Constants.TIPO_RESERVA,
					Constants.TIPO_LOCACAO,Constants.TIPO_EXTINCAORESERVA,Constants.TIPO_EXTINCAOLOCACAO,Constants.TIPO_ALTERACAONOME,Constants.TIPO_ALTERACAOMORADA,
					Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO,Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR,Constants.TIPO_ALTERACAOLOCACAO,
					Constants.TIPO_CANCELAMENTOMATRICULA,Constants.TIPO_REGISTOINICIAL,Constants.TIPO_HIPOTECALEGAL,Constants.TIPO_HIPOTECAJUDICIAL,
					Constants.TIPO_HIPOTECAVOLUNTARIA,Constants.TIPO_CANCELAMENTOHIPOTECA,Constants.TIPO_TRANSMISSAODOACAO,Constants.TIPO_TRANSMISSAOPARTILHAHERANCA,
					Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO,Constants.TIPO_SEGUNDAVIAMATRICULA,Constants.TIPO_REGISTOACCAO,
					Constants.TIPO_CANCELAMENTOREGISTOACCAO,Constants.TIPO_DECISAOJUDICIAL,Constants.TIPO_CANCELAMENTOPENHORA,Constants.TIPO_TRANSMISSAOFUSAO,
					Constants.TIPO_APREENSAO,
                                                                        Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL, Constants.TIPO_CERTIFICADOMATRICULAESPECIAL,
                                                                        Constants.TIPO_EXTINCAOLOCACAOESPECIAL,Constants.TIPO_COMPRAVENDA_ALDESPECIAL};
			
			for (int i = 0; i < tiposPedido.length; i++) {
				String tipoPedido = tiposPedido[i];
				
				Distribuicao dist = new Distribuicao();
				dist.setCodConservatoria(novaConservatoria.getCodigo());
				dist.setPercentagem(0.0);
				dist.setTipoPedido(tipoPedido);
				dist.setNPedidosDist(0);
				dist.setCriadoEm(new Date());
				dist.setCriadoPor(login);
				
				cleanContextForDataObject(dist);
				ctx.registerNewObject(dist);				
			}			
			
			ctx.commitChanges();
			
			return "";
		
		} catch(Exception e){
			rollbackChanges();
			logger.error("[criaConservatoria] criadoPor:"+login+" "+e, e.getCause());
			throw new AutoOnlineException(e.toString());
		}
	}
	
	public void inactivaConservatoria(Conservatoria conservatoria, String login) throws AutoOnlineException {
		
		try{	
			conservatoria.setEstado("I");
			conservatoria.setAlteradoEm(now);
			conservatoria.setAlteradoPor(login);
			
			ctx.commitChanges();
		
		} catch(Exception e){
			ctx.rollbackChanges();
			logger.error("[inactivaConservatoria] conservatoria:"+conservatoria.getNome()+" login:"+login+" "+e, e.getCause());
		}
	}
	
	public void inactivaTemporariamente(String entidade, String inicio, String fim, String motivo, String login) throws AutoOnlineException {
		
		try{	
			Calendar calI = Calendar.getInstance();
			calI.set(Calendar.YEAR, Integer.parseInt(inicio.substring(6, 10)));
			calI.set(Calendar.MONTH, Integer.parseInt(inicio.substring(3, 5)) - 1);
			calI.set(Calendar.DAY_OF_MONTH, Integer.parseInt(inicio.substring(0, 2)));
			Calendar calF = Calendar.getInstance();
			calF.set(Calendar.YEAR, Integer.parseInt(fim.substring(6, 10)));
			calF.set(Calendar.MONTH, Integer.parseInt(fim.substring(3, 5)) - 1);
			calF.set(Calendar.DAY_OF_MONTH, Integer.parseInt(fim.substring(0, 2)));
			
			calF.add(Calendar.DAY_OF_MONTH, 1);
			while(calI.before(calF)){
				
				DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
				Feriados novoFeriado = new Feriados();
				novoFeriado.setFeriado(dateFormat.format(calI.getTime()));
				novoFeriado.setCodConservatoria(entidade);
				novoFeriado.setMotivo(motivo);
				novoFeriado.setTipoFeriado("I");
				novoFeriado.setCriadoEm(new Date());
				novoFeriado.setCriadoPor(login);
				novoFeriado.setAlteradoEm(new Date());
				novoFeriado.setAlteradoPor(login);
				
				cleanContextForDataObject(novoFeriado);
				ctx.registerNewObject(novoFeriado);
			
				calI.add(Calendar.DAY_OF_MONTH, 1);
			}			
			
			ctx.commitChanges();
		
		} catch(Exception e){
			ctx.rollbackChanges();
			logger.error("[inactivaTemprariamente] entidade:"+entidade+" login:"+login+" "+e, e.getCause());
		}
	}

	public String getOptionsConservatoria(String sel) 
	{
		String resultado = "";
		String selected = "";
		try{ 
			ArrayList<Conservatoria> listaConservatorias = obtemConservatorias();
			for (int i = 0; i < listaConservatorias.size(); i++) {
				if (sel != null && !sel.equals(""))
				{
					selected = (sel.equals(listaConservatorias.get(i).getCodigo()))?"selected":"";
				}
				resultado = resultado + "<option " + selected + " value='" + listaConservatorias.get(i).getCodigo() + "'>" + listaConservatorias.get(i).getNome() + "</option>";
			}
		}catch(Exception e){
			logger.error("[getOptionsConservatoria] "+e, e.getCause());
		}
		
		return resultado;
	}

	public String obtemNomeConservatoriaPorCodigo(String codConservatoria) throws AutoOnlineException{
		try{
			ArrayList<Conservatoria> listaConservatorias = obtemConservatorias(codConservatoria);
			return listaConservatorias.get(0).getNome();
		}
		catch(Exception e){
			logger.error("[obtemNomeConservatoriaPorCodigo] "+e, e.getCause());
			throw new AutoOnlineException(e.getMessage());
		}
	}
	
	@SuppressWarnings("unchecked")
	public ArrayList<Feriados> obtemDiasInactivacao(String codigo,String data) throws AutoOnlineException {
		

		DateFormat formatter = new SimpleDateFormat("ddMMyyyy");   		
		DateFormat formatter2 = new SimpleDateFormat("dd-MM-yyyy");   
	
		
		ArrayList<Feriados> result = new ArrayList<Feriados>();
		
		Expression qualifier = ExpressionFactory.matchExp(Feriados.TIPO_FERIADO_PROPERTY, "I");
		
		if(codigo!=null){
			qualifier = qualifier.andExp(ExpressionFactory.matchExp(Feriados.COD_CONSERVATORIA_PROPERTY, codigo));
		}

		SelectQuery select = new SelectQuery(Feriados.class, qualifier);
		//select.addOrdering(Conservatoria.ORDENACAO_PROPERTY, true);
		
		List<Feriados> feriados = ctx.performQuery(select);	
		

		try {
			Date dataActual = (Date)formatter.parse(data);
			Date dataBD = new Date();			
			
			for(int i = 0;i < feriados.size();i++){
				dataBD = (Date)formatter2.parse(feriados.get(i).getFeriado());  
				if(dataBD.after(dataActual) || dataBD.equals(dataActual)){
					result.add(feriados.get(i));
				}
				
			}
		
		} catch (ParseException e) {
			e.printStackTrace();
		}  
			
		
		return result;
	}
		
}
