package novabase.itij.autoonline.web.cmd;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import autoonline.exception.AutoOnlineException;

import novabase.itij.autoonline.business.BusinessPedidos;
import novabase.itij.autoonline.data.VoDocumentos;

public class RemoveDocumentoCommand {
	
	@SuppressWarnings("unchecked")
	public static String execute(HttpServletRequest request, HttpServletResponse response) {
				
		HttpSession session = request.getSession();
		
		ArrayList<VoDocumentos> docs = (ArrayList<VoDocumentos>)session.getAttribute("docs");
		int id=Integer.parseInt(request.getParameter("id"));
		if(id<docs.size()){
			
			try {
				new BusinessPedidos().removeDocumento(docs.get(id));
				
				docs.remove(id);
				
			} catch (AutoOnlineException e) {
				
			}			
		}
		session.setAttribute("docs",docs);
		
		String transitorio = (request.getParameter("transitorio")==null)?"":(String)request.getParameter("transitorio");
		if(transitorio.equals("S")){
			return NovoPedidoRTCommand.execute3(request, response);
		}
		return RegistoPedido3Command.execute(request, response);		
	}

}
