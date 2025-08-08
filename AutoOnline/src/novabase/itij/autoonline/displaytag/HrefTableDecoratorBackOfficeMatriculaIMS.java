package novabase.itij.autoonline.displaytag;

import javax.servlet.jsp.PageContext;

import org.displaytag.decorator.DisplaytagColumnDecorator;
import org.displaytag.exception.DecoratorException;
import org.displaytag.properties.MediaTypeEnum;
 
public class HrefTableDecoratorBackOfficeMatriculaIMS implements DisplaytagColumnDecorator{ 
	
	public Object decorate(Object arg0, PageContext arg1, MediaTypeEnum arg2)
	throws DecoratorException {

		if(arg0 != null){
			String org = arg0.toString();
			String matricula = "";
			
			if(!org.contains("-")){
				
				matricula = org.substring(0,2) + "-" + org.substring(2,4) + "-" + org.substring(4,6);
				
				return matricula;
			}
			
			return org;
		}
		
		return arg0;
	}


}
