package novabase.itij.autoonline;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Utilitário para obtenção de valores.
 * 
 * @author Henrique Fernandes
 */
public class GetterUtil {
	
	/**
	 * @param pattern formato
	 * @param propertyValue valor
	 * @return O resultado do parse da data.
	 */
	public static Date getDate(String pattern, String propertyValue) {
		Date result = null;
		if (propertyValue != null && !propertyValue.isEmpty()) {
			SimpleDateFormat dateFormat = new SimpleDateFormat(pattern);
			try {
				result = dateFormat.parse(propertyValue);
			} catch (ParseException e) {
				throw new IllegalArgumentException(propertyValue
						+ " could not be parsed.", e);
			}
		}
		return result;
	}

}
