package novabase.itij.autoonline.web.cmd;

import application.properties.Constants;
import autoonline.certificado.Certificado;
import autoonline.codigos.Codigos;
import autoonline.exception.AutoOnlineException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Collection;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import novabase.itij.autoonline.Apr;
import novabase.itij.autoonline.bean.Validacoes;
import novabase.itij.autoonline.bean.Validacoes.Sujeitos;
import novabase.itij.autoonline.data.VoIntervenientes;
import novabase.itij.autoonline.dwr.Remote;
import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;

public class RegistoPedido2Command {

	private final static Logger logger = Logger.getLogger(RegistoPedido2Command.class);
	
	public static String execute(HttpServletRequest request, HttpServletResponse response) {
		
		String page = "/Certificados/registoPedido2.jsp";
		
		HttpSession session = request.getSession();
		
		// testa se o timestamp em sessão coincide com o timestamp passado por request
		String timestamp = Apr.nullToEmpty(request.getParameter("requestTimestamp"));
		if (session.getAttribute("sessionTimestamp") != null && !timestamp.equals(session.getAttribute("sessionTimestamp"))) {
                    request.setAttribute("razao", "timestamp");
                    return ErrorPageCommand.execute(request,response);
		}
		
		String mensagemErro="";
		ArrayList<String> errors = new ArrayList<String>();
		boolean next = false;		
		Certificado certificado = (Certificado)session.getAttribute("certificado");
		
		VoIntervenientes intervSujA = (session.getAttribute("intervSujA")==null)?new VoIntervenientes():(VoIntervenientes)session.getAttribute("intervSujA");
		VoIntervenientes intervSujP = (session.getAttribute("intervSujP")==null)?new VoIntervenientes():(VoIntervenientes)session.getAttribute("intervSujP");
		VoIntervenientes intervSujL = (session.getAttribute("intervSujL")==null)?new VoIntervenientes():(VoIntervenientes)session.getAttribute("intervSujL");
		VoIntervenientes intervSujU = (session.getAttribute("intervSujU")==null)?new VoIntervenientes():(VoIntervenientes)session.getAttribute("intervSujU");                             
		
		Validacoes validacoes = (session.getAttribute("validacoes")==null)?new Validacoes():(Validacoes)session.getAttribute("validacoes");
					
		String continuar = (request.getParameter("continuar")==null)?"":(String)request.getParameter("continuar");
		if(continuar.equals("3")){
			
			preencheRequests(intervSujA, intervSujP, intervSujL, intervSujU, validacoes, request, response, certificado);
			
			preencheCamposDisabled(intervSujA, intervSujP, intervSujL, validacoes, certificado, request);
			
			errors = validacaoFinal(intervSujA, intervSujP, intervSujL, intervSujU, validacoes, certificado);
			
			if(errors.size()==0){
				next = true;
				
			} else {
				mensagemErro = errors.get(errors.size()-1);		
			}
		}
		
		String optionsA = getOptions("DO",intervSujA.getOutroDocId()==null?"":intervSujA.getOutroDocId().toString(),"",true, true);
		String optionsP = getOptions("DO",intervSujP.getOutroDocId()==null?"":intervSujP.getOutroDocId().toString(),"",true, true);
		String optionsL = getOptions("DO",intervSujL.getOutroDocId()==null?"":intervSujL.getOutroDocId().toString(),"",true, true);
		String optionsU = getOptions("DO",intervSujU.getOutroDocId()==null?"":intervSujU.getOutroDocId().toString(),"",true, true);
				
		session.setAttribute("intervSujA",intervSujA);
		session.setAttribute("intervSujP",intervSujP);
		session.setAttribute("intervSujL",intervSujL);
		session.setAttribute("intervSujU",intervSujU);
		session.setAttribute("validacoes",validacoes);
		request.setAttribute("mensagemErro", mensagemErro);
		request.setAttribute("errors", errors);
		request.setAttribute("optionsA",optionsA);
		request.setAttribute("optionsP",optionsP);
		request.setAttribute("optionsL",optionsL);	
		request.setAttribute("optionsU",optionsU);
				
		if(next){ 
			return RegistoPedido3Command.execute(request, response);
		} else {
			return page;
		}
	}
	
	private static void preencheRequests(VoIntervenientes intervSujA, VoIntervenientes intervSujP, VoIntervenientes intervSujL, VoIntervenientes intervSujU, Validacoes validacoes, HttpServletRequest request, HttpServletResponse response, Certificado certificado){
		
		//preenche Sujeito Activo
		intervSujA.setNome(Apr.emptyToNull(request.getParameter("nome_sujA")));
		intervSujA.setNif(Apr.emptyToNull(request.getParameter("nif_sujA")));
		intervSujA.setMaiorMenor(request.getParameter("sujeitomenor_sujA"));
		intervSujA.setMorada(Apr.emptyToNull(request.getParameter("morada_sujA")));
		intervSujA.setCodigoPostal4(Apr.emptyToNull(request.getParameter("codpostal4_sujA")));
		intervSujA.setCodigoPostal3(Apr.emptyToNull(request.getParameter("codpostal3_sujA")));
		intervSujA.setLocalidade(Apr.emptyToNull(request.getParameter("localidade_sujA")));
		intervSujA.setNumDocId(validacoes.isTransferenciaPropriedadeEspecial() && !Constants.TIPO_CERT_REVENDEDOR.equals(certificado.getTipo()) && StringUtils.isEmpty(request.getParameter("numid_sujA")) ? "000000000" : Apr.emptyToNull(request.getParameter("numid_sujA")));
		intervSujA.setDocId(validacoes.isTransferenciaPropriedadeEspecial() &&  !Constants.TIPO_CERT_REVENDEDOR.equals(certificado.getTipo()) && StringUtils.isEmpty(request.getParameter("tipoid_sujA")) ? 3 :((request.getParameter("tipoid_sujA")==null)?-1:Integer.valueOf(request.getParameter("tipoid_sujA"))));
		if(request.getParameter("outroid_sujA")!=null && !request.getParameter("outroid_sujA").equals("")){
			intervSujA.setOutroDocId(Integer.valueOf(request.getParameter("outroid_sujA")));
		} else {
			intervSujA.setOutroDocId(null);
		}
		
                             intervSujA.setNumCertidao(null);
		if(request.getParameter("certidao1_sujA")!=null && !(request.getParameter("certidao1_sujA").equals("")) && 
				request.getParameter("certidao2_sujA")!=null && !(request.getParameter("certidao2_sujA").equals("")) &&
						request.getParameter("certidao3_sujA")!=null && !(request.getParameter("certidao3_sujA").equals(""))){
			
			intervSujA.setNumCertidao(request.getParameter("certidao1_sujA")+"-"+request.getParameter("certidao2_sujA")+"-"+request.getParameter("certidao3_sujA"));
			
		}

		intervSujA.setEmail(Apr.emptyToNull(request.getParameter("email_sujA")));
		intervSujA.setTelefone(Apr.emptyToNull(request.getParameter("telemovel_sujA")));
				
		//preenche Sujeito Passivo		
		intervSujP.setNome(Apr.emptyToNull(request.getParameter("nome_sujP")));
		intervSujP.setNif(Apr.emptyToNull(request.getParameter("nif_sujP")));
		intervSujP.setMaiorMenor(request.getParameter("sujeitomenor_sujP"));
		intervSujP.setMorada(Apr.emptyToNull(request.getParameter("morada_sujP")));
		intervSujP.setCodigoPostal4(Apr.emptyToNull(request.getParameter("codpostal4_sujP")));
		intervSujP.setCodigoPostal3(Apr.emptyToNull(request.getParameter("codpostal3_sujP")));
		intervSujP.setLocalidade(Apr.emptyToNull(request.getParameter("localidade_sujP")));
		intervSujP.setNumDocId(Apr.emptyToNull(request.getParameter("numid_sujP")));
		intervSujP.setDocId((request.getParameter("tipoid_sujP")==null)?-1:Integer.valueOf(request.getParameter("tipoid_sujP")));
		if(request.getParameter("outroid_sujP")!=null && !request.getParameter("outroid_sujP").equals("")){
			intervSujP.setOutroDocId(Integer.valueOf(request.getParameter("outroid_sujP")));
		} else {
			intervSujP.setOutroDocId(null);
		}         
                
                intervSujP.setNumCertidao(null);
		if(request.getParameter("certidao1_sujP")!=null && !(request.getParameter("certidao1_sujP").equals("")) && 
				request.getParameter("certidao2_sujP")!=null && !(request.getParameter("certidao2_sujP").equals("")) &&
						request.getParameter("certidao3_sujP")!=null && !(request.getParameter("certidao3_sujP").equals(""))){
			intervSujP.setNumCertidao(request.getParameter("certidao1_sujP")+"-"+request.getParameter("certidao2_sujP")+"-"+request.getParameter("certidao3_sujP"));
		}
		
		intervSujP.setEmail(Apr.emptyToNull(request.getParameter("email_sujP")));
		intervSujP.setTelefone(Apr.emptyToNull(request.getParameter("telemovel_sujP")));
				
		//preenche Locatario		
		intervSujL.setNome(Apr.emptyToNull(request.getParameter("nome_sujL")));
		intervSujL.setNif(Apr.emptyToNull(request.getParameter("nif_sujL")));
		intervSujL.setMaiorMenor(request.getParameter("sujeitomenor_sujL"));
		intervSujL.setMorada(Apr.emptyToNull(request.getParameter("morada_sujL")));
		intervSujL.setCodigoPostal4(Apr.emptyToNull(request.getParameter("codpostal4_sujL")));
		intervSujL.setCodigoPostal3(Apr.emptyToNull(request.getParameter("codpostal3_sujL")));
		intervSujL.setLocalidade(Apr.emptyToNull(request.getParameter("localidade_sujL")));
		intervSujL.setNumDocId(Apr.emptyToNull(request.getParameter("numid_sujL")));
		intervSujL.setDocId((request.getParameter("tipoid_sujL")==null)?-1:Integer.valueOf(request.getParameter("tipoid_sujL")));
		if(request.getParameter("outroid_sujL")!=null && !request.getParameter("outroid_sujL").equals("")){
			intervSujL.setOutroDocId(Integer.valueOf(request.getParameter("outroid_sujL")));
		}else {
			intervSujL.setOutroDocId(null);
		}
		
                intervSujL.setNumCertidao(null);
                if(request.getParameter("certidao1_sujL")!=null && !(request.getParameter("certidao1_sujL").equals("")) && 
				request.getParameter("certidao2_sujL")!=null && !(request.getParameter("certidao2_sujL").equals("")) &&
						request.getParameter("certidao3_sujL")!=null && !(request.getParameter("certidao3_sujL").equals(""))){
			intervSujL.setNumCertidao(request.getParameter("certidao1_sujL")+"-"+request.getParameter("certidao2_sujL")+"-"+request.getParameter("certidao3_sujL"));
		} 
		intervSujL.setEmail(Apr.emptyToNull(request.getParameter("email_sujL")));
		intervSujL.setTelefone(Apr.emptyToNull(request.getParameter("telemovel_sujL")));
				
		//preenche Utilizador                               
		validacoes.setSujU(false);intervSujU.setRemover(false);
                             if(request.getParameter("checkSujU")==null && !validacoes.isSujUDisabled()){
			validacoes.setSujU(true);
			intervSujU.setNome(Apr.emptyToNull(request.getParameter("nome_sujU")));
			intervSujU.setNif(Apr.emptyToNull(request.getParameter("nif_sujU")));
			intervSujU.setMaiorMenor(request.getParameter("sujeitomenor_sujU"));
			intervSujU.setMorada(Apr.emptyToNull(request.getParameter("morada_sujU")));
			intervSujU.setCodigoPostal4(Apr.emptyToNull(request.getParameter("codpostal4_sujU")));
			intervSujU.setCodigoPostal3(Apr.emptyToNull(request.getParameter("codpostal3_sujU")));
			intervSujU.setLocalidade(Apr.emptyToNull(request.getParameter("localidade_sujU")));
			intervSujU.setNumDocId(Apr.emptyToNull(request.getParameter("numid_sujU")));
			intervSujU.setDocId((request.getParameter("tipoid_sujU")==null)?-1:Integer.valueOf(request.getParameter("tipoid_sujU")));
			if(request.getParameter("outroid_sujU")!=null && !request.getParameter("outroid_sujU").equals("")){
				intervSujU.setOutroDocId(Integer.valueOf(request.getParameter("outroid_sujU")));
			} else {
				intervSujU.setOutroDocId(null);
			}                                           
		}else{
                                    intervSujU.setRemover(true);
                             }		
	}
	
	private static void preencheCamposDisabled(VoIntervenientes intervSujA, VoIntervenientes intervSujP, VoIntervenientes intervSujL, Validacoes validacoes, Certificado certificado, HttpServletRequest request){
		
		//Checkbox do Utilizador
		if(request.getParameter("checkSujU")!=null){
			validacoes.setUtilizador(false);
		} else {
			validacoes.setUtilizador(true);
		}
		
		//Certificado de cidadao
		if(Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())) {                 
                    if((validacoes.isCompravenda() && validacoes.isLocacao()) || validacoes.isTransmissaoLocador()){
			intervSujL.setNome(certificado.getNomeUtilizador());
			intervSujL.setNumDocId(certificado.getDocumentoUtilizador());
			intervSujL.setDocId(Constants.DOC_BI);
                    }else if(validacoes.isTransferenciaPropriedadeEspecial() || validacoes.isTransferenciaPropriedadeALD()){
                        intervSujP.setNome(certificado.getNomeUtilizador());
                        intervSujP.setNumDocId(certificado.getDocumentoUtilizador());
                        intervSujP.setDocId(Constants.DOC_BI);			
                    } else {
                        intervSujA.setNome(certificado.getNomeUtilizador());
			intervSujA.setNumDocId(certificado.getDocumentoUtilizador());
			intervSujA.setDocId(Constants.DOC_BI);
                    }			
		}
		
		//Certificado de Revendedor
		if(Constants.TIPO_CERT_REVENDEDOR.equals(certificado.getTipo())){
			
			// Fase IV	
			if(validacoes.isRepA() && validacoes.isRepAcert()){
				
				intervSujA.setNome(certificado.getNomeEmpresa());
				if(!(certificado.getNif().startsWith("1")) && !(certificado.getNif().startsWith("2"))){ //revendedores em nome de empresas
					intervSujA.setDocId(Constants.DOC_PC);
					intervSujA.setNumDocId(certificado.getNif());
					intervSujA.setOutroDocId(null);					
				}
				intervSujA.setNif(certificado.getNif());			
			}
			
			if(validacoes.isRepP() && validacoes.isRepPcert()){
				
				intervSujP.setNome(certificado.getNomeEmpresa());
				if(!(certificado.getNif().startsWith("1")) && !(certificado.getNif().startsWith("2"))){ //revendedores em nome de empresas
					intervSujP.setDocId(Constants.DOC_PC);
					intervSujP.setNumDocId(certificado.getNif());
					intervSujP.setOutroDocId(null);
				}
				intervSujP.setNif(certificado.getNif());		
			}
			
			if(validacoes.isRepL() && validacoes.isRepLcert()){
				
				intervSujL.setNome(certificado.getNomeEmpresa());
				if(!(certificado.getNif().startsWith("1")) && !(certificado.getNif().startsWith("2"))){ //revendedores em nome de empresas
					intervSujL.setDocId(Constants.DOC_PC);
					intervSujL.setNumDocId(certificado.getNif());
					intervSujL.setOutroDocId(null);
				}
				intervSujL.setNif(certificado.getNif());
			}		
		}		
	}
	
	private static ArrayList<String> validacaoFinal(VoIntervenientes intervSujA, VoIntervenientes intervSujP, VoIntervenientes intervSujL, VoIntervenientes intervSujU, Validacoes validacoes, Certificado certificado){
		
		ArrayList<String> errors = new ArrayList<String>();
		
		//Sujeito Activo
		if(validacoes.isSujA()){
			errors = camposObrigatorios(intervSujA, validacoes.isRepA(), validacoes, certificado, Sujeitos.ATIVO);
			if (validacoes.isRepA()) {
				errors.addAll(validaCodigoPostalRepresentante(intervSujA, certificado));
			}
			if(errors.size()>0){
				errors.add("error.message12");
				return errors;			
			}
		}		
		//Sujeito Passivo
		if(validacoes.isSujP()){
			errors = camposObrigatorios(intervSujP, validacoes.isRepP(), validacoes, certificado,Sujeitos.PASSIVO);
			if (validacoes.isRepP()) {
				errors.addAll(validaCodigoPostalRepresentante(intervSujP, certificado));
			}
			if(errors.size()>0){
				errors.add("error.message13");
				return errors;			
			}
		}		
		//Locatário
		if(validacoes.isSujL()){
			errors = camposObrigatorios(intervSujL, validacoes.isRepL(), validacoes, certificado,Sujeitos.LOCATARIO);
			if (validacoes.isRepL()) {
				errors.addAll(validaCodigoPostalRepresentante(intervSujL, certificado));
			}
			if(errors.size()>0){
				errors.add("error.message14");
				return errors;			
			}
		}		
		//Utilizador
		if(validacoes.isUtilizador()){
			errors = camposObrigatorios(intervSujU, true, validacoes, certificado,Sujeitos.UTILIZADOR);
			if(errors.size()>0){
				errors.add("error.message15");
				return errors;			
			}			
		}
		
		//Certidoes online
		if((intervSujA.getNumCertidao()!=null && intervSujA.getDocId()!=Constants.DOC_PC) || (intervSujP.getNumCertidao()!=null && intervSujP.getDocId()!=Constants.DOC_PC) ||
				(intervSujL.getNumCertidao()!=null && intervSujL.getDocId()!=Constants.DOC_PC)){
			
			errors.add("error.message74");
			return errors;
		}	
		
		return errors;
	}
	
	private static Collection<? extends String> validaCodigoPostalRepresentante(
			VoIntervenientes interventiente, Certificado certificado) {
		Collection<String> errorList = new ArrayList<String>();
		if (certificado.getCodigoPostal4() != null && certificado.getCodigoPostal3() != null 
				&& (!certificado.getCodigoPostal4().equals(interventiente.getCodigoPostal4())
				|| !certificado.getCodigoPostal3().equals(interventiente.getCodigoPostal3()))) {
			try {
				new Remote().getLocalidade(interventiente.getCodigoPostal4(), interventiente.getCodigoPostal3());
			} catch (AutoOnlineException e) {
				errorList.add(e.getMessage());
			}
		}
		return errorList;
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
	
	private static ArrayList<String> camposObrigatorios(VoIntervenientes sujeito, boolean representante, Validacoes validacoes, Certificado certificado, Sujeitos sujeitos){

		final ArrayList<String> campos = new ArrayList<String>();
                
                final boolean isRevendedor = Constants.TIPO_CERT_REVENDEDOR.equals(certificado.getTipo());
                final boolean isCidadao = Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo());
		
		if (sujeito.getNome() == null) {
                    campos.add("error.field9");
                }
                if (validacoes.isTransferenciaPropriedadeEspecial() && isRevendedor
                    ? sujeito.getNif() == null : (!validacoes.isTransferenciaPropriedadeEspecial() || sujeitos != Sujeitos.ATIVO) && sujeito.getNif() == null) {
                    campos.add("error.field13");
                }
                if (sujeito.getMorada() == null) {
                    campos.add("error.field14");
                }
		if(sujeito.getCodigoPostal4()==null || sujeito.getCodigoPostal3()==null){
			campos.add("error.field15");
		}
		if(sujeito.getLocalidade()==null){
			campos.add("error.field16");
		}
		if(validacoes.isTransferenciaPropriedadeEspecial() && isRevendedor 
                        ? sujeito.getNumDocId()==null : (!validacoes.isTransferenciaPropriedadeEspecial() || sujeitos != Sujeitos.ATIVO) && sujeito.getNumDocId()==null ){
			campos.add("error.field10");
		}
		if(validacoes.isTransferenciaPropriedadeEspecial() && isRevendedor 
                                    ?sujeito.getDocId()==-1 || (sujeito.getDocId()==Constants.DOC_OUTRO && sujeito.getOutroDocId()==null)
                                    : (((!validacoes.isTransferenciaPropriedadeEspecial()) || sujeitos != Sujeitos.ATIVO) && (sujeito.getDocId()==-1 || (sujeito.getDocId()==Constants.DOC_OUTRO && sujeito.getOutroDocId()==null)))){
                                           campos.add("error.field11");
                }                 
                if(sujeito.getDocId()==0 && (sujeito.getNumDocId() == null || sujeito.getNumDocId().length()>9)){
			campos.add("error.field26");
		}
               	if(isCidadao && sujeitos == Sujeitos.PASSIVO && validacoes.isTransferenciaPropriedadeEspecial()
                                ? sujeito.getEmail()==null  
                                : (!validacoes.isTransferenciaPropriedadeEspecial() && !representante && sujeito.getEmail()==null) 
                                    && !(validacoes.isTransferenciaPropriedadeALD() && sujeitos == Sujeitos.ATIVO)){
			campos.add("error.field12");                        
		}
		return campos;	
	}
}
