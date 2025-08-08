package novabase.itij.autoonline.web.cmd;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.security.GeneralSecurityException;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.apache.log4j.Logger;

import application.properties.AppProperties;
import application.properties.Constants;
import autoonline.certificado.Certificado;
import autoonline.codigos.Codigos;
import autoonline.exception.AutoOnlineException;
import novabase.itij.autoonline.Apr;
import novabase.itij.autoonline.Utils;
import novabase.itij.autoonline.business.BusinessPedidos;
import novabase.itij.autoonline.data.VoIntervenientes;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import novabase.itij.autoonline.dwr.Remote;
import novabase.itij.autoonline.dwr.Remote.existsInSIRAUTO;
import pt.mj.igfej.schemas.services.pr.veiculo.WsSrvPRVeiculoStub.Veiculo0;

public class NovoRegistoInicialCommand {

	private static Logger logger = Logger.getLogger(NovoRegistoInicialCommand.class);
	
	public static String execute(HttpServletRequest request, HttpServletResponse response) {
		
		HttpSession session = request.getSession();
		
		String page = "/Certificados/registoInicial1.jsp";
		
		String mensagemErro="";
		ArrayList<String> errors = new ArrayList<String>();
		boolean next = false;
		Certificado certificado = (Certificado)session.getAttribute("certificado");
		VoIntervenientes intervSujA = (session.getAttribute("intervSujA")==null)?new VoIntervenientes():(VoIntervenientes)session.getAttribute("intervSujA");
		VoIntervenientes intervRepA = (session.getAttribute("intervRepA")==null)?new VoIntervenientes():(VoIntervenientes)session.getAttribute("intervRepA");
		
		// cria ou vai buscar o timestamp
		String timestamp = "";
		if (request.getParameter("requestTimestamp") == null) {
	        if (intervSujA.getNome() != null && request.getParameter("continuar") == null) {
	        	request.setAttribute("razao", "timestamp");
	            return ErrorPageCommand.execute(request,response);
	        }
	        timestamp = Long.toString(new Date().getTime());
	        request.setAttribute("requestTimestamp", timestamp);
	        session.setAttribute("sessionTimestamp", request.getAttribute("requestTimestamp"));
	    }else{
	        timestamp = (String) request.getParameter("requestTimestamp");
	    }

		// testa se o timestamp em sessão coincide com o timestamp passado por request
		if (session.getAttribute("sessionTimestamp") != null && !timestamp.equals(session.getAttribute("sessionTimestamp"))) {
	        request.setAttribute("razao", "timestamp");
	        return ErrorPageCommand.execute(request,response);
		}
		
		String optionsSujA = getOptions("DO",intervSujA.getOutroDocId()==null?"":intervSujA.getOutroDocId().toString(),"",true, true);
		String optionsRepA = getOptions("DO",intervRepA.getOutroDocId()==null?"":intervRepA.getOutroDocId().toString(),"",true, false);
				
		String continuar = (request.getParameter("continuar")==null)?"":(String)request.getParameter("continuar");
		if(continuar.equals("2")){
			
			preencheRequests(intervSujA, intervRepA, request, response);
			preencheCamposDisabled(intervSujA, intervRepA, certificado, request);
			errors = validacaoFinal(intervSujA, intervRepA, certificado);
			
			if(errors.size()==0){
				next = true;			
			} else {
				mensagemErro = "error.message0";
			}
		}
		
		session.setAttribute("intervSujA",intervSujA);
		session.setAttribute("intervRepA",intervRepA);
		request.setAttribute("mensagemErro", mensagemErro);
		request.setAttribute("errors", errors);
		request.setAttribute("optionsSujA",optionsSujA);
		request.setAttribute("optionsRepA",optionsRepA);
		
		if(next){ 
			return NovoRegistoInicialCommand.execute2(request, response);
		} else {
			
			if(request.getParameter("mat") != null) {
		        List<VoPedidosRegisto> listaPedidos = new ArrayList<VoPedidosRegisto>();

		        String matricula = "";
				try {
					matricula = Remote.desencriptaString(request.getParameter("mat"));
				} catch (GeneralSecurityException e) {
					logger.error("erro ao desencriptar matriculas do request");
				}
		        		
		        		if(!existeMatricula(matricula, listaPedidos)){
		        			VoPedidosRegisto pedido = new VoPedidosRegisto();
		        			pedido.setMatricula(matricula);
		        			
		    	            Map<Enum, Veiculo0> result2;
							try {
								result2 = Remote.getVeiculoOwner(matricula, "1549468148");
			    	            if(result2.containsKey(existsInSIRAUTO.IMS)) {
			    	            	mensagemErro = Utils.validaRegistoInicial(pedido);
		        			
			    	            	if(mensagemErro.equals("")){
			    	            		pedido.setEstado(Constants.REQUERIDO);
			    	            		pedido.setTipoPedido(Constants.TIPO_REGISTOINICIAL);
			    	            		pedido.setErroMatricula(false);
			    	            		pedido.setDocumentoArquivado(0);
			    	            	} else if(mensagemErro.equals("error.message48")){ 
			    	            		pedido.setErroMatricula(true);
			    	            		pedido.setDescricaoErro(mensagemErro);
			    	            		mensagemErro = "error.message31";
			    	            	} else {
			    	            		pedido.setErroMatricula(true);
			    	            		pedido.setDescricaoErro(mensagemErro);
			    	            		mensagemErro = "error.message31";
			    	            	}
			    	            } else {
			        				pedido.setErroMatricula(true);
			        				pedido.setDescricaoErro("error.message96");
			    	            }
							} catch (AutoOnlineException e) {
								// TODO Auto-generated catch block
								e.printStackTrace();
							}
		        			listaPedidos.add(pedido);				
		        		}	

		            
		            //calcula valor total
		            double valorTotal = 0.0;
		            for (int i = 0; i < listaPedidos.size(); i++) {
		                VoPedidosRegisto voPedidosRegisto = (VoPedidosRegisto) listaPedidos.get(i);

		                if (voPedidosRegisto.getValorTotal() != null) {
		                    valorTotal += voPedidosRegisto.getValorTotal().doubleValue();
		                }
		            }
		            
		        session.setAttribute("listaPedidos", listaPedidos);
		        request.setAttribute("stringValorTotal", Utils.formatMoneyValues(valorTotal));

			}
			
			if(request.getParameter("mats") != null) {
		        List<String> listaMatriculas = new ArrayList<String>();
		        List<VoPedidosRegisto> listaPedidos = new ArrayList<VoPedidosRegisto>();

		        String result;
				try {
					String decodedMats = Remote.desencriptaString(request.getParameter("mats"));
    				result = decodedMats.substring(1, decodedMats.length() - 1);
			        String[] parts = result.split(", ");
			        for(int i=0; i<parts.length; i++){
			        	listaMatriculas.add(parts[i]);
			        }
				} catch (GeneralSecurityException e) {
					logger.error("erro ao desencriptar matriculas do request");
				}

		            for (Iterator it = listaMatriculas.iterator(); it.hasNext();) {
		                String matricula = (String) it.next();
		        		
		        		if(!existeMatricula(matricula, listaPedidos)){
		        			VoPedidosRegisto pedido = new VoPedidosRegisto();
		        			pedido.setMatricula(matricula);
		        			
		    	            Map<Enum, Veiculo0> result2;
							try {
								result2 = Remote.getVeiculoOwner(matricula, "1549468148");
			    	            if(result2.containsKey(existsInSIRAUTO.IMS)) {
			    	            	mensagemErro = Utils.validaRegistoInicial(pedido);
		        			
			    	            	if(mensagemErro.equals("")){
			    	            		pedido.setEstado(Constants.REQUERIDO);
			    	            		pedido.setTipoPedido(Constants.TIPO_REGISTOINICIAL);
			    	            		pedido.setErroMatricula(false);
			    	            		pedido.setDocumentoArquivado(0);
			    	            	} else if(mensagemErro.equals("error.message48")){ 
			    	            		pedido.setErroMatricula(true);
			    	            		pedido.setDescricaoErro(mensagemErro);
			    	            		mensagemErro = "error.message31";
			    	            	} else {
			    	            		pedido.setErroMatricula(true);
			    	            		pedido.setDescricaoErro(mensagemErro);
			    	            		mensagemErro = "error.message31";
			    	            	}
			    	            } else {
			        				pedido.setErroMatricula(true);
			        				pedido.setDescricaoErro("error.message96");
			    	            }
							} catch (AutoOnlineException e) {
								// TODO Auto-generated catch block
								e.printStackTrace();
							}
		        			listaPedidos.add(pedido);				
		        		}	
		            }
		            
		            //calcula valor total
		            double valorTotal = 0.0;
		            for (int i = 0; i < listaPedidos.size(); i++) {
		                VoPedidosRegisto voPedidosRegisto = (VoPedidosRegisto) listaPedidos.get(i);

		                if (voPedidosRegisto.getValorTotal() != null) {
		                    valorTotal += voPedidosRegisto.getValorTotal().doubleValue();
		                }
		            }
		            
		        session.setAttribute("listaPedidos", listaPedidos);
		        request.setAttribute("stringValorTotal", Utils.formatMoneyValues(valorTotal));

			}
			
			return page;
		}
	}
	
	public static String execute3(HttpServletRequest request, HttpServletResponse response) throws IOException {
				
		HttpSession session = request.getSession();

		String page = "/Certificados/CertificadosController?action=registoinicial1&tipopedido=null";

		List<String> listaMatriculas = new ArrayList<String>();

		String mensagemErro="";
		ArrayList<String> errors = new ArrayList<String>();
		boolean next = false;
		Certificado certificado = (Certificado)session.getAttribute("certificado");
		VoIntervenientes intervSujA = (session.getAttribute("intervSujA")==null)?new VoIntervenientes():(VoIntervenientes)session.getAttribute("intervSujA");
		VoIntervenientes intervRepA = (session.getAttribute("intervRepA")==null)?new VoIntervenientes():(VoIntervenientes)session.getAttribute("intervRepA");
				
		// cria ou vai buscar o timestamp
		String timestamp = "";
		if (request.getParameter("requestTimestamp") == null) {
	        if (intervSujA.getNome() != null && request.getParameter("continuar") == null) {
	        	request.setAttribute("razao", "timestamp");
	            return ErrorPageCommand.execute(request,response);
	        }
	        timestamp = Long.toString(new Date().getTime());
	        request.setAttribute("requestTimestamp", timestamp);
	        session.setAttribute("sessionTimestamp", request.getAttribute("requestTimestamp"));
	    }else{
	        timestamp = (String) request.getParameter("requestTimestamp");
	    }

		// testa se o timestamp em sessão coincide com o timestamp passado por request
		if (session.getAttribute("sessionTimestamp") != null && !timestamp.equals(session.getAttribute("sessionTimestamp"))) {
	        request.setAttribute("razao", "timestamp");
	        return ErrorPageCommand.execute(request,response);
		}
		
		String optionsSujA = getOptions("DO",intervSujA.getOutroDocId()==null?"":intervSujA.getOutroDocId().toString(),"",true, true);
		String optionsRepA = getOptions("DO",intervRepA.getOutroDocId()==null?"":intervRepA.getOutroDocId().toString(),"",true, false);
				
		String continuar = (request.getParameter("continuar")==null)?"":(String)request.getParameter("continuar");
		if(continuar.equals("2")){
			
			preencheRequests(intervSujA, intervRepA, request, response);
			preencheCamposDisabled(intervSujA, intervRepA, certificado, request);	
			errors = validacaoFinal(intervSujA, intervRepA, certificado);
			
			if(errors.size()==0){
				next = true;			
			} else {
				mensagemErro = "error.message0";
			}
		}
		
		session.setAttribute("intervSujA",intervSujA);
		session.setAttribute("intervRepA",intervRepA);
		request.setAttribute("mensagemErro", mensagemErro);
		request.setAttribute("errors", errors);
		request.setAttribute("optionsSujA",optionsSujA);
		request.setAttribute("optionsRepA",optionsRepA);
		
		Map<String, List<String>> mats = readDocGetMats(request, response, listaMatriculas);
				
        if(mats.containsKey("1")) {
			try {
				return "/AutoOnline" + page + "&mats=" + Remote.encriptaString(mats.get("1").toString());
			} catch (GeneralSecurityException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
        } else if(mats.containsKey("0")){
			try {
				return "/AutoOnlineProd" + page + "&mats=" + Remote.encriptaString(mats.get("0").toString());
			} catch (GeneralSecurityException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
        } else {
        	mensagemErro = mats.get("2").toString();
        	return "/AutoOnlineProd/Certificados/CertificadosController?action=validaMatricula&url=Certificados/CertificadosController?action=registoinicial1&erro=" 
        			+ mensagemErro;
        }
		return "/AutoOnline";
	}

	@SuppressWarnings("unchecked")
	public static String execute2(HttpServletRequest request, HttpServletResponse response) {
		
		HttpSession session = request.getSession();
		
		// testa se o timestamp em sessão coincide com o timestamp passado por request
		String timestamp = Apr.nullToEmpty(request.getParameter("requestTimestamp"));
		if (session.getAttribute("sessionTimestamp") != null && !timestamp.equals(session.getAttribute("sessionTimestamp"))) {
	        request.setAttribute("razao", "timestamp");
	        return ErrorPageCommand.execute(request,response);
		}
		
		String page = "/Certificados/registoInicial2.jsp";
		
		List<VoPedidosRegisto> listaPedidos = (session.getAttribute("listaPedidos")==null)?new ArrayList<VoPedidosRegisto>():(ArrayList<VoPedidosRegisto>)session.getAttribute("listaPedidos");
		List<String> listaMatriculas = new ArrayList<String>();
		String mensagemErro="";
				
		//leitura de matricula manualmente
		String insere = (request.getParameter("insere")==null)?"":(String)request.getParameter("insere");
		if(insere.equals("S") && !("").equals(request.getParameter("matricula"))){
			
			listaMatriculas.add((String)request.getParameter("matricula").toUpperCase());
		}
		
		//leitura de matriculas atraves do ficheiro
		String readDoc = (request.getParameter("readDoc")==null)?"":(String)request.getParameter("readDoc");;
		if(!readDoc.equals("")){
			
			mensagemErro = readDoc(request, response, listaMatriculas);
		}
		
		//insercao de matriculas na lista de pedidos
		if(listaPedidos.size()+listaMatriculas.size()>Constants.LIMITE_MATRICULAS){
			mensagemErro = "error.message30";
			
		} else {
			for (Iterator it = listaMatriculas.iterator(); it.hasNext();) {
				String matricula = (String) it.next();
				
				if(!existeMatricula(matricula, listaPedidos)){
					
					VoPedidosRegisto pedido = new VoPedidosRegisto();
					pedido.setMatricula(matricula);
					
    	            Map<Enum, Veiculo0> result2;
					try {
						result2 = Remote.getVeiculoOwner(matricula, "1549468148");
	    	            if(result2.containsKey(existsInSIRAUTO.IMS)) {
	    					mensagemErro = Utils.validaRegistoInicial(pedido);
	    					
	            			if(mensagemErro.equals("")){
	            				pedido.setEstado(Constants.REQUERIDO);
	            				pedido.setTipoPedido(Constants.TIPO_REGISTOINICIAL);
	            				pedido.setErroMatricula(false);
	            				pedido.setDocumentoArquivado(0);
	            			} else if(mensagemErro.equals("error.message48")){ 
	            				pedido.setErroMatricula(true);
	            				pedido.setDescricaoErro(mensagemErro);
	            				mensagemErro = "error.message31";
	            			} else {
	            				pedido.setErroMatricula(true);
	            				pedido.setDescricaoErro(mensagemErro);
	            				mensagemErro = "error.message31";
	            			}
	    	            } else {
	        				pedido.setErroMatricula(true);
	        				pedido.setDescricaoErro("error.message96");
	    	            }
					} catch (AutoOnlineException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					
					listaPedidos.add(pedido);				
				}		
			}			
		}
	
		//calcula valor total
		double valorTotal = 0.0;
		int erroMatriculas = 0;
		for (int i = 0; i < listaPedidos.size(); i++) {
			VoPedidosRegisto voPedidosRegisto = (VoPedidosRegisto) listaPedidos.get(i);
			
			if(voPedidosRegisto.getValorTotal()==null){
				erroMatriculas = 1;	
			
			} else {
				valorTotal += voPedidosRegisto.getValorTotal().doubleValue();
			}
		}
		
		//continuar para o passo 3
		String continuar = (request.getParameter("continuar")==null)?"":(String)request.getParameter("continuar");
		if(continuar.equals("3")  && mensagemErro.equals("")){				
			if(listaPedidos.size()>0){
				page = "/Certificados/registoInicial3.jsp";
				
			} else {
				mensagemErro = "error.message32";
			}			
		}
		
		session.setAttribute("listaPedidos",listaPedidos);
		request.setAttribute("mensagemErro", mensagemErro);
		request.setAttribute("erroMatriculas", erroMatriculas);
		/*if ("pt_PT".equals(session.getAttribute("language"))) {
			request.setAttribute("tableClean", "Limpar tabela");
			request.setAttribute("tableTotal", "Valor Total de Pagamento:");
		}else{
			request.setAttribute("tableClean", "Clean table");
			request.setAttribute("tableTotal", "Payment´s Total Value:");
		}*/
		if ("en_EN".equals(session.getAttribute("language"))) {
			request.setAttribute("tableClean", "Clean table");
			request.setAttribute("tableTotal", "Payment´s Total Value:");
		}else{
			request.setAttribute("tableClean", "Limpar tabela");
			request.setAttribute("tableTotal", "Valor Total de Pagamento:");
		}
		request.setAttribute("stringValorTotal", Utils.formatMoneyValues(valorTotal));
				
		return page;
	}
		
	@SuppressWarnings("unchecked")
	public static String execute4(HttpServletRequest request, HttpServletResponse response) {
		
		boolean bErro = false;
				
		HttpSession session = request.getSession();
		
		// testa se o timestamp em sessão coincide com o timestamp passado por request
		String timestamp = Apr.nullToEmpty(request.getParameter("requestTimestamp"));
		if (session.getAttribute("sessionTimestamp") != null && !timestamp.equals(session.getAttribute("sessionTimestamp"))) {
	        request.setAttribute("razao", "timestamp");
	        return ErrorPageCommand.execute(request,response);
		}
		
		Certificado certificado = (Certificado)session.getAttribute("certificado");
				
		String emailAddr = null;
		List<VoPedidosRegisto> listaPedidos = (ArrayList<VoPedidosRegisto>)session.getAttribute("listaPedidos");
		VoIntervenientes intervSujA = (VoIntervenientes)session.getAttribute("intervSujA");
		VoIntervenientes intervRepA = (VoIntervenientes)session.getAttribute("intervRepA");
				
		//criacao da lista de intervenientes (requerente e representante)
		List<VoIntervenientes> listaInterv = new ArrayList<VoIntervenientes>();
		if(intervRepA==null){
			intervSujA.setIdCertificado(Integer.valueOf(certificado.getDbID()));
			emailAddr = intervSujA.getEmail();
		} else {
			
			if(!certificado.getTipo().equals(Constants.TIPO_CERT_CIDADAO)) {
				intervRepA.setIdCertificado(Integer.valueOf(certificado.getDbID()));
				emailAddr = intervRepA.getEmail();
				intervRepA.setQualidade(Constants.INTERV_SUJREPACTIVO);
				listaInterv.add(intervRepA);
			} else {
				intervSujA.setIdCertificado(Integer.valueOf(certificado.getDbID()));
				emailAddr = intervSujA.getEmail();
			}
		}
		intervSujA.setQualidade(Constants.INTERV_SUJACTIVO);
		listaInterv.add(intervSujA);
						
		BusinessPedidos registo = new BusinessPedidos(certificado.getDbID());
		try {
			//insere novos pedidos na BD
			registo.insereRegistoInicial_VO(listaPedidos, listaInterv, emailAddr);						
						
		} catch (Exception e) {
			logger.error(e.getMessage(),e);
			bErro = true;
		}		
		if(bErro){
			request.setAttribute("razao", "insereBD");
			return ErrorPageCommand.execute(request,response);		
		}		
		
		session.setAttribute("listaPedidos", listaPedidos);
		session.setAttribute("refMb", listaPedidos.get(0).getPedidoToRefMb());
		
		return "/Certificados/registoInicial4.jsp";
	}
	
	@SuppressWarnings("unchecked")
	public static String executeRemove(HttpServletRequest request, HttpServletResponse response) {
		
		HttpSession session = request.getSession();
		
		// testa se o timestamp em sessão coincide com o timestamp passado por request
		String timestamp = Apr.nullToEmpty(request.getParameter("requestTimestamp"));
		if (session.getAttribute("sessionTimestamp") != null && !timestamp.equals(session.getAttribute("sessionTimestamp"))) {
	        request.setAttribute("razao", "timestamp");
	        return ErrorPageCommand.execute(request,response);
		}
				
		String matricula = (request.getParameter("matricula")==null)?"":(String)request.getParameter("matricula");
		List<VoPedidosRegisto> listaPedidos = (List)session.getAttribute("listaPedidos");
		double valorTotal = 0.0;
		
		if(matricula.equals("")){
			listaPedidos.clear();
		} else {
			for (int i = 0; i < listaPedidos.size(); i++) {
				VoPedidosRegisto voPedidosRegisto = (VoPedidosRegisto) listaPedidos.get(i);
				
				if(matricula.equals(voPedidosRegisto.getMatricula())){
					listaPedidos.remove(voPedidosRegisto);
					i--;
				
				} else if(voPedidosRegisto.getValorTotal()!=null){
					valorTotal += voPedidosRegisto.getValorTotal().doubleValue();
					
				} else {
					request.setAttribute("erroMatriculas", 1);
				}
			}			
		}
		
		if ("en_EN".equals(session.getAttribute("language"))) {
			request.setAttribute("tableClean", "Clean table");
			request.setAttribute("tableTotal", "Payment´s Total Value:");
		}else{
			request.setAttribute("tableClean", "Limpar tabela");
			request.setAttribute("tableTotal", "Valor Total de Pagamento:");
		}

		request.setAttribute("stringValorTotal", Utils.formatMoneyValues(valorTotal));
		return "/Certificados/registoInicial2.jsp";
	}
	
	private static boolean existeMatricula(String matriculaInserida, List<VoPedidosRegisto> listaMatriculas){
		
		for (Iterator<VoPedidosRegisto> iterator = listaMatriculas.iterator(); iterator.hasNext();) {
			VoPedidosRegisto voPedidosRegisto = (VoPedidosRegisto) iterator.next();
			
			if(matriculaInserida.equals(voPedidosRegisto.getMatricula())){
				return true;			
			}
		}
		return false;		
	}
	
	@SuppressWarnings("unchecked")
	private static String readDoc(HttpServletRequest request, HttpServletResponse response, List<String> listaMatriculas){
		
		String mensagemErro = "";
		
		//leitura do ficheiro
		AppProperties appP = new AppProperties();
		String fileLimitStr = appP.getPropertyValue("AO_FILESIZE");
		long fileLimit = (fileLimitStr.equals(""))?0:Long.parseLong(fileLimitStr);
		
		ServletFileUpload servletFileUpload = new ServletFileUpload(new DiskFileItemFactory());
		servletFileUpload.setSizeMax(fileLimit);

		List fileItemsList = null;
		try {
			fileItemsList = servletFileUpload.parseRequest(request);
		} catch (Exception e) {
			logger.error(e.getMessage());
			
			request.setAttribute("limite", fileLimit / (1024 * 1024) + " MB");
			return "error.message17";
		}			
		Iterator<FileItem> it = fileItemsList.iterator();
		
		while (it.hasNext()){
			FileItem fileItem = (FileItem)it.next();
			if (fileItem.isFormField()){
				/* The file item contains a simple name-value pair of a form field */				
			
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
		    	if(!extensao.toUpperCase().equals("TXT")){
		    		mensagemErro = "error.message27";
		    	}else if (extensao.equals("")){
		    		mensagemErro = "error.message19";
		    	}else if ((nomeDocumento+"."+extensao).length()>40){
		    		mensagemErro = "error.message20";
		    	}else{
			    	
			    	try {
			    		
			    		BufferedReader in = new BufferedReader(new InputStreamReader(fileItem.getInputStream()));
						String temp = "";
			    		while((temp = in.readLine()) != null){
			    			if(temp.trim().length()<=0 || temp.trim().length()>8){
			    				listaMatriculas.clear();
			    				return "error.message28";
			    			} else {
			    				listaMatriculas.add(temp.toUpperCase().trim());
			    			}
			    		}			    		
					} catch (Exception e) {
						logger.error(e.getMessage(),e);
						return "error.message29";
					}
		    	}
		    
			}
	  	}
		
		return mensagemErro;
	}
	
	
	@SuppressWarnings("unchecked")
	private static Map<String, List<String>> readDocGetMats(HttpServletRequest request, HttpServletResponse response, List<String> listaMatriculas) throws IOException{
		    
		List<String> mats = new ArrayList<>();
		boolean sirauto = true;
		Map<String, List<String>> result = new HashMap();
		
		//leitura do ficheiro
		AppProperties appP = new AppProperties();
		String fileLimitStr = appP.getPropertyValue("AO_FILESIZE");
		long fileLimit = (fileLimitStr.equals(""))?0:Long.parseLong(fileLimitStr);
		
		ServletFileUpload servletFileUpload = new ServletFileUpload(new DiskFileItemFactory());
		servletFileUpload.setSizeMax(fileLimit);

		@SuppressWarnings("rawtypes")
		List fileItemsList = null;
		try {
			fileItemsList = servletFileUpload.parseRequest(request);
		} catch (Exception e) {
			logger.error(e.getMessage());
			
			request.setAttribute("limite", fileLimit / (1024 * 1024) + " MB");
		}			
		Iterator<FileItem> it = fileItemsList.iterator();
		
		while (it.hasNext()){
			FileItem fileItem = (FileItem)it.next();
			if (!fileItem.isFormField()){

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
		    	if(!extensao.toUpperCase().equals("TXT")){
		    		mats.add("error.message27");
		    		result.put("2", mats);
		    		return result;
		    	}else if (extensao.equals("")){
		    		mats.add("error.message19");
		    		result.put("2", mats);
		    		return result;
		    	}else if ((nomeDocumento+"."+extensao).length()>40){
		    		mats.add("error.message20");
		    		result.put("2", mats);
		    		return result;
		    	}else{
			    		BufferedReader in = new BufferedReader(new InputStreamReader(fileItem.getInputStream()));
						String temp = "";
			    		while((temp = in.readLine()) != null){
			    	        mats.add(temp);
			    	        try {			    	            
			    	            Map<Enum, Veiculo0> result2 = Remote.getVeiculoOwner(temp, "1549468148");		
			    	            if(result2.containsKey(existsInSIRAUTO.IMS)) {
			    	            	sirauto = false;
			    	            }
			    	        } catch (Exception ex) {
								if(ex.getMessage().equals("error.message10")){
									sirauto = false;
								}
							}
			    		}	
		    	}
			}
	  	}
		
		if(sirauto) {
			result.put("1", mats);
		} else {
			result.put("0", mats);
		}
		
		return result;
	}
	
	private static String getOptions(String codeType, String currCode, String currValue, Boolean emptyOption, boolean semRevendedor){
		String resultado = "";
		String selected = "";
		Codigos codigos = new Codigos();

		try{
			ResultSet rs = codigos.obtemCodigos(codeType, semRevendedor);
			if(emptyOption) resultado = "<option value=''>--escolha--</option>";
			while(rs.next()) {
				selected=(rs.getString(1).equals(currCode) || rs.getString(2).equals(currValue))?"selected":"";
				resultado = resultado + "<option " + selected + " value='" + rs.getString(1) + "'>" + rs.getString(2) + "</option>";
			}
			rs.close();
			codigos.closeConnection();
		}catch(Exception e){
			logger.error(e.getMessage(), e);
		};
		return resultado;
	}
	
	private static void preencheRequests( VoIntervenientes intervSujA, VoIntervenientes intervRepA, HttpServletRequest request, HttpServletResponse response){
		//preenche Sujeito Activo
		intervSujA.setNome(Apr.emptyToNull(request.getParameter("nome_sujA")));
		intervSujA.setNif(Apr.emptyToNull(request.getParameter("nif_sujA")));
		intervSujA.setMaiorMenor(request.getParameter("sujeitomenor_sujA"));
		intervSujA.setMorada(Apr.emptyToNull(request.getParameter("morada_sujA")));
		intervSujA.setCodigoPostal4(Apr.emptyToNull(request.getParameter("codpostal4_sujA")));
		intervSujA.setCodigoPostal3(Apr.emptyToNull(request.getParameter("codpostal3_sujA")));
		intervSujA.setLocalidade(Apr.emptyToNull(request.getParameter("localidade_sujA")));
		intervSujA.setNumDocId(Apr.emptyToNull(request.getParameter("numid_sujA")));
		intervSujA.setDocId((request.getParameter("tipoid_sujA")==null)?-1:Integer.valueOf(request.getParameter("tipoid_sujA")));
		if(request.getParameter("outroid_sujA")!=null && !request.getParameter("outroid_sujA").equals("")){
			intervSujA.setOutroDocId(Integer.valueOf(request.getParameter("outroid_sujA")));
		} else {
			intervSujA.setOutroDocId(null);
		}		
		if(request.getParameter("certidao1_sujA")!=null && !(request.getParameter("certidao1_sujA").equals(""))){
			intervSujA.setNumCertidao(request.getParameter("certidao1_sujA")+"-"+request.getParameter("certidao2_sujA")+"-"+request.getParameter("certidao3_sujA"));
		} else {
			intervSujA.setNumCertidao(null);
		}
		intervSujA.setEmail(Apr.emptyToNull(request.getParameter("email_sujA")));
		intervSujA.setTelefone(Apr.emptyToNull(request.getParameter("telemovel_sujA")));
				
		//preenche Representante do Sujeito Activo
		intervRepA.setNome(Apr.emptyToNull(request.getParameter("nome_repA")));
		intervRepA.setNumDocId(Apr.emptyToNull(request.getParameter("numid_repA")));
		intervRepA.setDocId((request.getParameter("tipoid_repA")==null)?-1:Integer.valueOf(request.getParameter("tipoid_repA")));
		if(request.getParameter("outroid_repA")!=null && !request.getParameter("outroid_repA").equals("")){
			intervRepA.setOutroDocId(Integer.valueOf(request.getParameter("outroid_repA")));
		} else {
			intervRepA.setOutroDocId(null);
		}
		if(request.getParameter("DataEmissao_repA")!=null && !request.getParameter("DataEmissao_repA").equals("")){
			intervRepA.setDataEmissao(request.getParameter("DataEmissao_repA"));
		}
		intervRepA.setEntidadeEmitente(Apr.emptyToNull(request.getParameter("entidade_repA")));
		intervRepA.setEmail(Apr.emptyToNull(request.getParameter("email_repA")));
		intervRepA.setTelefone(Apr.emptyToNull(request.getParameter("telemovel_repA")));
	}
	
	private static void preencheCamposDisabled(VoIntervenientes intervSujA, VoIntervenientes intervRepA, Certificado certificado, HttpServletRequest request){
		//Certificado de Cidadao
		if(Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())){
			intervSujA.setNome(certificado.getNomeUtilizador());
			intervSujA.setNumDocId(certificado.getDocumentoUtilizador());
			intervSujA.setDocId(Constants.DOC_BI);
		}		
		//Certificado de Revendedor
		if(Constants.TIPO_CERT_REVENDEDOR.equals(certificado.getTipo())){
			if(!(certificado.getNif().startsWith("1")) && !(certificado.getNif().startsWith("2"))){ //revendedores em nome de empresas
				intervSujA.setNome(certificado.getNomeEmpresa());
				intervSujA.setDocId(Constants.DOC_PC);
				intervSujA.setNumDocId(certificado.getNif());
				intervSujA.setOutroDocId(null);					
				
			} else {
				intervSujA.setNome(certificado.getNomeUtilizador());
			}
			intervSujA.setNif(certificado.getNif());
		}
		
		//Representante do Sujeito Activo
		if(!Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())){
			intervRepA.setNome(certificado.getNomeUtilizador());
			intervRepA.setNumDocId(certificado.getDocumentoUtilizador());
			if(("R").equals(certificado.getTipo())){
				intervRepA.setDocId(Constants.DOC_OUTRO);
				intervRepA.setOutroDocId(Constants.DOC_OUTRO_IDREVENDEDOR);
			} else {
				intervRepA.setDocId(Constants.DOC_CEDULA_PROF);
			}				
		
		} else {
			intervRepA = null;
		}
	}
	
	private static ArrayList<String> validacaoFinal(VoIntervenientes intervSujA, VoIntervenientes intervRepA, Certificado certificado){
		
		ArrayList<String> errors = new ArrayList<String>();
		
		if(intervSujA.getNome()==null){
			errors.add("error.field9");
		}
		if(intervSujA.getNif()==null){
			errors.add("error.field13");
		}
		if(intervSujA.getMorada()==null){
			errors.add("error.field14");
		}
		if(intervSujA.getCodigoPostal4()==null || intervSujA.getCodigoPostal3()==null){
			errors.add("error.field15");
		}
		if(intervSujA.getLocalidade()==null){
			errors.add("error.field16");
		}
		if(intervSujA.getNumDocId()==null){
			errors.add("error.field10");
		}
		if(intervSujA.getDocId()==-1 || (intervSujA.getDocId()==Constants.DOC_OUTRO && intervSujA.getOutroDocId()==null)){
			errors.add("error.field11");
		}
		if(intervRepA==null && intervSujA.getEmail()==null){
			errors.add("error.field12");
		}
		
		if(!Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo()) && intervRepA.getEmail()==null){
			errors.add("error.field17");
		}		
		
		return errors;
	}
}

