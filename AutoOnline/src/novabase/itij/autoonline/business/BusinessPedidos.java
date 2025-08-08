/**
 * 
 */
package novabase.itij.autoonline.business;

import java.math.BigDecimal;
import java.rmi.RemoteException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import novabase.itij.autoonline.Apr;
import novabase.itij.autoonline.CreateAuditoria;
import novabase.itij.autoonline.MapperStubToDataReferenciaMultibanco;
import novabase.itij.autoonline.SerialClone;
import novabase.itij.autoonline.Utils;
import novabase.itij.autoonline.bean.ConsultaRefMB;
import novabase.itij.autoonline.data.VoCentroArbitral;
import novabase.itij.autoonline.data.VoDocumentos;
import novabase.itij.autoonline.data.VoEmissaoFactura;
import novabase.itij.autoonline.data.VoIntervenientes;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import novabase.itij.autoonline.data.VoRefMbPedido;
import novabase.itij.autoonline.data.VoSuprimentos;

import org.apache.cayenne.DataObject;
import org.apache.cayenne.QueryResponse;
import org.apache.cayenne.access.DataContext;
import org.apache.cayenne.exp.Expression;
import org.apache.cayenne.exp.ExpressionFactory;
import org.apache.cayenne.query.ProcedureQuery;
import org.apache.cayenne.query.SelectQuery;
import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.Logger;

import application.properties.Constants;
import autoonline.comunicacoes.Comunicacoes;
import autoonline.exception.AutoOnlineException;
import novabase.itij.autoonline.data.VoPedidosRegisto.VoPedidosRegistoList;
import novabase.itij.autoonline.ws.WsServiceFactory;
import pt.mj.igfej.schemas.data.utilizador.Utilizador;
import pt.mj.igfej.schemas.services.pr.referenciamultibanco.PRReferenciaMultibancoBusinessServiceFault;
import pt.mj.igfej.schemas.services.pr.referenciamultibanco.WsSrvPRReferenciaMultibancoStub;


/**
 * @author NB15762
 *
 */
public class BusinessPedidos extends BusinessCommon {

	private static Logger logger = Logger.getLogger(BusinessPedidos.class);
	
	
	public BusinessPedidos() {
		super();
	}
	
	public BusinessPedidos(String utilizador) {
		super(utilizador);
	}
	
	private void cleanContextForDataObject(DataObject obj) {
		
		try {
			if(obj.getObjectId() != null) {

				List<DataObject> l = new ArrayList<DataObject>();
				l.add(obj);
				ctx.unregisterObjects(l);
			}
			
		} catch (RuntimeException e) {
			logger.info(e.getMessage(), e);
		}
		 
	}
	
    public List<ConsultaRefMB> obtemPedidosReferenciaMultibanco(Utilizador utilizador, String dataPedido) throws AutoOnlineException{
        if(dataPedido == null || dataPedido.isEmpty())
            return null;
        
        Calendar datai = Calendar.getInstance();
        Calendar dataf = Calendar.getInstance();
        try {
            SimpleDateFormat formater = new SimpleDateFormat("dd-MM-yyyy");
            dataf.setTime(formater.parse(dataPedido));
            dataf.set(Calendar.HOUR_OF_DAY, 23);
            dataf.set(Calendar.MINUTE, 59);
            dataf.set(Calendar.SECOND, 59);
            dataf.set(Calendar.MILLISECOND, 999);
            datai.setTime(formater.parse(dataPedido));
            datai.set(Calendar.HOUR_OF_DAY, 0);
            datai.set(Calendar.MINUTE, 0);
            datai.set(Calendar.SECOND, 0);
            datai.set(Calendar.MILLISECOND, 0);
        } catch (ParseException ex) {
            logger.error("Error while parsing date", ex);
            throw new AutoOnlineException(ex.getMessage());
        }
        
        List<ConsultaRefMB> result = new ArrayList<>();
        
        
        WsSrvPRReferenciaMultibancoStub.PRReferenciaMultibancoPesquisar pes = new WsSrvPRReferenciaMultibancoStub.PRReferenciaMultibancoPesquisar();
        WsSrvPRReferenciaMultibancoStub.ArgPRReferenciaMultibancoPesquisar arg = new WsSrvPRReferenciaMultibancoStub.ArgPRReferenciaMultibancoPesquisar();
        WsSrvPRReferenciaMultibancoStub.TipoOutput tipoOutput = new WsSrvPRReferenciaMultibancoStub.TipoOutput();
        tipoOutput.setTipoOutput(0);
        
        WsSrvPRReferenciaMultibancoStub.OrigemType origem = new WsSrvPRReferenciaMultibancoStub.OrigemType();
        origem.setOrigemType(Constants.ORIGEM_ONLINE);
        arg.setOrigem(origem);
        
        arg.setDataRequisicaoInicio(datai);
        arg.setDataRequisicaoFim(dataf);
        arg.setUtilizadorId(utilizador.getId());
        
        pes.setAuditoria(CreateAuditoria.createAuditoriaReferenciaMultibanco(utilizador));
        pes.setTipoOutput(tipoOutput);
        pes.setArgumentos(arg);
        
        WsSrvPRReferenciaMultibancoStub.PRReferenciaMultibancoPesquisarResponse response = new WsSrvPRReferenciaMultibancoStub.PRReferenciaMultibancoPesquisarResponse();
        
        try {
            WsSrvPRReferenciaMultibancoStub service = WsServiceFactory.getWsReferenciaMultibanco();
            response = service.PRReferenciaMultibancoPesquisar(pes);
        } catch (org.apache.axis2.AxisFault ex) {
            logger.error("obtemPedidosReferenciaMultibanco : AxisFault");
            logger.error(ex.getMessage());
            throw new AutoOnlineException(ex.getMessage());
        } catch (RemoteException ex) {
            logger.error("obtemPedidosReferenciaMultibanco : RemoteException");
            logger.error(ex.getMessage());
            throw new AutoOnlineException(ex.getMessage());
        } catch (PRReferenciaMultibancoBusinessServiceFault ex) {
            logger.error("obtemPedidosReferenciaMultibanco : PRReferenciaMultibancoBusinessServiceFault");
            logger.error(ex.getMessage());
            throw new AutoOnlineException(ex.getMessage());
        }
        
        if(response.getDadosPesquisa() != null && response.getDadosPesquisa().getRefMultibanco() != null 
        && response.getDadosPesquisa().getRefMultibanco().length > 0){
            WsSrvPRReferenciaMultibancoStub.ReferenciaMultibancoInfo[] refs = response.getDadosPesquisa().getRefMultibanco();
                for(WsSrvPRReferenciaMultibancoStub.ReferenciaMultibancoInfo r : refs){
                    result.add(MapperStubToDataReferenciaMultibanco.ReferenciaMultibancoInfoStubToData(r));
                }
        }
        
        return result;
    }
	
	@SuppressWarnings("unchecked")
	public static String distribuiPedidoAConservatoria(String numPedido, DataContext extCtx) throws AutoOnlineException {
		
		ProcedureQuery query = new ProcedureQuery("distribuicao_pedidos_pck.atribui_conservatoria");
		query.addParameter("p_num_pedido", numPedido);
		QueryResponse result = extCtx.performGenericQuery(query);
		List outList = result.firstList();

		if(outList.size() >  0) {
			try {
				return ((Map<String, String>) outList.get(0)).get("codigo_conservatoria");
			} catch (Exception e) {
				
			}
		}
		throw new AutoOnlineException("Não foi possível distribuir o pedido com o número " + numPedido);
	}
	
	public String distribuiPedidoAConservatoria(String numPedido) throws AutoOnlineException {
		
		return distribuiPedidoAConservatoria(numPedido, ctx);
	}
	
	public String distribuiPedidoAConservatoria(VoPedidosRegisto pedido) throws AutoOnlineException {
		
		pedido.setCodConservatoria(distribuiPedidoAConservatoria(pedido.getNumPedido(), ctx));
		ctx.commitChanges();
		return pedido.getCodConservatoria();
	}

	public void removeDocumento(VoDocumentos doc) throws AutoOnlineException {
		
		try {
			ctx.deleteObject(doc);
			ctx.commitChanges();
		} catch (Exception e) {
			// 
		} 
	}
	
	public void createPedido(VoPedidosRegisto pedido, String numPedido) {
		
		pedido.setNumPedido(numPedido);
		pedido.setDataPedido(now);
		pedido.setCodConservatoria(Constants.CONSERVATORIA_INICIAL);
		pedido.setCriadoEm(now);
		pedido.setCriadoPor(utilizador);
		pedido.setAlteradoEm(now);
		pedido.setAlteradoPor(utilizador);
		
		if(Constants.TIPO_CANCELAMENTOMATRICULA.equals(pedido.getTipoPedido())){
			pedido.setDataPublicacao(now);
		}
		
		// limpa do datacontext, caso já lá exista
		cleanContextForDataObject(pedido);
		
		ctx.registerNewObject(pedido);
	}
	
	public String inserePedido_VO(VoPedidosRegisto pedido, ArrayList<VoIntervenientes> listaIntev, ArrayList<VoDocumentos> docs, String emailAddr, String tipoCertificado, boolean CASA) throws AutoOnlineException{
	
		List<VoPedidosRegisto> pedidos = new ArrayList<VoPedidosRegisto>();
		pedidos.add(pedido);
		return inserePedido_VO(pedidos, listaIntev, docs, emailAddr, tipoCertificado, CASA);
	}
	
	public String inserePedido_VO(List<VoPedidosRegisto> pedidos, ArrayList<VoIntervenientes> listaIntev, ArrayList<VoDocumentos> docs, String emailAddr, String tipoCertificado, boolean CASA) throws AutoOnlineException{
		String numPedido = null;
		StringBuffer log = new StringBuffer();
		
		
		// validação de diferentes matrículas nos actos de um pedido composto
		if (pedidos.size() > 1)
		{
			if(!pedidos.get(0).getMatricula().equals(pedidos.get(1).getMatricula())){
				log.append("Pedido Composto com Matrículas diferentes: " + pedidos.get(0).getMatricula() + " " +pedidos.get(1).getMatricula());
				logger.error(log.toString());
				return "";
			}
		}
		
		try {
			double valorReferencia = 0.0;
			numPedido = getNewNumeroPedido();
			
			for(int i=0; i < pedidos.size(); i++) {
				
				VoPedidosRegisto pedido = pedidos.get(i);
				createPedido(pedido, numPedido);
				
				if(pedido.getValorTotal()!=null){
					valorReferencia += pedido.getValorTotal().doubleValue();
				}
			}
			
			createIntervenientesForPedido(listaIntev, pedidos.get(0));
			
			if(pedidos.get(0).getEstado()==Constants.REQUERIDO){
				createReferenciaMb(valorReferencia, pedidos, false);
			}
					
			//insere documentos
			Iterator<VoDocumentos> it2 = docs.iterator();
			while(it2.hasNext()) {
				VoDocumentos docBD = it2.next();
				
				docBD.setNumPedido(numPedido);
				docBD.setEstado("Novo");
				docBD.setCriadoEm(now);
				docBD.setCriadoPor(utilizador);
				docBD.setAlteradoEm(now);
				docBD.setAlteradoPor(utilizador);
				
				cleanContextForDataObject(docBD);
				
				ctx.registerNewObject(docBD);
				
				docBD.setDocumentoFromPedido(pedidos.get(0));
			}
			
			//insere entrada na tabela CENTRO_ARBITRAL
			if(Constants.TIPO_CERT_CIDADAO.equals(tipoCertificado) && Constants.TIPO_CERT_CIDADAO.equals(pedidos.get(0).getTipoConfirmacao())){
				VoCentroArbitral centroArbitral = (VoCentroArbitral) ctx.newObject(VoCentroArbitral.class);
				centroArbitral.setNumPedido(numPedido);
				centroArbitral.setCriadoEm(now);
				centroArbitral.setCriadoPor(utilizador);
				centroArbitral.setAlteradoEm(now);
				centroArbitral.setAlteradoPor(utilizador);
				centroArbitral.setSujActivo("N");
				centroArbitral.setSujPassivo("N");
				if(CASA){
					centroArbitral.setSujActivo("S");
				} 
				cleanContextForDataObject(centroArbitral);
				centroArbitral.addToCentroArbitralFromPedido(pedidos.get(0));
			}
		    
			commitChanges();
			
			BusinessValidation bv = new BusinessValidation();
			if (!bv.cancelaCriacaoPedido(pedidos))
			{
				// Envio de Notificação via Email
				Comunicacoes comunicacao = new Comunicacoes();
				if(Constants.PENDENTE==pedidos.get(0).getEstado()){
					comunicacao.enviaTempalteConfirmacao(emailAddr, numPedido);
				
				} else if(pedidos.get(0).getPedidoToRefMb()!=null && pedidos.get(0).getPedidoToRefMb().getValor()!=null){
					
					//Double valor = Utils.arredondar(pedidos.get(0).getPedidoToRefMb().getValor(),2,0);
					BigDecimal valor = new BigDecimal(pedidos.get(0).getPedidoToRefMb().getValor()).setScale(2, BigDecimal.ROUND_HALF_UP); 
					comunicacao.enviaTempaltePagamento(emailAddr, pedidos.get(0).getNumPedido(), pedidos.get(0).getMatricula(), pedidos.get(0).getMarca(), 
							pedidos.get(0).getPedidoToRefMb().getEntidade(), pedidos.get(0).getPedidoToRefMb().getReferencia(), valor.toString(), Apr.date(pedidos.get(0).getPedidoToRefMb().getDataLimite()));
				}
			}
			else
			{
				// Elimina pedido da BD
				eliminaPedido(pedidos.get(0).getNumPedido(), ctx);
				throw new AutoOnlineException();
			}
			
			return numPedido;
			
		} catch (Exception e) {
			logger.error("Ocorreu um erro na criação do(s) pedido(s): " + pedidos);
			logger.error(e.getMessage(), e);
			rollbackChanges();
			throw new AutoOnlineException("Ocorreu um erro na criação do pedido.");
		}
	}
	
	public void insereRegistoInicial_VO(List<VoPedidosRegisto> pedidos, List<VoIntervenientes> listaInterv, String emailAddr) throws AutoOnlineException{
				
		try {
			double valorReferencia = 0.0;
			String numPedido = null;
			String emailTabela = "";
				
			for(int i=0; i < pedidos.size(); i++) {
				
				numPedido = getNewNumeroPedido();
				
				VoPedidosRegisto pedido = pedidos.get(i);
				createPedido(pedido, numPedido);
				
				if(pedido.getValorTotal()!=null){
					valorReferencia += pedido.getValorTotal().doubleValue();
				}			
			
				List<VoIntervenientes> novaLista = SerialClone.clone(listaInterv);
				createIntervenientesForPedido(novaLista, pedidos.get(i));
				
				emailTabela += "<tr><td>"+pedido.getNumPedido()+"</td><td>"+pedido.getMatricula()+"</td><td>"+pedido.getMarca()+"</td><td>"+Utils.formatMoneyValues(pedido.getValorTotal())+"</td></tr>";
			}
					
			createReferenciaMb(valorReferencia, pedidos, false);
			
			ctx.commitChanges();
						
			// Envio de Notificação via Email
			Comunicacoes comunicacao = new Comunicacoes();
			if(pedidos.get(0).getPedidoToRefMb().getValor()!=null){
				comunicacao.enviaTemplatePagamentoRegistoInicial(emailAddr, emailTabela, pedidos.get(0).getPedidoToRefMb().getEntidade(), pedidos.get(0).getPedidoToRefMb().getReferencia(), 
						Utils.formatMoneyValues(pedidos.get(0).getPedidoToRefMb().getValor()), Apr.date(pedidos.get(0).getPedidoToRefMb().getDataLimite()));
			}
		} catch (Exception e) {
			ctx.rollbackChanges();
			logger.error(e.getMessage(), e);
			throw new AutoOnlineException("Ocorreu um erro na criação do pedido.");
			
		}
	}
	
	public void inserePedidoApreensao(VoPedidosRegisto pedidoApreensao, List<VoIntervenientes> listaIntervs) throws AutoOnlineException{
		
		try {
			String numPedido = getNewNumeroPedido();
			
			/*
			// nb15759 INICIO Gerar ref MB
			double valorReferencia = 0.0;
			List<VoPedidosRegisto> pedidos = new ArrayList<VoPedidosRegisto>();
			pedidos.add(pedidoApreensao);
			createReferênciaMb(valorReferencia, pedidos, false);
			pedidoApreensao.setValor(valorReferencia);
			pedidoApreensao.setValorTotal(valorReferencia);
			// nb15759 FIM Gerar ref MB
			*/
			
			pedidoApreensao.setValor(null);
			pedidoApreensao.setValorTotal(null);
			
			createPedido(pedidoApreensao, numPedido);			
			createIntervenientesForPedido(listaIntervs, pedidoApreensao);

			ctx.commitChanges();
			
			BusinessValidation bv = new BusinessValidation();
			if (!bv.cancelaCriacaoPedidoApreensao(numPedido))
			{
				if(pedidoApreensao.getEstado() != Constants.RECUSADO) {
					distribuiPedidoAConservatoria(pedidoApreensao);
				}
			}
			else
			{
				// Elimina pedido da BD
				eliminaPedido(numPedido, ctx);
				throw new AutoOnlineException();
			}
		} catch (Exception e) {
			ctx.rollbackChanges();
			logger.error(e.getMessage(), e);
			throw new AutoOnlineException("Ocorreu um erro na criação do pedido.");
		}

	}
	
	public void insertPedidoPenhora(VoPedidosRegisto pedido, List<VoIntervenientes> intervenientes, VoEmissaoFactura factura) throws AutoOnlineException {
		
//		ctx = DataContext.createDataContext();
		
		String numPedido = getNewNumeroPedido();
		
		createPedido(pedido, numPedido);
		
		createIntervenientesForPedido(intervenientes, pedido);
		
		factura.setNumPedidoFk(numPedido);
		
		ctx.registerNewObject(factura);
		
//		ctx.commitChanges();
	}	

   	public String inserePedidoSuprimento(VoPedidosRegisto pedido, VoPedidosRegisto suprimento, 
															boolean commit) throws AutoOnlineException{
		String numPedido = null;
		try {
			numPedido = getNewNumeroPedido();
			suprimento.setMarca(pedido.getMarca());
			suprimento.setMatricula(pedido.getMatricula());
			suprimento.setNumQuadro(pedido.getNumQuadro());
			createPedido(suprimento, numPedido);
			VoSuprimentos suprimentoRel = (VoSuprimentos) ctx.newObject(VoSuprimentos.class);
			suprimentoRel.setCriadoPor(utilizador);
			suprimentoRel.setCriadoEm(now);
			suprimentoRel.setAlteradoPor(utilizador);
			suprimentoRel.setAlteradoEm(now);
			// Associar suprimento ao pedido
			suprimentoRel.setPedidoFromSuprimentoPedidos(pedido);
			suprimentoRel.setSuprimentoFromSuprimentoPedido(suprimento);
			
			if(commit) commitChanges();
			return numPedido;
			
		} catch (Exception e) {
			logger.error("Ocorreu um erro na criação do suprimento: " + suprimento);
			logger.error(e.getMessage(), e);
			if(commit)rollbackChanges();
			throw new AutoOnlineException("Ocorreu um erro na criação do suprimento.");
		}
	}
        
        public VoRefMbPedido criaReferenciaMbSuprimentos(VoPedidosRegistoList suprimentos) throws AutoOnlineException {
            return createReferenciaMb(suprimentos.getValorTotal(), suprimentos, false);
        }
        
        public VoRefMbPedido criaReferenciaMbSuprimentos(double valorReferencia, List<VoPedidosRegisto>suprimentos) throws AutoOnlineException {
		return createReferenciaMb(valorReferencia, suprimentos, false);		
	}
	
	public String corrigePedido_VO(VoPedidosRegisto pedido, VoPedidosRegisto pedido2, ArrayList<VoIntervenientes> listaIntev, ArrayList<VoDocumentos> docs, String emailAddr, String telemovel) throws AutoOnlineException{
		
//		DataContext context = DataContext.getThreadDataContext();
		
		try {
			VoPedidosRegisto suprimento = pedido.getUltimoSuprimento();
			if(suprimento != null && suprimento.getEstado() == Constants.APRESENTADO) {
				suprimento.setEstado(Constants.CONCLUIDO);
				suprimento.setAlteradoEm(now);
				suprimento.setAlteradoPor(utilizador);
			}
			pedido.setEstado(Constants.APRESENTADO);
			pedido.setAlteradoEm(now);
			pedido.setAlteradoPor(utilizador);
			
			if(pedido2!=null && pedido2.getTipoPedido()!=null){
				pedido2.setEstado(pedido.getEstado());
				pedido2.setAlteradoEm(now);
				pedido2.setAlteradoPor(utilizador);
				suprimento = pedido2.getUltimoSuprimento();
				if(suprimento != null && suprimento.getEstado() == Constants.APRESENTADO) {
					suprimento.setEstado(Constants.CONCLUIDO);
					suprimento.setAlteradoEm(now);
					suprimento.setAlteradoPor(utilizador);
				}
			}			
                                           
			//insere intervenientes		
			Iterator<VoIntervenientes> it = listaIntev.iterator();
			while(it.hasNext()) {
				VoIntervenientes i = it.next();
                                                          
                                                          i.setNumPedido(pedido.getNumPedido());   
                                
                                                          if (i.isRemover()){                                                                                                                          
                                                              ctx.deleteObject(i);
                                                              continue;
                                                          } 
								
				if(i.getCriadoEm() == null) {
					i.setCriadoEm(now);
				}
				if(i.getCriadoPor() == null) {
					i.setCriadoPor(utilizador);
				}
				i.setAlteradoEm(now);
				i.setAlteradoPor(utilizador);
					
				ctx.registerNewObject(i);
					
				i.addToIntervenienteFromPedido(pedido);
			}
			
			//insere documentos
			Iterator<VoDocumentos> it2 = docs.iterator();
			while(it2.hasNext()) {
				VoDocumentos docBD = it2.next();
							
				if(docBD.getNumPedido()==null){
					docBD.setNumPedido(pedido.getNumPedido());
					docBD.setEstado("Novo");
					docBD.setCriadoEm(now);
					docBD.setCriadoPor(utilizador);
					docBD.setAlteradoEm(now);
					docBD.setAlteradoPor(utilizador);
					
					cleanContextForDataObject(docBD);
					
					ctx.registerNewObject(docBD);
					
					docBD.setDocumentoFromPedido(pedido);
				}						
			}
                        
			ctx.commitChanges();                       
                                                    
                                            // log delete
                                           for (VoIntervenientes interv : listaIntev){
                                                if(interv.isRemover()){
                                                    logger.error("Interveniente Utilizador Removido <-> "+interv);
                                                }
                                           }                
                        
                                           return pedido.getNumPedido();
		} catch (Exception e) {
			ctx.rollbackChanges();
			logger.error(e.getMessage(), e);
			throw new AutoOnlineException("Ocorreu um erro na alteração do pedido.");
		}

	}
	
	public VoPedidosRegisto findSimpleByNumPedido(String numPedido) {
		Expression exp = ExpressionFactory.matchExp(VoPedidosRegisto.NUM_PEDIDO_PROPERTY, numPedido);
		SelectQuery query = new SelectQuery(VoPedidosRegisto.class, exp);
		
		return (VoPedidosRegisto) ctx.performQuery(query).get(0);
	}
	
	public void eliminaPedido(String numPedido, DataContext extCtx)
	{
		extCtx = DataContext.createDataContext();
		ProcedureQuery query = new ProcedureQuery("Limpa_Bd_Pck.por_num_pedido");
		query.addParameter("p_num_pedido", numPedido);
		extCtx.performGenericQuery(query);
		extCtx.commitChanges();
	}
	
	@SuppressWarnings("unchecked")
	public static void main(String[] args) {
		BasicConfigurator.configure();

		DataContext ctx = DataContext.createDataContext();
		Expression qualifier = ExpressionFactory.matchExp(VoPedidosRegisto.NUM_PEDIDO_PROPERTY, "1552/2008");
		SelectQuery query = new SelectQuery(VoPedidosRegisto.class, qualifier);
		
		List<VoPedidosRegisto> list = ctx.performQuery(query);
		
		String codConservatoria;
		try {
			codConservatoria = BusinessPedidos.distribuiPedidoAConservatoria("1552/2008", ctx);
		} catch (AutoOnlineException e) {
			e.printStackTrace();
			return;
		}
		
		System.out.println("Conservatoria: " + codConservatoria);

		if(codConservatoria != null) {
			for (Iterator<VoPedidosRegisto> iterator = list.iterator(); iterator.hasNext();) {
				VoPedidosRegisto voPedidosRegisto = (VoPedidosRegisto) iterator.next();
				
				voPedidosRegisto.setCodConservatoria(codConservatoria);
			}
			
			ctx.commitChanges();
		}
		
	}
}
