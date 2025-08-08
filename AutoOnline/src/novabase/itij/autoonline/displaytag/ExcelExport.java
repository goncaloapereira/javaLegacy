package novabase.itij.autoonline.displaytag;

import org.displaytag.export.*;

public class ExcelExport extends ExcelView{

	@Override
	protected String escapeColumnValue(Object value) {
		// TODO Auto-generated method stub
		if(value!=null){
			String valor= (String)value;
			
			return super.escapeColumnValue(valor.replaceAll("&euro;", "Euros"));			
		}				
		return super.escapeColumnValue(value);
	}
}
