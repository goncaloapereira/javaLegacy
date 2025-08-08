package novabase.itij.autoonline;

import java.util.Date;

import application.properties.AppProperties;

/**
 * Features
 * 
 * @author Henrique Fernandes
 */
public class Features {

	private static AppProperties props = new AppProperties();
	
	/**
	 * @return true se o cálculo do agravamento não for reduzido à data atual.
	 */
	public static boolean agravamentoSemReducao() {
		Date dataSemReducaoAgravamento = GetterUtil.getDate(
				"yyyy-MM-dd HH:mm:ss",
				props.getPropertyValue("AO_DATA_SEM_REDUCAO_AGRAVAMENTO"));
		return new Date().after(dataSemReducaoAgravamento);
	}

}
