package novabase.itij.autoonline;

import application.properties.AppProperties;
import application.properties.Constants;
import org.apache.log4j.Logger;
import pt.mj.igfej.schemas.data.utilizador.Utilizador;
import pt.mj.igfej.schemas.services.pr.certidaopermanente.WsSrvPRCertidaoPermanenteStub;
import pt.mj.igfej.schemas.services.pr.notificacaogeral.PRNotificacaoGeralBindingQSServiceStub;
import pt.mj.igfej.schemas.services.pr.pedidoassociado.WsSrvPRPedidoAssociadoStub;
import pt.mj.igfej.schemas.services.pr.referenciamultibanco.WsSrvPRReferenciaMultibancoStub;
import pt.mj.igfej.schemas.services.pr.requisicao.WsSrvPRRequisicaoStub;
import pt.mj.igfej.schemas.services.pr.utilizador.WsSrvPRUtilizadorStub;



public class CreateAuditoria {
 
    private static Logger logger = Logger.getLogger(CreateAuditoria.class);
        
    public static WsSrvPRRequisicaoStub.AuditoriaType createAuditoriaRequisicao(Utilizador utilizador){
        AppProperties app = new AppProperties();

        WsSrvPRRequisicaoStub.AuditoriaType auditoria = new WsSrvPRRequisicaoStub.AuditoriaType();
        auditoria.setAplicacao(Constants.AUD_APLICACAO);
        auditoria.setIdProcesso("NA");
        auditoria.setDepartamento("600002470");
        auditoria.setIp(app.getPropertyValue("AO_IP_AUDITORIA"));
        auditoria.setNome(utilizador == null ?"Utilizador de Formacao 1":utilizador.getNome());
        auditoria.setServico("Particular");
        auditoria.setUtilizador(utilizador == null ?"1":utilizador.getId().toString());

        return auditoria;
    }
    
    public static WsSrvPRReferenciaMultibancoStub.AuditoriaType createAuditoriaReferenciaMultibanco(Utilizador utilizador){
        AppProperties app = new AppProperties();

        WsSrvPRReferenciaMultibancoStub.AuditoriaType auditoria = new WsSrvPRReferenciaMultibancoStub.AuditoriaType();
        auditoria.setAplicacao(Constants.AUD_APLICACAO);
        auditoria.setIdProcesso("NA");
        auditoria.setDepartamento("600002470");
        auditoria.setIp(app.getPropertyValue("AO_IP_AUDITORIA"));
        auditoria.setNome(utilizador == null ?"Utilizador de Formacao 1":utilizador.getNome());
        auditoria.setServico("Particular");
        auditoria.setUtilizador(utilizador == null ?"1":utilizador.getId().toString());

        return auditoria;
} 
    
    public static WsSrvPRPedidoAssociadoStub.AuditoriaType createAuditoriaPedidoAssociado(Utilizador utilizador){
        AppProperties app = new AppProperties();

        WsSrvPRPedidoAssociadoStub.AuditoriaType auditoria = new WsSrvPRPedidoAssociadoStub.AuditoriaType();
        auditoria.setAplicacao(Constants.AUD_APLICACAO);
        auditoria.setIdProcesso("NA");
        auditoria.setDepartamento("600002470");
        auditoria.setIp(app.getPropertyValue("AO_IP_AUDITORIA"));
        auditoria.setNome(utilizador == null ?"Utilizador de Formacao 1":utilizador.getNome());
        auditoria.setServico("Particular");
        auditoria.setUtilizador(utilizador == null ?"1":utilizador.getId().toString());

        return auditoria;
    }
    
    public static WsSrvPRCertidaoPermanenteStub.AuditoriaType createAuditoriaCertidaoPermanente(Utilizador utilizador){
        AppProperties app = new AppProperties();

        WsSrvPRCertidaoPermanenteStub.AuditoriaType auditoria = new WsSrvPRCertidaoPermanenteStub.AuditoriaType();
        auditoria.setAplicacao(Constants.AUD_APLICACAO);
        auditoria.setIdProcesso("NA");
        auditoria.setDepartamento("600002470");
        auditoria.setIp(app.getPropertyValue("AO_IP_AUDITORIA"));
        auditoria.setNome(utilizador == null ?"Utilizador de Formacao 1":utilizador.getNome());
        auditoria.setServico("Particular");
        auditoria.setUtilizador(utilizador == null ?"1":utilizador.getId().toString());

        return auditoria;
}
    
    public static WsSrvPRUtilizadorStub.AuditoriaType createAuditoriaUtilizador(Utilizador utilizador){
        AppProperties app = new AppProperties();

        WsSrvPRUtilizadorStub.AuditoriaType auditoria = new WsSrvPRUtilizadorStub.AuditoriaType();
        auditoria.setAplicacao(Constants.AUD_APLICACAO);
        auditoria.setIdProcesso("NA");
        auditoria.setDepartamento("600002470");
        auditoria.setIp(app.getPropertyValue("AO_IP_AUDITORIA"));
        auditoria.setNome(utilizador == null ?"Utilizador de Formacao 1":utilizador.getNome());
        auditoria.setServico("Particular");
        auditoria.setUtilizador(utilizador == null ?"1":utilizador.getId().toString());

        return auditoria;
    }
        
    public static PRNotificacaoGeralBindingQSServiceStub.AuditoriaType createAuditoriaNotificacaoGeral(Utilizador utilizador){
        AppProperties app = new AppProperties();

        PRNotificacaoGeralBindingQSServiceStub.AuditoriaType auditoria = new PRNotificacaoGeralBindingQSServiceStub.AuditoriaType();
        auditoria.setAplicacao(Constants.AUD_APLICACAO);
        auditoria.setIdProcesso("NA");
        auditoria.setDepartamento("600002470");
        auditoria.setIp(app.getPropertyValue("AO_IP_AUDITORIA"));
        auditoria.setNome(utilizador == null ?"Utilizador de Formacao 1":utilizador.getNome());
        auditoria.setServico("Particular");
        auditoria.setUtilizador(utilizador == null ?"1":utilizador.getId().toString());

        return auditoria;
    }
}

