/**
 * 
 */
package novabase.itij.autoonline.business;

import java.util.Iterator;
import java.util.List;

import novabase.itij.autoonline.bean.ReferenciaMultibanco;
import novabase.itij.autoonline.data.VoIntervenientes;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import novabase.itij.autoonline.data.VoRefMbPedido;

import org.apache.cayenne.DataRow;
import org.apache.cayenne.query.NamedQuery;

import autoonline.exception.AutoOnlineException;

public class BusinessCommon extends BusinessBase {

	/**
	 * 
	 */
	public BusinessCommon() {
		super();
	}

	/**
	 * @param utilizador
	 */
	public BusinessCommon(String utilizador) {
		super(utilizador);
	}
	
	/**
	 * Method that get's a new Num_Pedido from the sequence and SYSDATE
	 * 
	 * @return numPedido in the form XXXXX/YYYY
	 */
	@SuppressWarnings("unchecked")
	protected String getNewNumeroPedido() {

		NamedQuery query = new NamedQuery("CreateNumPedido");

		List<DataRow> list = ctx.performQuery(query);
		
		return (String) list.get(0).get("NUMPEDIDO");
		
	}
	
	/**
	 * 
	 * @param interv
	 * @param pedido
	 */
	protected void createIntervenientesForPedido(VoIntervenientes interv, VoPedidosRegisto pedido) {
		
		//cleanContextForDataObject(interv);
		
		interv.setNumPedido(pedido.getNumPedido());
		interv.setCriadoEm(now);
		interv.setCriadoPor(utilizador);
		interv.setAlteradoEm(now);
		interv.setAlteradoPor(utilizador);
		ctx.registerNewObject(interv);
		
//		interv.setIntervenienteFromPedido(pedido);
		pedido.addToPedidoToIntervenientes(interv);
	}
	
	
	
	/**
	 * 
	 * @param listaIntev
	 * @param pedido
	 */
	protected void createIntervenientesForPedido(List<VoIntervenientes> listaIntev, VoPedidosRegisto pedido) {
		
		//insere intervenientes		
		Iterator<VoIntervenientes> it = listaIntev.iterator();
		while(it.hasNext()) {
			createIntervenientesForPedido(it.next(), pedido);
		}
	}
	
	/**
	 * 
	 * @param valor
	 * @param pedidos
	 * @param certidao
	 * @throws AutoOnlineException
	 */
	protected VoRefMbPedido createReferenciaMb(double valor, List<VoPedidosRegisto> pedidos, boolean certidao) throws AutoOnlineException {
		
		VoPedidosRegisto pedido = pedidos.get(0);
		
		VoRefMbPedido refMb = createReferenciaMb(valor, pedido, certidao);
		
		if(pedidos.size() > 1) {
			
//			VoRefMbPedido refMb = pedido.getPedidoToRefMb();
			
			for(int i=1; i < pedidos.size(); i++) {
				refMb.addToRefMbToPedido(pedidos.get(i));
			}
		}
		return refMb;
	}
	
	/**
	 * 
	 * @param valor
	 * @param numPedido
	 * @param certidao
	 * @return
	 * @throws AutoOnlineException
	 */
	protected VoRefMbPedido createReferenciaMb(double valor, VoPedidosRegisto pedido, boolean certidao) throws AutoOnlineException {
		
		VoRefMbPedido dadosPagamento = (VoRefMbPedido) ctx.newObject(VoRefMbPedido.class);
		
		BusinessPagamentos opDP = new BusinessPagamentos();

		ReferenciaMultibanco refMb = opDP.generateRefMb(valor, pedido.getNumPedido(), certidao);
		dadosPagamento.setCriadoEm(now);
		dadosPagamento.setCriadoPor(utilizador);
		dadosPagamento.setAlteradoEm(now);
		dadosPagamento.setAlteradoPor(utilizador);
		dadosPagamento.setData(now);
		dadosPagamento.setEstado("Novo");
		dadosPagamento.setIdReferencia(refMb.getTransactionId());
		dadosPagamento.setEntidade(refMb.getEntity());
		dadosPagamento.setReferencia(refMb.getRef());
		//SimpleDateFormat formater = new SimpleDateFormat("dd-MM-yyyy");
		/*try {
			//dadosPagamento.setDataLimite(formater.parse(refMb.getLimitDate()));
			
		} catch (ParseException e) {}*/
		
		dadosPagamento.setDataLimite(refMb.getPaymentLimitDate());
		dadosPagamento.setValor(valor);
		
		dadosPagamento.addToRefMbToPedido(pedido);
		
		return dadosPagamento;
	}

}
