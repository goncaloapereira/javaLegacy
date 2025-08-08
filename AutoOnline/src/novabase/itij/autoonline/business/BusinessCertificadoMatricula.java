package novabase.itij.autoonline.business;

import novabase.itij.autoonline.Utils;
import novabase.itij.autoonline.data.VoIntervenientes;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import novabase.itij.autoonline.ws.WsServiceFactory;
import novabase.itij.autoonline.ws.estadoemissao.ArgRAObterEstadoOrdemEmissao;
import novabase.itij.autoonline.ws.estadoemissao.AuditoriaType;
import novabase.itij.autoonline.ws.estadoemissao.DadosPesquisa;
import novabase.itij.autoonline.ws.estadoemissao.ITIJUsernameToken;
import novabase.itij.autoonline.ws.estadoemissao.RAObterEstadoOrdemEmissao;
import novabase.itij.autoonline.ws.estadoemissao.RAObterEstadoOrdemEmissaoResponse;
import novabase.itij.autoonline.ws.estadoemissao.WsRAObterEstadoOrdemEmissao_Service;

import org.apache.axis2.AxisFault;
import org.apache.log4j.Logger;

import application.properties.AppProperties;
import application.properties.Constants;
import autoonline.desencrypter.DesEncrypter;
import autoonline.exception.AutoOnlineException;

public class BusinessCertificadoMatricula {

	private static Logger logger = Logger.getLogger(BusinessCertificadoMatricula.class);
	
	public String obterEstadoOrdemEmissao(VoPedidosRegisto pedido) throws AutoOnlineException
	{
		try{
			AppProperties app = new AppProperties();
			ArgRAObterEstadoOrdemEmissao argumentos = new ArgRAObterEstadoOrdemEmissao();

			argumentos.setAnoPedido(pedido.getNumPedido().split("/")[1]);
			argumentos.setNumeroPedido("0000000000".substring(pedido.getNumPedido().split("/")[0].length()) + pedido.getNumPedido().split("/")[0]);
			//argumentos.setAnoPedido("2010");
			//argumentos.setNumeroPedido("0000056712");
			argumentos.setIndicadorTipoPedido("W"); //pedido foi feito via Web
			
			AuditoriaType auditoria = new AuditoriaType();
			auditoria.setAplicacao(Constants.AUD_APLICACAO);
			auditoria.setIdProcesso(Constants.AUD_IDPROCESSO_ESTADOEMISSAO);
			auditoria.setNome("ObterEstadoOrdemEmissao");
			auditoria.setUtilizador("ObterEstadoOrdemEmissao");
			auditoria.setIp(app.getPropertyValue("AO_IP_AUDITORIA"));
			auditoria.setServico("ObterEstadoOrdemEmissao");
			
			RAObterEstadoOrdemEmissao obterEstadoOrdemEmissao = new RAObterEstadoOrdemEmissao();
			obterEstadoOrdemEmissao.setArgumentos(argumentos);
			obterEstadoOrdemEmissao.setAuditoria(auditoria);
			
			ITIJUsernameToken userPass = new ITIJUsernameToken();
			userPass.setPassword(new DesEncrypter().decrypt(app.getPropertyValue("AO_PASS_ESTADOEMISSAO")));
			userPass.setUsername(app.getPropertyValue("AO_USER_ESTADOEMISSAO"));
			
			WsRAObterEstadoOrdemEmissao_Service service = WsServiceFactory.getWsObterEstadoOrdemEmissao();
			RAObterEstadoOrdemEmissaoResponse response = service.RAObterEstadoOrdemEmissao(obterEstadoOrdemEmissao, userPass);
			
			if(response.getMensagem().getCodigo() != 0)
				throw new AxisFault(response.getMensagem().getDescricao()); 
			
			DadosPesquisa output = response.getDadosPesquisa();
			
			
			String indicadorRetorno=(output.getIndicadorRetorno()==null)?"":output.getIndicadorRetorno().trim();
			String dataOrdemEmissao=(output.getDataOrdemEmissao()==null)?"":output.getDataOrdemEmissao().trim();
					
			if (!indicadorRetorno.equals("N") && !dataOrdemEmissao.isEmpty()) 
			{
				return dataOrdemEmissao.substring(0, 4)+"-"+dataOrdemEmissao.substring(4, 6)+"-"+dataOrdemEmissao.substring(6, 8)+".";
			}
			else
			{
				return "";
			}
		} catch (AxisFault e) {
			String message = Utils.parseAxisFault(e, "tns:descricao");
			
			if(message == null) {
				if(Utils.isKnownException(e))
					logger.error("Web Service AO: Serviço temporariamente indisponível. Erro não reconhecido. Pedido: " + pedido.getNumPedido() + "\n"+ e.getMessage());
				else
					logger.error("Web Service AO: Serviço temporariamente indisponível. Erro não reconhecido. Pedido: " + pedido.getNumPedido(), e);
			} else {
				logger.error("Web Service AO: Serviço temporariamente indisponível. Pedido: " + pedido.getNumPedido() + "; Erro: " + message);
			}
			throw new AutoOnlineException(); 
			
		}catch(Exception e) {
			logger.error("Web Service AO: Serviço temporariamente indisponível. Erro não reconhecido.", e);
			throw new AutoOnlineException(); 
		}
	}
	
	public boolean mostrarEstadoOrdemEmissao(VoPedidosRegisto pedido, VoIntervenientes repSujeitoActivo)
	{
		boolean mostrarAviso = false;
		if(pedido.getEstado() == Constants.CONCLUIDO && 
				!Constants.TIPO_SUPRIMENTO.equals(pedido.getTipoPedido()) && !Constants.TIPO_CMP.equals(pedido.getTipoPedido()))
		{
			mostrarAviso = true;
			if(repSujeitoActivo != null)
			{
				if((repSujeitoActivo.getDocId() == 3) && ((repSujeitoActivo.getOutroDocId() != null) && (repSujeitoActivo.getOutroDocId() == 3)))
				{
					mostrarAviso = false;
				}
			}
		}
		return mostrarAviso;
	}
}
