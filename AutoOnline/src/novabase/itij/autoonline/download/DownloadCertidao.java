package novabase.itij.autoonline.download;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Date;

import javax.activation.DataHandler;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.axis.utils.ByteArray;
import org.apache.axis2.AxisFault;
import org.apache.log4j.Logger;

import novabase.itij.autoonline.Utils;
import novabase.itij.autoonline.business.BusinessCertidao;
import novabase.itij.autoonline.dwr.Remote;
import novabase.itij.autoonline.ws.WsServiceFactory;
import novabase.itij.autoonline.ws.certidao.ArgRACertidaoPermanente;
import novabase.itij.autoonline.ws.certidao.AuditoriaType;
import novabase.itij.autoonline.ws.certidao.ITIJUsernameToken;
import novabase.itij.autoonline.ws.certidao.Matricula;
import novabase.itij.autoonline.ws.certidao.RACertidaoPermanente;
import novabase.itij.autoonline.ws.certidao.RACertidaoPermanenteResponse;
import novabase.itij.autoonline.ws.certidao.WsRACertidaoPermanente_Service;

import application.properties.AppProperties;
import application.properties.Constants;
import autoonline.desencrypter.DesEncrypter;
import autoonline.exception.AutoOnlineException;
// import nl.captcha.Captcha;
import pt.mj.igfej.auto.utils.*;


/**
 * Servlet implementation class for Servlet: DownloadCertidao
 * 
 */
public class DownloadCertidao extends javax.servlet.http.HttpServlet implements
javax.servlet.Servlet {

	private static Logger logger = Logger.getLogger(DownloadCertidao.class);
	static final long serialVersionUID = 1L;

	/*
	 * (non-Java-doc)
	 * 
	 * @see javax.servlet.http.HttpServlet#HttpServlet()
	 */
	public DownloadCertidao() {
		super();
	}

	/*
	 * (non-Java-doc)
	 * 
	 * @see javax.servlet.http.HttpServlet#doGet(HttpServletRequest request,
	 * HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}

	/*
	 * (non-Java-doc)
	 * 
	 * @see javax.servlet.http.HttpServlet#doPost(HttpServletRequest request,
	 * HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request,
			HttpServletResponse response) throws ServletException, IOException {
		BusinessCertidao op = new BusinessCertidao();
		String recusa = "";
		String permissaoAcesso = "";
		String chave = "";
		String chave_1 = "";
		String chave_2 = "";
		String chave_3 = "";

		//final String captchaImage = (request.getParameter("captchaImage") == null) ? ""
		//		: (String) request.getParameter("captchaImage");
		//final Captcha captcha = (Captcha) request.getSession().getAttribute(Captcha.NAME);
		chave = request.getParameter("codigo_acesso_1")+" "+
		request.getParameter("codigo_acesso_2")+" "+
		request.getParameter("codigo_acesso_3");
//        boolean verify = false;
//		try {
//			verify = VerifyRecaptcha.verify(request.getParameter("g-recaptcha-response"));
//		} catch (IOException ioEx) {
//			logger.error("DDEBUG PEDIDO CERT: RECAPTCHA FAILED:"+chave+":"+ioEx);
//		}

		//if (captcha == null) {
		//	recusa = "error.message45";
		//	chave = request.getParameter("codigo_acesso_1")+" "+
		//	request.getParameter("codigo_acesso_2")+" "+
		//	request.getParameter("codigo_acesso_3");
		//	logger.error("DDEBUG NFP DownloadCertidao captcha is null for key:"+chave);
		//	chave = "";
		//} else if (!captcha.isCorrect(captchaImage)) {
//		if (!verify) {
//			recusa = "error.message45";
//			chave = request.getParameter("codigo_acesso_1")+" "+
//			request.getParameter("codigo_acesso_2")+" "+
//			request.getParameter("codigo_acesso_3");
//			logger.error("DDEBUG NFP DownloadCertidao recaptcha failed for key:"+chave);
//			chave = "";			
//		} else 
		if (request.getParameter("codigo_acesso_1") != null
				&& request.getParameter("codigo_acesso_2") != null
				&& request.getParameter("codigo_acesso_3") != null) {
			chave_1 = request.getParameter("codigo_acesso_1");
			chave_2 = request.getParameter("codigo_acesso_2");
			chave_3 = request.getParameter("codigo_acesso_3");
			chave = chave_1 + "-" + chave_2 + "-" + chave_3;
			
			boolean isAOSirauto = true;

			//Valida se existe no AOSirauto, senao faz o comportamento normal no AOProd
            byte[] certidaoAO;
			try {
				certidaoAO = Remote.obtemCertidaoPermanente(chave);

                if (certidaoAO != null && certidaoAO.length > 4) {
                    response.reset();
                    response.setContentType("application/pdf");
                    response.setHeader("Content-Disposition","attachment; filename=CertidãoPermanente_"+chave+".pdf");
                    response.getOutputStream().write(certidaoAO);
                    response.getOutputStream().flush();
                    response.getOutputStream().close();
                    return;
                }
                else {
                    ByteBuffer bb = ByteBuffer.wrap(certidaoAO);
                    int razao = bb.getInt();
                    if(razao == 1001)
                        //recusa = "error.message94";
                    	isAOSirauto = false;//deverá continuar fluxo no IMS para procurar a chave
                    else if(razao == 1002)
                        recusa = "error.message95";
                    else if(razao == 1003)
                        recusa = "error.message92";
                    else if(razao == 1004)
                        recusa = "error.message93";
                }
			} catch (AutoOnlineException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				recusa = "error.message11";
			}
			
			if(!isAOSirauto){
				Object[] dadosWs = op.obtemPermissaoAcesso(chave);
				permissaoAcesso = (String) dadosWs[0];
				if (permissaoAcesso.equals("autorizado")) {
					
					// da permissao de visualizacao
					byte[] certidao = obtemCertidaoOnline(chave, dadosWs);
					if (certidao != null) {
						response.reset();
						response.setContentType("application/pdf");
						response.setHeader("Content-Disposition",
								"attachment; filename=Certidão - " + dadosWs[1]
								                                             + ".pdf");

						response.getOutputStream().write(certidao);
						response.getOutputStream().flush();
						response.getOutputStream().close();
						return;
					}
					recusa = "error.message57";
					request.setAttribute("pedidoCertidao", dadosWs[4]);
					request.setAttribute("matriculaCertidao", dadosWs[1]);
				} 
					else if (permissaoAcesso.equals("inexistente")) {
					recusa = "error.message58";
				} else {
					recusa = "error.message59";
					request.setAttribute("permissaoAcesso", permissaoAcesso);
				}				
			}
			
		} else {
			recusa = "error.message60";
		}
		request.setAttribute("chave_1", chave_1);
		request.setAttribute("chave_2", chave_2);
		request.setAttribute("chave_3", chave_3);

		request.setAttribute("recusa", recusa);

		getServletContext()
		.getRequestDispatcher("/consultaCertidaoOnline1.jsp").forward(
				request, response);
		return;
	}

	private byte[] obtemCertidaoOnline(String chave, Object[] dadosWs) {
		AppProperties app = new AppProperties();
		try {

			AppProperties props = new AppProperties();

			AuditoriaType auditoria = new AuditoriaType();

			auditoria.setAplicacao(Constants.AUD_APLICACAO);
			auditoria.setIdProcesso(Constants.AUD_IDPROCESSO_CERTIDAOPERMANENTE);
			auditoria.setNome(Constants.NOME_CERTPERMANENTE);
			auditoria.setUtilizador(Constants.UTILIZADOR_CERTPERMANENTE);
			auditoria.setIp(app.getPropertyValue("AO_IP_AUDITORIA"));
			auditoria.setServico(Constants.SERVICO_CERTPERMANENTE);

			ITIJUsernameToken itijToken = new ITIJUsernameToken();
			itijToken.setUsername(props.getPropertyValue("AO_USER_CERTIDAO"));
			itijToken.setPassword((new DesEncrypter().decrypt(props.getPropertyValue("AO_PASS_CERTIDAO"))));

			Matricula m = new Matricula();
			m.setMatricula((String) dadosWs[1]);		

			ArgRACertidaoPermanente argRACertidaoPermanente = new ArgRACertidaoPermanente();
			argRACertidaoPermanente.setMatricula(m);
			argRACertidaoPermanente.setCodActo(Constants.ACTO_CONSULTA_CERTIDAO);
			argRACertidaoPermanente.setCodAcesso(chave);
			argRACertidaoPermanente.setDataInicio((Date) dadosWs[2]);
			argRACertidaoPermanente.setDataFim((Date) dadosWs[3]);

			RACertidaoPermanente raCertidaoPermanente = new RACertidaoPermanente(); 

			raCertidaoPermanente.setArgumentos(argRACertidaoPermanente);
			raCertidaoPermanente.setAuditoria(auditoria);

			WsRACertidaoPermanente_Service service = WsServiceFactory.getWsCertidaoPermanente();
			RACertidaoPermanenteResponse output = service.RACertidaoPermanente(raCertidaoPermanente, itijToken);


			//DataHandler dh = output.getOutputPDF();

			DataHandler dh = output.getDadosPesquisa().getCertidao();

			ByteArrayOutputStream baos = new ByteArrayOutputStream();

			dh.writeTo(baos);

			return baos.toByteArray();
		} catch (AxisFault e) {
			if (Utils.isKnownException(e)) {
				logger.error("caught AxisFault exception = "+ e.getMessage());
			} else {
				logger.error("caught AxisFault exception = ", e);
				if (e.getCause() != null)
					logger.error("inner exception", e.getCause());
				else
					logger.error("AxisFault exception had no inner exception");
			}
			// e.printStackTrace();
		} catch (Exception e) {
			logger.error(e.getMessage(), e);
			// e.printStackTrace();
		}
		return null;
	}
}