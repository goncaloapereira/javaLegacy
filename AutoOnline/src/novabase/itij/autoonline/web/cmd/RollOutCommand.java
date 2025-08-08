/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package novabase.itij.autoonline.web.cmd;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.GeneralSecurityException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

import application.properties.AppProperties;
import application.properties.Constants;
import autoonline.exception.AutoOnlineException;
import novabase.itij.autoonline.Utils;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import novabase.itij.autoonline.dwr.Matricula;
import novabase.itij.autoonline.dwr.Remote;
import novabase.itij.autoonline.web.CertificadosController;
import pt.mj.igfej.auto.utils.VerifyRecaptcha;

/**
 *
 * @author pedro.m.nunes_fe
 */
public class RollOutCommand {

    private final static Logger logger = Logger.getLogger(RollOutCommand.class);

    public static String execute(HttpServletRequest request, HttpServletResponse response) throws UnsupportedEncodingException {

        final HttpSession session = request.getSession();
        
        final AppProperties app = new AppProperties();
        
        CertificadosController.removeSessionsDetalhe(request, response);
        
        String url = request.getParameter("url");
        String controller = request.getParameter("contr");
        String tipoPedido = request.getParameter("tipopedido");
        String forwardURL = url + "&tipopedido=" + tipoPedido;
        if(controller == null)
            controller = "CertificadosController";

        boolean estaAutenticado = session.getAttribute("certificado")!=null;
        
        if(!estaAutenticado){
          //verificação do captcha
          boolean verify=false;
          try {	
              String captcha_state = request.getParameter("g-recaptcha-response");
              if (captcha_state != null){
                  verify = VerifyRecaptcha.verify(captcha_state);
              }
              session.setAttribute("captcha_state",null);
          } catch (Exception e1) {
                  e1.printStackTrace();
          }
          if (!verify) {
              //logger.error("captcha did not passed the validation");
              request.setAttribute("errorMessage","error.message45");	
              return request.getRequestURI() + "?action=validaMatricula&url=" 
                      + URLEncoder.encode(forwardURL, "UTF-8") ; 
          }
        }

        if (session.getAttribute("language") == null) {
            session.setAttribute("language", "pt_PT");
        }
        
        //verificacao da matricula
        String matricula = request.getParameter("matricula");
        
        if(matricula != null && !matricula.equals(""))
            matricula = matricula.toUpperCase();
        String timestamp = request.getParameter("requestTimestamp");
        try {
            
            if(!isMatriculaRegex(matricula)){ 
                request.setAttribute("errorMessage","error.message89");	
                logger.error("Vehicle registration plate did not passed the regex: " + matricula );
                return request.getRequestURI() + "?action=validaMatricula&url=" 
                    + URLEncoder.encode(forwardURL, "UTF-8") ;
            }
            
            Matricula m = Remote.validaMatriculaPR(matricula, timestamp);
            String encMat = Remote.encriptaString(matricula);
            if(m != null){
                return app.getPropertyValue(Constants.AO_PR) +"/"+ forwardURL+ "&mat=" + encMat;
            }
            //Vai para o IMS quando é lançada uma businessException
            else{
                logger.error("Valida matriculaPR returned null!");
                return app.getPropertyValue(Constants.AO_IMS) +"/"+ forwardURL;
            }
            
        } catch (AutoOnlineException ex) {//em caso de erro fico no AO_IMS
//            logger.error("AutoOnlineException: ", ex);
        	String result = "";

            if(ex.getMessage().equals("error.message9")){
                session.setAttribute("errorMessage",ex.getMessage());
            }
            if(ex.getMessage().equals("error.message11")){
            	logger.error("AutoOnlineException: ", ex);
                session.setAttribute("errorMessage",ex.getMessage());
            }
            if(ex.getMessage().equals("error.message10")){
                String encMat;
//                String encMarca = "";
//                String encNumQuadro = "";
				try {
					Matricula m = null;
					VoPedidosRegisto pedido = null;

					pedido = new VoPedidosRegisto();
					pedido.setMatricula(matricula);
					
//					try {
//						
//						pedido = new VoPedidosRegisto();
//						pedido.setMatricula(matricula);
						
//						if("N".equals(app.getPropertyValue("USE_VAL_MAT_OBT_IMP"))){
//							m = Utils.validaMatricula(matricula, timestamp, pedido);
//							pedido.setMatricula(m.getMatricula());
//						}
//						else{
//				            m = validaMatriculaObtemImpostoOld(matricula, Constants.ACTO_COMPRAVENDA, Constants.REVENDEDOR_NENHUM, false);
//
//							pedido.setMatricula(m.getMatricula());
//			                pedido.setMarca(m.getMarca().trim());
//			                pedido.setNumQuadro(m.getNumQuadro().trim());
//
//							encMarca = Remote.encriptaString(m.getMarca().trim());
//							encNumQuadro = Remote.encriptaString(m.getNumQuadro().trim());
//						}
//					} catch (AutoOnlineException e) {
//						logger.error("Erro a obter dados da matricula: " + matricula,ex);
//					}
					if(controller.equals("FrontOfficeController")){
						session.setAttribute("pedido", pedido);
					}
					result = Utils.validaMatriculaObtemImpostoOld(pedido, Constants.ACTO_COMPRAVENDA, Constants.REVENDEDOR_NENHUM, false);			                
					encMat = Remote.encriptaString(matricula);
	                return app.getPropertyValue(Constants.AO_IMS) +"/"+ forwardURL + "&mat=" + encMat;// + "&m=" + encMarca + "&n=" + encNumQuadro;
				} catch (GeneralSecurityException e) {
					if(!result.equals("error.message8")) {
						logger.error("Matricula: " + matricula, ex);
					} else {
						logger.warn("Erro a obter dados da matricula(A matrícula indicada não existe): " + matricula);
					}
				}
            }
            return request.getRequestURI() + "?action=validaMatricula&url=" 
                    + URLEncoder.encode(forwardURL, "UTF-8") ;
        } catch (GeneralSecurityException ex) {
            logger.error("GeneralSecurityException: ", ex);
            request.setAttribute("errorMessage","error.message89");	
            return request.getRequestURI() + "?action=validaMatricula&url=" 
                    + URLEncoder.encode(forwardURL, "UTF-8") ;
        }

    }
    
    
    public static boolean isMatriculaRegex(String matricula) {
        if(matricula == null)
            return false;
        
        Pattern pattern = Pattern.compile(Constants.MATRICULA_REGEX);
        Matcher matcher =  pattern.matcher(matricula);
        return matcher.find();
   }

}
