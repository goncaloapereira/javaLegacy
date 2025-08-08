package novabase.itij.autoonline.displaytag;
import java.util.Calendar;
import java.util.Date;

import javax.servlet.jsp.PageContext;

import org.displaytag.decorator.DisplaytagColumnDecorator;
import org.displaytag.exception.DecoratorException;
import org.displaytag.properties.MediaTypeEnum;

public class Add5ToDateColumnDecorator implements DisplaytagColumnDecorator{

	public Object decorate(Object arg0, PageContext arg1, MediaTypeEnum arg2)
			throws DecoratorException {
		
		if (arg0 == null)
			return ("----");
		
		Date d1 = (Date) arg0;
		java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd-MM-yyyy");
		Calendar cal=Calendar.getInstance();
	    cal.setTime(d1);
	    cal.add(Calendar.DAY_OF_MONTH, 5);
	  
		return sdf.format(cal.getTime());
	}

}
