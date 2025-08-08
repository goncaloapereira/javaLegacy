package novabase.itij.autoonline.web.cmd;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import autoonline.pedido.Operacoes;

import novabase.itij.autoonline.bean.PesquisaAvancada;
import novabase.itij.autoonline.data.VoPedidosRegisto;

@SuppressWarnings("deprecation")
public class GestaoArquivoCommand {

	public static String execute(HttpServletRequest request, HttpServletResponse response) {
					
		HttpSession session = request.getSession();

		String page = "/Conservatorias/gestaoArquivo.jsp";
		
		boolean bErro = false;
		//Esta variável é para o comprovativo
		session.removeAttribute("pedidoDetalhe");
		session.removeAttribute("listaTotal");
		session.removeAttribute("listaTotalBackoffice");
		session.removeAttribute("listaArquivo");
						
		VoPedidosRegisto pedidoPesquisa = (session.getAttribute("pedidoPesquisa")==null)? new VoPedidosRegisto():(VoPedidosRegisto)session.getAttribute("pedidoPesquisa");
		
		PesquisaAvancada pesquisa = new PesquisaAvancada();
		Operacoes op = new Operacoes();

		pesquisa.setMatricula((request.getParameter("matricula")==null)?"":(String)request.getParameter("matricula"));
		pesquisa.setNumPedido((request.getParameter("num_pedido")==null)?"":(String)request.getParameter("num_pedido"));
		
		if(!pesquisa.getMatricula().equals("")) {
			pedidoPesquisa.setMatricula(pesquisa.getMatricula());		
		}

		try{
			List<VoPedidosRegisto> listaArquivo = new ArrayList<VoPedidosRegisto>();
			
			if((pesquisa.getMatricula() != "") || (pesquisa.getNumPedido() != ""))
				listaArquivo = op.obtemPedidosArquivo(pesquisa);
			
			session.setAttribute("listaArquivo", listaArquivo);
			
		}catch(Exception e){
			e.printStackTrace();
			bErro=true;
		}			 
		if(bErro) {
			page = "/Conservatorias/error_page.jsp";
		}
		
		if(!pesquisa.getNumPedido().equals("")) {
			// se a pesquisa for exclusivamente por numPedido, limpa os campos do outro tipo de pesquisa
			pedidoPesquisa.setNumPedido(pesquisa.getNumPedido());
			pedidoPesquisa.setMatricula("");
			pedidoPesquisa.setMarca("");
			pedidoPesquisa.setNumQuadro("");
		} else {
			pedidoPesquisa.setNumPedido("");
		}
		// utilizado na pesquisa pelo formulario
		session.setAttribute("pedidoPesquisa", pedidoPesquisa);
			
		return page;
	}
	
	public static String executeBack(HttpServletRequest request, HttpServletResponse response) {
		
		String page = "/Conservatorias/gestaoArquivo.jsp";
		
		return page;
	}

	public static String executePesquisaEstatica(HttpServletRequest request, HttpServletResponse response){
		
		HttpSession session = request.getSession();
		
		String page = "/Conservatorias/gestaoArquivo.jsp";
		
		boolean bErro = false;
		//Esta variável é para o comprovativo
		session.removeAttribute("pedidoDetalhe");
		session.removeAttribute("listaArquivo");
		session.removeAttribute("pedidoPesquisa");
		
		PesquisaAvancada pesquisa = new PesquisaAvancada();
		Operacoes op = new Operacoes();
		
		Date now = new Date();
		java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd-MM-yyyy");
		Calendar cal=Calendar.getInstance();
	    cal.setTime(now);
	    cal.add(Calendar.DAY_OF_MONTH, -60);
	    
	    pesquisa.setData_inicio(sdf.format(cal.getTime()));
		pesquisa.setArquivo("0");
		pesquisa.setMatricula("");
		pesquisa.setNumPedido("");
		pesquisa.setData_venda("");
		
		try{
			List<VoPedidosRegisto> listaArquivo = new ArrayList<VoPedidosRegisto>();
			listaArquivo = op.obtemPedidosArquivo(pesquisa);
			session.setAttribute("listaArquivo", listaArquivo);
		}catch(Exception e){
			e.printStackTrace();
			bErro=true;
		}			 
		if(bErro) {
			page = "/Conservatorias/error_page.jsp";
		}
		
		return page;
	}
}
