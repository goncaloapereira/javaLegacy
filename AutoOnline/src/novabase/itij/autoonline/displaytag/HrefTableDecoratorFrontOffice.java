package novabase.itij.autoonline.displaytag;

import application.properties.AppProperties;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import org.displaytag.decorator.TableDecorator;

public class HrefTableDecoratorFrontOffice extends TableDecorator{ 
	
    private static AppProperties props = new AppProperties();
    private static final String AutoOnline = props.getPropertyValue("AO_PR_URL");
    
	public String getLink(){
		VoPedidosRegisto pedido = (VoPedidosRegisto) getCurrentRowObject();
        String numPedido = pedido.getNumPedido();
        Long idPedido = pedido.getIdPedido();

        /*if(pedido.getEstado()==1){
        	return "<a href=\"CertificadosController?numPedido="+ numPedido +"&action=registocomprovativo&resumo=S\">"+ numPedido + "</a>";
        } else {
        	return "<a href=\"CertificadosController?numPedido="+ numPedido +"&action=pedidodetalhe\">"+ numPedido + "</a>";
        }*/
        if(idPedido != null)
            return "<a href=\""+AutoOnline+"/Certificados/CertificadosController?idPedido="+idPedido+"&numPedido="+ numPedido +"&action=registocomprovativo&resumo=S\">"+ numPedido + "</a>";
        
        return "<a href=\"CertificadosController?numPedido="+ numPedido +"&action=registocomprovativo&resumo=S\">"+ numPedido + "</a>";
        
    }

	public String getEstadoSuprimento(){
		String language = (String)getPageContext().getSession().getAttribute("language");
		
		String estado = "----";
		VoPedidosRegisto pedido = (VoPedidosRegisto) getCurrentRowObject();
                //Estado ultimo suprimento PR
                if(pedido.getEstadoUltimoSuprimento() != null && !pedido.getEstadoUltimoSuprimento().isEmpty())
                    return pedido.getEstadoUltimoSuprimento();
                    
		VoPedidosRegisto suprimento = pedido.getUltimoSuprimento();
		if(suprimento != null) estado = suprimento.getEstadoAprTrd(language);
		return estado;
	}
}
