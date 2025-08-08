package novabase.itij.autoonline.business;

import novabase.itij.autoonline.bean.ReferenciaMultibanco;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import novabase.itij.autoonline.ws.WsServiceFactory;
import novabase.itij.autoonline.ws.pagMbVisa.*;

import org.apache.axis2.AxisFault;
import org.apache.log4j.Logger;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Properties;

import application.properties.AppProperties;
import autoonline.exception.AutoOnlineException;

public class BusinessPagamentos {

	private static Logger logger = Logger.getLogger(BusinessPagamentos.class);
	
	AppProperties app = new AppProperties();
	private Properties appProperties = new Properties();
	@SuppressWarnings("unused")
	private String debugpagamentos="";
	//private Service service;
	private PagamentosService service;
	
	
	public BusinessPagamentos() {
		appProperties = app.getProperties();
		debugpagamentos=appProperties.getProperty("AO_DEBUG_PAGAMENTOS");
		
		
		try {
			service = WsServiceFactory.getWsPagMbVisa();
		} catch (AxisFault e) {
			logger.error(e.getDetail(), e);
		}
	}
	
	public ReferenciaMultibanco generateRefMb(double valorTotal, String numPedido, boolean certidao) throws AutoOnlineException{ 
		
		long timestamp = System.currentTimeMillis();
		try {
			
			//String rf = "";
			
			String prefixo = appProperties.getProperty("AO_PREFIXO_PAGAMENTOS");
			
			if(certidao) {
				prefixo = appProperties.getProperty("AO_PREFIXO_PAGAMENTOS_CERTIDAO");
			}
			
			
			GeraReferenciaMultibancoRequest req = new GeraReferenciaMultibancoRequest();
			GeraReferenciaMultibancoResponse resp = new GeraReferenciaMultibancoResponse();
			
			PagamentoType pagamentoType = new PagamentoType();
			req.setServiceType(prefixo); 
						
			pagamentoType.setValor(valorTotal);
			pagamentoType.setOrderID(prefixo+numPedido+"_AO_" + timestamp);
			pagamentoType.setOrderDescription("Veiculos_Online");
			pagamentoType.setUserID("Veiculos_Online");

					
			req.setPagamento(pagamentoType);
			
			GeraReferenciaMultibanco geraReferenciaMultibanco = new GeraReferenciaMultibanco();
			geraReferenciaMultibanco.setRequest(req);

			resp = service.GeraReferenciaMultibanco(geraReferenciaMultibanco).getGeraReferenciaMultibancoResult();
			
			ReferenciaMultibanco refMb = new ReferenciaMultibanco();
			try {
				if (resp != null && resp.getPagamento() != null) {
					
					refMb.setTransactionId(resp.getPagamento().getTransactionID()); 
					refMb.setEntity(resp.getPagamento().getEntidadeMultibanco());
					refMb.setRef(resp.getPagamento().getReferencia());
					
					String expDate = appProperties.getProperty("AO_DIAS_EXPIRACAO");
					Calendar calendar = new GregorianCalendar(2009, 11, 31, 23, 30, 0);
					
					Date currentDate = resp.getPagamento().getDataPagamento().getTime();			 
				    
				    // get expiration date
				    calendar.setTime(currentDate);
				    calendar.add(Calendar.DAY_OF_YEAR, Integer.parseInt(expDate));
										
					refMb.setPaymentLimitDate(calendar.getTime());

					
				}
			} catch (NullPointerException e) {
				logger
				.error("[criaReferencia] nº pedido=" + numPedido + "- NullPointerException: Erro a fazer parse da resposta do Ws Gera Referencia. O envelope não continha os campos correctos de resposta ");
				throw new AutoOnlineException();
			}
			return refMb;
		} catch (AutoOnlineException e) {
			throw e;
		} catch (Exception e) {
			logger
					.error("[criaReferencia] nº pedido=" + numPedido + " " + e,
							e);
			throw new AutoOnlineException(e.getMessage());
		}
		
	}
	
	public ReferenciaMultibanco generateRefMb(VoPedidosRegisto pedido, boolean certidao) throws AutoOnlineException{ 
		return generateRefMb(pedido.getValorTotal().doubleValue(), pedido.getNumPedido(), certidao);
	}
	
	public ReferenciaMultibanco generateRefMb(VoPedidosRegisto pedido) throws AutoOnlineException{
		return generateRefMb(pedido.getValorTotal().doubleValue(), pedido.getNumPedido(), false);
	}
	
}
