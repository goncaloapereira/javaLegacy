/**
 * 
 */
package novabase.itij.autoonline.displaytag;

import javax.servlet.jsp.PageContext;

import org.displaytag.decorator.DisplaytagColumnDecorator;
import org.displaytag.exception.DecoratorException;
import org.displaytag.properties.MediaTypeEnum;

/**
 * @author NB15762
 *
 */
public class EstadoPedidoColumnDecorator implements DisplaytagColumnDecorator {

	/* (non-Javadoc)
	 * @see org.displaytag.decorator.DisplaytagColumnDecorator#decorate(java.lang.Object, javax.servlet.jsp.PageContext, org.displaytag.properties.MediaTypeEnum)
	 */
	public Object decorate(Object arg0, PageContext arg1, MediaTypeEnum arg2)
			throws DecoratorException {
		
		if (arg0 == null)
			return ("----");
		
		int estado = (Integer) arg0;
		String estadoApr = "";
		
		try {
			if (estado == 0)
				estadoApr = "Pendente";
			else if (estado == 1)
				estadoApr = "Requerido";
			else if (estado == 2)
				estadoApr = "Pago";
			else if (estado == 3)
				estadoApr = "Recusado";
			else if (estado == 4)
				estadoApr = "Concluído";
			else if (estado == 5)
				estadoApr = "Cancelado";
			else if (estado == 6)
				estadoApr = "Arquivado";
			else if (estado == 7)
				estadoApr = "Correctivo";
			else if (estado == 8)
				estadoApr = "Notificado";
			else if (estado == 9)
				estadoApr = "Apresentado";
		} catch(Exception e) {
			return estado;
		}
		return estadoApr;
	}

}
