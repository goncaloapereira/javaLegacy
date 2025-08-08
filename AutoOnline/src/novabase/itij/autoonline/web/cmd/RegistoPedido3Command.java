package novabase.itij.autoonline.web.cmd;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import novabase.itij.autoonline.Apr;
import novabase.itij.autoonline.LoggerUtil;
import novabase.itij.autoonline.bean.Validacoes;
import novabase.itij.autoonline.business.BusinessDocuments;
import novabase.itij.autoonline.business.BusinessFileNet;
import novabase.itij.autoonline.data.VoDocumentos;
import novabase.itij.autoonline.data.VoPedidosRegisto;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.FileUploadBase.FileSizeLimitExceededException;
import org.apache.commons.fileupload.FileUploadException;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.apache.log4j.Logger;

import application.properties.AppProperties;
import application.properties.Constants;
import autoonline.certificado.Certificado;
public class RegistoPedido3Command {

	private static Logger logger = Logger.getLogger(RegistoPedido3Command.class);
	
	@SuppressWarnings("unchecked")
	public static String execute(HttpServletRequest request, HttpServletResponse response) {
		
		String page = "/Certificados/registoPedido3.jsp";
		HttpSession session = request.getSession();
		
		// testa se o timestamp em sessão coincide com o timestamp passado por request
		String timestamp = Apr.nullToEmpty(request.getParameter("requestTimestamp"));
		if (session.getAttribute("sessionTimestamp") != null && !timestamp.equals(session.getAttribute("sessionTimestamp"))) {
	        request.setAttribute("razao", "timestamp");
	        return ErrorPageCommand.execute(request,response);
		}
		
                             Certificado certificado = (Certificado)session.getAttribute("certificado");
		String mensagemErro="";
		boolean next = false;		
		
		VoPedidosRegisto pedido = (session.getAttribute("pedido")==null)?new VoPedidosRegisto():(VoPedidosRegisto)session.getAttribute("pedido");
		VoPedidosRegisto pedido2 = (session.getAttribute("pedido2")==null)?new VoPedidosRegisto():(VoPedidosRegisto)session.getAttribute("pedido2");
		ArrayList<VoDocumentos> docs = (session.getAttribute("docs")==null)?new ArrayList<VoDocumentos>():(ArrayList<VoDocumentos>)session.getAttribute("docs");
		
		Validacoes validacoes = (session.getAttribute("validacoes")==null)?new Validacoes():(Validacoes)session.getAttribute("validacoes");
				
		preencheRequests(pedido, pedido2, validacoes, request, response);
		
		String uploaddoc = (request.getParameter("uploaddoc")==null)?"":(String)request.getParameter("uploaddoc");
		if(uploaddoc.equals("S")){     
                    
                                    /*if (validacoes.isCertificadoMatriculaEspecial()) {
                                        pedido.setVeiculoOwner("S".equals(request.getParameter("veiculoOwner")));
                                        pedido.setDeclaranteIdoneidade("S".equals(request.getParameter("declaranteIdoneidade")));
                                    }*/
                    
                                    mensagemErro = uploadDoc(pedido, pedido2, docs, request, response);						
		}
		
		String continuar = (request.getParameter("continuar")==null)?"":(String)request.getParameter("continuar");
		if(continuar.equals("4")){
                    
                                           // certificado matricula especial
                                           /*if (validacoes.isCertificadoMatriculaEspecial()) {
                                                    pedido.setVeiculoOwner(request.getParameter("veiculoOwner") != null);
                                                    pedido.setDeclaranteIdoneidade(request.getParameter("declaranteIdoneidade") != null);
                                           }*/
				
			mensagemErro = validaDocumentos(pedido, pedido2, docs, validacoes, certificado, request, response);
			
			if(mensagemErro.equals("")){
				next = true;				
			}
		}		
		
		String documentos = getDocumentos(docs, (String) request.getParameter("requestTimestamp"));
		
		boolean disableCheckVendedor = false;
		if(validacoes.isCompravenda() || validacoes.isTransmissaoDoacao() || validacoes.isTransferenciaPropriedadeEspecial()){
			if((!validacoes.isRepA() || !validacoes.isRepAcert()) && validacoes.isRepPcert()){
				disableCheckVendedor = true;
				pedido.setConfirmacaoOnline("S");
				pedido.setTipoConfirmacao(null);
			}
		}
						
		session.setAttribute("pedido",pedido);
		session.setAttribute("docs",docs);
		request.setAttribute("mensagemErro",mensagemErro);
		request.setAttribute("documentos",documentos);
		request.setAttribute("disableCheckVendedor",disableCheckVendedor);
		
		if(next){ 
			return RegistoPedido4Command.execute(request, response);
		} else {
			return page;
		}
	}
	
	
	@SuppressWarnings("unchecked")
	private static String uploadDoc(VoPedidosRegisto pedido, VoPedidosRegisto pedido2, 
			ArrayList<VoDocumentos> docs, HttpServletRequest request, HttpServletResponse response){
		
		String mensagemErro = "";
		
		//Upload do ficheiro
		if(pedido.getAttPath().equals("")){
			BusinessDocuments pedOp = new BusinessDocuments();
			try {
				pedido.setAttPath(pedOp.getAttPath());
			} catch (Exception e) {
				logger.error(e.getMessage(),e);
				logger.error(LoggerUtil.getRequestAndSessionData(request));
				return "error.message16"; 
			}				
		}
		AppProperties appP = new AppProperties();
		String ext = appP.getProperties().getProperty("AO_FILEEXT");
		String fileLimitStr = appP.getPropertyValue("AO_FILESIZE");
		long fileLimit = (fileLimitStr.equals(""))?0:Long.parseLong(fileLimitStr);
				
		ServletFileUpload servletFileUpload = new ServletFileUpload(new DiskFileItemFactory());
		servletFileUpload.setFileSizeMax(fileLimit);

		List fileItemsList = null;
		try {
			fileItemsList = servletFileUpload.parseRequest(request);
		} catch (FileSizeLimitExceededException fle) {
			logger.error("Foi ultrapassado o tamanho limite para o upload de ficheiro: " + fle.getActualSize());
			logger.error(LoggerUtil.getRequestAndSessionData(request));
			request.setAttribute("limite", fileLimit / (1024 * 1024) + " MB");
			return "error.message17";
		} catch (FileUploadException e) {
			logger.error("Nao foi possivel efectuar o upload do ficheiro devido ao seguinte erro: " + e.getMessage());
//			logger.error(LoggerUtil.getRequestAndSessionData(request));
			return "error.message16";
		} catch (Exception e) {
			logger.error("Nao foi possivel efectuar o upload do ficheiro.", e);
//			logger.error(LoggerUtil.getRequestAndSessionData(request));
			return "error.message16";
		}		
		Iterator<FileItem> it = fileItemsList.iterator();
		
		while (it.hasNext()){
			FileItem fileItem = (FileItem)it.next();
			if (fileItem.isFormField()){
				
				if(pedido2 == null? 
						pedido.getEstado()==null || Constants.CORRECTIVO!=pedido.getEstado() :
						(pedido.getEstado()==null || Constants.CORRECTIVO!=pedido.getEstado()) && 
						(pedido2.getEstado()==null || Constants.CORRECTIVO!=pedido2.getEstado())){
				
					/* The file item contains a simple name-value pair of a form field */				
					if(("aprovacaoonlinehidden").equals(fileItem.getFieldName()) && !("").equals(fileItem.getString())){
						pedido.setConfirmacaoOnline(fileItem.getString());
					}
					if(("tipoconfirmacaohidden").equals(fileItem.getFieldName()) && !("").equals(fileItem.getString())){
						pedido.setTipoConfirmacao(fileItem.getString());
					}					
				}
			} else{
				/* The file item contains an uploaded file */
		    	String nomeDocumento="";
		    	String extensao="";

		    	String fileName = fileItem.getName();
		    	fileName = fileName.replace('\\', '/');
		    	String [] splFileName = fileName.split("/"); 
		    	
		    	if(splFileName.length>0){
		    		nomeDocumento=splFileName[splFileName.length-1];
		    		String [] splFileName2=nomeDocumento.replace(".","/").split("/");
		    		if(splFileName2.length>1){
		    			extensao = splFileName2[splFileName2.length-1];
		    			nomeDocumento = (nomeDocumento.substring(0,nomeDocumento.length()-extensao.length()-1)).replace("'", "´");
		    		}
		    	}
		    	//verifica extensoes
		    	if(!ext.equals("") && !(ext.toUpperCase()).contains(extensao.toUpperCase())){
		    		request.setAttribute("extensao",extensao);
		    		mensagemErro = "error.message18";		    		
		    	}else if (extensao.equals("")){
		    		mensagemErro = "error.message19";
		    	}else if ((nomeDocumento+"."+extensao).length()>40){
		    		mensagemErro = "error.message20";
		    	}else{			    	
		    		
		    		BusinessDocuments op = new BusinessDocuments();
		    		try{
		    			
		    			BusinessFileNet bfl = new BusinessFileNet();
			    		String idFilenet = bfl.uploadFile(fileItem.getInputStream(), fileItem.getContentType(),	nomeDocumento+"."+extensao);
			    		
			    		if(idFilenet!=null){
			    			docs.add(op.insereDocumentoVoPedidosRegisto(nomeDocumento, extensao, idFilenet));
			    		} else {
			    			logger.error("Foi devolvido null para o idFilenet.");
			    			return "error.message21";
			    		}
		    			
		    		}catch(Exception e){
		    			logger.error(e.getMessage(),e);
		    			logger.error(LoggerUtil.getRequestAndSessionData(request));
		    			return "error.message21";
		    		}
		    	}		    
			}
	  	}
		
		return mensagemErro;
	}
	
	public static String validaDocumentos(VoPedidosRegisto pedido, VoPedidosRegisto pedido2, 
				ArrayList<VoDocumentos> docs, Validacoes validacoes, Certificado certificado, HttpServletRequest request, HttpServletResponse response){
		
		int validateDoc =0;
		
                             /*
                            if (validacoes.isCertificadoMatriculaEspecial() && (!(pedido.isVeiculoOwner() && pedido.isDeclaranteIdoneidade()))){
                                 return "error.message87";
                             }
                            */   
                
		// Pedidos com Aprovação Online
		if(validacoes.isCompravenda() || validacoes.isTransmissaoDoacao() || validacoes.isTransmissaoFusao()){
			
			if(pedido2 == null? 
					pedido.getEstado()==null || Constants.CORRECTIVO!=pedido.getEstado() :
					(pedido.getEstado()==null || Constants.CORRECTIVO!=pedido.getEstado()) && 
					(pedido2.getEstado()==null || Constants.CORRECTIVO!=pedido2.getEstado())){
				
				if(pedido.getConfirmacaoOnline()==null){
					return "error.message22";
				
				} else if(pedido.getConfirmacaoOnline().equals("V") && pedido.getTipoConfirmacao()==null){
					return "error.message23";
				
				}		
			
				//existencia de representante
				if(("V").equals(pedido.getConfirmacaoOnline()) && !("C").equals(pedido.getTipoConfirmacao()) && !validacoes.isRepP()){
					return "error.message24";				
				}
				
			}
			
			if(("V").equals(pedido.getConfirmacaoOnline())){
				validateDoc = 1;
				if(validacoes.isLocacao()){
					validateDoc = 0;	
				}
			}
			
			//comprovativo do Cancelamento de Hipoteca
			if(validacoes.isCancelamentoHipoteca() && !validacoes.isRepPcert()){
				validateDoc = 0;
			}
			
		}
		if(Constants.TIPO_EXTINCAORESERVA.equals(pedido.getTipoPedido()) || Constants.TIPO_EXTINCAOLOCACAO.equals(pedido.getTipoPedido())){
			validateDoc = 1;
		}
		if(validacoes.isAlteracaoMorada() || validacoes.isAlteracaoNome()){
			validateDoc = 1;
		}
		if(Constants.TIPO_CANCELAMENTOHIPOTECA.equals(pedido.getTipoPedido()) || Constants.TIPO_SEGUNDAVIAMATRICULA.equals(pedido.getTipoPedido())){
			validateDoc = 1;
		}
		if(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA.equals(pedido.getTipoPedido()) || Constants.TIPO_TRANSMISSAOFUSAO.equals(pedido.getTipoPedido())){
			validateDoc = 0;
		}
                if(Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL.equals(pedido.getTipoPedido())){
                        validateDoc = 1;
                        if(Constants.TIPO_CERT_REVENDEDOR.equals(certificado.getTipo())){
                            validateDoc = 0;
                        }                                         
                }   
                if (Constants.TIPO_CERTIFICADOMATRICULAESPECIAL.equals(pedido.getTipoPedido())){
                /*validateDoc = 0;
                if(Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())){
                validateDoc = 1;
                }*/
                        validateDoc = 1;
                        if(Constants.TIPO_CERT_REVENDEDOR.equals(certificado.getTipo())){
                            validateDoc = 0;
                        }    
                }   
		
		//verifica se existe algum documento na tabela Documentos Anexados
		if(docs.size() > 0) {
			validateDoc = 1;
		}
		
		if(validateDoc==0){
			return "error.message25";
		}
		
		return "";
	}	
	
	public static String getDocumentos(ArrayList<VoDocumentos> docs, String timestamp){
        String resultado = "";
        if(docs.size()>0){
            for(int i=0;docs!=null && i<docs.size();i++){
                VoDocumentos doc = new VoDocumentos();
                doc = (VoDocumentos)docs.get(i);
                if (doc.getNumPedido() != null){
	                resultado += "<tr>" +
	                            "<td><a href='CertificadosController?action=download&tipo=file&id="+i+"&VO=1'>"+doc.getNome()+"</a></td>" + 
	                            "<td class=\"text_center\">&nbsp</td>" +
	                            "</tr>";
                } else {
                	resultado += "<tr>" +
			                    "<td><a href='CertificadosController?action=download&tipo=file&id="+i+"&VO=1'>"+doc.getNome()+"</a></td>" + 
			                    "<td class=\"text_center\"><a href='CertificadosController?action=removedoc&id="+i+"&requestTimestamp="+timestamp+"'><img src='../includes/images/remove.gif' alt='remover' /></a></td>" +
			                    "</tr>";
                }
            }
        }
        return resultado;
	}
	
	   public static void preencheRequests(VoPedidosRegisto pedido, VoPedidosRegisto pedido2, Validacoes validacoes,
            HttpServletRequest request, HttpServletResponse response) {
        //Compra e Venda
        if ((validacoes.isCompravenda() || validacoes.isTransmissaoDoacao() || validacoes.isTransmissaoFusao())
                && (pedido2 == null ? pedido.getEstado() == null || Constants.CORRECTIVO != pedido.getEstado()
                        : (pedido.getEstado() == null || Constants.CORRECTIVO != pedido.getEstado())
                        && (pedido2.getEstado() == null || Constants.CORRECTIVO != pedido2.getEstado()))) {

            if (request.getParameter("aprovacaoOnline") != null) {
                pedido.setConfirmacaoOnline((String) request.getParameter("aprovacaoOnline"));
            }
            if (pedido.getConfirmacaoOnline() != null) {
                if (pedido.getConfirmacaoOnline().equals("V") && request.getParameter("tipoR") != null) {
                    pedido.setTipoConfirmacao((String) request.getParameter("tipoR"));

                } else if (pedido.getConfirmacaoOnline().equals("S")) {
                    pedido.setTipoConfirmacao(null);
                }
            }
        }else if(validacoes.isTransferenciaPropriedadeEspecial() || validacoes.isTransferenciaPropriedadeALD()){
                pedido.setConfirmacaoOnline("S");
                pedido.setTipoConfirmacao(null);
        }
    }
           
}
