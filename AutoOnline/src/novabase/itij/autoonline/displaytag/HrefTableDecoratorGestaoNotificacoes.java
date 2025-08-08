/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package novabase.itij.autoonline.displaytag;

import novabase.itij.autoonline.data.VoNotificacao;
import org.displaytag.decorator.TableDecorator;

/**
 *
 * @author pedro.m.nunes_fe
 */
public class HrefTableDecoratorGestaoNotificacoes extends TableDecorator {

    public String getLink() {
        /*
        VoPedidosRegisto pedido = (VoPedidosRegisto) getCurrentRowObject();
         return "<a href=\"ConservatoriasController?numPedido=" + pedido.getNumPedido() + "&action=notificacaodetalhe\">" + pedido.getNumPedido() + "</a>";
        */
        VoNotificacao notificacao = (VoNotificacao) getCurrentRowObject();
        return "<a href=\"ConservatoriasController?idNotificacao=" + notificacao.getId() + "&action=notificacaodetalhe\">" + notificacao.getId() + "</a>";
    }

}
