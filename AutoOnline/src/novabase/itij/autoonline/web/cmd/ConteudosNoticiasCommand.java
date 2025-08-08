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

public class ConteudosNoticiasCommand {
	
	private static Logger logger = Logger.getLogger(ConteudosNoticiasCommand.class);
	
	public static String execute(HttpServletRequest request, HttpServletResponse response)
	{
		HttpSession session = request.getSession();
		String page = "/Conservatorias/conteudosNoticias.jsp";
		
		BusinessConteudo bc = new BusinessConteudo();
		ArrayList<Conteudo> listaConteudoNoticia= null;
		
		try {
			listaConteudoNoticia = bc.obtemListaConteudo("N");
		} catch (AutoOnlineException e) {
			logger.error(e.getMessage(),e);
			page = "/Conservatorias/error_page.jsp";
		}
		
		session.setAttribute("listaNoticias", listaConteudoNoticia);
		
		return page;
	}
	
	public static String executeInsert(HttpServletRequest request, HttpServletResponse response)
	{
		HttpSession session = request.getSession();
		
		String page = "/Conservatorias/conteudosNoticias.jsp";
		String login = (String)session.getAttribute("login");
		
		BusinessConteudo bc = new BusinessConteudo();
		Conteudo conteudoNoticia = new Conteudo();
		
		try
		{
			conteudoBuilder(conteudoNoticia, request);
			bc.criaConteudoNoticia(conteudoNoticia, login);
		}
		catch (Exception e)
		{
			logger.error(e.getMessage(),e);
			System.out.println(e.getMessage());
			return "/Conservatorias/error_page.jsp";
		}
		
		page = execute(request, response);
		
		return page;
	}
	
	public static String executeGetConteudoById(HttpServletRequest request, HttpServletResponse response)
	{		
		String page = "/Conservatorias/conteudosNoticiasDetalhe.jsp";
		String id = (request.getParameter("id") == null) ? "" : (String) request.getParameter("id");
		
		Conteudo conteudoNoticia = null;
		BusinessConteudo bc = new BusinessConteudo();
		
		try
		{
			conteudoNoticia = bc.obtemConteudoById(id);
		}
		catch (AutoOnlineException e)
		{
			logger.error(e.getMessage(),e);
			return "/Conservatorias/error_page.jsp";
		}
		
		request.setAttribute("conteudoNoticia", conteudoNoticia);
		
		return page;
	}

	public static String executeUpdate(HttpServletRequest request, HttpServletResponse response)
	{				
		HttpSession session = request.getSession();
		
		String page = "/Conservatorias/conteudosNoticias.jsp";
		String login = (String)session.getAttribute("login");
		
		String id = (request.getParameter("id") == null) ? "" : (String) request.getParameter("id");
		Conteudo conteudoNoticia = null;
		BusinessConteudo bc = new BusinessConteudo();
		
		try
		{
			conteudoNoticia = bc.obtemConteudoById(id);
			conteudoBuilder(conteudoNoticia, request);
			bc.actualizaConteudoNoticia(conteudoNoticia, login);
		}
		catch (AutoOnlineException e)
		{
			logger.error(e.getMessage(),e);
			System.out.println(e.getMessage());
			return "/Conservatorias/error_page.jsp";
		}
		
		page = execute(request, response);
		
		return page;
	}
	
	private static void conteudoBuilder(Conteudo conteudoNoticia, HttpServletRequest request)
	{
		SimpleDateFormat formater = new SimpleDateFormat("dd-MM-yyyy HH:mm");
		
		String titulo = (request.getParameter("titulo") == null) ? "" : (String) request.getParameter("titulo");
		String conteudo = (request.getParameter("conteudo") == null) ? "" : (String) request.getParameter("conteudo");
		String idioma = (request.getParameter("idioma") == null) ? "" : (String) request.getParameter("idioma");
		String activo = (request.getParameter("activo") == null) ? "" : (String) request.getParameter("activo");
		String validade = (request.getParameter("validade") == null) ? "" : (String) request.getParameter("validade");
		String dataInicialValidade = (request.getParameter("dataInicialValidade") == null) ? "" : (String) request.getParameter("dataInicialValidade");
		String dataFinalValidade = (request.getParameter("dataFinalValidade") == null) ? "" : (String) request.getParameter("dataFinalValidade");

		try
		{
			conteudoNoticia.setTitulo(titulo);
			conteudoNoticia.setCorpoConteudo(conteudo);
			conteudoNoticia.setIdioma(idioma);
			conteudoNoticia.setEstado(activo.equals("A") ? "A" : "I");
			conteudoNoticia.setValidade(validade.equals("S") ? "S" : "N");
			if (validade.equals("S"))
			{
				conteudoNoticia.setDataInicialValidade(formater.parse(dataInicialValidade));
				conteudoNoticia.setDataFinalValidade(formater.parse(dataFinalValidade));
			}
			else
			{
				conteudoNoticia.setDataInicialValidade(null);
				conteudoNoticia.setDataFinalValidade(null);
			}
		}
		catch (Exception e)
		{
			logger.error(e.getMessage(),e);
		}
	}
}
