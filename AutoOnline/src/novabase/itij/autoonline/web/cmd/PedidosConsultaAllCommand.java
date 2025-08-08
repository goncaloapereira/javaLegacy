package novabase.itij.autoonline.web.cmd;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

import application.properties.Constants;
import static application.properties.Constants.NUM_PEDIDO_REGEX;
import autoonline.certificado.Certificado;
import autoonline.pedido.Operacoes;
import novabase.itij.autoonline.EncodeDecodeUtils;

import novabase.itij.autoonline.bean.NifUser;
import novabase.itij.autoonline.bean.PesquisaAvancada;
import novabase.itij.autoonline.business.BusinessPesquisas;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import org.apache.commons.lang.StringUtils;
import pt.mj.igfej.schemas.data.utilizador.Utilizador;

@SuppressWarnings("deprecation")
public class PedidosConsultaAllCommand {

	private static Logger logger = Logger.getLogger(PedidosConsultaAllCommand.class);
	
	public static String execute(HttpServletRequest request, HttpServletResponse response) {
					
		HttpSession session = request.getSession();

		String perfil = (session.getAttribute("perfil")==null)?"":(String)session.getAttribute("perfil");
		String codConservatoria = (session.getAttribute("entidade")==null)?"":(String)session.getAttribute("entidade");
		Certificado certificado = (session.getAttribute("certificado")==null)?null:(Certificado)session.getAttribute("certificado");
		NifUser nifUser = (session.getAttribute("NifUser")==null)?null:(NifUser)session.getAttribute("NifUser");
		
		String area = "/Conservatorias";
		if(certificado!=null){
			area = "/Certificados";
		} else if(nifUser!=null){
			area = "/Contribuintes";
		}	
		String page = area+"/pedidosConsulta.jsp";
		boolean bErro = false;
		
		//Esta variável é para o comprovativo
		session.removeAttribute("pedidoDetalhe");
		session.removeAttribute("listaTotal");
		session.removeAttribute("listaTotalBackoffice");
		session.removeAttribute("listaArquivo");
		session.removeAttribute("relatorio");
						
		PesquisaAvancada pesquisa = (PesquisaAvancada) session.getAttribute("pesquisa");
		
		if(pesquisa == null) {
			pesquisa = new PesquisaAvancada();
			pesquisa.setNumPedido("");
			pesquisa.setMatricula("");
			pesquisa.setData_inicio("");
			pesquisa.setData_fim("");
			pesquisa.setTipo(Constants.TIPO_COMPRAVENDA);
			pesquisa.setReferencia((request.getParameter("referencia")==null)?"":(String)request.getParameter("referencia"));
			pesquisa.setEntidade((request.getParameter("entidade")==null)?"":(String)request.getParameter("entidade"));
			if(certificado!=null){
				pesquisa.setEstados(new String[]{((Integer)Constants.REQUERIDO).toString()});
			}else{
				pesquisa.setEstados(new String[]{((Integer)Constants.APRESENTADO).toString()});
				if(Constants.PERFIL_IMTT.equals(perfil)){
					pesquisa.setTipo(Constants.TIPO_APREENSAO);
					pesquisa.setEstados(new String[]{((Integer)Constants.REQUERIDO).toString()});
				}
			}
		} else {
			pesquisa.setEstados((request.getParameter("estadosPedido")==null)?(new String[]{""}):request.getParameterValues("estadosPedido"));
			pesquisa.setNumPedido((request.getParameter("numPedido")==null)?"":(String)request.getParameter("numPedido"));
			pesquisa.setMatricula((request.getParameter("matricula")==null)?"":(String)request.getParameter("matricula"));
			pesquisa.setData_inicio((request.getParameter("data_inicio")==null)?"":(String)request.getParameter("data_inicio"));
			pesquisa.setData_fim((request.getParameter("data_fim")==null)?"":(String)request.getParameter("data_fim"));
			pesquisa.setTipo((request.getParameter("tipoPedido")==null)?"":(String)request.getParameter("tipoPedido"));
			pesquisa.setReferencia((request.getParameter("referencia")==null)?"":(String)request.getParameter("referencia"));
			pesquisa.setEntidade((request.getParameter("entidade")==null)?"":(String)request.getParameter("entidade"));
			
		}
				
		try{
                    
                        // check data
                        if(StringUtils.isNotEmpty(pesquisa.getNumPedido()) 
                                && !pesquisa.getNumPedido().matches(NUM_PEDIDO_REGEX)){
                            throw new NumberFormatException("Num Pedido Consulta: " + pesquisa.getNumPedido());
                        }
                    
			Operacoes op = new Operacoes();
			Integer[] array;
			if(!(pesquisa.getEstados()[0].equals("") || pesquisa.getEstados()[0].equals("-1")) && pesquisa.getNumPedido().equals("")){
				array = new Integer[pesquisa.getEstados().length];
				for(int j=0;j<pesquisa.getEstados().length;j++){
					array[j] = Integer.valueOf(pesquisa.getEstados()[j]);
				}
			}else{
				if(certificado!=null){
				
					array = new Integer[]{0,1,2,3,4,5,7,8,9};
					if("Transitorio".equals(pesquisa.getTipo())){
						array = new Integer[]{1,2,3,4,5,8,9};
					}
					
				}else{
					
					array = new Integer[]{0,1,2,7,9,8,3,4,5,6};
					if(perfil.equals(Constants.PERFIL_ADMIN)){
						array = new Integer[]{1,7,9,8,3,4,5,6};
					}
					
					//Controlo dos ESTADOS dos pedidos, para perfil 'Utilizador de Conservatoria', estado 'Todos'
					 if (perfil.equals("") && ((pesquisa.getEstados()[0].equals("") || pesquisa.getEstados()[0].equals("-1")) || !pesquisa.getNumPedido().equals(""))){
						if(Constants.TIPO_TRANSITORIO.equals(pesquisa.getTipo())){
							//array = new Integer[]{Constants.PAGO,Constants.APRESENTADO,Constants.NOTIFICADO,Constants.RECUSADO,Constants.CONCLUIDO};
							array = new Integer[]{Constants.APRESENTADO,Constants.NOTIFICADO,Constants.RECUSADO,Constants.CONCLUIDO};
						}else if(Constants.TIPO_PENHORA.equals(pesquisa.getTipo())){
							//array = new Integer[]{Constants.PAGO,Constants.APRESENTADO,Constants.RECUSADO,Constants.CONCLUIDO};
							array = new Integer[]{Constants.APRESENTADO,Constants.RECUSADO,Constants.CONCLUIDO};
						}else if(Constants.TIPO_CERTIDAOONLINE.equals(pesquisa.getTipo()) || Constants.TIPO_APREENSAO.equals(pesquisa.getTipo())){
							array = new Integer[]{Constants.REQUERIDO,Constants.CONCLUIDO};
						}else if(Constants.TIPO_CANCELAMENTOMATRICULA.equals(pesquisa.getTipo())){
							array = new Integer[]{Constants.REQUERIDO,Constants.CONCLUIDO,Constants.RECUSADO};
						}else{
							// todos os novos tipos (incluindo os 'Compra e Venda')
							//array = new Integer[]{Constants.PAGO,Constants.APRESENTADO,Constants.CORRECTIVO,Constants.RECUSADO,Constants.CONCLUIDO};
							array = new Integer[]{Constants.APRESENTADO,Constants.CORRECTIVO,Constants.RECUSADO,Constants.CONCLUIDO};
						}
					}	
				}
			
			}

			List<VoPedidosRegisto> listaTotal = new ArrayList<VoPedidosRegisto>();
			
					
			if(nifUser!=null){
				//obtem pedidos do contribuinte
				pesquisa.setNumPedido("");pesquisa.setMatricula("");
				pesquisa.setData_inicio("");pesquisa.setData_fim("");
				pesquisa.setTipo(Constants.TIPO_APREENSAO);
				array = new Integer[]{1,3,4};
				listaTotal = op.obtemPedidosCert(nifUser.getDbID(), array, pesquisa);
				
			}else if(certificado!=null){
				//obtem pedidos do certificado
				listaTotal = op.obtemPedidosCert(certificado.getDbID(), array, pesquisa);
				session.setAttribute("back", "");
				
			}else{ //obtem pedidos do backoffice
				BusinessPesquisas teste = new BusinessPesquisas();
				listaTotal = teste.obtemPedidos(codConservatoria, perfil, array, pesquisa);
			}
                        //adiciona os pedidos PR
                        if(nifUser!=null){
				//obtem pedidos do contribuinte
				Utilizador utilizador = EncodeDecodeUtils.encodeNifToUtilizador(nifUser);
				pesquisa.setNumPedido("");pesquisa.setMatricula("");
				pesquisa.setData_inicio("");pesquisa.setData_fim("");
				pesquisa.setTipo(Constants.TIPO_APREENSAO);
				array = new Integer[]{1,3,4};
				listaTotal.addAll(op.obtemPedidosCert(utilizador, array, pesquisa, certificado));
				
			}else if(certificado!=null){
				//obtem pedidos do certificado
				Utilizador utilizador = EncodeDecodeUtils.encodeCertificadoToUtilizador(certificado);
				listaTotal.addAll(op.obtemPedidosCert(utilizador, array, pesquisa, certificado));
				session.setAttribute("back", "");
				
			}
//			else{ //obtem pedidos do backoffice
//								BusinessPesquisas teste = new BusinessPesquisas();
//								listaTotal.addAll(teste.obtemPedidos(codConservatoria, perfil, array, pesquisa));
//				 			}
                        
			session.setAttribute("listaTotal", listaTotal);
			
		}catch(Exception e){
			logger.error(e.getMessage(), e);
			bErro=true;
		}			 
		if(bErro) {
			return ErrorPageCommand.execute(request,response);
		}
		
		session.setAttribute("pesquisa", pesquisa);
			
		return page;
	}
	
	public static String executeBack(HttpServletRequest request, HttpServletResponse response) {
		
		HttpSession session = request.getSession();
		
		Certificado certificado = (session.getAttribute("certificado")==null)?null:(Certificado)session.getAttribute("certificado");
		NifUser nifUser = (session.getAttribute("NifUser")==null)?null:(NifUser)session.getAttribute("NifUser");
		
		String page = "/Conservatorias/pedidosConsulta.jsp";
		if(certificado!=null){
			page = "/Certificados/pedidosConsulta.jsp"; 
		} else if(nifUser!=null){
			page = "/Contribuintes/pedidosConsulta.jsp";
		}
		
		return page;
	}
}
