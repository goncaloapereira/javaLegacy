package novabase.itij.autoonline.web.cmd;

import java.text.SimpleDateFormat;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

import autoonline.pedido.Operacoes;

@SuppressWarnings("deprecation")
public class ArquivoAlteraDetalheCommand {

	private static Logger logger = Logger.getLogger(ArquivoAlteraDetalheCommand.class);
			
	public static String execute(HttpServletRequest request, HttpServletResponse response) {
		
		String page = "/Conservatorias/arquivoDetalhe.jsp";
		
		HttpSession session = request.getSession();

		boolean bErro = false;
		String login = (String)session.getAttribute("login");
		String numPedido=(request.getParameter("numPedido")==null)?"":(String)request.getParameter("numPedido");
		//String tipoPedido=(request.getParameter("tipoPedido")==null)?"":(String)request.getParameter("tipoPedido");
		String codConservatoriaArquivo = (request.getParameter("conservatoria_arquivo")==null)?"":(String)request.getParameter("conservatoria_arquivo");
		SimpleDateFormat formater = new SimpleDateFormat("dd-MM-yyyy");
		Integer arquivado = null;
		Date dataArquivo = null;
		
		try{
			if((request.getParameter("arquivado")!= null) && !("").equals((String)request.getParameter("arquivado"))){
				arquivado = Integer.parseInt(request.getParameter("arquivado"));
			}
			if((request.getParameter("data_arquivo")!= null) && (!("").equals((String)request.getParameter("data_arquivo")) && !("----").equals((String)request.getParameter("data_arquivo")))){
				dataArquivo = formater.parse((String)request.getParameter("data_arquivo"));
			}
		}catch(Exception e){
			logger.error(e.getMessage(), e);
			bErro = true;
		}
		if (arquivado == 0){
			dataArquivo = null;
			codConservatoriaArquivo = null;
		}
		
		Operacoes op = new Operacoes(login);			
		try{
			op.alteraArquivoPedido(login, numPedido, codConservatoriaArquivo, arquivado, dataArquivo);		
		}catch(Exception e){
			logger.error(e.getMessage(), e);
			bErro = true;
		}
		
		if(bErro) {
			return ErrorPageCommand.execute(request,response);
		} else {
			page = GestaoArquivoCommand.executeBack(request, response);
		}
		
		return page;
	}
}
