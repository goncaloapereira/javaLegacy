package novabase.itij.autoonline.displaytag;

import javax.servlet.jsp.PageContext;

import novabase.itij.autoonline.Utils;

import org.displaytag.decorator.DisplaytagColumnDecorator;
import org.displaytag.exception.DecoratorException;
import org.displaytag.properties.MediaTypeEnum;

public class MoneyColumnDecorator implements DisplaytagColumnDecorator{

	public Object decorate(Object arg0, PageContext arg1, MediaTypeEnum arg2)
			throws DecoratorException {
		
		return Utils.formatMoneyValues((Double) arg0);
	}
}	