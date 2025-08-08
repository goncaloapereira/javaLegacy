/**
 * 
 */
package novabase.itij.autoonline.schedule;

import java.util.Calendar;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

import org.apache.cayenne.DataRow;
import org.apache.cayenne.access.DataContext;
import org.apache.cayenne.query.NamedQuery;
import org.apache.log4j.Logger;

public class ResetSequenceTimerTask extends TimerTask {

	private static NamedQuery selectSequenceQuery = new NamedQuery("CreateNumPedido");
	
	private static NamedQuery dropSequenceQuery = new NamedQuery("DropSequence");
	private static NamedQuery createSequenceQuery = new NamedQuery("CreateSequence");
	private Logger logger = Logger.getLogger(ResetSequenceTimerTask.class);
	
	
	public ResetSequenceTimerTask() {
		
	}
	
	/**
	 * Garantir que no cayenne foram criadas as 2 queries seguintes:
	 * DropSequence: DROP SEQUENCE ID_VO_PEDIDOS_REGISTO
	 * CreateSequence: CREATE SEQUENCE ID_VO_PEDIDOS_REGISTO INCREMENT BY 1 START WITH 1 MAXVALUE 999999999999999999999999999 MINVALUE 1 CACHE 20
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void run() {
		DataContext ctx = DataContext.createDataContext();
		
		List<DataRow> list = ctx.performQuery(selectSequenceQuery);
		
		//System.out.println("Próximo valor da sequência, antes do reset: " + list.get(0).get("NUMPEDIDO"));
		logger.error("Próximo valor da sequência, antes do reset: " + list.get(0).get("NUMPEDIDO"));

		ctx.performQuery(dropSequenceQuery);
		ctx.performQuery(createSequenceQuery);
		
		//System.out.println("I've reseted the sequence at " + Calendar.getInstance().getTime());
		logger.error("I've reseted the sequence at " + Calendar.getInstance().getTime());
		
	}

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		
		Timer aoTimer = new Timer();
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.YEAR, 1);
		cal.set(cal.get(Calendar.YEAR), Calendar.JANUARY, 1, 0, 0, 0);
		System.out.println("BeginDate: " + cal.getTime());
		aoTimer.schedule(new ResetSequenceTimerTask(), cal.getTime());
		
	}

}
