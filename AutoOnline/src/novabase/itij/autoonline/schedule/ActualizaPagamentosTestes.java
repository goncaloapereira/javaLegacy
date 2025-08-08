/**
 * 
 */
package novabase.itij.autoonline.schedule;

import java.util.Date;
import java.util.Iterator;
import java.util.List;

import novabase.itij.autoonline.Utils;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import novabase.itij.autoonline.data.VoRefMbPedido;

import org.apache.cayenne.access.DataContext;
import org.apache.cayenne.query.SQLTemplate;
import org.apache.log4j.Logger;

import application.properties.AppProperties;
import application.properties.Constants;

public class ActualizaPagamentosTestes implements Runnable {

	private Logger logger = Logger.getLogger(ActualizaPagamentosTestes.class);
	AppProperties properties = new AppProperties();
	private static final String UTILIZADOR = "_ACTUALIZA_PAGAMENTOS";
	
	/**
	 * 
	 */
	public ActualizaPagamentosTestes() {
		
	}

	/* (non-Javadoc)
	 * @see java.lang.Runnable#run()
	 */
	@SuppressWarnings("unchecked")
	public void run() {
		
//		DataContext context = null;
//			
//		try {
//			context = DataContext.createDataContext();
//			
//			// Obter as referências MB dos pedidos que estão no estado "Requerido"
//			SQLTemplate sqlTemplateQuery = new SQLTemplate(VoRefMbPedido.class, 
//                    "SELECT DISTINCT R.* from VO_REF_MB_PEDIDO R INNER JOIN VO_PEDIDOS_REGISTO P ON R.ID = P.ID_REF_MB AND P.ESTADO=1");
//			
//			List<VoRefMbPedido> list = context.performQuery(sqlTemplateQuery.createQuery(null));
//			logger.debug(list);
//			
//			// Para cada uma das referências multibanco
//			for (Iterator iterator = list.iterator(); iterator.hasNext();) {
//				Date now = new Date();
//				
//				VoRefMbPedido voRefMbPedido = (VoRefMbPedido) iterator.next();		
//						
//				// Obter os pedidos que estão associados a esta referência
//				List<VoPedidosRegisto> pedidos = voRefMbPedido.getRefMbToPedido();
//				
//				String erro = "";
//				//Random randomGenerator = new Random();
//				
//				voRefMbPedido.setEstado("Pago");
//				voRefMbPedido.setDataPagamento(now);
//				voRefMbPedido.setValorPago(voRefMbPedido.getValor());
//				voRefMbPedido.setAlteradoEm(now);
//				voRefMbPedido.setAlteradoPor(UTILIZADOR);
//				logger.error("A referência com ID_REFERENCIA="+voRefMbPedido.getIdReferencia()+" passou para o estado Pago.");
//				//System.out.println("A referência com ID_REFERENCIA="+voRefMbPedido.getIdReferencia()+" passou para o estado Pago.");
//				
//				// Simulação do Pagamento
//				for(int i=0; i < pedidos.size(); i++) {
//					pedidos.get(i).setEstado(Constants.PAGO);
//					pedidos.get(i).setDataPublicacao(now);
//					pedidos.get(i).setAlteradoEm(now);
//					pedidos.get(i).setAlteradoPor(UTILIZADOR);
//				}
//				context.commitChanges();
//				
//				// Simulação da Apresentação
//				for(int i=0; i < pedidos.size(); i++) {
//					VoPedidosRegisto pedido1 = pedidos.get(i);
//					if (!pedido1.getTipoPedido().equals(Constants.TIPO_CERTIDAOONLINE))
//					{
//						// Se o pedido tiver Número Pedido PAR, será atribuido à CRAL		
//						if ((Integer.parseInt(pedido1.getNumPedido().substring(pedido1.getNumPedido().length()-6, pedido1.getNumPedido().length()-5)) % 2) == 0)
//						{
//							pedido1.setCodConservatoria("1106301"); // CRAL
//						}
//						// Senão, será atribuido à Conservatória de Abrantes
//						else
//						{
//							pedido1.setCodConservatoria("1401101"); // Abrantes					
//						}					
//						
//						/*
//						pedido1.setEstado(Constants.APRESENTADO);						
//						pedido1.setNumApresentacao(Integer.valueOf(randomGenerator.nextInt(10000)));
//						pedido1.setNumConta(Integer.valueOf(randomGenerator.nextInt(10000)));
//						pedido1.setDataApresentacao(new Date());
//						pedido1.setAlteradoEm(new Date());
//						pedido1.setAlteradoPor("_APRESENTACAO_AUTOMATICA_");
//						logger.error("(Dados recebidos pedido"+(i+1)+") Apr:"+pedido1.getNumApresentacao()+" Conta:"+pedido1.getNumConta()+" Data:"+Apr.date(pedido1.getDataApresentacao()));
//						*/
//						//System.out.println("(Dados recebidos pedido"+(i+1)+") Apr:"+pedido1.getNumApresentacao()+" Conta:"+pedido1.getNumConta()+" Data:"+Apr.date(pedido1.getDataApresentacao()));
//						}
//				}
//				Utils.apresentacaoAutomatica(pedidos);
//				
//				context.commitChanges();
//					
//				if(!("").equals(erro)){
//					logger.error(erro);
//				}
//			}
//	
//		} catch (Exception e) {
//			e.printStackTrace();
//			logger.error(e, e.getCause());
//			
//		} finally {
//			context.rollbackChanges();
//		}
	}
}
