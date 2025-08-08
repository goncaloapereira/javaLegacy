/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package novabase.itij.autoonline.displaytag;

import javax.servlet.jsp.PageContext;
import static novabase.itij.autoonline.data.VoNotificacao.ATIVA;
import static novabase.itij.autoonline.data.VoNotificacao.CONFIRMADA;
import static novabase.itij.autoonline.data.VoNotificacao.INATIVA;
import org.displaytag.decorator.DisplaytagColumnDecorator;
import org.displaytag.exception.DecoratorException;
import org.displaytag.properties.MediaTypeEnum;

/**
 *
 * @author pedro.m.nunes_fe
 */
public class EstadoNotificacaoColumnDecorator implements DisplaytagColumnDecorator {

    @Override
    public Object decorate(Object o, PageContext pc, MediaTypeEnum mte) throws DecoratorException {

        if (o == null) {
            return ("----");
        }

        try {

            switch ((Integer) o) {

                case ATIVA:
                    return "Ativa";

                case CONFIRMADA:
                    return "Confirmada";

                case INATIVA:
                    return "Inativa";
                    
                //Estados PR
                case 4:
                    return "Por Expedir ";
                case 5:
                    return "Expedida - Aguarda Confirmação de Receção";
                case 6:
                    return "Expedida - Receção Confirmada";
                case 7:
                    return "Expedida";
                default:
                    return ("----");
            }

        } catch (Exception e) {
            return ("----");
        }

    }

}
