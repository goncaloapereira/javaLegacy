package novabase.itij.autoonline.displaytag;

import javax.servlet.jsp.PageContext;

import org.displaytag.decorator.DisplaytagColumnDecorator;
import org.displaytag.exception.DecoratorException;
import org.displaytag.properties.MediaTypeEnum;
 
public class HrefTableDecoratorBackOfficeCodPostalIMS implements DisplaytagColumnDecorator{ 
	
	public Object decorate(Object arg0, PageContext arg1, MediaTypeEnum arg2)
	throws DecoratorException {

		if(arg0 != null){
			String org = arg0.toString();
			String codPostal = "";
			
			if(!org.contains("    ")){
				
				codPostal = org.substring(0,4) + "-" + org.substring(5,8);
				
				return codPostal;
			}
			
			return org;
		}
		
		return arg0;
	}


}
