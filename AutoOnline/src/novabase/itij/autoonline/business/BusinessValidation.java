package novabase.itij.autoonline.business;

import java.util.List;

import org.apache.cayenne.access.DataContext;

import application.properties.Constants;

import novabase.itij.autoonline.data.VoPedidosRegisto;

public class BusinessValidation
{
	@SuppressWarnings("static-access")
	public boolean cancelaCriacaoPedido(List<VoPedidosRegisto> pedido)
	{
		DataContext ctx = DataContext.createDataContext();
		BusinessPesquisas bp = new BusinessPesquisas();
		boolean eliminarPedido = true;
		if (pedido != null && pedido.size() > 0)
		{
			eliminarPedido = false;
			List<VoPedidosRegisto> pedidoBD = bp.findByNumPedido(pedido.get(0).getNumPedido(), ctx);
			
			// validação dos intervenientes
			eliminarPedido = (pedidoBD.get(0).getPedidoToIntervenientes() == null || pedidoBD.get(0).getPedidoToIntervenientes().size() == 0);
			
			// validação da referência multibanco
			if (!eliminarPedido && pedidoBD.get(0).getEstado() == Constants.REQUERIDO)
			{
				eliminarPedido = (pedidoBD.get(0).getPedidoToRefMb() == null || pedidoBD.get(0).getPedidoToRefMb().getReferencia() == null);
			}
			
			// validação de diferentes matrículas nos actos de um pedido composto
			if (!eliminarPedido && pedidoBD.size() > 1)
			{
				eliminarPedido = (!pedidoBD.get(0).getMatricula().equals(pedidoBD.get(1).getMatricula()));
			}
		}
		return eliminarPedido;
	}
	
	@SuppressWarnings("static-access")
	public boolean cancelaCriacaoPedidoApreensao(String numPedido)
	{
		DataContext ctx = DataContext.createDataContext();
		BusinessPesquisas bp = new BusinessPesquisas();
		boolean eliminarPedido = false;

		List<VoPedidosRegisto> pedidoBD = bp.findByNumPedido(numPedido, ctx);
		
		// validação dos intervenientes
		eliminarPedido = (pedidoBD.get(0).getPedidoToIntervenientes() == null || pedidoBD.get(0).getPedidoToIntervenientes().size() == 0);
		
		return eliminarPedido;
	}
	
	public String validaConsistenciaPedido(List<VoPedidosRegisto> pedido)
	{
		StringBuffer mensagemErro = new StringBuffer();
		if (pedido != null && pedido.size() > 0)
		{
			//A mensagem de erro será antecedida, no jsp, pela mensagem: "Atenção, este pedido apresenta dados inconsistentes:<br />"
			
			// validação dos intervenientes
			if(!(pedido.get(0).getTipoPedido().equals(Constants.TIPO_SUPRIMENTO) || pedido.get(0).getTipoPedido().equals(Constants.TIPO_CMP)) &&
			   (pedido.get(0).getPedidoToIntervenientes() == null || 
				pedido.get(0).getPedidoToIntervenientes().size() == 0))
				mensagemErro.append("error.message70|");
			
			// validação da referência multibanco
			if (!pedido.get(0).getTipoPedido().equals(Constants.TIPO_APREENSAO) 
					&& !pedido.get(0).getTipoPedido().equals(Constants.TIPO_PENHORA)
					&& !pedido.get(0).getTipoPedido().equals(Constants.TIPO_CANCELAMENTOMATRICULA)
					&& !(pedido.get(0).getTipoPedido().equals(Constants.TIPO_SUPRIMENTO) && pedido.get(0).getValorTotal() == 0.0)
					&& !(pedido.get(0).getTipoPedido().equals(Constants.TIPO_CERTIDAOONLINE) && pedido.get(0).getValorTotal() == 0.0)
					&& (pedido.get(0).getEstado()!=Constants.PENDENTE))
			{
				if(pedido.get(0).getPedidoToRefMb() == null || pedido.get(0).getPedidoToRefMb().getReferencia() == null)
					mensagemErro.append("error.message71|");
			}
			
			// validação de diferentes matrículas nos actos de um pedido composto
			if (pedido.size() > 1)
			{
				if(!pedido.get(0).getMatricula().equals(pedido.get(1).getMatricula()))
					mensagemErro.append("error.message72|");
			}
		}
		return mensagemErro.toString();
	}
}