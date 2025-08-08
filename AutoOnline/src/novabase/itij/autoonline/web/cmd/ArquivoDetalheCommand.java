package novabase.itij.autoonline.web.cmd;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import novabase.itij.autoonline.data.VoPedidosRegisto;
import autoonline.codigos.Codigos;
import autoonline.exception.AutoOnlineException;

public class ArquivoDetalheCommand {

	@SuppressWarnings("deprecation")
	public static String execute(HttpServletRequest request, HttpServletResponse response) {
		
		HttpSession session = request.getSession();
		
		session.removeAttribute("nomeConservatoriaArquivo");
		session.removeAttribute("codConservatoriaArquivo");
				
		String conservatoriaUtilizador = (session.getAttribute("entidade")==null)?"":(String)session.getAttribute("entidade");
		
		request.setAttribute("gestaoArquivo", "true");
		
		PedidoDetalheResumidoCommand.execute(request, response);
		
		VoPedidosRegisto pedido = (session.getAttribute("pedido")==null)? new VoPedidosRegisto():(VoPedidosRegisto)session.getAttribute("pedido");
		
		String page = "/Conservatorias/arquivoDetalhe.jsp";
			
		String nomeConservatoriaArquivo = "";
		String codConservatoriaArquivo = "";
		Codigos c = new Codigos();
		if (pedido.getConservatoriaArquivo() != null){
			try {
				nomeConservatoriaArquivo = c.obtemNomeConservatoriaPorCodigo(pedido.getConservatoriaArquivo());
			} catch (AutoOnlineException e) {
				e.printStackTrace();
			}
			codConservatoriaArquivo = pedido.getConservatoriaArquivo();
		}
		else{
			try {
				nomeConservatoriaArquivo = c.obtemNomeConservatoriaPorCodigo(conservatoriaUtilizador);
			} catch (AutoOnlineException e) {
				e.printStackTrace();
			}
			codConservatoriaArquivo = conservatoriaUtilizador;
		}
		session.setAttribute("nomeConservatoriaArquivo", nomeConservatoriaArquivo);
		session.setAttribute("codConservatoriaArquivo", codConservatoriaArquivo);
		
		return page;
	}
}
