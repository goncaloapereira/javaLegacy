/**
 * 
 */
package novabase.itij.autoonline.business;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

import novabase.itij.autoonline.Apr;
import novabase.itij.autoonline.Utils;
import novabase.itij.autoonline.data.ChaveAcesso;
import novabase.itij.autoonline.data.VoIntervenientes;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import novabase.itij.autoonline.data.VoRefMbPedido;
import novabase.itij.autoonline.randomstring.RandomString;

import org.apache.cayenne.access.DataContext;
import org.apache.cayenne.exp.Expression;
import org.apache.cayenne.exp.ExpressionFactory;
import org.apache.cayenne.query.SelectQuery;
import org.apache.log4j.Logger;

import application.properties.Constants;
import autoonline.comunicacoes.Comunicacoes;
import autoonline.exception.AutoOnlineException;

/**
 * @author NB15762
 *
 */
public class BusinessCertidao extends BusinessCommon {

	private static Logger logger = Logger.getLogger(BusinessCertidao.class);
			
	/**
	 * 
	 */
	public BusinessCertidao() {
		super();
	}
	
	public BusinessCertidao(String utilizador) {
		super(utilizador);
	}
	
	/**
	 * Method to insert pedidos de Certidão
	 * 
	 * @param pedidoCertidao
	 * @param requerente
	 * @param chaveAcesso
	 * @return
	 * @throws AutoOnlineException
	 */
	@SuppressWarnings("unchecked")
	public VoRefMbPedido inserePedidoCertidao(VoPedidosRegisto pedidoCertidao, VoIntervenientes requerente, ChaveAcesso chaveAcesso) throws AutoOnlineException{
		
		int comprimentoChave = 14;
		boolean chaveValida =  false;
		String novaChave = "";
	
		String numPedido = getNewNumeroPedido();
		
		pedidoCertidao.setNumPedido(numPedido);
		pedidoCertidao.setDataPedido(now);
		pedidoCertidao.setTipoPedido(Constants.TIPO_CERTIDAOONLINE);
		pedidoCertidao.setCriadoEm(now);
		pedidoCertidao.setCriadoPor(utilizador);
		pedidoCertidao.setAlteradoEm(now);
		pedidoCertidao.setAlteradoPor(utilizador);
		pedidoCertidao.setCodConservatoria(Constants.CONSERVATORIA_INICIAL);
		pedidoCertidao.setDataNegocio(now);
		pedidoCertidao.setEstado(Constants.REQUERIDO);
		//pedidoCertidao.setTipoVeiculo("");
		pedidoCertidao.setDocumentoArquivado(0);
		pedidoCertidao.setOrigemCertidao(Constants.ORIGEM_CERTIDAO_FRONTOFFICE);
		
//		cleanContextForDataObject(pedidoCertidao);
		
		ctx.registerNewObject(pedidoCertidao);
		
		String chaveMsg = "Código de acesso à certidão: ";
		
		try {
			createIntervenientesForPedido(requerente, pedidoCertidao);
			
			createReferenciaMb(pedidoCertidao.getValor(), pedidoCertidao, true);

			// validar a inexistência de uma mesma chave na tabela
			while (!chaveValida){
				novaChave = RandomString.generate(comprimentoChave);
				Expression qualifier = ExpressionFactory.matchExp(ChaveAcesso.CHAVE_PROPERTY, novaChave);
				SelectQuery select = new SelectQuery(ChaveAcesso.class, qualifier);
				List<ChaveAcesso> result = ctx.performQuery(select);
				if (result.isEmpty())
					chaveValida = true;
			}	
			
			chaveAcesso.setNumPedido(numPedido);
			chaveAcesso.setActiva("S");
			chaveAcesso.setChave(novaChave);
			chaveAcesso.setCriadoEm(now);
			chaveAcesso.setCriadoPor(utilizador);
			chaveAcesso.setAlteradoEm(now);
			chaveAcesso.setAlteradoPor(utilizador);
			chaveAcesso.setDataInicial(now);
			Calendar cal = Calendar.getInstance();
			cal.setTime(pedidoCertidao.getPedidoToRefMb().getDataLimite());
			cal.add(Calendar.MONTH, 6);
			Date d = new Date(cal.getTimeInMillis() );	
			chaveAcesso.setDataFinal(d);
			
			
//			cleanContextForDataObject(chaveAcesso);
			ctx.registerNewObject(chaveAcesso);
			chaveAcesso.setChaveAcessoToPedido(pedidoCertidao);
			
			chaveMsg += chaveAcesso.getChave();
			
			ctx.commitChanges();
			
		} catch (Exception e) {
			logger.error("VoPedidoRegisto: " + pedidoCertidao);
			logger.error(e.getMessage(), e);
			ctx.rollbackChanges();
			
			throw new AutoOnlineException("Ocorreu um erro na criação do pedido de certidão. Por favor tente mais tarde. Obrigado.");
		}			
		
		if(!requerente.getEmail().equals("")){
			Comunicacoes comunicacao = new Comunicacoes();
			comunicacao.enviaTempaltePagamento(requerente.getEmail(), numPedido, pedidoCertidao.getMatricula(), pedidoCertidao.getMarca(), 
					pedidoCertidao.getPedidoToRefMb().getEntidade(), pedidoCertidao.getPedidoToRefMb().getReferencia(), Utils.formatMoneyValues(pedidoCertidao.getPedidoToRefMb().getValor()), Apr.date(pedidoCertidao.getPedidoToRefMb().getDataLimite()), chaveMsg);
		}
		
		return pedidoCertidao.getPedidoToRefMb();
	}
	
	@SuppressWarnings("unchecked")
	public Object[] obtemPermissaoAcesso(String chave){
		boolean dentroPrazo = true;
		Calendar c1 = Calendar.getInstance();
		Object[] dadosWs = new Object[5];
		String msg = "";
		
		DataContext context = DataContext.getThreadDataContext();
		Expression qualifier = ExpressionFactory.matchExp(ChaveAcesso.CHAVE_PROPERTY, chave);
		SelectQuery select = new SelectQuery(ChaveAcesso.class, qualifier);
		List<ChaveAcesso> result = context.performQuery(select);
		if (result.size() > 0){
			String numPedido = result.get(0).getNumPedido();
			dadosWs[2] = (Date) result.get(0).getDataInicial();
			dadosWs[3] = (Date) result.get(0).getDataFinal();
			dadosWs[4] = (String) numPedido;
			
			qualifier = ExpressionFactory.matchExp(VoPedidosRegisto.NUM_PEDIDO_PROPERTY, numPedido);
			SelectQuery select2 = new SelectQuery(VoPedidosRegisto.class, qualifier);
			List<VoPedidosRegisto> result2 = context.performQuery(select2);
			int estadoPedidoCertidao = result2.get(0).getEstado();
			dadosWs[1] = (String) result2.get(0).getMatricula();
	
			Date dataFinal = result.get(0).getDataFinal();
			if (c1.getTime().after(dataFinal))
				dentroPrazo = false;
			
			if (dentroPrazo){
				if (estadoPedidoCertidao == 1)
					msg = "a aguardar pagamento";
				else if (estadoPedidoCertidao == 4)
					msg = "autorizado";
				else if (estadoPedidoCertidao == 5)
					msg = "cancelado por não ter sido pago";
			}
			else{
				msg = "com o prazo de consulta terminado";
			}
		}
		else{
			msg = "inexistente";
		}
		dadosWs[0] = (String) msg;
		return dadosWs;
	}
	
	@SuppressWarnings("unchecked")
	public void inserePedidoCertidaoBackoffice(VoPedidosRegisto pedidoCertidao, VoIntervenientes requerente, ChaveAcesso chaveAcesso) throws AutoOnlineException
	{	
		int comprimentoChave = 14;
		boolean chaveValida =  false;
		String novaChave = "";
	
		String numPedido = getNewNumeroPedido();

		pedidoCertidao.setNumPedido(numPedido);
		pedidoCertidao.setDataPedido(now);
		pedidoCertidao.setTipoPedido(Constants.TIPO_CERTIDAOONLINE);
		pedidoCertidao.setCriadoEm(now);
		pedidoCertidao.setAlteradoPor(utilizador);
		pedidoCertidao.setAlteradoEm(now);
		pedidoCertidao.setCodConservatoria(Constants.CONSERVATORIA_INICIAL);
		pedidoCertidao.setDataNegocio(now);
		pedidoCertidao.setEstado(Constants.CONCLUIDO);
		pedidoCertidao.setTipoVeiculo("");
		pedidoCertidao.setDocumentoArquivado(0);
		pedidoCertidao.setOrigemCertidao(Constants.ORIGEM_CERTIDAO_BACKOFFICE);
		
		ctx.registerNewObject(pedidoCertidao);
		
		try {
			createIntervenientesForPedido(requerente, pedidoCertidao);

			// validar a inexistência de uma mesma chave na tabela
			while (!chaveValida){
				novaChave = RandomString.generate(comprimentoChave);
				Expression qualifier = ExpressionFactory.matchExp(ChaveAcesso.CHAVE_PROPERTY, novaChave);
				SelectQuery select = new SelectQuery(ChaveAcesso.class, qualifier);
				List<ChaveAcesso> result = ctx.performQuery(select);
				if (result.isEmpty())
					chaveValida = true;
			}	
			
			chaveAcesso.setNumPedido(numPedido);
			chaveAcesso.setActiva("S");
			chaveAcesso.setChave(novaChave);
			chaveAcesso.setCriadoEm(now);
			chaveAcesso.setCriadoPor(utilizador);
			chaveAcesso.setAlteradoEm(now);
			chaveAcesso.setAlteradoPor(utilizador);
			chaveAcesso.setDataInicial(now);
			Calendar cal = Calendar.getInstance();
			cal.add(Calendar.MONTH, 6);
			Date d = new Date(cal.getTimeInMillis() );	
			chaveAcesso.setDataFinal(d);
			ctx.registerNewObject(chaveAcesso);
			chaveAcesso.setChaveAcessoToPedido(pedidoCertidao);
			
			ctx.commitChanges();
			
		} catch (Exception e) {
			logger.error("VoPedidoRegisto: " + pedidoCertidao);
			logger.error(e.getMessage(), e);
			ctx.rollbackChanges();
			
			throw new AutoOnlineException("Ocorreu um erro na criação do pedido de certidão. Por favor tente mais tarde. Obrigado.");
		}
	}

}
