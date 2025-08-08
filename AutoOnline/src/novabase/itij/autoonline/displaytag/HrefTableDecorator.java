package novabase.itij.autoonline.displaytag;

import org.displaytag.decorator.*;

import application.properties.Constants;
import novabase.itij.autoonline.data.VoPedidosRegisto;

public class HrefTableDecorator extends TableDecorator{ 
	
	public String getLink(){
		VoPedidosRegisto pedido = (VoPedidosRegisto) getCurrentRowObject();
        String numPedido = pedido.getNumPedido();
        String tipo = pedido.getTipoPedido();
        String ret = "";
        
        if(tipo.equals(Constants.TIPO_COMPRAVENDA)){
        	 ret = "<a href=\"pedidosDetalheCons.jsp?numPedido="+ numPedido +"\">"+ numPedido +"</a>";
        }else if(tipo.equals(Constants.TIPO_PENHORA)){
        	 ret = "<a href=\"pedidosDetalhePenhoraCons.jsp?numPedido="+ numPedido +"\">"+ numPedido +"</a>";
        }else if (tipo.equals(Constants.TIPO_CERTIDAOONLINE)){
        	 ret = "<a href=\"pedidosDetalheCertidaoOnlineCons.jsp?numPedido="+ numPedido +"\">"+ numPedido +"</a>";
        }else if (tipo.equals(Constants.TIPO_TRANSITORIO)){
        	 ret = "<a href=\"pedidosDetalheTransitorioCons.jsp?numPedido="+ numPedido +"\">"+ numPedido +"</a>";
        }else if (tipo.equals(Constants.TIPO_APREENSAO)){
        	 ret = "<a href=\"pedidosDetalheApreensaoCons.jsp?numPedido="+ numPedido +"\">"+ numPedido +"</a>";
        }
      
        return ret;
    }


}
