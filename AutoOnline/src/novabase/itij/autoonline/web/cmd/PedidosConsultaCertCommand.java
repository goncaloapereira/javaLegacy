package novabase.itij.autoonline.web.cmd;

import application.properties.Constants;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

import autoonline.certificado.Certificado;
import autoonline.certificado.OperacoesCD;
import autoonline.pedido.Operacoes;
import novabase.itij.autoonline.EncodeDecodeUtils;

import novabase.itij.autoonline.bean.PesquisaAvancada;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import pt.mj.igfej.schemas.data.utilizador.Utilizador;

@SuppressWarnings("deprecation")
public class PedidosConsultaCertCommand {
	
	private static Logger logger = Logger.getLogger(PedidosConsultaCertCommand.class);

	public static String execute(HttpServletRequest request, HttpServletResponse response) {
					
		String page = ErrorPageCommand.execute(request,response);
		
		HttpSession session = request.getSession();
		
		Certificado certificado = (Certificado)session.getAttribute("certificado");

		String tipo = (request.getParameter("tipo")==null)?"":request.getParameter("tipo");
		if(tipo.equals("")){
			tipo = (request.getAttribute("tipo")==null)?"":(String)request.getAttribute("tipo");
		}
		if(tipo.equals("aprova")){
			page = "/Certificados/pedidosConsultaAprova.jsp";			
		}else if(tipo.equals("correctivo")){
			page = "/Certificados/pedidosConsultaCorrectivo.jsp";
		}else if(tipo.equals("cmp")){
			page = "/Certificados/pedidosConsultaComplemento.jsp";
                }
		
		//Esta variável é para o comprovativo
		session.removeAttribute("pedidoDetalhe");
		session.removeAttribute("listaTotalAprova");
		session.removeAttribute("listaTotalCorrectivo");
                session.removeAttribute("listaTotalComplemento");
						
		try{
			Operacoes op = new Operacoes();
			List<VoPedidosRegisto> listaTotal = new ArrayList<VoPedidosRegisto>();
                        Certificado certificadoPR = (Certificado)session.getAttribute("certificadoPR");
                        if(certificadoPR == null){
                            certificadoPR = OperacoesCD.insereCertificadoPR(certificado, true);
                            session.setAttribute("certificadoPR", certificadoPR);
                        }
                        
                        Utilizador utilizador = EncodeDecodeUtils.encodeCertificadoToUtilizador(certificado);
                        Utilizador utilizadorPR = EncodeDecodeUtils.encodeCertificadoToUtilizador(certificadoPR);
			
			if(tipo.equals("aprova")){
				//obtem pedidos para aprovacao
				listaTotal = op.listaPedidosAprova(certificado);
                                
                                //Adiciona pedidos do PR
                                Integer[] array = new Integer[]{Constants.PENDENTE};
				PesquisaAvancada pesquisa = new PesquisaAvancada();
				pesquisa.setTipo("");
				pesquisa.setData_inicio("");
				pesquisa.setData_fim("");
				pesquisa.setNumPedido("");
				pesquisa.setMatricula("");
                listaTotal.addAll(op.obtemPedidosAprovacao(utilizadorPR));
                List<Integer> posToRemove = new ArrayList<Integer>();
                for(VoPedidosRegisto v : listaTotal){
                    if(v.getDocConfirmacao() != null && !v.getDocConfirmacao().isEmpty() 
                    && !v.getDocConfirmacao().equals(utilizadorPR.getUsername())
                    && !v.getTipoConfirmacao().equals(utilizadorPR.getTipoAutenticacao().getCodigo())){
                    	posToRemove.add(listaTotal.indexOf(v));
                    }
                }
                for(int i=posToRemove.size()-1; i>=0; i--) {
                	listaTotal.remove(posToRemove.get(i).intValue());
                }
				
				session.setAttribute("back", "aprova");
				session.setAttribute("listaTotalAprova", listaTotal);
			
			}else if(tipo.equals("correctivo")) {
				Integer[] array = new Integer[]{7};
				PesquisaAvancada pesquisa = new PesquisaAvancada();
				pesquisa.setTipo("correctivo");
				pesquisa.setData_inicio("");
				pesquisa.setData_fim("");
				pesquisa.setNumPedido("");
				pesquisa.setMatricula("");
				//obtem pedidos para correctivo
				listaTotal = op.obtemPedidosCert(certificado.getDbID(), array, pesquisa);
                                
                                //Adiciona pedidos do PR
                                listaTotal.addAll(op.obtemPedidosCorretivos(utilizadorPR));
								
				session.setAttribute("back", "correctivo");		
				session.setAttribute("listaTotalCorrectivo", listaTotal);
			}else if (tipo.equals("cmp")){                         
                            session.setAttribute("back", "cmp");
                            listaTotal = Operacoes.listCMP(certificado);
                            
                            //Adiciona pedidos do PR
                            listaTotal.addAll(op.obtemPedidosComplemento(utilizadorPR));
                            session.setAttribute("listaTotalComplemento", listaTotal);
                        }
		
			
		}catch(Exception e){
			logger.error(e.getMessage(), e);
			return ErrorPageCommand.execute(request,response);
		}
			
		return page;
	}
	
	public static String executeBack(HttpServletRequest request, HttpServletResponse response) {
		
		HttpSession session = request.getSession();
		
		//request - mudanca de tab; session - detalhe do pedido
		String back = request.getParameter("back");
		if(back==null){
			back = (session.getAttribute("back")==null)?"":(String)session.getAttribute("back");
		}else{
			session.setAttribute("back", back);	
		}
		
		
		
		String page = "/Certificados/pedidosConsulta.jsp";
		if(back.equals("aprova")){
			if(session.getAttribute("listaTotalAprova")==null){
				return execute(request, response);
			}
			page = "/Certificados/pedidosConsultaAprova.jsp";
		}else if(back.equals("correctivo")){
			if(session.getAttribute("listaTotalCorrectivo")==null){
				return execute(request, response);
			}
			page = "/Certificados/pedidosConsultaCorrectivo.jsp";
		}
		
		if(session.getAttribute("listaTotal")==null){
			return PedidosConsultaAllCommand.execute(request, response);
		}
		
		return page;
	}
}
