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
public class NullStringColumnDecorator implements DisplaytagColumnDecorator {

	/* (non-Javadoc)
	 * @see org.displaytag.decorator.DisplaytagColumnDecorator#decorate(java.lang.Object, javax.servlet.jsp.PageContext, org.displaytag.properties.MediaTypeEnum)
	 */
	public Object decorate(Object arg0, PageContext arg1, MediaTypeEnum arg2)
			throws DecoratorException {
		
		String ret = "----";
		
		if(arg0 == null) {
			return ret;
		}
		
		if(arg0 instanceof String && ((String) arg0).length() > 0) {
			return arg0;
		}
		
		if(arg0 instanceof Integer) {
			return arg0;
		}
		
		return ret;
	}

	public static void main(String[] args) {
		
		try {
			System.out.println(new NullStringColumnDecorator().decorate("ahdha@hdkd.isis", null, null));
			System.out.println(new NullStringColumnDecorator().decorate(new Integer(2344), null, null));
			System.out.println(new NullStringColumnDecorator().decorate(null, null, null));
			System.out.println(new NullStringColumnDecorator().decorate("", null, null));
		} catch (DecoratorException e) {
			e.printStackTrace();
		}
	}
}
