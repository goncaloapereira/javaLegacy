package novabase.itij.autoonline.data.auto.views;

import novabase.itij.autoonline.data.auto._VoPedidosRegisto;

/**
 *
 * @author pedro.m.nunes_fe
 */
public abstract class _ArtigosV extends _VoPedidosRegisto {

    private static final long serialVersionUID = 4761478900802549984L;

    public final static String DATA_VIGOR_ARTIGO_PROPERTY = "dataVigorArtigo";
    public final static String ARTIGO_EMOLUMENTO_PROPERTY = "artigoEmolumento";
    public final static String ARTIGO_REDUCAO_PROPERTY = "artigoReducao";
    public final static String ARTIGO_AGRAVAMENTO_PROPERTY = "artigoAgravamento";

    public void setDataVigorArtigo(String dataVigorArtigo) {
        writeProperty(DATA_VIGOR_ARTIGO_PROPERTY, dataVigorArtigo);
    }

    public String getDataVigorArtigo() {
        return (String) readProperty(DATA_VIGOR_ARTIGO_PROPERTY);
    }

    public void setArtigoEmolumento(String artigoEmolumento) {
        writeProperty(ARTIGO_EMOLUMENTO_PROPERTY, artigoEmolumento);
    }

    public String getArtigoEmolumento() {
        return (String) readProperty(ARTIGO_EMOLUMENTO_PROPERTY);
    }

    public void setArtigoReducao(String artigoReducao) {
        writeProperty(ARTIGO_REDUCAO_PROPERTY, artigoReducao);
    }

    public String getArtigoReducao() {
        return (String) readProperty(ARTIGO_REDUCAO_PROPERTY);
    }

    public void setArtigoAgravamento(String artigoAgravamento) {
        writeProperty(ARTIGO_AGRAVAMENTO_PROPERTY, artigoAgravamento);
    }

    public String getArtigoAgravamento() {
        return (String) readProperty(ARTIGO_AGRAVAMENTO_PROPERTY);
    }

}
