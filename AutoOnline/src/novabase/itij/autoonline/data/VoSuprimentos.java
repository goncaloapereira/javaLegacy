package novabase.itij.autoonline.data;

import application.properties.Constants;
import static application.properties.Constants.TIPO_CMP;
import static application.properties.Constants.TIPO_SUPRIMENTO;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import novabase.itij.autoonline.data.auto._VoSuprimentos;
import novabase.itij.autoonline.utils.AppUtils.Chars;
import org.apache.commons.lang.StringUtils;

public class VoSuprimentos extends _VoSuprimentos implements Comparable<VoSuprimentos> {

    /**
     *
     */
    private static final long serialVersionUID = 8250940414801166429L;

    @Override
    public int compareTo(VoSuprimentos supr) {
        return getCriadoEm().compareTo(supr.getCriadoEm());
    }

//    @Override
//    public boolean equals(Object obj) {
//        if (!(obj instanceof VoSuprimentos)) {
//            return false;
//        }
//        return false;
//    }
//
//    @Override
//    public int hashCode() {
//        int hash = 7;
//        return hash;
//    }
//	public String getEstadoApr() {
//		
//		return getEstadoAprTrd(Constants.LANGUAGE_PT);	
//	}
//	
//	public String getEstadoAprTrd(String lang) {
//		int i = super.getEstado();
//		
//		if (Constants.LANGUAGE_EN.equals(lang)) {
//			if(i==Constants.SUPRIMENTO_AGUARDA_PAGAMENTO) return "Waiting for payment";
//			else if(i==Constants.SUPRIMENTO_PAGO) return "Payed";
//			else if(i==Constants.SUPRIMENTO_CONCLUIDO) return "Concluded";
//			else if(i==Constants.SUPRIMENTO_RECUSADO) return "Refused";
//		}else {
//			if(i==Constants.SUPRIMENTO_AGUARDA_PAGAMENTO) return "Aguarda pagamento";
//			else if(i==Constants.SUPRIMENTO_PAGO) return "Pago";
//			else if(i==Constants.SUPRIMENTO_CONCLUIDO) return "Concluído";
//			else if(i==Constants.SUPRIMENTO_RECUSADO) return "Recusado";
//		}
//		return "----";
//	}
    public static class VoSuprimentosList extends ArrayList<VoSuprimentos> {

        private static final long serialVersionUID = 1394603071835282509L;

        public enum SuprimentoType {
            SUP {
                @Override
                public String toString() {
                    return TIPO_SUPRIMENTO;
                }

            },
            CMP {
                @Override
                public String toString() {
                    return TIPO_CMP;
                }
            }
        }

        public VoSuprimentosList() {
            super(0);
        }

        public VoSuprimentosList(Collection<? extends VoSuprimentos> c) {
            super(c);
        }

        public List<VoPedidosRegisto> getSuprimentos() {
            return getSuprimentos(SuprimentoType.SUP);
        }

        public List<VoPedidosRegisto> getComplementos() {
            return getSuprimentos(SuprimentoType.CMP);
        }

        public List<VoPedidosRegisto> getSuprimentos(SuprimentoType type) {
            final List<VoPedidosRegisto> sups = new ArrayList<VoPedidosRegisto>(0);
            for (VoSuprimentos _sup : this) {
                VoPedidosRegisto sup = _sup.getSuprimentoFromSuprimentoPedido();
                if (type.toString().equals(sup.getTipoPedido())) {
                    sups.add(sup);
                }
            }
            return sups;
        }

        public VoSuprimentosList getVoSuprimentos() {
            final VoSuprimentosList suprimentos = new VoSuprimentosList();
            for (VoPedidosRegisto pedido : getSuprimentos()) {
                suprimentos.add(pedido.getSuprimentoToSuprimentoPedido());
            }
            return suprimentos;
        }

        /*
         for(VoSuprimentos suprimentoPedido: suprimentosPedidos){
				VoPedidosRegisto suprimento = suprimentoPedido.getSuprimentoFromSuprimentoPedido();
				listaSuprimentos += "<tr>" +
									"<td>" + suprimento.getNumPedido() + "</td>" +
									"<td>" + Apr.date(suprimento.getDataPedido()) + "</td>" +
									"<td>" + suprimento.getComentarios() + "</td>" +
									"<td>" + suprimento.getEstadoAprTrd((String)session.getAttribute("language")) + "</td>" +
									"<td><a href=\"CertificadosController?action=verregistocomprovativo&requestTimestamp=" + 
											timestamp + "&numPedido=" + suprimento.getNumPedido() + "&tipo=sup" +
											"\" target=\"_blank\">" + Apr.getI18nText("pedido.comprovativo", request) + 
									"</a></td>" +
									"</tr>";
			}*/
    }

    public static class JsComplemento {

        private boolean showSubmitCmp, isCompound;
        private String article = StringUtils.EMPTY, value = StringUtils.EMPTY, reason = StringUtils.EMPTY, request;

        public JsComplemento() {
        }

        public JsComplemento(String request) {
            this.request = request;
        }

        public void setShowSubmitCmp(boolean showSubmitCmp) {
            this.showSubmitCmp = showSubmitCmp;
        }

        public void setIsCompound(boolean isCompound) {
            this.isCompound = isCompound;
        }

        public boolean isCompound() {
            return isCompound;
        }

        public void setArticle(String article) {
            this.article = article;
        }

        public void setValue(String value) {
            this.value = value.replace(Chars.DOT, Chars.COMMA);
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public String getRequest() {
            return request;
        }

        public void setRequest(String request) {
            this.request = request;
        }

        public boolean isReserveRequest() {
            return Constants.TIPO_RESERVA.equals(request);
        }

        public String toFunctionParameters() {
            final StringBuilder sb = new StringBuilder();

            sb.append(showSubmitCmp);
            sb.append(",").append("'").append(article.isEmpty() ? " " : article).append("'");
            sb.append(",").append("'").append(value.isEmpty() ? "0,00" : value).append("'");
            sb.append(",").append("'").append(reason.isEmpty() ? " " : reason).append("'");
            sb.append(",").append(isCompound);

            return sb.toString();
        }

    }

}
