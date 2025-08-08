package novabase.itij.autoonline.displaytag;

import novabase.itij.autoonline.data.VoPedidosRegisto;

import org.displaytag.decorator.TableDecorator;

public class HrefTableDecoratorContribuintes extends TableDecorator{ 
	
	public String getLink(){
		VoPedidosRegisto pedido = (VoPedidosRegisto) getCurrentRowObject();
        String numPedido = pedido.getNumPedido();

        return "<a href=\"ContribuintesController?numPedido="+ numPedido +"&action=pedidodetalhe\">"+ numPedido + "</a>";
        
    }


}
