/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package novabase.itij.autoonline.business;

import novabase.itij.autoonline.data.VoPedidosRegisto;
import static novabase.itij.autoonline.data.auto._VoPedidosRegisto.NUM_PEDIDO_PROPERTY;
import novabase.itij.autoonline.data.views.ArtigosV;
import novabase.itij.autoonline.data.views.ArtigosV.ArtigosList;
import org.apache.cayenne.exp.Expression;
import org.apache.cayenne.exp.ExpressionFactory;
import org.apache.cayenne.query.SelectQuery;

/**
 *
 * @author pedro.m.nunes_fe
 */
public class BusinessArtigos extends BusinessBase {

    private VoPedidosRegisto pedido;

    private BusinessArtigos() {
        super();
    }

    public BusinessArtigos(VoPedidosRegisto pedido) {
        this();
        this.pedido = pedido;
    }

    public ArtigosList getArtigos() {

        final Expression qualifier = ExpressionFactory.matchExp(NUM_PEDIDO_PROPERTY, pedido.getNumPedido());
        //.andExp(ExpressionFactory.matchExp(TIPO_PEDIDO_PROPERTY, pedido.getTipoPedido()));

        return new ArtigosList(ctx.performQuery(new SelectQuery(ArtigosV.class, qualifier)));

    }

    public static ArtigosList getArtigosList(VoPedidosRegisto pedido) {
        return new BusinessArtigos(pedido).getArtigos();
    }

}
