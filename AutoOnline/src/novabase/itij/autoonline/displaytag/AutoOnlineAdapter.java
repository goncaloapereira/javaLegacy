package novabase.itij.autoonline.displaytag;

import java.util.Locale;
import java.util.ResourceBundle;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.jsp.PageContext;
import javax.servlet.jsp.jstl.core.Config;
import javax.servlet.jsp.tagext.Tag;

import org.displaytag.localization.I18nResourceProvider;
import org.displaytag.localization.LocaleResolver;

public class AutoOnlineAdapter implements I18nResourceProvider, LocaleResolver {
	
	//private static Logger logger = Logger.getLogger(AutoOnlineAdapter.class);
	
	public AutoOnlineAdapter() {
		//System.out.println("AutoOnlineAdapter Constructor invoked");
	}
	
	public String getResource(String resourceKey, String defaultValue, Tag tag,
			PageContext context) {
		
		ResourceBundle rb = ResourceBundle.getBundle("novabase.itij.autoonline.properties.content", resolveLocale((HttpServletRequest) context.getRequest()));
		
		try {
			return rb.getString(resourceKey);
		} catch (Exception e) {
			
			return defaultValue;
		}
	}

	public Locale resolveLocale(HttpServletRequest request) {
		
		if(Config.get(request.getSession(), Config.FMT_LOCALE) == null) {
			//HttpSession session = request.getSession();
/*			
			Enumeration<String> e = session.getAttributeNames();
			
			while(e.hasMoreElements()) {
				String key = e.nextElement();
				
				System.out.println(key + " : " + session.getAttribute(key));
			}
*/			
			
			
			Locale locale = new Locale("pt", "PT");
			
			Config.set(request.getSession(), Config.FMT_LOCALE, locale);
		} 
		
		return (Locale) Config.get(request.getSession(), Config.FMT_LOCALE);
	}

}
