package novabase.itij.autoonline;

import application.properties.Constants;
import novabase.itij.autoonline.bean.ConsultaRefMB;
import pt.mj.igfej.schemas.services.pr.referenciamultibanco.WsSrvPRReferenciaMultibancoStub;

public class MapperStubToDataReferenciaMultibanco {

    public static ConsultaRefMB ReferenciaMultibancoInfoStubToData(WsSrvPRReferenciaMultibancoStub.ReferenciaMultibancoInfo r) {
        ConsultaRefMB result = new ConsultaRefMB();
        result.setDataLimitePagamento(Apr.date(r.getDataLimite().getTime()));
        result.setEntidade(r.getEntidade());
        result.setMarca(r.getMarca());
        result.setMatricula(r.getMatricula());
        result.setNumPedido(r.getNumeroPedido());
        result.setNumQuadro(r.getNumeroQuadro());
        result.setReferencia(r.getReferencia());
        result.setTipo(decodeTipoPedido(r.getEstadoPedido()));
        result.setValorPagamento(r.getValor());
        
        return result;
    }
    
    public static String decodeTipoPedido(String codPR){
        if(codPR == null || codPR.isEmpty())
            return null;
        
        if (Constants.REQUERIDO_PR.equals(codPR)) {
            return "Requerimento";
        } else if (Constants.CORRECTIVO_PR.equals(codPR)) {
            return "Suprimento";
        }
        else
            return "---";
    }
}
