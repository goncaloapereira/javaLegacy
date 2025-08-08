/**
 * 
 */
package novabase.itij.autoonline.ws;

import org.apache.axis2.AxisFault;
import org.apache.axis2.transport.http.HTTPConstants;
import org.apache.axis2.transport.http.HttpTransportProperties.ProxyProperties;
import org.apache.log4j.Logger;

import novabase.itij.autoonline.ws.apresentacao.WsApresentacaoAO_Service;
import novabase.itij.autoonline.ws.apresentacao.WsApresentacaoAO_ServiceStub;
import novabase.itij.autoonline.ws.certidao.WsRACertidaoPermanente_Service;
import novabase.itij.autoonline.ws.certidao.WsRACertidaoPermanente_ServiceStub;
import novabase.itij.autoonline.ws.dgita.WsDGITAValidaCredencial_Service;
import novabase.itij.autoonline.ws.dgita.WsDGITAValidaCredencial_ServiceStub;
import novabase.itij.autoonline.ws.filenet.CEWSOperations;
import novabase.itij.autoonline.ws.filenet.CEWSOperationsStub;
import novabase.itij.autoonline.ws.matricula.WsRAJA_Service;
import novabase.itij.autoonline.ws.matricula.WsRAJA_ServiceStub;
import novabase.itij.autoonline.ws.pagamentos.Service;
import novabase.itij.autoonline.ws.pagamentos.ServiceStub;
import novabase.itij.autoonline.ws.proprietario.WsRAValidaProprietarioVeiculo_Service;
import novabase.itij.autoonline.ws.proprietario.WsRAValidaProprietarioVeiculo_ServiceStub;
import novabase.itij.autoonline.ws.reginicial.WsRAValidaRegistoInicial_Service;
import novabase.itij.autoonline.ws.reginicial.WsRAValidaRegistoInicial_ServiceStub;
import novabase.itij.autoonline.ws.valmatricula.WsRAValMatriculaObtImposto_Service;
import novabase.itij.autoonline.ws.valmatricula.WsRAValMatriculaObtImposto_ServiceStub;
import novabase.itij.autoonline.ws.estadoemissao.WsRAObterEstadoOrdemEmissao_Service;
import novabase.itij.autoonline.ws.estadoemissao.WsRAObterEstadoOrdemEmissao_ServiceStub;
import novabase.itij.autoonline.ws.pagMbVisa.PagamentosService;
import novabase.itij.autoonline.ws.pagMbVisa.PagamentosServiceStub;

import application.properties.AppProperties;
import application.properties.Constants;
import pt.mj.igfej.schemas.services.pr.certidaopermanente.WsSrvPRCertidaoPermanenteStub;
import pt.mj.igfej.schemas.services.pr.notificacaogeral.PRNotificacaoGeralBindingQSServiceStub;
import pt.mj.igfej.schemas.services.pr.pedidoassociado.WsSrvPRPedidoAssociadoStub;
import pt.mj.igfej.schemas.services.pr.referenciamultibanco.WsSrvPRReferenciaMultibancoStub;
import pt.mj.igfej.schemas.services.pr.requisicao.WsSrvPRRequisicaoStub;
import pt.mj.igfej.schemas.services.pr.utilizador.WsSrvPRUtilizadorStub;
import pt.mj.igfej.schemas.services.pr.veiculo.WsSrvPRVeiculoStub;
import pt.mj.igfej.schemas.services.pr.certidaopermanente.WsSrvPRCertidaoPermanenteStub;

/**
 * @author NB15762
 *
 */
public class WsServiceFactory {

	private static Logger logger = Logger.getLogger(WsServiceFactory.class);
	
	private static AppProperties props = new AppProperties();
	
	private static WsRAJA_ServiceStub wsMatriculaStub;
	
	private static ServiceStub wsPagamentosStub;
	
	private static PagamentosServiceStub wsPagamentosMbVisaStub;
	
	private static WsRAValidaRegistoInicial_ServiceStub wsRegistoInicialStub;
	
	private static WsRACertidaoPermanente_ServiceStub wsCertidaoPermanenteStub;
	
	private static WsSrvPRCertidaoPermanenteStub WsSrvPRCertidaoPermanenteStub;
	
	private static WsRAValidaProprietarioVeiculo_ServiceStub wsValidaProprietarioStub;
	
	private static WsDGITAValidaCredencial_ServiceStub wsValidaCredencialStub;
	
	private static WsApresentacaoAO_ServiceStub wsApresentacaoStub;
	
    private static WsSrvPRReferenciaMultibancoStub wsReferenciaMultibanco;
	
	private static WsRAValMatriculaObtImposto_ServiceStub wsValMatriculaStub;
	
	private static WsRAObterEstadoOrdemEmissao_ServiceStub wsObterEstadoEmissaoStub;
	
	private static CEWSOperationsStub wsFilenetStub;
        
        //Servicos SOA da PR
        private static WsSrvPRVeiculoStub wsVeiculoStub;
        
        private static WsSrvPRRequisicaoStub wsRequisicaoStub;
	
        private static WsSrvPRPedidoAssociadoStub wsPedidoAssociadoStub;
        
        private static WsSrvPRUtilizadorStub wsUtilizadorStub;
        
        private static PRNotificacaoGeralBindingQSServiceStub wsNotificacaoGeralStub;
        
        private static final long Timeout_Milliseconds = Long.valueOf(props.getPropertyValue("TIMEOUT_TIME"));
	/**
	 * 
	 */
	private WsServiceFactory() {
	}
	
	public static WsRAObterEstadoOrdemEmissao_Service getWsObterEstadoOrdemEmissao() throws AxisFault {
		logger.debug("Invocado WS ObterEstadoOrdemEmissao via Factory");
		
		if(wsObterEstadoEmissaoStub == null) {
			wsObterEstadoEmissaoStub = new WsRAObterEstadoOrdemEmissao_ServiceStub(props.getPropertyValue(Constants.PROP_WS_ESTADOEMISSAO_ENDPOINT));
			
			if("S".equals(props.getPropertyValue(Constants.PROXY_ACTIVE)) && !"".equals(props.getPropertyValue(Constants.PROXY_HOST))) {
				ProxyProperties proxy = new ProxyProperties();
				proxy.setProxyName(props.getPropertyValue(Constants.PROXY_HOST));
				proxy.setProxyPort(Integer.parseInt(props.getPropertyValue(Constants.PROXY_PORT)));
		
				wsObterEstadoEmissaoStub._getServiceClient().getOptions().setProperty(HTTPConstants.PROXY, proxy);
				wsObterEstadoEmissaoStub._getServiceClient().getOptions().setProperty(HTTPConstants.HTTP_PROTOCOL_VERSION, HTTPConstants.HEADER_PROTOCOL_10);
			}
		}
		
		return wsObterEstadoEmissaoStub;
	}
	
	public static WsRAValMatriculaObtImposto_Service getWsValMatriculaObtImposto() throws AxisFault {
		logger.debug("Invocado WS ValMatriculaObtImposto via Factory");
		
		if(wsValMatriculaStub == null) {
			wsValMatriculaStub = new WsRAValMatriculaObtImposto_ServiceStub(props.getPropertyValue(Constants.PROP_WS_VALMATRICULA_ENDPOINT));
			
			if("S".equals(props.getPropertyValue(Constants.PROXY_ACTIVE)) && !"".equals(props.getPropertyValue(Constants.PROXY_HOST))) {
				ProxyProperties proxy = new ProxyProperties();
				proxy.setProxyName(props.getPropertyValue(Constants.PROXY_HOST));
				proxy.setProxyPort(Integer.parseInt(props.getPropertyValue(Constants.PROXY_PORT)));
		
				wsValMatriculaStub._getServiceClient().getOptions().setProperty(HTTPConstants.PROXY, proxy);
				wsValMatriculaStub._getServiceClient().getOptions().setProperty(HTTPConstants.HTTP_PROTOCOL_VERSION, HTTPConstants.HEADER_PROTOCOL_10);

			}
		}
		
		return wsValMatriculaStub;
	}
	
	public static WsRAValidaRegistoInicial_Service getWsRegistoInicial() throws AxisFault {
		logger.debug("Invocado WS Matricula via Factory");
		
		if(wsRegistoInicialStub == null) {
			wsRegistoInicialStub = new WsRAValidaRegistoInicial_ServiceStub(props.getPropertyValue(Constants.PROP_WS_REGISTO_INICIAL_ENDPOINT));
			
			if("S".equals(props.getPropertyValue(Constants.PROXY_ACTIVE)) && !"".equals(props.getPropertyValue(Constants.PROXY_HOST))) {
				ProxyProperties proxy = new ProxyProperties();
				proxy.setProxyName(props.getPropertyValue(Constants.PROXY_HOST));
				proxy.setProxyPort(Integer.parseInt(props.getPropertyValue(Constants.PROXY_PORT)));
		
				wsRegistoInicialStub._getServiceClient().getOptions().setProperty(HTTPConstants.PROXY, proxy);
				wsRegistoInicialStub._getServiceClient().getOptions().setProperty(HTTPConstants.HTTP_PROTOCOL_VERSION, HTTPConstants.HEADER_PROTOCOL_10);
			}
		}
		
		return wsRegistoInicialStub;
	}
	
	public static WsRAJA_Service getWsMatricula() throws AxisFault {
		logger.debug("Invocado WS Matricula via Factory");
		
		if(wsMatriculaStub == null) {
			wsMatriculaStub = new WsRAJA_ServiceStub(props.getPropertyValue(Constants.PROP_WS_MATRICULA_ENDPOINT));
			
			if("S".equals(props.getPropertyValue(Constants.PROXY_ACTIVE)) && !"".equals(props.getPropertyValue(Constants.PROXY_HOST))) {
				ProxyProperties proxy = new ProxyProperties();
				proxy.setProxyName(props.getPropertyValue(Constants.PROXY_HOST));
				proxy.setProxyPort(Integer.parseInt(props.getPropertyValue(Constants.PROXY_PORT)));
		
				wsMatriculaStub._getServiceClient().getOptions().setProperty(HTTPConstants.PROXY, proxy);
				wsMatriculaStub._getServiceClient().getOptions().setProperty(HTTPConstants.HTTP_PROTOCOL_VERSION, HTTPConstants.HEADER_PROTOCOL_10);
			}
		}
		return wsMatriculaStub;
	}
	
	public static WsRACertidaoPermanente_Service getWsCertidaoPermanente() throws AxisFault {
		logger.debug("Invocado WS Certidão via Factory");
		
		if(wsCertidaoPermanenteStub == null) {
			wsCertidaoPermanenteStub = new WsRACertidaoPermanente_ServiceStub(props.getPropertyValue(Constants.PROP_WS_CERTIDAO_ONLINE_ENDPOINT));
			
			if("S".equals(props.getPropertyValue(Constants.PROXY_ACTIVE)) && !"".equals(props.getPropertyValue(Constants.PROXY_HOST))) {
				ProxyProperties proxy = new ProxyProperties();
				proxy.setProxyName(props.getPropertyValue(Constants.PROXY_HOST));
				proxy.setProxyPort(Integer.parseInt(props.getPropertyValue(Constants.PROXY_PORT)));
		
				wsCertidaoPermanenteStub._getServiceClient().getOptions().setProperty(HTTPConstants.PROXY, proxy);
				wsCertidaoPermanenteStub._getServiceClient().getOptions().setProperty(HTTPConstants.HTTP_PROTOCOL_VERSION, HTTPConstants.HEADER_PROTOCOL_10);
			}
		}
		
		return wsCertidaoPermanenteStub;
	}
	
	public static WsSrvPRCertidaoPermanenteStub getWsCertidaoPermanenteSirauto() throws AxisFault, org.apache.axis.AxisFault {
		logger.debug("Invocado WS Certidao Permanente via Factory");

		if(WsSrvPRCertidaoPermanenteStub == null) {
			WsSrvPRCertidaoPermanenteStub = new WsSrvPRCertidaoPermanenteStub(props.getPropertyValue(Constants.PROP_WS_CERTIDAO_PERMANENTE_ENDPOINT));
			WsSrvPRCertidaoPermanenteStub._getServiceClient().getOptions().setTimeOutInMilliSeconds(Timeout_Milliseconds);
		}

		return WsSrvPRCertidaoPermanenteStub;
	}
	
	public static Service getWsPagamentos() throws AxisFault {
		logger.debug("Invocado WS Pagamentos via Factory");
		
		if(wsPagamentosStub == null) {
			wsPagamentosStub = new ServiceStub(props.getPropertyValue(Constants.PROP_WS_PAGAMENTOS_ENDPOINT));
			
			if("S".equals(props.getPropertyValue(Constants.PROXY_ACTIVE)) && !"".equals(props.getPropertyValue(Constants.PROXY_HOST))) {
				ProxyProperties proxy = new ProxyProperties();
				proxy.setProxyName(props.getPropertyValue(Constants.PROXY_HOST));
				proxy.setProxyPort(Integer.parseInt(props.getPropertyValue(Constants.PROXY_PORT)));
		
				wsPagamentosStub._getServiceClient().getOptions().setProperty(HTTPConstants.PROXY, proxy);
				wsPagamentosStub._getServiceClient().getOptions().setProperty(HTTPConstants.HTTP_PROTOCOL_VERSION, HTTPConstants.HEADER_PROTOCOL_10);
			}
		}
		return wsPagamentosStub;
	}
	
	public static PagamentosService getWsPagMbVisa() throws AxisFault {
		logger.debug("Invocando WS PagMbVisa via Factory");
		
		if(wsPagamentosMbVisaStub == null) {
			wsPagamentosMbVisaStub = new PagamentosServiceStub(props.getPropertyValue(Constants.PROP_WS_PAG_MB_VISA_ENDPOINT));
			
			if("S".equals(props.getPropertyValue(Constants.PAGAMENTOS_USE_PROXY)) && "S".equals(props.getPropertyValue(Constants.PROXY_ACTIVE)) && !"".equals(props.getPropertyValue(Constants.PROXY_HOST))) {
				ProxyProperties proxy = new ProxyProperties();
				proxy.setProxyName(props.getPropertyValue(Constants.PROXY_HOST));
				proxy.setProxyPort(Integer.parseInt(props.getPropertyValue(Constants.PROXY_PORT)));
		
				wsPagamentosMbVisaStub._getServiceClient().getOptions().setProperty(HTTPConstants.PROXY, proxy);
				wsPagamentosMbVisaStub._getServiceClient().getOptions().setProperty(HTTPConstants.HTTP_PROTOCOL_VERSION, HTTPConstants.HEADER_PROTOCOL_10);
			}
		}
		return wsPagamentosMbVisaStub;
	}
	
    public static WsSrvPRReferenciaMultibancoStub getWsReferenciaMultibanco() throws AxisFault, org.apache.axis.AxisFault {
	logger.debug("Invocado WS Referencia Multibanco via Factory");

	if(wsReferenciaMultibanco == null) {
	    wsReferenciaMultibanco = new WsSrvPRReferenciaMultibancoStub(props.getPropertyValue(Constants.PROP_WS_REFMULTIBANCO_ENDPOINT));
	    wsReferenciaMultibanco._getServiceClient().getOptions().setTimeOutInMilliSeconds(Timeout_Milliseconds);
	}

	return wsReferenciaMultibanco;
}
	
	public static WsRAValidaProprietarioVeiculo_Service getWsValidaProprietario() throws AxisFault {
		logger.debug("Invocado WS Valida Proprietario via Factory");
		
		if(wsValidaProprietarioStub == null) {
			wsValidaProprietarioStub = new WsRAValidaProprietarioVeiculo_ServiceStub(props.getPropertyValue(Constants.PROP_WS_VALIDA_PROPRIETARIO_ENDPOINT));
			
			if("S".equals(props.getPropertyValue(Constants.PROXY_ACTIVE)) && !"".equals(props.getPropertyValue(Constants.PROXY_HOST))) {
				ProxyProperties proxy = new ProxyProperties();
				proxy.setProxyName(props.getPropertyValue(Constants.PROXY_HOST));
				proxy.setProxyPort(Integer.parseInt(props.getPropertyValue(Constants.PROXY_PORT)));
		
				wsValidaProprietarioStub._getServiceClient().getOptions().setProperty(HTTPConstants.PROXY, proxy);
				wsValidaProprietarioStub._getServiceClient().getOptions().setProperty(HTTPConstants.HTTP_PROTOCOL_VERSION, HTTPConstants.HEADER_PROTOCOL_10);
			}
		}
		
		return wsValidaProprietarioStub;
	}
	
	public static WsDGITAValidaCredencial_Service getWsValidaCredencialDgita() throws AxisFault {
		
		logger.debug("Invocado WS Valida Credencial DGITA via Factory");
		
		if(wsValidaCredencialStub == null) {
			wsValidaCredencialStub = new WsDGITAValidaCredencial_ServiceStub(props.getPropertyValue(Constants.PROP_WS_VALIDA_CREDENCIAL_DGITA_ENDPOINT));
			
			if("S".equals(props.getPropertyValue(Constants.PROXY_ACTIVE)) && !"".equals(props.getPropertyValue(Constants.PROXY_HOST))) {
				ProxyProperties proxy = new ProxyProperties();
				proxy.setProxyName(props.getPropertyValue(Constants.PROXY_HOST));
				proxy.setProxyPort(Integer.parseInt(props.getPropertyValue(Constants.PROXY_PORT)));
		
				wsValidaCredencialStub._getServiceClient().getOptions().setProperty(HTTPConstants.PROXY, proxy);
				wsValidaCredencialStub._getServiceClient().getOptions().setProperty(HTTPConstants.HTTP_PROTOCOL_VERSION, HTTPConstants.HEADER_PROTOCOL_10);
			}
		}
		
		return wsValidaCredencialStub;
	}
	
	public static CEWSOperations getWsFilenet() throws AxisFault {
		logger.debug("Invocado WS Filenet via Factory");
		
		if(wsFilenetStub == null) {
			wsFilenetStub = new CEWSOperationsStub(props.getPropertyValue(Constants.PROP_WS_FILENET_ENDPOINT));
			
			if("S".equals(props.getPropertyValue(Constants.PROXY_ACTIVE)) && !"".equals(props.getPropertyValue(Constants.PROXY_HOST))) {
				ProxyProperties proxy = new ProxyProperties();
				proxy.setProxyName(props.getPropertyValue(Constants.PROXY_HOST));
				proxy.setProxyPort(Integer.parseInt(props.getPropertyValue(Constants.PROXY_PORT)));
		
				wsFilenetStub._getServiceClient().getOptions().setProperty(HTTPConstants.PROXY, proxy);
				wsFilenetStub._getServiceClient().getOptions().setProperty(HTTPConstants.HTTP_PROTOCOL_VERSION, HTTPConstants.HEADER_PROTOCOL_10);
			}
		}
		
		return wsFilenetStub;
	}
	
	public static WsApresentacaoAO_Service getWsApresentacaoAutomatica() throws AxisFault {
		logger.debug("Invocado WS Apresentação Automática via Factory");
		
		if(wsApresentacaoStub == null) {
			wsApresentacaoStub = new WsApresentacaoAO_ServiceStub(props.getPropertyValue(Constants.PROP_WS_APRESENTACAO_ENDPOINT));
			
			if("S".equals(props.getPropertyValue(Constants.PROXY_ACTIVE)) && !"".equals(props.getPropertyValue(Constants.PROXY_HOST))) {
				ProxyProperties proxy = new ProxyProperties();
				proxy.setProxyName(props.getPropertyValue(Constants.PROXY_HOST));
				proxy.setProxyPort(Integer.parseInt(props.getPropertyValue(Constants.PROXY_PORT)));
		
				wsApresentacaoStub._getServiceClient().getOptions().setProperty(HTTPConstants.PROXY, proxy);
				wsApresentacaoStub._getServiceClient().getOptions().setProperty(HTTPConstants.HTTP_PROTOCOL_VERSION, HTTPConstants.HEADER_PROTOCOL_10);
			}
		}
		
		return wsApresentacaoStub;
	}
        
    /*
        Servicos SOA da PR
    */

    public static WsSrvPRVeiculoStub getWsVeiculo() throws AxisFault, org.apache.axis.AxisFault {
            logger.debug("Invocado WS Veiculo via Factory");

            if(wsVeiculoStub == null) {
                wsVeiculoStub = new WsSrvPRVeiculoStub(props.getPropertyValue(Constants.PROP_WS_VEICULO_ENDPOINT));
                wsVeiculoStub._getServiceClient().getOptions().setTimeOutInMilliSeconds(Timeout_Milliseconds);
            }

            return wsVeiculoStub;
    }

    public static WsSrvPRRequisicaoStub getWsRequisicao() throws AxisFault, org.apache.axis.AxisFault {
            logger.debug("Invocado WS Requisicao via Factory");

            if(wsRequisicaoStub == null) {
                wsRequisicaoStub = new WsSrvPRRequisicaoStub(props.getPropertyValue(Constants.PROP_WS_REQUISICAO_ENDPOINT));
                wsRequisicaoStub._getServiceClient().getOptions().setTimeOutInMilliSeconds(Timeout_Milliseconds);
            }

            return wsRequisicaoStub;
    }

    public static WsSrvPRPedidoAssociadoStub getWsPedidoAssociado() throws AxisFault, org.apache.axis.AxisFault {
            logger.debug("Invocado WS Pedido via Factory");

            if(wsPedidoAssociadoStub == null) {
                wsPedidoAssociadoStub = new WsSrvPRPedidoAssociadoStub(props.getPropertyValue(Constants.PROP_WS_PEDIDO_ASSOCIADO_ENDPOINT));
                wsPedidoAssociadoStub._getServiceClient().getOptions().setTimeOutInMilliSeconds(Timeout_Milliseconds);
            }

            return wsPedidoAssociadoStub;
    }

    public static WsSrvPRUtilizadorStub getWsUtilizador() throws AxisFault {
            logger.debug("Invocado WS Utilizador via Factory");

            if(wsUtilizadorStub == null) {
                wsUtilizadorStub = new WsSrvPRUtilizadorStub(props.getPropertyValue(Constants.PROP_WS_UTILIZADOR_ENDPOINT));
                wsUtilizadorStub._getServiceClient().getOptions().setTimeOutInMilliSeconds(Timeout_Milliseconds);
            }

            return wsUtilizadorStub;
    }

    public static PRNotificacaoGeralBindingQSServiceStub getWsNotificacoes() throws AxisFault, org.apache.axis.AxisFault {
            logger.debug("Invocado WS Notificacoes via Factory");

            if(wsNotificacaoGeralStub == null) {
                wsNotificacaoGeralStub = new PRNotificacaoGeralBindingQSServiceStub(props.getPropertyValue(Constants.PROP_WS_NOTIFICACAO_GERAL_ENDPOINT));
                wsNotificacaoGeralStub._getServiceClient().getOptions().setTimeOutInMilliSeconds(Timeout_Milliseconds);
            }

            return wsNotificacaoGeralStub;
    }
}
