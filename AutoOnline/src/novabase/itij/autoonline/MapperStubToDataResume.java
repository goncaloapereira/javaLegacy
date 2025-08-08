package novabase.itij.autoonline;

import application.properties.Constants;
import java.util.ArrayList;
import java.util.List;
import novabase.itij.autoonline.data.VoNotificacao;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import pt.mj.igfej.schemas.services.pr.notificacaogeral.PRNotificacaoGeralBindingQSServiceStub;

import pt.mj.igfej.schemas.services.pr.pedidoassociado.WsSrvPRPedidoAssociadoStub;


/*
No princípio(, Deus criou os céus e a terra...) existia um um serviço SOA que se chamava pedido e servia para pesquisarmos e consultarmos serviços,
esse serviço foi substituido por outro que devolvia tudo o que devolvia o primeiro mas também a lista de pedidos associados, dai o nome do serviço.

Serve isto para explicar que o nome pode ser enganador, este serviço devolve o pedido com a lista de pedidos associados e não apenas o pedido associado
*/
public class MapperStubToDataResume {

    public static List<VoPedidosRegisto> PedidoAssociadoStubToDataResume(WsSrvPRPedidoAssociadoStub.PedidoAssociado[] l) {
        if (l == null || l.length < 1) {
            return null;
        }
        int i = 0;
        List<VoPedidosRegisto> result = new ArrayList();
        for (WsSrvPRPedidoAssociadoStub.PedidoAssociado p : l) {
            result.add(PedidoAssociadoStubToDataResume(p));
        }
        return result;
    }
    
    public static VoPedidosRegisto PedidoAssociadoStubToDataResume(WsSrvPRPedidoAssociadoStub.PedidoAssociado pedido) {
        
        VoPedidosRegisto vo = new VoPedidosRegisto();
        vo.setDataEstado(pedido.getDataEstado().getTime());
        vo.setMarca(pedido.getMarca());
        vo.setMatricula(pedido.getMatricula());
        vo.setEstado(EncodeDecodeUtils.decodeEstadoPedido(pedido.getPedidoEstado()));
        vo.setIdPedido(pedido.getPedidoId());
        vo.setNumPedido(pedido.getPedidoNumero());
        vo.setDataPedido(pedido.getDataPedido().getTime());
        vo.setEstadoUltimoSuprimento(pedido.getEstadoSuprimento());
        
        return vo;
    }
    
    public static List<VoNotificacao> NotificacaoStubToData(PRNotificacaoGeralBindingQSServiceStub.Notificacao[] notificacoes) {
        if(notificacoes == null || notificacoes.length <1)
            return null;
        
        List<VoNotificacao> result = new ArrayList<>();
        for(PRNotificacaoGeralBindingQSServiceStub.Notificacao n : notificacoes){
            result.add(NotificacaoStubToData(n));
        }
        return result;
    }
    
    public static VoNotificacao NotificacaoStubToData(PRNotificacaoGeralBindingQSServiceStub.Notificacao n) {
        if(n == null)
            return null;
        
        VoNotificacao result = new VoNotificacao();
        
        result.setDataConfirmacao(n.getDataRececao());
        result.setDataNotificacao(n.getDataEnvio());

        if(n.getEstado() != null)
        result.setEstadoNotificacao(EncodeDecodeUtils.encodeEstadoNotificacao(n.getEstado().getCodigo()));
        result.setIdPedido((int) n.getPedidoId());
        result.setId((int) n.getId());
        result.setMatricula(n.getMatricula());
        result.setNumPedido(n.getNumeroPedido());
        result.setTipoNotificacao(decodeNotificacaoCanal(n.getCanal().getCodigo()));
        return result; 
    }
    
    public static int decodeNotificacaoCanal (String c){
        if(Constants.CANAL_COD_E_MAIL.equals(c))
            return VoNotificacao.EMAIL;
        else if(Constants.CANAL_COD_CORR_NORM.equals(c) || Constants.CANAL_COD_CORR_REG.equals(c))
            return VoNotificacao.CTT;
        else 
            return VoNotificacao.PRESENCIAL;
    }
}
