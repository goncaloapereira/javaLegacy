package novabase.itij.autoonline.web.cmd;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

import autoonline.pedido.OperacoesIMS;

import novabase.itij.autoonline.bean.ConsultaIMS;
import novabase.itij.autoonline.bean.PesquisaIMS;
import novabase.itij.autoonline.business.BusinessUtilizadores;
import novabase.itij.autoonline.data.Utilizadores;

@SuppressWarnings("deprecation")
public class PedidosConsultaIMSCommand {

	private static Logger logger = Logger.getLogger(PedidosConsultaIMSCommand.class);
	
	public static String execute(HttpServletRequest request, HttpServletResponse response) {
					
		HttpSession session = request.getSession();

		String perfil = (session.getAttribute("perfil")==null)?"":(String)session.getAttribute("perfil");
		Utilizadores utilizador;
		
		BusinessUtilizadores bu = new BusinessUtilizadores();
		
		try {
			utilizador = bu.obtemDetalheUtilizador((String)session.getAttribute("login"));
		} catch (Exception e) {
			logger.error(e.getMessage(), e);
			return ErrorPageCommand.execute(request,response);
		}
		
		String area = "/Conservatorias";

		String page = area+"/consultaDetalheIMS.jsp";
		boolean bErro = false;
		
		//Esta variável é para o comprovativo
		session.removeAttribute("pedidoDetalhe");
		session.removeAttribute("listaTotal");
		session.removeAttribute("listaTotalBackoffice");
		session.removeAttribute("listaArquivo");
		session.removeAttribute("relatorio");
		session.removeAttribute("pesquisaIMS");
						
		
		String numID = (request.getParameter("numIdentificacao")==null)?"":(String)request.getParameter("numIdentificacao");

		session.setAttribute("numIdentificacao", numID);
				
		try{
			
			ConsultaIMS cs = new ConsultaIMS();
			List<PesquisaIMS> listaTotal = new ArrayList<PesquisaIMS>();
			OperacoesIMS op = new OperacoesIMS();
			
			String codConservatoria = (utilizador.getCodConservatoria()==null)?"":utilizador.getCodConservatoria();
			
			cs.setCodConservatoria(codConservatoria);
			cs.setCodTransaccao("Pesquisa por ID");
			cs.setNumIdPesquisado(numID);
			cs.setUserId(utilizador.getLogin());
			
			listaTotal = op.obtemMatriculaPorIdentificacao(numID, cs);
			
			//List<VoPedidosRegisto> listaTotal = new ArrayList<VoPedidosRegisto>();
			
			//obtem pedidos do backoffice
			//BusinessPesquisas teste = new BusinessPesquisas();
			//listaTotal = teste.obtemPedidos(codConservatoria, perfil, array, pesquisa);
					
			if(!listaTotal.isEmpty())
				session.setAttribute("pesquisaIMS", listaTotal);
			
		}catch(Exception e){
			logger.error(e.getMessage(), e);
			bErro=true;
		}			 
		if(bErro) {
			return ErrorPageCommand.execute(request,response);
		}
		
			
		return page;
	}
	
}
