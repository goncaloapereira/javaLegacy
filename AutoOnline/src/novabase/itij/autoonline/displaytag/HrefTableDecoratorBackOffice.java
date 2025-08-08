package novabase.itij.autoonline.displaytag;

import novabase.itij.autoonline.data.VoPedidosRegisto;

import org.displaytag.decorator.TableDecorator;
 
public class HrefTableDecoratorBackOffice extends TableDecorator{ 
	
	public String getLink(){
		
		try {
			VoPedidosRegisto pedido = (VoPedidosRegisto) getCurrentRowObject();
			String numPedido = pedido.getNumPedido();

			return "<a href=\"ConservatoriasController?numPedido="+ numPedido +"&action=pedidodetalhe\">"+ numPedido + "</a>";
		} catch (Exception e) {
			
		}
		
		return null;
        
    }


}
