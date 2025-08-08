package novabase.itij.autoonline.displaytag;

import javax.servlet.jsp.PageContext;

import org.displaytag.decorator.DisplaytagColumnDecorator;
import org.displaytag.exception.DecoratorException;
import org.displaytag.properties.MediaTypeEnum;

import application.properties.Constants;

public class PerfilColumnDecorator implements DisplaytagColumnDecorator {

	public Object decorate(Object arg0, PageContext arg1, MediaTypeEnum arg2)
			throws DecoratorException {
		
		if (arg0 == null){
			return ("Utilizador");
		}
		
		String perfil = (String) arg0;		
		try {
			if (perfil.equals(Constants.PERFIL_ADMIN)){
				return "Administrador";
			} else if (perfil.equals(Constants.PERFIL_SUPERADMIN)){
				return "Administrador Geral";
			} else if (perfil.equals(Constants.PERFIL_CASA)){
				return "CASA";
			} else if (perfil.equals(Constants.PERFIL_GRAL)){
				return "GRAL";
			} else if (perfil.equals(Constants.PERFIL_IMTT)){
				return "IMTT";
			}
			
		} catch(Exception e) {
			
		}
		return perfil;
	}
}
