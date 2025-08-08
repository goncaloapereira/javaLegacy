package novabase.itij.autoonline.schedule;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

import javax.servlet.ServletException;

import novabase.itij.autoonline.AutoOnlineLifecycleLogger;
import novabase.itij.autoonline.business.BusinessBase;

import org.apache.cayenne.reflect.LifecycleCallbackRegistry;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;

/**
 * Servlet implementation class for Servlet: ScheduleServlet
 *
 */
public class ScheduleServlet extends javax.servlet.http.HttpServlet implements javax.servlet.Servlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4558568155272529969L;

	@SuppressWarnings("unused")
	private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);

	@SuppressWarnings("unused")
	private ScheduledFuture<?> actualizaPagamentosBD = null;
	@SuppressWarnings("unused")
	private ScheduledFuture<?> executaBackupLog = null;

	/* (non-Java-doc)
	 * @see javax.servlet.http.HttpServlet#HttpServlet()
	 */
	public ScheduleServlet() {
		super();
	}   	 	  	  	  

	/* (non-Javadoc)
	 * @see javax.servlet.GenericServlet#init()
	 */
	public void init() throws ServletException {
		// TODO Auto-generated method stub
		super.init();

		String prefix =  getServletContext().getRealPath("/");
		String file = getInitParameter("log4j-init-file");
		// if the log4j-init-file is not set, then no point in trying
		if(file != null) {
			PropertyConfigurator.configure(prefix+file);
			Logger logger = Logger.getLogger(ScheduleServlet.class);
			logger.info("Loaded log4j");
		}
		
		// Register AutoOnline Lifecycle Listener 
		LifecycleCallbackRegistry callbackRegistry = BusinessBase.getDataContext().getParentDataDomain().getEntityResolver().getCallbackRegistry();
		callbackRegistry.addDefaultListener(new AutoOnlineLifecycleLogger());

		// Criação de Backup dos Logs do Tomcat
		// ESTA ROTINA AINDA NÃO FOI TESTADA EM QUALIDADE NEM DEVERÁ SER PASSADA A PRODUÇÃO
		//executaBackupLog = scheduler.scheduleAtFixedRate(new CriaBackupLogsTomcat(), Constants.PROPERTY_INITIAL_TOMCAT_LOGS, Constants.PROPERTY_SLEEP_TOMCAT_LOGS, TimeUnit.SECONDS);
		
		/*
	    System.out.println("ActualizaPagamentosTestes()");
	    actualizaPagamentosBD = scheduler.scheduleAtFixedRate(new ActualizaPagamentosTestes(), Constants.PROPERTY_INITIAL_PAGAMENTOS, Constants.PROPERTY_SLEEP_PAGAMENTOS, TimeUnit.SECONDS);
		 */
	}
}