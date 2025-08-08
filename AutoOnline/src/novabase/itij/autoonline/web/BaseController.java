package novabase.itij.autoonline.web;

import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import novabase.itij.autoonline.LoggerUtil;
import novabase.itij.autoonline.business.BusinessBase;
import novabase.itij.autoonline.web.cmd.ErrorPageCommand;
import novabase.itij.autoonline.web.cmd.NovoRegistoInicialCommand;

import org.apache.log4j.Logger;

/**
 * Servlet implementation class BaseController
 */
public abstract class BaseController extends HttpServlet {

	private static final long serialVersionUID = -6833105714858249708L;

	private static final String SESSION_TIMESTAMP = "sessionTimestamp";

	private static Logger logger = Logger.getLogger(BaseController.class);

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public BaseController() {
		super();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * javax.servlet.http.HttpServlet#service(javax.servlet.http.HttpServletRequest
	 * , javax.servlet.http.HttpServletResponse)
	 */
	@Override
	protected void service(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		response.setCharacterEncoding("UTF-8"); 
		request.setCharacterEncoding("UTF-8");
		try {
			String action = request.getParameter("action");
			execute(action, request, response);		
		} catch (Exception e) {
			logger.error(e.getMessage(), e);
//			logger.error(LoggerUtil.getRequestAndSessionData(request));
			invalidateSession(request);
			rollbackChanges();
			String errorPage = ErrorPageCommand.execute(request, response);
			dispacth(errorPage, request, response);
		}
	}
	
	private void invalidateSession(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		if (session != null) {
			session.setAttribute(SESSION_TIMESTAMP, -1);
			session.invalidate();
			logger.warn("Sessão invalidada");
		}
	}

	private void rollbackChanges() {
		try {
			BusinessBase.getDataContext().rollbackChanges();
			logger.warn("Rollback das alterações");
		} catch (Exception e) {
			logger.error("Rollback error", e);
		}
	}

	/**
	 * Implementation place holder for the controller action.
	 * 
	 * @param request
	 * @param response
	 * @throws ServletException
	 * @throws IOException
	 */
	protected abstract void execute(String action, HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException;

	/**
	 * Forwards the request to the next page.
	 * 
	 * @param page
	 * @param request
	 * @param response
	 * @throws ServletException
	 * @throws IOException
	 */
	protected void dispacth(String page, HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		getServletContext().getRequestDispatcher(page).forward(request,
				response);
	}

}
