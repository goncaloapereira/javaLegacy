/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package novabase.itij.autoonline.web.cmd;

import autoonline.certificado.Certificado;
import autoonline.certificado.OperacoesCD;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import novabase.itij.autoonline.EncodeDecodeUtils;
import novabase.itij.autoonline.business.BusinessNotificacoes;
import novabase.itij.autoonline.data.VoNotificacao;
import org.apache.log4j.Logger;
import pt.mj.igfej.schemas.data.utilizador.Utilizador;

/**
 *
 * @author pedro.m.nunes_fe
 */
public class NotificacaoConsultaCertCommand {

    public final static String DEFAULT_PAGE = "/Certificados/pedidosConsultaNotificacoes.jsp";

    private final static Logger logger = Logger.getLogger(NotificacaoConsultaCertCommand.class);

    public static String execute(HttpServletRequest request, HttpServletResponse response) {

        HttpSession session = request.getSession();

        try {
            Certificado certificado = (Certificado) session.getAttribute("certificado");
            Certificado certificadoPR = (Certificado)session.getAttribute("certificadoPR");
            if(certificadoPR == null){
                certificadoPR = OperacoesCD.insereCertificadoPR(certificado, true);
                session.setAttribute("certificadoPR", certificadoPR);
            }
            
            List<VoNotificacao> listaTotal = BusinessNotificacoes.getNotifications(certificado);
            //Adiciona pedidos do PR
            
            if(certificadoPR.getDbID() != null && !certificadoPR.getDbID().isEmpty()){
                listaTotal.addAll(BusinessNotificacoes.getNotifications(new Long(certificadoPR.getDbID())));
            }
                
            session.setAttribute("listaTotalNotificacao", listaTotal);

        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            return ErrorPageCommand.execute(request, response);
        }

        return DEFAULT_PAGE;
    }

}
