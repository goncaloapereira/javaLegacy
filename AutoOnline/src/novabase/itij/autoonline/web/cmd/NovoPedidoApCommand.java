package novabase.itij.autoonline.web.cmd;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import novabase.itij.autoonline.Apr;
import novabase.itij.autoonline.Utils;
import novabase.itij.autoonline.bean.NifUser;
import novabase.itij.autoonline.business.BusinessDocuments;
import novabase.itij.autoonline.business.BusinessPedidos;
import novabase.itij.autoonline.data.VoIntervenientes;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import novabase.itij.autoonline.web.CertificadosController;

import org.apache.log4j.Logger;

import application.properties.Constants;
import autoonline.certificado.Certificado;
import autoonline.codigos.Codigos;
import autoonline.validacoesexternas.OperacoesExt;

public class NovoPedidoApCommand {

	private static Logger logger = Logger.getLogger(NovoPedidoApCommand.class);
		
	private static boolean bErro = false;
	
	public static String execute(HttpServletRequest request, HttpServletResponse response) {
		
		HttpSession session = request.getSession();

		Certificado certificado = (Certificado)session.getAttribute("certificado");
		NifUser nifUser = (NifUser) session.getAttribute("NifUser");
		
		String area = "/Certificados";
		if(nifUser!=null){
			area = "/Contribuintes";
		} else if(certificado == null) {
			return ErrorPageCommand.execute(request,response);
		}
		
		String page = area+"/apreensaoPasso1.jsp";
		bErro = false;
				
		VoPedidosRegisto pedido = (session.getAttribute("pedido")==null)?new VoPedidosRegisto():(VoPedidosRegisto)session.getAttribute("pedido");
		VoIntervenientes proprietario = (session.getAttribute("proprietario")==null)?new VoIntervenientes():(VoIntervenientes)session.getAttribute("proprietario");
		VoIntervenientes representante = (session.getAttribute("representante")==null)?new VoIntervenientes():(VoIntervenientes)session.getAttribute("representante");
		
		// cria ou vai buscar o timestamp
		String timestamp = "";
		if (request.getParameter("requestTimestamp") == null) {
	        if (pedido.getMatricula() != null && request.getParameter("apreensaoPasso") == null) {
	                request.setAttribute("razao", "timestamp");
	                return ErrorPageCommand.execute(request,response);
	        }
	        timestamp = Long.toString(new Date().getTime());
	        request.setAttribute("requestTimestamp", timestamp);
	        session.setAttribute("sessionTimestamp", timestamp);
	    }else{
	        timestamp = (String) request.getParameter("requestTimestamp");
	    }

		// testa se o timestamp em sessão coincide com o timestamp passado por request
		if (session.getAttribute("sessionTimestamp") != null && !timestamp.equals(session.getAttribute("sessionTimestamp"))) {
	        request.setAttribute("razao", "timestamp");
	        return ErrorPageCommand.execute(request,response);
		}
		
		String mensagemErro="";
		String representanteValue="N";
		if((certificado != null && !("C").equals(certificado.getTipo())) || (representante.getNome() !=null && !representante.getNome().equals(""))){
			representanteValue="Y";
		}
		String optionsP = getOptions("DO",proprietario.getOutroDocId()==null?"":proprietario.getOutroDocId().toString(),"",true, true);
		String optionsR = getOptions("DO",representante.getOutroDocId()==null?"":representante.getOutroDocId().toString(),"",true, false);
		
		if(nifUser!=null){
			proprietario.setNome(nifUser.getUserName());
			proprietario.setNif(nifUser.getNif());
		}
		
		
		String apreensaoPasso = (request.getParameter("apreensaoPasso")==null)?"":(String)request.getParameter("apreensaoPasso");;
		if(!apreensaoPasso.equals("")){
		
			representanteValue = request.getParameter("representadoPValue");
				
			//Dados do Pedido
			pedido.setTipoVeiculo(request.getParameter("tipo"));
			pedido.setMatricula(request.getParameter("matricula").toUpperCase());
			pedido.setDocumentoArquivado(0);
			
			if(certificado!=null){				
				//Certificados
				if(request.getParameter("nome_proprietario")==null){
					proprietario.setNome(certificado.getNomeUtilizador());
					if(certificado.getNif().startsWith("1") || certificado.getNif().startsWith("2")){	//empresarios em nome individual
						proprietario.setDocId(request.getParameter("tipo_documentoP")==null?-1:Integer.valueOf(request.getParameter("tipo_documentoP")));
						proprietario.setNumDocId(request.getParameter("num_identificacaoP"));
					}else if(certificado.getTipo().equals("R")){
						proprietario.setNome(certificado.getNomeEmpresa());
						proprietario.setDocId(1);
						proprietario.setNumDocId(certificado.getNif());
					}else{
						proprietario.setDocId(0);
						proprietario.setNumDocId(certificado.getDocumentoUtilizador());
					}
				}else{	
					proprietario.setNome(request.getParameter("nome_proprietario"));
					proprietario.setDocId(request.getParameter("tipo_documentoP")==null?-1:Integer.valueOf(request.getParameter("tipo_documentoP")));
					proprietario.setNumDocId(Apr.emptyToNull(request.getParameter("num_identificacaoP")));				
				}
				if(request.getParameter("outroP")!=null && !request.getParameter("outroP").equals("")){
					proprietario.setOutroDocId(Integer.valueOf(request.getParameter("outroP")));
				}
				if(request.getParameter("data_emissaoP")!=null && !request.getParameter("data_emissaoP").equals("")){
					proprietario.setDataEmissao(request.getParameter("data_emissaoP"));
				}
				proprietario.setEntidadeEmitente(Apr.emptyToNull(request.getParameter("entidade_emitenteP")));
				if(request.getParameter("nif")==null){
					proprietario.setNif(certificado.getNif());
				}else{
					proprietario.setNif(Apr.emptyToNull(request.getParameter("nif")));
				}
				proprietario.setMorada(Apr.emptyToNull(request.getParameter("moradaP")));
				proprietario.setCodigoPostal4(Apr.emptyToNull(request.getParameter("cp4P")));
				proprietario.setCodigoPostal3(Apr.emptyToNull(request.getParameter("cp3P")));
				proprietario.setLocalidade(Apr.emptyToNull(request.getParameter("localidadeP")));
				proprietario.setEmail(Apr.emptyToNull(request.getParameter("emailP")));
							
				//Dados do representante
				if(("Y").equals(representanteValue)){
					representante.setNome(certificado.getNomeUtilizador());
					if(("C").equals(certificado.getTipo())){
						representante.setDocId(0);
					}else if(("R").equals(certificado.getTipo())){
						representante.setDocId(3);
						representante.setOutroDocId(3);
					}else{
						representante.setDocId(1);
					}
					
					representante.setNumDocId(certificado.getDocumentoUtilizador());
					if(request.getParameter("data_emissaoRP")!=null && !request.getParameter("data_emissaoRP").equals("")){
						representante.setDataEmissao(request.getParameter("data_emissaoRP"));
					}
					representante.setEntidadeEmitente(Apr.emptyToNull(request.getParameter("entidade_emitenteRP")));
					representante.setEmail(Apr.emptyToNull(request.getParameter("emailR")));
				}
			
			} else {				
				//Contribuintes
				proprietario.setDocId(request.getParameter("tipo_documentoP")==null?-1:Integer.valueOf(request.getParameter("tipo_documentoP")));
				if(request.getParameter("num_identificacaoP")!=null)
					proprietario.setNumDocId(request.getParameter("num_identificacaoP"));				
				if(request.getParameter("outroP")!=null && !request.getParameter("outroP").equals(""))
					proprietario.setOutroDocId(Integer.valueOf(request.getParameter("outroP")));
				if(request.getParameter("data_emissaoP")!=null && !request.getParameter("data_emissaoP").equals("")){
					proprietario.setDataEmissao(request.getParameter("data_emissaoP"));
				}
				proprietario.setEntidadeEmitente(Apr.emptyToNull(request.getParameter("entidade_emitenteP")));
				proprietario.setMorada(Apr.emptyToNull(request.getParameter("moradaP")));
				proprietario.setCodigoPostal4(Apr.emptyToNull(request.getParameter("cp4P")));
				proprietario.setCodigoPostal3(Apr.emptyToNull(request.getParameter("cp3P")));
				proprietario.setLocalidade(Apr.emptyToNull(request.getParameter("localidadeP")));
				proprietario.setEmail(Apr.emptyToNull(request.getParameter("emailP")));			
			}
						
			//valida matricula
			mensagemErro = Utils.validaMatriculaObtemImposto(pedido, Constants.ACTO_PEDIDO_CERTIDAO, Constants.REVENDEDOR_NENHUM, false);
						
			if(pedido.getAttPath().equals("")){
				BusinessDocuments pedOp = new BusinessDocuments();
				try {
					pedido.setAttPath(pedOp.getAttPath());
				} catch (Exception e) {
					logger.error(e.getMessage(),e);
					bErro = true;
				}				
			}
			
			//valida codigo postal
			if(mensagemErro.equals("")){
				OperacoesExt opExt = new OperacoesExt();
				try{
					if(!opExt.validaCodigoPostal(proprietario.getCodigoPostal4(), proprietario.getCodigoPostal3()))
						mensagemErro = "error.message33";
				}catch(Exception e){
					logger.error(e.getMessage(),e);
					bErro = true;
				}				
				
				if(mensagemErro.equals("")){
					
					String qualidade = "Particular";
					if(certificado!=null){
						qualidade = certificado.getTipoApr();
					}
						
				mensagemErro = Utils.validaProprietario(pedido.getMatricula(),proprietario, qualidade);
				}
			}
			
			if(bErro) {
				return ErrorPageCommand.execute(request,response);
			} else if(mensagemErro.equals("")){
				page = area+"/apreensaoPasso3.jsp";
			}
			
		}
		
		session.setAttribute("pedido",pedido);
		session.setAttribute("proprietario",proprietario);
		session.setAttribute("representante",representante);
		request.setAttribute("representanteValue", representanteValue);
		request.setAttribute("mensagemErro", mensagemErro);
		request.setAttribute("optionsP",optionsP);
		request.setAttribute("optionsR",optionsR);
		
		
		return page;
	}
	
	public static String execute4(HttpServletRequest request, HttpServletResponse response) {
		
		HttpSession session = request.getSession();
		
		// testa se o timestamp em sessão coincide com o timestamp passado por request
		String timestamp = Apr.nullToEmpty(request.getParameter("requestTimestamp"));
		if (session.getAttribute("sessionTimestamp") != null && !timestamp.equals(session.getAttribute("sessionTimestamp"))) {
	        request.setAttribute("razao", "timestamp");
	        return ErrorPageCommand.execute(request,response);
		}
		
		Certificado certificado = (Certificado)session.getAttribute("certificado");
		NifUser nifUser = (NifUser) session.getAttribute("NifUser");
		
		String area = "/Certificados";
		if(nifUser!=null){
			area = "/Contribuintes";
		}
		
		String DbId = "";
		if(nifUser!=null){
			DbId = nifUser.getDbID();
		
		} else {
			DbId = certificado.getDbID();
		}
		
		String page = area+"/apreensaoPasso4.jsp";
		bErro = false;
		
		VoPedidosRegisto pedido = (session.getAttribute("pedido")==null)?new VoPedidosRegisto():(VoPedidosRegisto)session.getAttribute("pedido");
		VoIntervenientes proprietario = (session.getAttribute("proprietario")==null)?new VoIntervenientes():(VoIntervenientes)session.getAttribute("proprietario");
		VoIntervenientes representante = (session.getAttribute("representante")==null)?new VoIntervenientes():(VoIntervenientes)session.getAttribute("representante");
		
		if(pedido.getNumPedido() != null) 
		{
			// O pedido já está inserido e o utilizador clicou em refresh			
			request.setAttribute("numPedido", pedido.getNumPedido());
			PedidoDetalheCommand.execute(request, response);			
			
			return page;
		}
				
		pedido.setTipoPedido(Constants.TIPO_APREENSAO);
		
		pedido.setEstado(Constants.REQUERIDO);
		proprietario.setQualidade(Constants.INTERV_PROPRIETARIO);
		
		List<VoIntervenientes> intervs = new ArrayList<VoIntervenientes>();
		intervs.add(proprietario);
		if(representante.getNome() == null){
			proprietario.setIdCertificado(Integer.valueOf(DbId));
		} else {
			representante.setIdCertificado(Integer.valueOf(DbId));
			representante.setQualidade(Constants.INTERV_REPPROPRIETARIO);
			intervs.add(representante);
		}
		
		BusinessPedidos pedidoop = new BusinessPedidos(DbId);
		try{
			pedidoop.inserePedidoApreensao(pedido, intervs);
		}catch(Exception e){
			logger.error(e.getMessage(),e);
			bErro = true;
		}	
		if(bErro){
			request.setAttribute("razao", "insereBD");
			return ErrorPageCommand.execute(request,response);
		}
		
		return page;
	}
	
	public static String executeRecusa(HttpServletRequest request, HttpServletResponse response) {
		
		HttpSession session = request.getSession();
		
		Certificado certificado = (Certificado)session.getAttribute("certificado");
		NifUser nifUser = (NifUser) session.getAttribute("NifUser");
		
		String area = "/Certificados";
		if(nifUser!=null){
			area = "/Contribuintes";
		}
		String page = area+"/ServicosOnline.jsp";
		bErro = false;

		VoPedidosRegisto pedidoApreensao = (VoPedidosRegisto)session.getAttribute("pedido");
		VoIntervenientes proprietario = (VoIntervenientes)session.getAttribute("proprietario");
		VoIntervenientes representante = (VoIntervenientes)session.getAttribute("representante");
		
		// testa se o timestamp em sessão coincide com o timestamp passado por request
		String timestamp = Apr.nullToEmpty(request.getParameter("requestTimestamp"));
		if (session.getAttribute("sessionTimestamp") != null && !timestamp.equals(session.getAttribute("sessionTimestamp"))) {
	        CertificadosController.removeSessions(request, response);
	        return page;
		}
		
		String DbId = "";
		if(nifUser!=null){
			DbId = nifUser.getDbID();		
		} else {
			DbId = certificado.getDbID();
		}
			
		pedidoApreensao.setTipoPedido(Constants.TIPO_APREENSAO);
		pedidoApreensao.setEstado(Constants.RECUSADO);
		proprietario.setQualidade(Constants.INTERV_PROPRIETARIO);
		
		List<VoIntervenientes> intervs = new ArrayList<VoIntervenientes>();
		intervs.add(proprietario);
		if(representante.getNome() == null){
			proprietario.setIdCertificado(Integer.valueOf(DbId));
		} else {
			representante.setQualidade(Constants.INTERV_REPPROPRIETARIO);
			intervs.add(representante);
		}
		
		BusinessPedidos pedidoop = new BusinessPedidos(DbId);
		try{
			pedidoop.inserePedidoApreensao(pedidoApreensao, intervs);
		}catch(Exception e){
			logger.error(e.getMessage(),e);
			bErro = true;
		}
		if(bErro){
			return ErrorPageCommand.execute(request,response);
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
}

