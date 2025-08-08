package novabase.itij.autoonline;

import java.util.Calendar;
import java.util.Date;

public class Timestamp {

	/**
	 * @param args
	 */
	public static void main(String[] args) {

		/*
		String numPedido = "487015/2009";
		System.out.println("AO_CP"+numPedido+"_AO_"+System.currentTimeMillis());
		
		novabase.itij.autoonline.ws.valmatricula.Matricula ma = new novabase.itij.autoonline.ws.valmatricula.Matricula();
		try{
			ma.setMatricula("12".toUpperCase());
			System.out.println(ma.getMatricula());
		} catch (Exception e) {
			System.out.println("ERRO");
		}
		*/
		
		Date now = new Date();
		Calendar cal2 = Calendar.getInstance();
		cal2.setTime(now);
		System.out.println(cal2.getTime());
		cal2.add(Calendar.DATE, -2);
		System.out.println(cal2.getTime());
		
	}

}
