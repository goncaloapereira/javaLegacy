/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package novabase.itij.autoonline.bean;

import static application.properties.Constants.INTERV_SUJACTIVO;
import static application.properties.Constants.INTERV_SUJPASSIVO;
import java.io.Serializable;
import novabase.itij.autoonline.data.VoIntervenientes;
import novabase.itij.autoonline.data.VoNotificacao;
import novabase.itij.autoonline.data.VoPedidosRegisto;

/**
 *
 * @author pedro.m.nunes_fe
 */
public class PesquisaPedido implements Serializable {

    private VoPedidosRegisto pedidoPesquisa = new VoPedidosRegisto();
    private final PesquisaAvancada pesquisa = new PesquisaAvancada();
    private VoNotificacao notificacao = new VoNotificacao();
    private VoIntervenientes comprador = new VoIntervenientes(), vendedor = new VoIntervenientes();

    public VoPedidosRegisto getPedidoPesquisa() {
        return pedidoPesquisa;
    }

    public void setPedidoPesquisa(VoPedidosRegisto pedidoPesquisa) {
        this.pedidoPesquisa = pedidoPesquisa;
        for (VoIntervenientes interv : pedidoPesquisa.getPedidoToIntervenientes()) {
            if (INTERV_SUJACTIVO.equals(interv.getQualidade())) {
                comprador = interv;
            } else if (INTERV_SUJPASSIVO.equals(interv.getQualidade())) {
                 vendedor = interv;       
            }
        }
    }

    public PesquisaAvancada getPesquisa() {
        return pesquisa;
    }

    public VoNotificacao getNotificacao() {
        return notificacao;
    }

    public void setNotificacao(VoNotificacao notificacao) {
        this.notificacao = notificacao;
    }

    public VoIntervenientes getComprador() {
        return comprador;
    }

    public VoIntervenientes getVendedor() {
        return vendedor;
    }

}
