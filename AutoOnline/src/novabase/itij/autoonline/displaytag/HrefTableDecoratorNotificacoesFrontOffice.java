/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package novabase.itij.autoonline.displaytag;

import application.properties.AppProperties;
import novabase.itij.autoonline.data.VoNotificacao;
import org.displaytag.decorator.TableDecorator;

/**
 *
 * @author pedro.m.nunes_fe
 */
public class HrefTableDecoratorNotificacoesFrontOffice extends TableDecorator {

    private static AppProperties props = new AppProperties();
    private static final String AutoOnlineCertificados = props.getPropertyValue("AO_PR_URL_CERTIFICADOS");
    
    public String getLink() {
        VoNotificacao notificacao = (VoNotificacao) getCurrentRowObject();
        if(notificacao.getEstadoNotificacao() > 2 && notificacao.getEstadoNotificacao() < 7){
            return "<a href=\""+AutoOnlineCertificados+"/CertificadosController?idNotificacao=" + notificacao.getId() + "&action=notificacaodetalhe\">" + notificacao.getId() + "</a>";
        }else{
            return "<a href=\"CertificadosController?idNotificacao=" + notificacao.getId() + "&action=notificacaodetalhe\">" + notificacao.getId() + "</a>";
        }
    }

}
