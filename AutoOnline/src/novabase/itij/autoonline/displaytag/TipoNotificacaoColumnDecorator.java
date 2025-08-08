/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package novabase.itij.autoonline.displaytag;

import javax.servlet.jsp.PageContext;
import novabase.itij.autoonline.data.VoNotificacao;
import org.displaytag.decorator.DisplaytagColumnDecorator;
import org.displaytag.exception.DecoratorException;
import org.displaytag.properties.MediaTypeEnum;

/**
 *
 * @author pedro.m.nunes_fe
 */
public class TipoNotificacaoColumnDecorator implements DisplaytagColumnDecorator {

    @Override
    public Object decorate(Object o, PageContext pc, MediaTypeEnum mte) throws DecoratorException {
        if (o == null) {
            return ("----");
        }

        try {

            switch ((Integer) o) {

                case VoNotificacao.CTT:
                    return "CTT";

                case VoNotificacao.EMAIL:
                    return "Email";

                case VoNotificacao.PRESENCIAL:
                    return "Presencial/Pessoal";

                default:
                    return ("----");
            }

        } catch (Exception e) {
            return ("----");
        }
    }

}
