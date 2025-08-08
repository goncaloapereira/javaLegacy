package novabase.itij.autoonline.displaytag;

import org.displaytag.decorator.*;

import application.properties.Constants;
import novabase.itij.autoonline.Utils;
import novabase.itij.autoonline.data.VoPedidosRegisto;

public class CASATableDecorator extends TableDecorator{ 
	
	public String getNomecomprador(){
		VoPedidosRegisto pedido = (VoPedidosRegisto) getCurrentRowObject();
        
		String result = Utils.obtemCampoInterveniente(pedido, Constants.INTERV_SUJACTIVO, "nome");
		
		if(result==null){
			return "----";			
		}
		
        return result;
    }
	
	public String getEmailcomprador(){
		VoPedidosRegisto pedido = (VoPedidosRegisto) getCurrentRowObject();
        
		String result = Utils.obtemCampoInterveniente(pedido, Constants.INTERV_SUJACTIVO, "email");
		
		if(result==null){
			return "----";			
		}
		
        return result;
    }
	
	public String getNomevendedor(){
		VoPedidosRegisto pedido = (VoPedidosRegisto) getCurrentRowObject();
        
		String result = Utils.obtemCampoInterveniente(pedido, Constants.INTERV_SUJPASSIVO, "nome");
		
		if(result==null){
			return "----";			
		}
		
        return result;
    }
	
	public String getEmailvendedor(){
		VoPedidosRegisto pedido = (VoPedidosRegisto) getCurrentRowObject();
        
		String result = Utils.obtemCampoInterveniente(pedido, Constants.INTERV_SUJPASSIVO, "email");
		
		if(result==null){
			return "----";			
		}
		
        return result;
    }

}
