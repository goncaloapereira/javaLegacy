package novabase.itij.autoonline.web.cmd;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import novabase.itij.autoonline.business.BusinessPesquisas;
import novabase.itij.autoonline.data.VoPedidosRegisto;

import org.apache.log4j.Logger;

import application.properties.Constants;

public class StatsCASACommand {
	
	private static Logger logger = Logger.getLogger(StatsCASACommand.class);
	
	public static String execute(HttpServletRequest request, HttpServletResponse response) {
		
		HttpSession session = request.getSession();
		
		String perfil = (session.getAttribute("perfil")==null)?"":(String)session.getAttribute("perfil");
		String perfilDesc = "CASA";
		if(Constants.PERFIL_GRAL.equals(perfil)){
			perfilDesc = "GRAL";
		}
		
		String data_inicio = (request.getParameter("data_inicio")==null)?"":(String)request.getParameter("data_inicio");
		String data_fim = (request.getParameter("data_fim")==null)?"":(String)request.getParameter("data_fim");
		List<VoPedidosRegisto> listaPedidosCASA = new ArrayList<VoPedidosRegisto>();
		List<VoPedidosRegisto> listaCASAadesao = new ArrayList<VoPedidosRegisto>();
				
		String pesquisa = (request.getParameter("pesquisa")==null)?"":(String)request.getParameter("pesquisa");
		if(pesquisa.equals("1")){
			Integer pedidosCASA = 0;
			Integer pedidosCASAadesao = 0;
			
			SimpleDateFormat formater = new SimpleDateFormat("dd-MM-yyyy");
			Date inicio = null;
			Date fim = null;
			try {
				inicio = formater.parse(data_inicio);
				fim = formater.parse(data_fim);
						
				BusinessPesquisas obtemLista = new BusinessPesquisas();
				listaPedidosCASA = obtemLista.listaPedidosCASA(inicio, fim); 
			
				pedidosCASA = listaPedidosCASA.size();
				for (Iterator<VoPedidosRegisto> iterator = listaPedidosCASA.iterator(); iterator.hasNext();) {
					VoPedidosRegisto voPedidosRegisto = (VoPedidosRegisto) iterator.next();
					
					if("S".equals(voPedidosRegisto.getPedidoToCentroArbitral().getSujActivo()) && "S".equals(voPedidosRegisto.getPedidoToCentroArbitral().getSujPassivo())){
						pedidosCASAadesao++;
						
						listaCASAadesao.add(voPedidosRegisto);
					}				
				}
									
				request.setAttribute("pedidosCASA", pedidosCASA.toString());
				request.setAttribute("pedidosCASAadesao", pedidosCASAadesao.toString());
				request.setAttribute("percentagemCASAadesao", pedidosCASAadesao==0?0:(pedidosCASAadesao*100)/pedidosCASA);
			
			} catch (Exception e) {	
				logger.error(e.getMessage(), e);
			}
		}
		
		request.setAttribute("perfilDesc", perfilDesc);
		session.setAttribute("listaCASAadesao", listaCASAadesao);
			
		return "/Conservatorias/estatisticaCASA.jsp";	
	}	
}
