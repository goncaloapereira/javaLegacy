/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package novabase.itij.autoonline.data.views;

import application.properties.AppProperties;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import novabase.itij.autoonline.data.auto.views._ArtigosV;
import org.apache.commons.lang.time.DateUtils;
import static novabase.itij.autoonline.utils.AppUtils.DateTime.DatePattern.DATE_TIME;
import org.apache.log4j.Logger;

/**
 *
 * @author pedro.m.nunes_fe
 */
public class ArtigosV extends _ArtigosV {

    private static final long serialVersionUID = -3461291527470750310L;

    public ArtigosV() {
    }

    public ArtigosV(String tipoPedido) {
        setTipoPedido(tipoPedido);
    }

    public boolean hasArtigo() {
        return getArtigoEmolumento() != null;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 37 * hash + (this.getTipoPedido() != null ? this.getTipoPedido().hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final ArtigosV other = (ArtigosV) obj;
        if ((this.getTipoPedido() == null) ? (other.getTipoPedido() != null) : !this.getTipoPedido().equals(other.getTipoPedido())) {
            return false;
        }
        return true;
    }

    public static boolean show(Date request) {
        try {
            Date date = DateUtils.parseDate(AppProperties.getInstance().getProperty("comprovativo.artigos.datetime.start"), new String[]{DATE_TIME.toString()});
            if (request.after(date)) {
                return true;
            }
        } catch (Exception ex) {
            Logger.getLogger(ArtigosV.class).error("show/hide comprovativo artigos", ex);
        }
        return false;
    }

    public static String getBankLabel(Date request) {
        return show(request) ? "IBAN - SWIFT/BIC" : "NIB";
    }

    public final static class ArtigosList extends ArrayList<ArtigosV> {

        private static final long serialVersionUID = 5640606353640303278L;

        public ArtigosList() {
            super(0);
        }

        public ArtigosList(Collection<? extends ArtigosV> c) {
            super(c);
        }

        public ArtigosV get(VoPedidosRegisto pedido) {
            return isEmpty() ? new ArtigosV() : get(indexOf(new ArtigosV(pedido.getTipoPedido())));
        }

        public boolean hasComposto() {
            return size() > 1;
        }

    }

}
