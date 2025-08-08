package novabase.itij.autoonline.web.cmd;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import novabase.itij.autoonline.Apr;
import novabase.itij.autoonline.bean.Validacoes;
import novabase.itij.autoonline.business.BusinessPedidos;
import novabase.itij.autoonline.data.VoDocumentos;
import novabase.itij.autoonline.data.VoIntervenientes;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import novabase.itij.autoonline.data.VoSuprimentos;
import novabase.itij.autoonline.web.CertificadosController;

import org.apache.log4j.Logger;

import application.properties.Constants;
import autoonline.certificado.Certificado;

public class RegistoPedido5Command {

	private static Logger logger = Logger.getLogger(RegistoPedido5Command.class);
			
	@SuppressWarnings("unchecked")
	public static String execute(HttpServletRequest request, HttpServletResponse response) {
            
                             String page = "/Certificados/registoPedido5.jsp";
		
		boolean bErro = false;
		String razao = "";
		boolean CASA = false;
		String emailAddr = "";
		String telemovel = "";
				
		HttpSession session = request.getSession();
		
		//comparar em cada passo se existe outro pedido em sessao
		String timestamp = Apr.nullToEmpty(request.getParameter("requestTimestamp"));
		if (session.getAttribute("sessionTimestamp") != null && !timestamp.equals(session.getAttribute("sessionTimestamp"))) {
	        request.setAttribute("razao", "timestamp");
	        return ErrorPageCommand.execute(request,response);
		}
                
                             // check declaration   
                             if (request.getParameterMap().containsKey("checkDeclararations")) {
                                    if(request.getAttribute("checkedDeclarations")==null){
                                        return RegistoPedido4Command.execute(request, response);  
                                    }
                                    request.removeAttribute("checkedDeclarations");
                             }     
                
                             VoPedidosRegisto pedido = (VoPedidosRegisto)session.getAttribute("pedido");   
                             Validacoes validacoes = (Validacoes)session.getAttribute("validacoes"); 
                             
                             Certificado certificado = (Certificado)session.getAttribute("certificado");		
		VoPedidosRegisto pedido2 = (VoPedidosRegisto)session.getAttribute("pedido2");
		VoIntervenientes intervSujA = (VoIntervenientes)session.getAttribute("intervSujA");
		VoIntervenientes intervSujP = (VoIntervenientes)session.getAttribute("intervSujP");
		VoIntervenientes intervSujL = (VoIntervenientes)session.getAttribute("intervSujL");
		VoIntervenientes intervSujU = (VoIntervenientes)session.getAttribute("intervSujU");
		VoIntervenientes intervRepA = (VoIntervenientes)session.getAttribute("intervRepA");
		VoIntervenientes intervRepP = (VoIntervenientes)session.getAttribute("intervRepP");
		VoIntervenientes intervRepL = (VoIntervenientes)session.getAttribute("intervRepL");
		ArrayList<VoDocumentos> docs = (ArrayList<VoDocumentos>)session.getAttribute("docs");
		
		ArrayList<VoIntervenientes> listaInterv = new ArrayList<VoIntervenientes>();
		
		if( pedido2 == null ? 
				pedido.getNumPedido() != null && Constants.CORRECTIVO!=pedido.getEstado() : 
				pedido.getNumPedido() != null && (Constants.CORRECTIVO!=pedido.getEstado() && Constants.CORRECTIVO!=pedido2.getEstado())) {
			
			// O pedido já está inserido e não é uma correcção. O utilizador clicou em refresh			
			//limpa sessao
			CertificadosController.removeSessionsDetalhe(request, response);
			
			request.setAttribute("numPedido", pedido.getNumPedido());
			PedidoDetalheResumidoCommand.execute(request, response);			
			
			return page;
		}
		
		if(pedido2 == null ?
				pedido.getEstado()==null || Constants.CORRECTIVO!=pedido.getEstado() : 
				(pedido.getEstado()==null || Constants.CORRECTIVO!=pedido.getEstado()) &&
				(pedido2.getEstado()==null || Constants.CORRECTIVO!=pedido2.getEstado())){
		
			//adesao ao Tribunal Arbitral do Centro de Arbitragem do Sector Automóvel
			if(request.getParameter("checkTribunal")!=null){
				CASA = true;
			}
			
			//estado do pedido
			pedido.setEstado(Constants.PENDENTE);
			if(("S").equals(pedido.getConfirmacaoOnline())){
				pedido.setEstado(Constants.REQUERIDO);			
			}
			if((validacoes.isCompravenda() || validacoes.isTransmissaoDoacao() || validacoes.isTransmissaoFusao()) && 
					validacoes.isRepA() && validacoes.isRepAcert() && validacoes.isRepP() && validacoes.isRepPcert()){
				pedido.setEstado(Constants.REQUERIDO);
			}

			if(Constants.TIPO_LOCACAO.equals(pedido.getTipoPedido()) || Constants.TIPO_EXTINCAORESERVA.equals(pedido.getTipoPedido()) || Constants.TIPO_EXTINCAOLOCACAO.equals(pedido.getTipoPedido()) || Constants.TIPO_ALTERACAONOME_MORADA.equals(pedido.getTipoPedido()) ||
				Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO.equals(pedido.getTipoPedido()) || Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR.equals(pedido.getTipoPedido()) || Constants.TIPO_ALTERACAOLOCACAO.equals(pedido.getTipoPedido()) ||
				Constants.TIPO_HIPOTECALEGAL.equals(pedido.getTipoPedido()) || Constants.TIPO_HIPOTECAJUDICIAL.equals(pedido.getTipoPedido()) || Constants.TIPO_HIPOTECAVOLUNTARIA.equals(pedido.getTipoPedido()) ||
				Constants.TIPO_CANCELAMENTOHIPOTECA.equals(pedido.getTipoPedido()) || Constants.TIPO_TRANSMISSAOPARTILHAHERANCA.equals(pedido.getTipoPedido()) || Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO.equals(pedido.getTipoPedido()) ||
				Constants.TIPO_SEGUNDAVIAMATRICULA.equals(pedido.getTipoPedido()) || Constants.TIPO_REGISTOACCAO.equals(pedido.getTipoPedido()) || Constants.TIPO_CANCELAMENTOREGISTOACCAO.equals(pedido.getTipoPedido()) || Constants.TIPO_DECISAOJUDICIAL.equals(pedido.getTipoPedido()) ||
				Constants.TIPO_CANCELAMENTOPENHORA.equals(pedido.getTipoPedido()) || Constants.TIPO_CERTIFICADOMATRICULAESPECIAL.equals(pedido.getTipoPedido())){
				pedido.setEstado(Constants.REQUERIDO);
			}
			if(Constants.TIPO_CANCELAMENTOMATRICULA.equals(pedido.getTipoPedido())){
				pedido.setEstado(Constants.PAGO);
				pedido.setValor(0.0);
				pedido.setValorImpostoSelo(0.0);
				pedido.setValorTotal(0.0);
			}			
			
			//aprovacao do pedido
			if(("V").equals(pedido.getConfirmacaoOnline())){
				pedido.setDocConfirmacao(intervSujP.getNumDocId());
				if(validacoes.isRepP()){
					pedido.setDocConfirmacao(intervRepP.getNumDocId());
				}
			}
			
			pedido.setDocumentoArquivado(0);		
			
			//Pedidos Compostos - insere os diferentes tipos de pedido na tabela VoPedidosRegisto
			if(Constants.TIPO_COMPRAVENDA_RESERVA.equals(pedido.getTipoPedido()) || Constants.TIPO_COMPRAVENDA_LOCACAO.equals(pedido.getTipoPedido()) || Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA.equals(pedido.getTipoPedido()) 
					|| Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO.equals(pedido.getTipoPedido()) || (Constants.TIPO_ALTERACAONOME_MORADA.equals(pedido.getTipoPedido()) && validacoes.isAlteracaoMorada() && validacoes.isAlteracaoNome())
					|| Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA.equals(pedido.getTipoPedido()) || Constants.TIPO_COMPRAVENDA_CANCELAMENTOHIPOTECA.equals(pedido.getTipoPedido())){
				pedido2.setDataNegocio(pedido.getDataNegocio());
				pedido2.setEstado(pedido.getEstado());
				pedido2.setMatricula(pedido.getMatricula());
				pedido2.setNumQuadro(pedido.getNumQuadro());
				pedido2.setMarca(pedido.getMarca());
				pedido2.setDocConfirmacao(pedido.getDocConfirmacao());
				pedido2.setTipoConfirmacao(pedido.getTipoConfirmacao());
				pedido2.setConfirmacaoOnline(pedido.getConfirmacaoOnline());
				pedido2.setRentacar(pedido.getRentacar());
				pedido2.setDocumentoArquivado(pedido.getDocumentoArquivado());			
				pedido2.setQuantiaReserva(pedido.getQuantiaReserva());
				pedido2.setClausulapenalReserva(pedido.getClausulapenalReserva());	
				pedido2.setDataContrato(pedido.getDataContrato());
				pedido2.setDataInicioLocacao(pedido.getDataInicioLocacao());	
				pedido2.setDataFimLocacao(pedido.getDataFimLocacao());		
				pedido2.setNumApresentacaoRegisto(pedido.getNumApresentacaoRegisto());
				pedido2.setDataApresentacaoRegisto(pedido.getDataApresentacaoRegisto());
				pedido2.setNomeAnterior(pedido.getNomeAnterior());
				pedido2.setQuantiaHpa(pedido.getQuantiaHpa());
			}	
			if(Constants.TIPO_COMPRAVENDA_RESERVA.equals(pedido.getTipoPedido())){
				pedido.setTipoPedido(Constants.TIPO_COMPRAVENDA);
				pedido.setCompostoCom(Constants.TIPO_RESERVA);
				pedido2.setTipoPedido(Constants.TIPO_RESERVA);
				pedido2.setCompostoCom(Constants.TIPO_COMPRAVENDA);
			}
			if(Constants.TIPO_COMPRAVENDA_LOCACAO.equals(pedido.getTipoPedido())){
				pedido.setTipoPedido(Constants.TIPO_COMPRAVENDA);
				pedido.setCompostoCom(Constants.TIPO_LOCACAO);
				pedido2.setTipoPedido(Constants.TIPO_LOCACAO);
				pedido2.setCompostoCom(Constants.TIPO_COMPRAVENDA);
			}
			if(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA.equals(pedido.getTipoPedido())){
				pedido.setTipoPedido(Constants.TIPO_COMPRAVENDA);
				pedido.setCompostoCom(Constants.TIPO_EXTINCAORESERVA);
				pedido2.setTipoPedido(Constants.TIPO_EXTINCAORESERVA);
				pedido2.setCompostoCom(Constants.TIPO_COMPRAVENDA);
			}
			if(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO.equals(pedido.getTipoPedido())){
				pedido.setTipoPedido(Constants.TIPO_COMPRAVENDA);
				pedido.setCompostoCom(Constants.TIPO_EXTINCAOLOCACAO);
				pedido2.setTipoPedido(Constants.TIPO_EXTINCAOLOCACAO);
				pedido2.setCompostoCom(Constants.TIPO_COMPRAVENDA);
			}
			if(Constants.TIPO_ALTERACAONOME_MORADA.equals(pedido.getTipoPedido())){
				if(validacoes.isAlteracaoNome()){
					pedido.setTipoPedido(Constants.TIPO_ALTERACAONOME);
					if(validacoes.isAlteracaoMorada()){
						pedido.setCompostoCom(Constants.TIPO_ALTERACAOMORADA);
						pedido2.setTipoPedido(Constants.TIPO_ALTERACAOMORADA);
						pedido2.setCompostoCom(Constants.TIPO_ALTERACAONOME);
					}
				} else {
					pedido.setTipoPedido(Constants.TIPO_ALTERACAOMORADA);
				}
			}
			if(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA.equals(pedido.getTipoPedido())){
				pedido.setTipoPedido(Constants.TIPO_COMPRAVENDA);
				pedido.setCompostoCom(Constants.TIPO_HIPOTECAVOLUNTARIA);
				pedido2.setTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA);
				pedido2.setCompostoCom(Constants.TIPO_COMPRAVENDA);
			}
			if(Constants.TIPO_COMPRAVENDA_CANCELAMENTOHIPOTECA.equals(pedido.getTipoPedido())){
				pedido.setTipoPedido(Constants.TIPO_COMPRAVENDA);
				pedido.setCompostoCom(Constants.TIPO_CANCELAMENTOHIPOTECA);
				pedido2.setTipoPedido(Constants.TIPO_CANCELAMENTOHIPOTECA);
				pedido2.setCompostoCom(Constants.TIPO_COMPRAVENDA);
			}
			
		} else if(Constants.CORRECTIVO==pedido.getEstado() || (pedido2 != null && Constants.CORRECTIVO==pedido2.getEstado()) ){
			request.setAttribute("correctivo", "S");
		}
	
		// Associar certificado e email aos intervenientes
		if(validacoes.isRepAcert()){
			intervRepA.setIdCertificado(Integer.valueOf(certificado.getDbID()));
			emailAddr = intervRepA.getEmail();
			telemovel = Apr.nullToEmpty(intervRepA.getTelefone());
		}
		if(validacoes.isRepPcert()){
			intervRepP.setIdCertificado(Integer.valueOf(certificado.getDbID()));
			emailAddr = intervRepP.getEmail();
			telemovel = Apr.nullToEmpty(intervRepP.getTelefone());
		}
		if(validacoes.isRepLcert()){
			intervRepL.setIdCertificado(Integer.valueOf(certificado.getDbID()));
			emailAddr = intervRepL.getEmail();
			telemovel = Apr.nullToEmpty(intervRepL.getTelefone());
		}
		if(Constants.TIPO_CERT_CIDADAO.equals(certificado.getTipo())){                                        
                        if((validacoes.isCompravenda() && validacoes.isLocacao()) || validacoes.isTransmissaoLocador()){
				intervSujL.setIdCertificado(Integer.valueOf(certificado.getDbID()));
				emailAddr = intervSujL.getEmail();
				telemovel = Apr.nullToEmpty(intervSujL.getTelefone());
                        }else if(validacoes.isTransferenciaPropriedadeEspecial() || validacoes.isTransferenciaPropriedadeALD()){
                                intervSujP.setIdCertificado(Integer.valueOf(certificado.getDbID()));
				emailAddr = intervSujP.getEmail();
				telemovel = Apr.nullToEmpty(intervSujP.getTelefone());
                        } else {
				intervSujA.setIdCertificado(Integer.valueOf(certificado.getDbID()));
				emailAddr = intervSujA.getEmail();
				telemovel = Apr.nullToEmpty(intervSujA.getTelefone());
                        }                                            
		}
		//email para aprovacao
		if(Constants.PENDENTE==pedido.getEstado()){
			emailAddr = intervRepP.getEmail()==null?intervSujP.getEmail():intervRepP.getEmail();
		}
	
		// qualidade dos intervenientes
		if(intervSujA!=null && intervSujA.getNome()!=null){
			intervSujA.setQualidade("SA");
			listaInterv.add(intervSujA);
		}
		if(intervSujP!=null && intervSujP.getNome()!=null){
			intervSujP.setQualidade("SP");
			listaInterv.add(intervSujP);
		}
		if(intervSujL!=null && intervSujL.getNome()!=null){
			intervSujL.setQualidade("SL");
			listaInterv.add(intervSujL);
		}
                            
		/*if(intervSujU!=null && (Constants.CORRECTIVO == pedido.getEstado() || (!intervSujU.isRemover() && intervSujU.getNome()!=null))){
			intervSujU.setQualidade("SU");
			listaInterv.add(intervSujU);
		}*/
                            if(intervSujU!=null && intervSujU.getNome()!=null){
			intervSujU.setQualidade("SU");
			listaInterv.add(intervSujU);
		}
		if(intervRepA!=null && intervRepA.getNome()!=null){
			intervRepA.setQualidade("RA");
			listaInterv.add(intervRepA);
		}
		if(intervRepP!=null && intervRepP.getNome()!=null){
			intervRepP.setQualidade("RP");
			listaInterv.add(intervRepP);
		}
		if(intervRepL!=null && intervRepL.getNome()!=null){
			intervRepL.setQualidade("RL");
			listaInterv.add(intervRepL);
		}
		
		String numPedido = "";		
		BusinessPedidos pedidoop = new BusinessPedidos(certificado.getDbID());

		try {
			if(pedido2 == null ?
					pedido.getEstado()==null || Constants.CORRECTIVO!=pedido.getEstado() : 
					(pedido.getEstado()==null || Constants.CORRECTIVO!=pedido.getEstado()) && 
					(pedido2.getEstado()==null || Constants.CORRECTIVO!=pedido2.getEstado())){
				//insere novo pedido na BD
				List<VoPedidosRegisto> pedidos = new ArrayList<VoPedidosRegisto>();
				pedidos.add(pedido);
				if(pedido2!=null && pedido2.getTipoPedido()!=null) {
					pedidos.add(pedido2);
				}
				
				numPedido = pedidoop.inserePedido_VO(pedidos, listaInterv, docs, emailAddr, certificado.getTipo(), CASA);
				logger.info("Foi inserido um novo pedido: " + numPedido);
				if("".equals(numPedido)){
					bErro = true;
					razao = "insereBD";
				}
				
			} else {
				boolean hasUnpresentedCorrections = false;
				List<VoSuprimentos> suprimentos = pedido.getPedidoToSuprimentos().getVoSuprimentos();
				List<VoSuprimentos> suprimentosPedido = pedido.getPedidoToSuprimentos().getVoSuprimentos();
				if(suprimentosPedido!=null && !suprimentosPedido.isEmpty()) suprimentos.addAll(suprimentosPedido); 
				if(pedido2 != null) {
					suprimentosPedido = pedido2.getPedidoToSuprimentos().getVoSuprimentos();
					if(suprimentosPedido!=null && !suprimentosPedido.isEmpty()) suprimentos.addAll(suprimentosPedido); 
				}
				for(VoSuprimentos suprimento: suprimentos) {
					Integer estadoSuprimento = suprimento.getSuprimentoFromSuprimentoPedido().getEstado();
					if(estadoSuprimento == Constants.REQUERIDO || estadoSuprimento == Constants.PAGO) {
						hasUnpresentedCorrections = true;
						break;
					}
				}
				if(!hasUnpresentedCorrections) {
					//altera pedido na BD
					numPedido = pedidoop.corrigePedido_VO(pedido, pedido2, listaInterv, docs, emailAddr, telemovel);
					logger.info("O pedido foi corrigido: " + numPedido);
				} else {
					logger.error("O pedido " + pedido.getNumPedido() + " não pode ser alterado porque existem suprimentos por pagar.");
					bErro = true;
					razao = "suprimentoNaoPago";
				}
			}			
						
		} catch (Exception e) {
			logger.error(e.getMessage(),e);
			bErro = true;
			razao = "insereBD";
		}		
		if(bErro || numPedido.equals("")){
			request.setAttribute("razao", razao);
			return ErrorPageCommand.execute(request,response);		
		} else {
		
			//limpa sessao
			CertificadosController.removeSessionsDetalhe(request, response);
			
			request.setAttribute("numPedido", numPedido);
			PedidoDetalheResumidoCommand.execute(request, response);			
		}		

		return page;
	}      
}
