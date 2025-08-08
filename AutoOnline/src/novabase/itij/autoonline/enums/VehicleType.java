/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package novabase.itij.autoonline.enums;

import static application.properties.Constants.ACTO_COMPRAVENDA;
import static application.properties.Constants.ACTO_COMPRAVENDAALDESPECIAL;
import static application.properties.Constants.ACTO_HIPOTECA;
import static application.properties.Constants.ACTO_LOCACAO;
import static application.properties.Constants.REVENDEDOR_AMBOS;
import static application.properties.Constants.REVENDEDOR_VENDEDOR;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import org.apache.commons.lang.StringUtils;

/**
 *
 * @author pedro.m.nunes_fe
 */
public enum VehicleType {

    V, //veiculo normal ou reboque
    M, //ciclomotor baixa cilindrada
    B, // bonus revendedor-vendedor 2 dias
    C; // bonus revendedor-vendedor 30 dias

    public static VehicleType get(String acto, String rev, String plateSituation) {

        final boolean isRev = REVENDEDOR_AMBOS.equals(rev) || REVENDEDOR_VENDEDOR.equals(rev);

        // if revendedor vendedor
        if (isRev && (ACTO_COMPRAVENDA.equals(acto) || ACTO_COMPRAVENDAALDESPECIAL.equals(acto))) {
            return B;
        }

        if ("M".equals(plateSituation)) {
            return M;
        }

        return V;
    }

    public static void set(String acto, String acto2, String rev, VoPedidosRegisto pedido) {

        if (StringUtils.isNotEmpty(acto2)) {

            final boolean isRev = REVENDEDOR_AMBOS.equals(rev) || REVENDEDOR_VENDEDOR.equals(rev);

            if (isRev
                    && ACTO_COMPRAVENDA.equals(acto)
                    && (ACTO_LOCACAO.equals(acto2) || ACTO_HIPOTECA.equals(acto2))) {
                pedido.setTipoVeiculo(C.toString());
            }

        }

    }

}
