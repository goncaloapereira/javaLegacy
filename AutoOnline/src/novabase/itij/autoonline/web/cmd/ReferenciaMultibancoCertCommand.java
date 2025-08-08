package novabase.itij.autoonline.web.cmd;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import novabase.itij.autoonline.Apr;
import novabase.itij.autoonline.EncodeDecodeUtils;
import novabase.itij.autoonline.bean.ConsultaRefMB;
import novabase.itij.autoonline.bean.PesquisaAvancada;
import novabase.itij.autoonline.business.BusinessPedidos;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import novabase.itij.autoonline.data.VoRefMbPedido;
import pt.mj.igfej.schemas.data.utilizador.Utilizador;

import org.apache.log4j.Logger;

import application.properties.Constants;
import autoonline.certificado.Certificado;
import autoonline.certificado.OperacoesCD;
import autoonline.exception.AutoOnlineException;
import autoonline.pedido.Operacoes;

@SuppressWarnings("deprecation")
public class ReferenciaMultibancoCertCommand {
	
	private static Logger logger = Logger.getLogger(ReferenciaMultibancoCertCommand.class);

	public static String execute(HttpServletRequest request, HttpServletResponse response)
	{				
		String page = "/Certificados/referenciasMultibanco.jsp";
		HttpSession session = request.getSession();
		Certificado certificado = (Certificado)session.getAttribute("certificado");
		String noDate = (String)request.getAttribute("data"); //Apr.date(new Date());
		String data = (request.getParameter("data")==null)?noDate:(String)request.getParameter("data");
		Operacoes op = new Operacoes();
		List<VoPedidosRegisto> listaTotal = new ArrayList<VoPedidosRegisto>();
		List<ConsultaRefMB> listaConsultaRefMB = new ArrayList<ConsultaRefMB>();
		
		Integer[] array = new Integer[]{Constants.REQUERIDO,Constants.CORRECTIVO};
		PesquisaAvancada pesquisaRefMb = new PesquisaAvancada();
		pesquisaRefMb.setNumPedido("");
		pesquisaRefMb.setMatricula("");
		pesquisaRefMb.setTipo(Constants.TIPO_TODOS);
		pesquisaRefMb.setData_inicio(data);
		pesquisaRefMb.setData_fim(data);
		session.setAttribute("pesquisaRefMb", pesquisaRefMb);
		

        Certificado certificadoPR = (Certificado)session.getAttribute("certificadoPR");
		
		BusinessPedidos bp = new BusinessPedidos();
                try {
        	        if(certificadoPR == null){
        	            certificadoPR = OperacoesCD.insereCertificadoPR(certificado, true);
        	            session.setAttribute("certificadoPR", certificadoPR);
        	        }
                    Utilizador utilizadorPR = EncodeDecodeUtils.encodeCertificadoToUtilizador(certificadoPR);
                    listaConsultaRefMB = bp.obtemPedidosReferenciaMultibanco(utilizadorPR, data);
                }catch(AutoOnlineException e){
			logger.error(e.getMessage(), e);
			return ErrorPageCommand.execute(request,response);
		}
		
		try
		{
			listaTotal = op.obtemPedidosCert(certificado.getDbID(), array, pesquisaRefMb);
			
			for (VoPedidosRegisto pedido : listaTotal) {
				VoRefMbPedido voRefMbPedido = null;
				if(pedido.getEstado() == Constants.REQUERIDO) {
					voRefMbPedido = pedido.getPedidoToRefMb();
				} else if(pedido.getEstado() == Constants.CORRECTIVO) {
					VoPedidosRegisto suprimento = pedido.getUltimoSuprimento();
					if(suprimento != null && suprimento.getEstado() == Constants.REQUERIDO) {
						voRefMbPedido = suprimento.getPedidoToRefMb();
					}
				}
				
				if (voRefMbPedido != null)
				{
					ConsultaRefMB refMB = new ConsultaRefMB();
					refMB.setNumPedido(pedido.getNumPedido());
					refMB.setMatricula(pedido.getMatricula());
					refMB.setMarca(pedido.getMarca());
					refMB.setNumQuadro(pedido.getNumQuadro());
					refMB.setEntidade(voRefMbPedido.getEntidade());
					refMB.setReferencia(voRefMbPedido.getReferencia());
					refMB.setValorPagamento(Apr.money(voRefMbPedido.getValor()));
					refMB.setDataLimitePagamento(Apr.date(voRefMbPedido.getDataLimite()));
					refMB.setTipo(pedido.getTipoRefMbApr());
					
					// filtra entradas duplicadas
					if(!existsRefMB(listaConsultaRefMB, refMB)) {
						listaConsultaRefMB.add(refMB);
					}
				}
			}
			
			session.setAttribute("listaConsultaRefMB", listaConsultaRefMB);
		}
		catch(Exception e){
			logger.error(e.getMessage(), e);
			
			System.out.println(e);
			
			return ErrorPageCommand.execute(request,response);
		}
			
		return page;
	}

	private static boolean existsRefMB(List<ConsultaRefMB> listaConsultaRefMB,
			ConsultaRefMB refMB) {
		boolean foundRefMB = false;
		Iterator<ConsultaRefMB> it = listaConsultaRefMB.iterator();
		while (it.hasNext() && !foundRefMB) {
			ConsultaRefMB refMbInList = it.next();
			if(refMbInList.getReferencia() != null) {
				foundRefMB = refMB.getReferencia().equals(refMbInList.getReferencia());
			}
		}
		return foundRefMB;
	}
}
