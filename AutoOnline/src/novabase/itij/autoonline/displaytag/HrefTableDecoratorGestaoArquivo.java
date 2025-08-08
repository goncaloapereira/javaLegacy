package novabase.itij.autoonline.displaytag;

import novabase.itij.autoonline.data.VoPedidosRegisto;
import org.displaytag.decorator.TableDecorator;

public class HrefTableDecoratorGestaoArquivo extends TableDecorator{ 
	
	public String getLink(){
		VoPedidosRegisto pedido = (VoPedidosRegisto) getCurrentRowObject();
        String numPedido = pedido.getNumPedido();
        String tipoPedido = pedido.getTipoPedido();

        return "<a href=\"ConservatoriasController?numPedido="+ numPedido +"&tipoPedido="+ tipoPedido +"&action=arquivodetalhe\">"+ numPedido + "</a>";
        
    }


}
