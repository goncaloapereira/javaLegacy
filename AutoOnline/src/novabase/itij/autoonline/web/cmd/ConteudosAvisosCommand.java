package novabase.itij.autoonline.web.cmd;

import java.text.SimpleDateFormat;
import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import novabase.itij.autoonline.business.BusinessConteudo;
import novabase.itij.autoonline.data.Conteudo;

import org.apache.log4j.Logger;

import autoonline.exception.AutoOnlineException;

public class ConteudosAvisosCommand {
	
	private static Logger logger = Logger.getLogger(ConteudosAvisosCommand.class);
	
	public static String execute(HttpServletRequest request, HttpServletResponse response)
	{				
		String page = "/Conservatorias/conteudosAvisos.jsp";
		
		BusinessConteudo bc = new BusinessConteudo();
		ArrayList<Conteudo> listaConteudoAviso = null;
		Conteudo conteudoAvisoPT = new Conteudo();
		Conteudo conteudoAvisoEN = new Conteudo();
		
		try {
			listaConteudoAviso = bc.obtemListaConteudo("A");
		} catch (AutoOnlineException e) {
			logger.error(e.getMessage(),e);
			page = "/Conservatorias/error_page.jsp";
		}
		
		for (int i = 0; i < listaConteudoAviso.size(); i++)
		{
			if (listaConteudoAviso.get(i).getIdioma().equals("pt_PT"))
			{
				conteudoAvisoPT = listaConteudoAviso.get(i);
			}
			else if (listaConteudoAviso.get(i).getIdioma().equals("en_EN"))
			{
				conteudoAvisoEN = listaConteudoAviso.get(i);
			}
		}
		
		request.setAttribute("conteudoAvisoPT", conteudoAvisoPT);
		request.setAttribute("conteudoAvisoEN", conteudoAvisoEN);
		
		return page;
	}
	
	public static String executeUpdate(HttpServletRequest request, HttpServletResponse response)
	{
		HttpSession session = request.getSession();
		String page = "/Conservatorias/conteudos.jsp";
		String login = (String)session.getAttribute("login");
		
		Conteudo conteudoAvisoPT = null;
		Conteudo conteudoAvisoEN = null;
		ArrayList<Conteudo> listaConteudoAviso = null;
		BusinessConteudo bc = new BusinessConteudo();
		
		try 
		{
			listaConteudoAviso = bc.obtemListaConteudo("A");
		
			for (int i = 0; i < listaConteudoAviso.size(); i++)
			{
				if (listaConteudoAviso.get(i).getIdioma().equals("pt_PT"))
				{
					conteudoAvisoPT = listaConteudoAviso.get(i);
				}
				else if (listaConteudoAviso.get(i).getIdioma().equals("en_EN"))
				{
					conteudoAvisoEN = listaConteudoAviso.get(i);
				}
			}
		
			conteudoBuilder(conteudoAvisoPT, conteudoAvisoEN, request);
			bc.actualizaConteudoAviso(conteudoAvisoPT, login);
			bc.actualizaConteudoAviso(conteudoAvisoEN, login);
		}
		catch (AutoOnlineException e)
		{
			logger.error(e.getMessage(),e);
			page = "/Conservatorias/error_page.jsp";
		}
		
		return page;
	}
	
	private static void conteudoBuilder(Conteudo conteudoAvisoPT, Conteudo conteudoAvisoEN, HttpServletRequest request)
	{
		SimpleDateFormat formater = new SimpleDateFormat("dd-MM-yyyy HH:mm");
		
		String conteudoPT = (request.getParameter("conteudoPT") == null) ? "" : (String) request.getParameter("conteudoPT");
		String conteudoEN = (request.getParameter("conteudoEN") == null) ? "" : (String) request.getParameter("conteudoEN");
		String activo = (request.getParameter("activo") == null) ? "" : (String) request.getParameter("activo");
		String validade = (request.getParameter("validade") == null) ? "" : (String) request.getParameter("validade");
		String dataInicialValidade = (request.getParameter("dataInicialValidade") == null) ? "" : (String) request.getParameter("dataInicialValidade");
		String dataFinalValidade = (request.getParameter("dataFinalValidade") == null) ? "" : (String) request.getParameter("dataFinalValidade");

		try
		{
			conteudoAvisoPT.setCorpoConteudo(conteudoPT);
			conteudoAvisoEN.setCorpoConteudo(conteudoEN);
			
			conteudoAvisoPT.setIdioma("pt_PT");
			conteudoAvisoEN.setIdioma("en_EN");
			
			conteudoAvisoPT.setEstado(activo.equals("A") ? "A" : "I");
			conteudoAvisoEN.setEstado(activo.equals("A") ? "A" : "I");
			
			conteudoAvisoPT.setValidade(validade.equals("S") ? "S" : "N");
			conteudoAvisoEN.setValidade(validade.equals("S") ? "S" : "N");
			
			if (validade.equals("S"))
			{
				conteudoAvisoPT.setDataInicialValidade(formater.parse(dataInicialValidade));
				conteudoAvisoPT.setDataFinalValidade(formater.parse(dataFinalValidade));
				
				conteudoAvisoEN.setDataInicialValidade(formater.parse(dataInicialValidade));
				conteudoAvisoEN.setDataFinalValidade(formater.parse(dataFinalValidade));
			}
			else
			{
				conteudoAvisoPT.setDataInicialValidade(null);
				conteudoAvisoPT.setDataFinalValidade(null);
				
				conteudoAvisoEN.setDataInicialValidade(null);
				conteudoAvisoEN.setDataFinalValidade(null);
			}
		}
		catch (Exception e)
		{
			logger.error(e.getMessage(),e);
		}
	}
}
