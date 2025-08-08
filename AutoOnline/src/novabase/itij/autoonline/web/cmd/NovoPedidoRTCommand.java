package novabase.itij.autoonline.web.cmd;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import novabase.itij.autoonline.Apr;
import novabase.itij.autoonline.Utils;
import novabase.itij.autoonline.business.BusinessDocuments;
import novabase.itij.autoonline.business.BusinessFileNet;
import novabase.itij.autoonline.data.VoDocumentos;
import novabase.itij.autoonline.data.VoIntervenientes;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import novabase.itij.autoonline.data.VoRefMbPedido;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.apache.log4j.Logger;

import application.properties.AppProperties;
import application.properties.Constants;
import autoonline.certificado.Certificado;
import autoonline.codigos.Codigos;
import autoonline.pedido.Operacoes;
import autoonline.validacoesexternas.OperacoesExt;
 
@SuppressWarnings("deprecation")
public class NovoPedidoRTCommand {

	private static Logger logger = Logger.getLogger(NovoPedidoRTCommand.class);
		
	private static boolean bErro = false;
	
	/*
	 * RTPrePasso1
	 */	
	public static String execute(HttpServletRequest request, HttpServletResponse response) {
		
		String page = "/Certificados/RTPrePasso1.jsp";
		bErro = false;
		
		HttpSession session = request.getSession();
		
		String mensagemErro="";
		String representanteValue="N";
		String qualidadeRequerente="";
		Certificado certificado = (Certificado)session.getAttribute("certificado");
		
		VoPedidosRegisto pedido = (session.getAttribute("pedido")==null)?new VoPedidosRegisto():(VoPedidosRegisto)session.getAttribute("pedido");
		VoIntervenientes comprador = (session.getAttribute("comprador")==null)?new VoIntervenientes():(VoIntervenientes)session.getAttribute("comprador");
		VoIntervenientes repComprador = (session.getAttribute("repComprador")==null)?new VoIntervenientes():(VoIntervenientes)session.getAttribute("repComprador");
		
		// cria ou vai buscar o timestamp
		String timestamp = "";
		if (request.getParameter("requestTimestamp") == null) {
			if (pedido.getMatricula() != null && request.getParameter("transitorioPasso") == null) {
				request.setAttribute("razao", "timestamp");
				return ErrorPageCommand.execute(request,response);
	        }
	        timestamp = Long.toString(new Date().getTime());
	        request.setAttribute("requestTimestamp", timestamp);
	        session.setAttribute("sessionTimestamp", request.getAttribute("requestTimestamp"));
	    }else{
	        if (session.getAttribute("pedido") == null && "editacorrectivoRT".equals(request.getParameter("action"))) {
	        	request.setAttribute("razao", "timestamp");
	            return ErrorPageCommand.execute(request,response);
	        }
	        timestamp = (String) request.getParameter("requestTimestamp");
	    }

		// testa se o timestamp em sessão coincide com o timestamp passado por request
		if (session.getAttribute("sessionTimestamp") != null && !timestamp.equals(session.getAttribute("sessionTimestamp"))) {
	        request.setAttribute("razao", "timestamp");
	        return ErrorPageCommand.execute(request,response);
		}
		
		if (request.getParameter("action").equals("editacorrectivoRT") && pedido.getEstado() != null && Constants.CORRECTIVO == pedido.getEstado()) {
			
			List<VoIntervenientes> intervenientes = (List<VoIntervenientes>) pedido.getPedidoToIntervenientes();
			Iterator<VoIntervenientes> it = intervenientes.iterator();
			while(it.hasNext()) {
				VoIntervenientes i = it.next();
				
				if(Constants.INTERV_COMPRADOR.equals(i.getQualidade())) {
					comprador = i;
					if (comprador.getIdCertificado() != null) {
						pedido.setQualidRev("C");
					}
				} else if(Constants.INTERV_REPCOMPRADOR.equals(i.getQualidade())) {
					repComprador = i;
					representanteValue = "Y";
					if (repComprador.getIdCertificado() != null) {
						pedido.setQualidRev("C");
					}
				} else if(Constants.INTERV_VENDEDOR.equals(i.getQualidade())) {
					session.setAttribute("vendedor", i);
					if (i.getIdCertificado() != null) {
						pedido.setQualidRev("V");
					}
				} else if(Constants.INTERV_REPVENDEDOR.equals(i.getQualidade())) {
					session.setAttribute("repVendedor", i);
					if (i.getIdCertificado() != null) {
						pedido.setQualidRev("V");
					}
				}
			}
			
			List<VoDocumentos> docsList = (List<VoDocumentos>) pedido.getPedidoToDocumentos();
			ArrayList<VoDocumentos> docs = new ArrayList<VoDocumentos>();
			Iterator<VoDocumentos> itDocs = docsList.iterator();
			while(itDocs.hasNext()) {
				VoDocumentos i = itDocs.next();
				docs.add(i);
			}
			session.setAttribute("docs",docs);
			
		}
		
		String optionsI = getOptions("DO",comprador.getOutroDocId()==null?"":comprador.getOutroDocId().toString(),"",true, true);
		String optionsRI = getOptions("DO",repComprador.getOutroDocId()==null?"":repComprador.getOutroDocId().toString(),"",true, false);
		
		if(session.getAttribute("representante_comprador")!=null){
			representanteValue = (String)session.getAttribute("representante_comprador");	
			session.removeAttribute("representante_comprador");
		}
				
		
		
		String transitorioPasso = (request.getParameter("transitorioPasso")==null)?"":(String)request.getParameter("transitorioPasso");;
		if(transitorioPasso.equals("1")){
			
			if (pedido.getEstado() != null && Constants.CORRECTIVO == pedido.getEstado()) {
				
				qualidadeRequerente = pedido.getQualidRev();
				
				if (repComprador.getNome() != null) {
					representanteValue = "Y";
				}
				
				//Dados do Comprador
				if(certificado.getTipo().equals("R")){
					if(("C").equals(pedido.getQualidRev())){
						comprador.setNome(request.getParameter("nome_comprador"));
						if(certificado.getNif().startsWith("1") || certificado.getNif().startsWith("2")){ //empresarios em nome individual
							comprador.setDocId((request.getParameter("tipo_documentoC")==null)?-1:Integer.valueOf(request.getParameter("tipo_documentoC")));
							comprador.setNumDocId(Apr.emptyToNull(request.getParameter("num_identificacaoC")));
							if(request.getParameter("outroC")!=null && !request.getParameter("outroC").equals("")){
								comprador.setOutroDocId(Integer.valueOf(request.getParameter("outroC")));
							}
						}else{
							comprador.setDocId(Constants.DOC_PC);
							comprador.setNumDocId(certificado.getNif());
						}
						comprador.setNif(certificado.getNif());
						comprador.setMorada(Apr.emptyToNull(request.getParameter("moradaC")));
						comprador.setLocalidade(Apr.emptyToNull(request.getParameter("localidadeC")));
						
						repComprador.setNome(certificado.getNomeUtilizador());
						repComprador.setDocId(Constants.DOC_OUTRO);
						repComprador.setNumDocId(certificado.getDocumentoUtilizador());
						repComprador.setOutroDocId(Constants.DOC_OUTRO_IDREVENDEDOR);
						if(request.getParameter("data_emissaoRC")!=null && !request.getParameter("data_emissaoRC").equals("")){
							repComprador.setDataEmissao(request.getParameter("data_emissaoRC"));
						}
						repComprador.setEntidadeEmitente(Apr.emptyToNull(request.getParameter("entidade_emitenteRC")));
						repComprador.setEmail(Apr.emptyToNull(request.getParameter("emailR")));
						repComprador.setTelefone(Apr.emptyToNull(request.getParameter("telemovelR")));
					}else{
						comprador.setNome(request.getParameter("nome_comprador"));
						comprador.setDocId((request.getParameter("tipo_documentoC")==null)?-1:Integer.valueOf(request.getParameter("tipo_documentoC")));
						comprador.setNumDocId(Apr.emptyToNull(request.getParameter("num_identificacaoC")));
						if(request.getParameter("outroC")!=null && !request.getParameter("outroC").equals("")){
							comprador.setOutroDocId(Integer.valueOf(request.getParameter("outroC")));
						}
						comprador.setNif(Apr.emptyToNull(request.getParameter("nif")));
						comprador.setMorada(Apr.emptyToNull(request.getParameter("moradaC")));
						comprador.setLocalidade(Apr.emptyToNull(request.getParameter("localidadeC")));
						
						repComprador = new VoIntervenientes();
					}
				
					if(request.getParameter("data_emissaoC")!=null && !request.getParameter("data_emissaoC").equals("")){
						comprador.setDataEmissao(request.getParameter("data_emissaoC"));
					}
					comprador.setEntidadeEmitente(Apr.emptyToNull(request.getParameter("entidade_emitenteC")));
					comprador.setCodigoPostal4(Apr.emptyToNull(request.getParameter("cp4C")));
					comprador.setCodigoPostal3(Apr.emptyToNull(request.getParameter("cp3C")));
					comprador.setEmail(Apr.emptyToNull(request.getParameter("emailC")));
					comprador.setTelefone(Apr.emptyToNull(request.getParameter("telemovelC")));
					if(request.getParameter("menor")!=null && (request.getParameter("menor")).equals("N")){
						comprador.setMaiorMenor("N");
					}else{
						comprador.setMaiorMenor("M");
					}
					if(!(request.getParameter("certidao1").equals(""))){
						comprador.setNumCertidao(request.getParameter("certidao1")+"-"+request.getParameter("certidao2")+"-"+request.getParameter("certidao3"));
					}
					
				}
				else{
					if(request.getParameter("nome_comprador")==null){
						comprador.setNome(certificado.getNomeUtilizador());
					}else{
						comprador.setNome(request.getParameter("nome_comprador"));
					}
					pedido.setQualidRev(qualidadeRequerente); 
					if(("C").equals(qualidadeRequerente) && (certificado.getTipo().equals("C") || certificado.getTipo().equals("R"))){
						comprador.setNumDocId(certificado.getDocumentoUtilizador());
					}else{
						comprador.setNumDocId(Apr.emptyToNull(request.getParameter("num_identificacaoC")));
					}
					if(certificado.getTipo().equals("C") && representanteValue.equals("N")){
						comprador.setDocId(Constants.DOC_BI);
					}else{
						comprador.setDocId((request.getParameter("tipo_documentoC")==null)?-1:Integer.valueOf(request.getParameter("tipo_documentoC")));
					}
		
					if(request.getParameter("outroC")!=null && !request.getParameter("outroC").equals("")){
						comprador.setOutroDocId(Integer.valueOf(request.getParameter("outroC")));
					}
					if(request.getParameter("data_emissaoC")!=null && !request.getParameter("data_emissaoC").equals("")){
						comprador.setDataEmissao(request.getParameter("data_emissaoC"));
					}
					comprador.setEntidadeEmitente(Apr.emptyToNull(request.getParameter("entidade_emitenteC")));
					comprador.setNif(Apr.emptyToNull(request.getParameter("nif")));
					comprador.setMorada(Apr.emptyToNull(request.getParameter("moradaC")));
					comprador.setCodigoPostal4(Apr.emptyToNull(request.getParameter("cp4C")));
					comprador.setCodigoPostal3(Apr.emptyToNull(request.getParameter("cp3C")));
					comprador.setLocalidade(Apr.emptyToNull(request.getParameter("localidadeC")));
					comprador.setEmail(Apr.emptyToNull(request.getParameter("emailC")));
					comprador.setTelefone(Apr.emptyToNull(request.getParameter("telemovelC")));
					comprador.setMaiorMenor(request.getParameter("menor"));
					if(request.getParameter("menor")!=null && (request.getParameter("menor")).equals("N")){
						comprador.setMaiorMenor("N");
					}else{
						comprador.setMaiorMenor("M");
					}
					if(!(request.getParameter("certidao1").equals(""))){
						comprador.setNumCertidao(request.getParameter("certidao1")+"-"+request.getParameter("certidao2")+"-"+request.getParameter("certidao3"));
					}
					
					//Dados do Representante
					if(("C").equals(qualidadeRequerente) && !(certificado.getTipo().equals("C") || certificado.getTipo().equals("R"))){
						repComprador.setNome(certificado.getNomeUtilizador());
						repComprador.setNumDocId(certificado.getDocumentoUtilizador());
					}else{
						repComprador.setNome(Apr.emptyToNull(request.getParameter("nome_representante")));
						repComprador.setNumDocId(Apr.emptyToNull(request.getParameter("num_identificacaoR")));
					}
		
					if(("C").equals(qualidadeRequerente) && (certificado.getTipo().equals("C") || certificado.getTipo().equals("R")) && representanteValue.equals("Y")){
						repComprador.setDocId(Constants.DOC_BI);
					}else{
						repComprador.setDocId(Constants.DOC_CEDULA_PROF);
					}
					if(request.getParameter("data_emissaoRC")!=null && !request.getParameter("data_emissaoRC").equals("")){
						repComprador.setDataEmissao(request.getParameter("data_emissaoRC"));
					}
					repComprador.setEntidadeEmitente(Apr.emptyToNull(request.getParameter("entidade_emitenteRC")));
					repComprador.setEmail(Apr.emptyToNull(request.getParameter("emailR")));
					repComprador.setTelefone(Apr.emptyToNull(request.getParameter("telemovelR")));
				}
				
				session.setAttribute("representante_comprador",representanteValue);
				page = NovoPedidoRTCommand.execute2(request, response);
				session.setAttribute("pedido",pedido);
				session.setAttribute("comprador",comprador);
				session.setAttribute("repComprador",repComprador);
				request.setAttribute("representanteValue", representanteValue);
				request.setAttribute("mensagemErro", mensagemErro);
				request.setAttribute("optionsI",optionsI);
				request.setAttribute("optionsRI",optionsRI);

				return page;
				
			}
			
			representanteValue=(request.getParameter("representadoCValue")==null)?"N":(String)request.getParameter("representadoCValue");
			qualidadeRequerente =(request.getParameter("qualidRequerente")==null)?"":(String)request.getParameter("qualidRequerente");
			
			//Dados do Pedido
			pedido.setDataNegocio(request.getParameter("data_negocio"));
			pedido.setUrgente("N"); 
			pedido.setTipoVeiculo(request.getParameter("tipo"));
			pedido.setMatricula(request.getParameter("matricula").toUpperCase());
			pedido.setQualidRev(qualidadeRequerente);
			
			//Dados do Comprador
			if(certificado.getTipo().equals("R")){
				if(("C").equals(pedido.getQualidRev())){
					comprador.setNome(request.getParameter("nome_comprador"));
					if(certificado.getNif().startsWith("1") || certificado.getNif().startsWith("2")){ //empresarios em nome individual
						comprador.setDocId((request.getParameter("tipo_documentoC")==null)?-1:Integer.valueOf(request.getParameter("tipo_documentoC")));
						comprador.setNumDocId(Apr.emptyToNull(request.getParameter("num_identificacaoC")));
						if(request.getParameter("outroC")!=null && !request.getParameter("outroC").equals("")){
							comprador.setOutroDocId(Integer.valueOf(request.getParameter("outroC")));
						}
					}else{
						comprador.setDocId(Constants.DOC_PC);
						comprador.setNumDocId(certificado.getNif());
					}
					comprador.setNif(certificado.getNif());
					comprador.setMorada(Apr.emptyToNull(request.getParameter("moradaC")));
					comprador.setLocalidade(Apr.emptyToNull(request.getParameter("localidadeC")));
					
					repComprador.setNome(certificado.getNomeUtilizador());
					repComprador.setDocId(Constants.DOC_OUTRO);
					repComprador.setNumDocId(certificado.getDocumentoUtilizador());
					repComprador.setOutroDocId(Constants.DOC_OUTRO_IDREVENDEDOR);
					if(request.getParameter("data_emissaoRC")!=null && !request.getParameter("data_emissaoRC").equals("")){
						repComprador.setDataEmissao(request.getParameter("data_emissaoRC"));
					}
					repComprador.setEntidadeEmitente(Apr.emptyToNull(request.getParameter("entidade_emitenteRC")));
					repComprador.setEmail(Apr.emptyToNull(request.getParameter("emailR")));
					repComprador.setTelefone(Apr.emptyToNull(request.getParameter("telemovelR")));
				}else{
					comprador.setNome(request.getParameter("nome_comprador"));
					comprador.setDocId((request.getParameter("tipo_documentoC")==null)?-1:Integer.valueOf(request.getParameter("tipo_documentoC")));
					comprador.setNumDocId(Apr.emptyToNull(request.getParameter("num_identificacaoC")));
					if(request.getParameter("outroC")!=null && !request.getParameter("outroC").equals("")){
						comprador.setOutroDocId(Integer.valueOf(request.getParameter("outroC")));
					}
					comprador.setNif(Apr.emptyToNull(request.getParameter("nif")));
					comprador.setMorada(Apr.emptyToNull(request.getParameter("moradaC")));
					comprador.setLocalidade(Apr.emptyToNull(request.getParameter("localidadeC")));
					
					repComprador = new VoIntervenientes();
				}
			
				if(request.getParameter("data_emissaoC")!=null && !request.getParameter("data_emissaoC").equals("")){
					comprador.setDataEmissao(request.getParameter("data_emissaoC"));
				}
				comprador.setEntidadeEmitente(Apr.emptyToNull(request.getParameter("entidade_emitenteC")));
				comprador.setCodigoPostal4(Apr.emptyToNull(request.getParameter("cp4C")));
				comprador.setCodigoPostal3(Apr.emptyToNull(request.getParameter("cp3C")));
				comprador.setEmail(Apr.emptyToNull(request.getParameter("emailC")));
				comprador.setTelefone(Apr.emptyToNull(request.getParameter("telemovelC")));
				if(request.getParameter("menor")!=null && (request.getParameter("menor")).equals("N")){
					comprador.setMaiorMenor("N");
				}else{
					comprador.setMaiorMenor("M");
				}
				if(!(request.getParameter("certidao1").equals(""))){
					comprador.setNumCertidao(request.getParameter("certidao1")+"-"+request.getParameter("certidao2")+"-"+request.getParameter("certidao3"));
				}
				
			}
			else{
				if(request.getParameter("nome_comprador")==null){
					comprador.setNome(certificado.getNomeUtilizador());
				}else{
					comprador.setNome(request.getParameter("nome_comprador"));
				}
				pedido.setQualidRev(qualidadeRequerente); 
				if(("C").equals(qualidadeRequerente) && (certificado.getTipo().equals("C") || certificado.getTipo().equals("R"))){
					comprador.setNumDocId(certificado.getDocumentoUtilizador());
				}else{
					comprador.setNumDocId(Apr.emptyToNull(request.getParameter("num_identificacaoC")));
				}
				if(certificado.getTipo().equals("C") && representanteValue.equals("N")){
					comprador.setDocId(Constants.DOC_BI);
				}else{
					comprador.setDocId((request.getParameter("tipo_documentoC")==null)?-1:Integer.valueOf(request.getParameter("tipo_documentoC")));
				}
	
				if(request.getParameter("outroC")!=null && !request.getParameter("outroC").equals("")){
					comprador.setOutroDocId(Integer.valueOf(request.getParameter("outroC")));
				}
				if(request.getParameter("data_emissaoC")!=null && !request.getParameter("data_emissaoC").equals("")){
					comprador.setDataEmissao(request.getParameter("data_emissaoC"));
				}
				comprador.setEntidadeEmitente(Apr.emptyToNull(request.getParameter("entidade_emitenteC")));
				comprador.setNif(Apr.emptyToNull(request.getParameter("nif")));
				comprador.setMorada(Apr.emptyToNull(request.getParameter("moradaC")));
				comprador.setCodigoPostal4(Apr.emptyToNull(request.getParameter("cp4C")));
				comprador.setCodigoPostal3(Apr.emptyToNull(request.getParameter("cp3C")));
				comprador.setLocalidade(Apr.emptyToNull(request.getParameter("localidadeC")));
				comprador.setEmail(Apr.emptyToNull(request.getParameter("emailC")));
				comprador.setTelefone(Apr.emptyToNull(request.getParameter("telemovelC")));
				comprador.setMaiorMenor(request.getParameter("menor"));
				if(request.getParameter("menor")!=null && (request.getParameter("menor")).equals("N")){
					comprador.setMaiorMenor("N");
				}else{
					comprador.setMaiorMenor("M");
				}
				if(!(request.getParameter("certidao1").equals(""))){
					comprador.setNumCertidao(request.getParameter("certidao1")+"-"+request.getParameter("certidao2")+"-"+request.getParameter("certidao3"));
				}
				
				//Dados do Representante
				if(("C").equals(qualidadeRequerente) && !(certificado.getTipo().equals("C") || certificado.getTipo().equals("R"))){
					repComprador.setNome(certificado.getNomeUtilizador());
					repComprador.setNumDocId(certificado.getDocumentoUtilizador());
				}else{
					repComprador.setNome(Apr.emptyToNull(request.getParameter("nome_representante")));
					repComprador.setNumDocId(Apr.emptyToNull(request.getParameter("num_identificacaoR")));
				}
	
				if(("C").equals(qualidadeRequerente) && (certificado.getTipo().equals("C") || certificado.getTipo().equals("R")) && representanteValue.equals("Y")){
					repComprador.setDocId(Constants.DOC_BI);
				}else{
					repComprador.setDocId(Constants.DOC_CEDULA_PROF);
				}
				if(request.getParameter("data_emissaoRC")!=null && !request.getParameter("data_emissaoRC").equals("")){
					repComprador.setDataEmissao(request.getParameter("data_emissaoRC"));
				}
				repComprador.setEntidadeEmitente(Apr.emptyToNull(request.getParameter("entidade_emitenteRC")));
				repComprador.setEmail(Apr.emptyToNull(request.getParameter("emailR")));
				repComprador.setTelefone(Apr.emptyToNull(request.getParameter("telemovelR")));
			}
						
			//valida matricula, codigo postal e certidao online
			mensagemErro = Utils.validaMatricula(pedido, Constants.ACTO_COMPRAVENDA, Constants.REVENDEDOR_NENHUM, true);
						
			if(mensagemErro.equals("") && ("C").equals(qualidadeRequerente)){
				OperacoesExt opExt = new OperacoesExt();
				try{
					if(!opExt.validaCodigoPostal(comprador.getCodigoPostal4(), comprador.getCodigoPostal3()))
						mensagemErro = "error.message33";
				}catch(Exception e){
					logger.error(e.getMessage(),e);
					bErro = true;
				}
				if(mensagemErro.equals("") && comprador.getNumCertidao()!=null){
					OperacoesExt opExt2 = new OperacoesExt();
					try{
						if(!opExt2.validaCertidaoComercial(comprador.getNumCertidao()))
							mensagemErro = "error.message34";
					}catch(Exception e){
						logger.error(e.getMessage(),e);
						bErro = true;
					}
				}
			}
			
			if(pedido.getAttPath().equals("")){
				BusinessDocuments pedOp = new BusinessDocuments();
				try {
					pedido.setAttPath(pedOp.getAttPath());
				} catch (Exception e) {
					logger.error(e.getMessage(),e);
					bErro = true;
				}
				
			}
			
			if(bErro){
				return ErrorPageCommand.execute(request,response);
			}
			if(mensagemErro.equals("")){
				session.setAttribute("representante_comprador",representanteValue);
				page = NovoPedidoRTCommand.execute2(request, response);
			}							
		}	
		
		session.setAttribute("pedido",pedido);
		session.setAttribute("comprador",comprador);
		session.setAttribute("repComprador",repComprador);
		request.setAttribute("representanteValue", representanteValue);
		request.setAttribute("mensagemErro", mensagemErro);
		request.setAttribute("optionsI",optionsI);
		request.setAttribute("optionsRI",optionsRI);
		
		
		return page;
	}
	
	
	/*	  
	 *	RTPrePasso2
	 */		
	public static String execute2(HttpServletRequest request, HttpServletResponse response) {
		
		String page = "/Certificados/RTPrePasso2.jsp";
		bErro = false;
		
		HttpSession session = request.getSession();
		
		// testa se o timestamp em sessão coincide com o timestamp passado por request
		String timestamp = Apr.nullToEmpty(request.getParameter("requestTimestamp"));
		if (session.getAttribute("sessionTimestamp") != null && !timestamp.equals(session.getAttribute("sessionTimestamp"))) {
	        request.setAttribute("razao", "timestamp");
	        return ErrorPageCommand.execute(request,response);
		}
		
		String mensagemErro="";
		String representanteValue="N";
			
		Certificado certificado = (Certificado)session.getAttribute("certificado");
		VoPedidosRegisto pedido = (session.getAttribute("pedido")==null)?new VoPedidosRegisto():(VoPedidosRegisto)session.getAttribute("pedido");
		VoIntervenientes vendedor = (session.getAttribute("vendedor")==null)?new VoIntervenientes():(VoIntervenientes)session.getAttribute("vendedor");
		VoIntervenientes repVendedor = (session.getAttribute("repVendedor")==null)?new VoIntervenientes():(VoIntervenientes)session.getAttribute("repVendedor");
				
		String optionsI = getOptions("DO",vendedor.getOutroDocId()==null?"":vendedor.getOutroDocId().toString(),"",true,false);
		String optionsRI = getOptions("DO",repVendedor.getOutroDocId()==null?"":repVendedor.getOutroDocId().toString(),"",true,false);
		
		if(repVendedor!=null){
			representanteValue="Y";
		}
						
				
		String transitorioPasso = (request.getParameter("transitorioPasso")==null)?"":(String)request.getParameter("transitorioPasso");;
		if(transitorioPasso.equals("2")){
		
			representanteValue=(request.getParameter("representadoVValue")==null)?"N":(String)request.getParameter("representadoVValue");
			
			if(certificado.getTipo().equals("R")){
				if(("V").equals(pedido.getQualidRev())){
					vendedor.setNome(request.getParameter("nome_vendedor"));
					if(certificado.getNif().startsWith("1") || certificado.getNif().startsWith("2")){ //empresarios em nome individual
						vendedor.setDocId((request.getParameter("tipo_documentoV")==null)?-1:Integer.valueOf(request.getParameter("tipo_documentoV")));
						vendedor.setNumDocId(Apr.emptyToNull(request.getParameter("num_identificacaoV")));
						if(request.getParameter("outroV")!=null && !request.getParameter("outroV").equals("")){
							vendedor.setOutroDocId(Integer.valueOf(request.getParameter("outroV")));
						}
					}else{
						vendedor.setDocId(Constants.DOC_PC);
						vendedor.setNumDocId(certificado.getNif());
					}
					vendedor.setNif(certificado.getNif());
					vendedor.setMorada(Apr.emptyToNull(request.getParameter("moradaV")));
					vendedor.setLocalidade(Apr.emptyToNull(request.getParameter("localidadeV")));
					
					repVendedor.setNome(certificado.getNomeUtilizador());
					repVendedor.setNumDocId(certificado.getDocumentoUtilizador());
					repVendedor.setDocId((request.getParameter("tipo_documentoR")==null)?-1:Integer.valueOf(request.getParameter("tipo_documentoR")));
					repVendedor.setOutroDocId(Constants.DOC_OUTRO_IDREVENDEDOR);
					if(!("").equals(request.getParameter("data_emissaoRV"))){
						repVendedor.setDataEmissao(request.getParameter("data_emissaoRV"));
					}
					repVendedor.setEntidadeEmitente(Apr.emptyToNull(request.getParameter("entidade_emitenteRV")));
					repVendedor.setEmail(Apr.emptyToNull(request.getParameter("emailR")));
					repVendedor.setTelefone(Apr.emptyToNull(request.getParameter("telemovelR")));
				}else{
					vendedor.setNome(request.getParameter("nome_vendedor"));
					vendedor.setDocId((request.getParameter("tipo_documentoV")==null)?-1:Integer.valueOf(request.getParameter("tipo_documentoV")));
					vendedor.setNumDocId(Apr.emptyToNull(request.getParameter("num_identificacaoV")));
					if(request.getParameter("outroV")!=null && !request.getParameter("outroV").equals("")){
						vendedor.setOutroDocId(Integer.valueOf(request.getParameter("outroV")));
					}
					vendedor.setNif(Apr.emptyToNull(request.getParameter("nif")));
					vendedor.setMorada(Apr.emptyToNull(request.getParameter("moradaV")));
					vendedor.setLocalidade(Apr.emptyToNull(request.getParameter("localidadeV")));
				}
				
				if(!("").equals(request.getParameter("data_emissaoV"))){
					vendedor.setDataEmissao(request.getParameter("data_emissaoV"));
				}
				vendedor.setEntidadeEmitente(Apr.emptyToNull(request.getParameter("entidade_emitenteV")));
				vendedor.setCodigoPostal4(Apr.emptyToNull(request.getParameter("cp4V")));
				vendedor.setCodigoPostal3(Apr.emptyToNull(request.getParameter("cp3V")));
				vendedor.setEmail(Apr.emptyToNull(request.getParameter("emailV")));
				vendedor.setTelefone(Apr.emptyToNull(request.getParameter("telemovelV")));
				if(request.getParameter("menor")!=null && (request.getParameter("menor")).equals("N")){
					vendedor.setMaiorMenor("N");
				}else{
					vendedor.setMaiorMenor("M");
				}
				if(!(request.getParameter("certidao1V").equals(""))){
					vendedor.setNumCertidao(request.getParameter("certidao1V")+"-"+request.getParameter("certidao2V")+"-"+request.getParameter("certidao3V"));
				}
				
			}
			else{
				if(request.getParameter("nome_vendedor")==null && ("V").equals(pedido.getQualidRev())){
					vendedor.setNome(certificado.getNomeUtilizador());
				}else{
					vendedor.setNome(request.getParameter("nome_vendedor"));
				}
				if(request.getParameter("num_identificacaoV")==null && ("V").equals(pedido.getQualidRev())){
					vendedor.setNumDocId(certificado.getDocumentoUtilizador());
				}else{
					vendedor.setNumDocId(Apr.emptyToNull(request.getParameter("num_identificacaoV")));
				}
				vendedor.setDocId((request.getParameter("tipo_documentoV")==null)?-1:Integer.valueOf(request.getParameter("tipo_documentoV")));
				if(request.getParameter("outroV")!=null && !request.getParameter("outroV").equals("")){
					vendedor.setOutroDocId(Integer.valueOf(request.getParameter("outroV")));
				}
				if(!("").equals(request.getParameter("data_emissaoV"))){
					vendedor.setDataEmissao(request.getParameter("data_emissaoV"));
				}				
				vendedor.setEntidadeEmitente(Apr.emptyToNull(request.getParameter("entidade_emitenteV")));
				vendedor.setNif(Apr.emptyToNull(request.getParameter("nif")));
				vendedor.setMorada(Apr.emptyToNull(request.getParameter("moradaV")));
				vendedor.setCodigoPostal4(Apr.emptyToNull(request.getParameter("cp4V")));
				vendedor.setCodigoPostal3(Apr.emptyToNull(request.getParameter("cp3V")));
				vendedor.setLocalidade(Apr.emptyToNull(request.getParameter("localidadeV")));
				vendedor.setEmail(Apr.emptyToNull(request.getParameter("emailV")));
				vendedor.setTelefone(Apr.emptyToNull(request.getParameter("telemovelV")));
				if(request.getParameter("menor")!=null && (request.getParameter("menor")).equals("N")){
					vendedor.setMaiorMenor("N");
				}else{
					vendedor.setMaiorMenor("M");
				}
				if(!(request.getParameter("certidao1V").equals(""))){
					vendedor.setNumCertidao(request.getParameter("certidao1V")+"-"+request.getParameter("certidao2V")+"-"+request.getParameter("certidao3V"));
				}
								
				if(request.getParameter("nome_representante")==null && ("V").equals(pedido.getQualidRev()) && !(certificado.getTipo().equals("R") || certificado.getTipo().equals("C"))){
					repVendedor.setNome(certificado.getNomeUtilizador());
				}else{
					repVendedor.setNome(Apr.emptyToNull(request.getParameter("nome_representante")));
				}
				if(request.getParameter("num_identificacaoR")==null && ("V").equals(pedido.getQualidRev()) && !(certificado.getTipo().equals("R") || certificado.getTipo().equals("C"))){
					repVendedor.setNumDocId(certificado.getDocumentoUtilizador());
				}else{
					repVendedor.setNumDocId(Apr.emptyToNull(request.getParameter("num_identificacaoR")));
				}
				repVendedor.setDocId((request.getParameter("tipo_documentoR")==null)?-1:Integer.valueOf(request.getParameter("tipo_documentoR")));
				if(request.getParameter("outroR")!=null && !request.getParameter("outroR").equals("")){
					repVendedor.setOutroDocId(Integer.valueOf(request.getParameter("outroR")));
				}
				if(!("").equals(request.getParameter("data_emissaoRV"))){
					repVendedor.setDataEmissao(request.getParameter("data_emissaoRV"));
				}
				repVendedor.setEntidadeEmitente(Apr.emptyToNull(request.getParameter("entidade_emitenteRV")));
				repVendedor.setEmail(Apr.emptyToNull(request.getParameter("emailR")));
				repVendedor.setTelefone(Apr.emptyToNull(request.getParameter("telemovelR")));
				
			}	
			
			if(("V").equals(pedido.getQualidRev())){
				OperacoesExt opExt = new OperacoesExt();
				try{					
					if(!opExt.validaCodigoPostal(vendedor.getCodigoPostal4(), vendedor.getCodigoPostal3())){
						mensagemErro = "error.message33";
					}					
				}catch(Exception e){
					logger.error(e.getMessage(),e);
					bErro = true;
				}
				if(mensagemErro.equals("") && vendedor.getNumCertidao()!=null){
					OperacoesExt opExt2 = new OperacoesExt();
					try{						
						if(!opExt2.validaCertidaoComercial(vendedor.getNumCertidao())){
							mensagemErro = "error.message34";
						}						
					}catch(Exception e){
						logger.error(e.getMessage(),e);
						bErro = true;
					}
				}
			}
			if(bErro){
				return ErrorPageCommand.execute(request,response);
			}
			if(mensagemErro.equals("")){
				page = NovoPedidoRTCommand.execute3(request, response);
			}
						
		}
		
		session.setAttribute("pedido",pedido);
		session.setAttribute("vendedor",vendedor);
		session.setAttribute("repVendedor",repVendedor);
		request.setAttribute("representanteValue", representanteValue);
		request.setAttribute("mensagemErro", mensagemErro);
		request.setAttribute("optionsI",optionsI);
		request.setAttribute("optionsRI",optionsRI);
		
		return page;
	}
	
	
	/*
	 *	RTPrePasso3
	 */	
	@SuppressWarnings("unchecked")
	public static String execute3(HttpServletRequest request, HttpServletResponse response) {
		
		String page = "/Certificados/RTPrePasso3.jsp";
		bErro = false;
		
		HttpSession session = request.getSession();
		
		// testa se o timestamp em sessão coincide com o timestamp passado por request
		String timestamp = Apr.nullToEmpty(request.getParameter("requestTimestamp"));
		if (session.getAttribute("sessionTimestamp") != null && !timestamp.equals(session.getAttribute("sessionTimestamp"))) {
	        request.setAttribute("razao", "timestamp");
	        return ErrorPageCommand.execute(request,response);
		}
		
		String mensagem="";
		VoPedidosRegisto pedido = (session.getAttribute("pedido")==null)?new VoPedidosRegisto():(VoPedidosRegisto)session.getAttribute("pedido");
		ArrayList<VoDocumentos> docs = (session.getAttribute("docs")==null)?new ArrayList<VoDocumentos>():(ArrayList<VoDocumentos>)session.getAttribute("docs");					
		
				
		String transitorioPasso=(request.getParameter("transitorioPasso")==null)?"":(String)request.getParameter("transitorioPasso");
		if(transitorioPasso.equals("3")){
			//Upload do ficheiro
			AppProperties appP = new AppProperties();
			//File file = new File(pedido.getAttPath());
			String ext = appP.getProperties().getProperty("AO_FILEEXT");
			String fileLimitStr = appP.getPropertyValue("AO_FILESIZE");
			long fileLimit = (fileLimitStr.equals(""))?0:Long.parseLong(fileLimitStr);
			
			ServletFileUpload servletFileUpload = new ServletFileUpload(new DiskFileItemFactory());
			List fileItemsList = null;
			try {
				fileItemsList = servletFileUpload.parseRequest(request);
			} catch (Exception e) {
				logger.error(e.getMessage(),e);
				bErro = true;
			}			
			Iterator it = fileItemsList.iterator();
			
			while (it.hasNext()){
				FileItem fileItem = (FileItem)it.next();
				if (fileItem.isFormField()){
					/* The file item contains a simple name-value pair of a form field */
				}
				else{
					/* The file item contains an uploaded file */
				    long fileSize = fileItem.getSize();
					if(fileSize > fileLimit){
						request.setAttribute("limite", fileLimit / (1024 * 1024) + " MB");
						mensagem="error.message17";
				    }else{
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
				    		mensagem = "error.message18";
				    	}else if (extensao.equals("")){
				    		mensagem = "error.message19";
				    	}else if ((nomeDocumento+"."+extensao).length()>40){
				    		mensagem = "error.message20";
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
				    			bErro = true;
				    		};				    		
				    	}
				    }
				}
		  	}	
			
			if(bErro){
				return ErrorPageCommand.execute(request,response);
	    	}
			
		}		
		
		String documentos = getDocumentos(docs, true, (String) request.getParameter("requestTimestamp"));
		
		int validateDoc =0;
		if(("V").equals(pedido.getQualidRev())){
			validateDoc =1;
		}else{
			
			if(docs.size() > 0) {
				validateDoc =1;
			}
			
		}
		
		session.setAttribute("pedido",pedido);
		session.setAttribute("docs",docs);
		request.setAttribute("mensagemErro",mensagem);
		request.setAttribute("documentos",documentos);
		request.setAttribute("validateDoc",validateDoc);
		
		return page;
	}

	
	/*
	 *	RTPrePasso4
	 */
	@SuppressWarnings("unchecked")
	public static String execute4(HttpServletRequest request, HttpServletResponse response) {
		
		String page = "/Certificados/RTPrePasso4.jsp";
		
		HttpSession session = request.getSession();
		
		// testa se o timestamp em sessão coincide com o timestamp passado por request
		String timestamp = Apr.nullToEmpty(request.getParameter("requestTimestamp"));
		if (session.getAttribute("sessionTimestamp") != null && !timestamp.equals(session.getAttribute("sessionTimestamp"))) {
	        request.setAttribute("razao", "timestamp");
	        return ErrorPageCommand.execute(request,response);
		}
		
		VoPedidosRegisto pedido = (session.getAttribute("pedido")==null)?new VoPedidosRegisto():(VoPedidosRegisto)session.getAttribute("pedido");
		ArrayList<VoDocumentos> docs = (session.getAttribute("docs")==null)?new ArrayList<VoDocumentos>():(ArrayList<VoDocumentos>)session.getAttribute("docs");					
		
		double v = Double.parseDouble(pedido.getValor().toString());
		double is = Double.parseDouble(pedido.getValorImpostoSelo().toString());
		double t = 0;
		double r = -(v*0.5);
		double u = 0;
		double temp=0;
		if(("S").equals(pedido.getUrgente())){
			u = v;
		}
	
		temp=v+r+u;
		if(temp<0)
			temp=0;

		t = is+temp;
		
		pedido.setValorTotal(t);
		pedido.setValorAgravamento(0.0);
		pedido.setValorReducao(r);
		pedido.setValorUrgencia(u);
		
		session.setAttribute("pedido",pedido);
		request.setAttribute("listaDocumentos",getDocumentos(docs, false));
		
		return page;
	}
	
	
	/*
	 *	RTPrePasso5
	 */
	@SuppressWarnings("unchecked")
	public static String execute5(HttpServletRequest request, HttpServletResponse response) {
		
		String page = "/Certificados/RTPrePasso5.jsp";
		bErro = false;
		
		HttpSession session = request.getSession();
		
		// testa se o timestamp em sessão coincide com o timestamp passado por request
		String timestamp = Apr.nullToEmpty(request.getParameter("requestTimestamp"));
		if (session.getAttribute("sessionTimestamp") != null && !timestamp.equals(session.getAttribute("sessionTimestamp"))) {
	        request.setAttribute("razao", "timestamp");
	        return ErrorPageCommand.execute(request,response);
		}
		
		Certificado certificado = (Certificado)session.getAttribute("certificado");
		
		VoPedidosRegisto pedido = (session.getAttribute("pedido")==null)?new VoPedidosRegisto():(VoPedidosRegisto)session.getAttribute("pedido");
		VoIntervenientes comprador = (session.getAttribute("comprador")==null)?new VoIntervenientes():(VoIntervenientes)session.getAttribute("comprador");
		VoIntervenientes repComprador = (session.getAttribute("repComprador")==null)?new VoIntervenientes():(VoIntervenientes)session.getAttribute("repComprador");
		VoIntervenientes vendedor = (session.getAttribute("vendedor")==null)?new VoIntervenientes():(VoIntervenientes)session.getAttribute("vendedor");
		VoIntervenientes repVendedor = (session.getAttribute("repVendedor")==null)?new VoIntervenientes():(VoIntervenientes)session.getAttribute("repVendedor");
		ArrayList<VoDocumentos> docs = (session.getAttribute("docs")==null)?new ArrayList<VoDocumentos>():(ArrayList<VoDocumentos>)session.getAttribute("docs");
		ArrayList<VoIntervenientes> listaInterv = new ArrayList<VoIntervenientes>();
		
		//idCertificado e email para notificacao
		String emailAddr="";
		if(("C").equals(pedido.getQualidRev())){
			if(repComprador!=null && repComprador.getNome()!=null){
				repComprador.setIdCertificado(Integer.valueOf(certificado.getDbID()));
				emailAddr = Apr.nullToEmpty(repComprador.getEmail());
			}else{
				comprador.setIdCertificado(Integer.valueOf(certificado.getDbID()));
				emailAddr = Apr.nullToEmpty(comprador.getEmail());
			}
		}else{
			if(repVendedor!=null && repVendedor.getNome()!=null){
				repVendedor.setIdCertificado(Integer.valueOf(certificado.getDbID()));
				emailAddr = Apr.nullToEmpty(repVendedor.getEmail());
			}else{
				vendedor.setIdCertificado(Integer.valueOf(certificado.getDbID()));
				emailAddr = Apr.nullToEmpty(vendedor.getEmail());
			}
		}
	
		//qualidade dos intervenientes
		comprador.setQualidade("C");
		listaInterv.add(comprador);
		if(repComprador!=null){
			repComprador.setQualidade("RC");
			listaInterv.add(repComprador);
		}		
		vendedor.setQualidade("V");
		listaInterv.add(vendedor);
		if(repVendedor!=null){
			repVendedor.setQualidade("RV");
			listaInterv.add(repVendedor);
		}		
		
		String numPedido = "";
		Operacoes pedidoop = new Operacoes(certificado.getDbID());
		try {
			
			if(pedido.getEstado() == null || Constants.CORRECTIVO != pedido.getEstado()){
				//insere novo pedido na BD
				numPedido = pedidoop.inserePedidoRT_VO(pedido, listaInterv, docs, emailAddr);
			
			} else {
				//altera o pedido na BD
				numPedido = pedidoop.corrigePedidoRT_VO(pedido, listaInterv, docs);
				request.setAttribute("correctivo", "S");
			
			}
						
		} catch (Exception e) {
			logger.error(e.getMessage(),e);
			bErro = true;
		}		
		if(bErro || numPedido.equals("")){
			request.setAttribute("razao", "insere");
			request.setAttribute("transitorio", "S");
			return ErrorPageCommand.execute(request,response);		
		} else {
		
			//limpa sessao e obtem detalhe a partir da BD
			session.removeAttribute("pedido");
			session.removeAttribute("comprador");
			session.removeAttribute("vendedor");
			session.removeAttribute("repComprador");
			session.removeAttribute("repVendedor");
			//session.removeAttribute("docs");
			session.removeAttribute("representante_comprador");
			session.removeAttribute("refMb");
			session.removeAttribute("qualidadeRequerente");
			
			Operacoes op = new Operacoes();
			try{
				pedido = op.obtemDetalhePedido(numPedido, "", "", "");
				
			}catch(Exception e){
				logger.error(e.getMessage(),e);
				bErro = true;
			}			
			if(bErro || pedido.getNumPedido().equals("")) {
				return ErrorPageCommand.execute(request,response);
			
			} else {
				
				session.setAttribute("pedido", pedido);
				List<VoIntervenientes> intervenientes = pedido.getPedidoToIntervenientes();
				
				VoRefMbPedido refMb = pedido.getPedidoToRefMb();
				if(refMb == null) {
					refMb = new VoRefMbPedido();
				}				
				session.setAttribute("refMb", refMb);
				
				Iterator<VoIntervenientes> it = intervenientes.iterator();
				
				while(it.hasNext()) {
					VoIntervenientes i = it.next();
					
					if(i.getQualidade().equals("C")) {
						session.setAttribute("comprador", i);						
					} else if(i.getQualidade().equals("V")) {
						session.setAttribute("vendedor", i);
					} else if(i.getQualidade().equals("RC")) {
						session.setAttribute("repComprador", i);
					} else if(i.getQualidade().equals("RV")) {
						session.setAttribute("repVendedor", i);
					}								
				}				
				
				String listaDocumentos = "";
				for(int i=0; docs != null && i < docs.size(); i++){
				        listaDocumentos += "<tr>" +
	                                        "<td><a href=\"CertificadosController?action=download&tipo=file&id="+i+"&VO=1\">"+docs.get(i).getNome()+"</a></td>" +
	                                        "</tr>";
				}
				request.setAttribute("listaDocumentos", listaDocumentos);
				session.removeAttribute("docs");
				
			}
		}
		
		return page;	
	}
	
	/*
	 *	Voltar para página anterior
	 */
	public static String executeBack(HttpServletRequest request, HttpServletResponse response) {
		
		String destino=(request.getParameter("destino")==null)?"":(String)request.getParameter("destino");
		
		String page = ErrorPageCommand.execute(request,response);
		
		if(destino.equals("1")){
			page = execute(request, response);
		} else if(destino.equals("2")){
			page = execute2(request, response);
		} else if(destino.equals("3")){
			page = execute3(request, response);
		}
				
		return page;
	}
	
	private static String getOptions(String codeType, String currCode, String currValue, Boolean emptyOption, boolean semRevendedor){
		String resultado = "";
		String selected = "";
		Codigos codigos = new Codigos();

		try{
			ResultSet rs = null;
			if(semRevendedor){
				rs = codigos.obtemCodigosApreensao();			
			}else{
				rs = codigos.obtemCodigos(codeType, semRevendedor);
			}
			if(emptyOption) resultado = "<option value=''>--escolha--</option>";
			while(rs.next()) {
				selected=(rs.getString(1).equals(currCode) || rs.getString(2).equals(currValue))?"selected":"";
				resultado = resultado + "<option " + selected + " value='" + rs.getString(1) + "'>" + rs.getString(2) + "</option>";
			}
			rs.close();
			codigos.closeConnection();
		}catch(Exception e){
			logger.error(e.getMessage(), e);
			bErro = true;
		};
		return resultado;
	}
	
	public static String getDocumentos(ArrayList<VoDocumentos> docs, boolean remover){
		String resultado = "";
		if(docs.size()>0){
			for(int i=0;docs!=null && i<docs.size();i++){
				VoDocumentos doc = new VoDocumentos();
				doc = (VoDocumentos)docs.get(i);
				resultado += "<tr>" +
							"<td><a href='CertificadosController?action=download&tipo=file&id="+i+"&VO=1'>"+doc.getNome()+"</a></td>"; 
				if(remover){
					resultado += "<td class=\"text_center\"><a href='CertificadosController?action=removedoc&id="+i+"&transitorio=S'><img src='../includes/images/remove.gif' alt='remover' /></a></td>";
				}
				resultado += "</tr>";
			}
		}
		return resultado;
	}
	
	public static String getDocumentos(ArrayList<VoDocumentos> docs, boolean remover, String timestamp){
        String resultado = "";
        if(docs.size()>0){
            for(int i=0;docs!=null && i<docs.size();i++){
                VoDocumentos doc = new VoDocumentos();
                doc = (VoDocumentos)docs.get(i);
                resultado += "<tr>" +
                                "<td><a href='CertificadosController?action=download&tipo=file&id="+i+"&VO=1'>"+doc.getNome()+"</a></td>"; 
                if(remover){
                    resultado += "<td class=\"text_center\"><a href='CertificadosController?action=removedoc&id="+i+"&transitorio=S&requestTimestamp="+timestamp+"'><img src='../includes/images/remove.gif' alt='remover' /></a></td>";
                }
                resultado += "</tr>";
            }
        }
        return resultado;
	}
}
