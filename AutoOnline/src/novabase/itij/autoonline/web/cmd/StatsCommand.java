package novabase.itij.autoonline.web.cmd;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

import application.properties.Constants;
import autoonline.codigos.Codigos;
import autoonline.exception.AutoOnlineException;
import autoonline.pedido.Operacoes;
import novabase.itij.autoonline.Apr;
import novabase.itij.autoonline.Utils;
import novabase.itij.autoonline.bean.Contabilidade;
import novabase.itij.autoonline.bean.PesquisaAvancada;
import novabase.itij.autoonline.bean.Relatorio;
import novabase.itij.autoonline.business.BusinessConservatorias;
import novabase.itij.autoonline.business.BusinessPesquisas;
import novabase.itij.autoonline.data.Conservatoria;
import novabase.itij.autoonline.data.VoPedidosRegisto;
 
@SuppressWarnings("deprecation")
public class StatsCommand {
	
	private static Logger logger = Logger.getLogger(StatsCommand.class);
	
	static boolean bErro = false;

	public static String execute(HttpServletRequest request, HttpServletResponse response) {
		
		String page = ErrorPageCommand.execute(request,response);
		HttpSession session = request.getSession();
		BusinessConservatorias bc = new BusinessConservatorias();
		
		bErro = false;
		session.removeAttribute("pedidoDetalhe");
		session.removeAttribute("listaTotal");
		session.removeAttribute("listaTotalBackoffice");
		session.removeAttribute("listaArquivo");
		session.removeAttribute("relatorio");
		
		String perfil = (session.getAttribute("perfil")==null)?"":(String)session.getAttribute("perfil");
		String tipoStats = (request.getParameter("tipo")==null)?"":(String)request.getParameter("tipo");
		
		String conserv="";
		if(("SA").equals(perfil)){
			conserv = (request.getParameter("conservatoria")==null)?"":(String)request.getParameter("conservatoria");
		}else{
			conserv = (String)session.getAttribute("entidade");
		}                
		
		String tipoPedido = (request.getParameter("tipoPedido")==null)?"":(String)request.getParameter("tipoPedido");
		String data_inicio = (request.getParameter("data_inicio")==null)?"":(String)request.getParameter("data_inicio");
		String data_fim = (request.getParameter("data_fim")==null)?"":(String)request.getParameter("data_fim");

		if(tipoStats.equals("B")){	//tab Relatorio	
			
			page = "/Conservatorias/backoffice.jsp";
			
			session.setAttribute("relatorio", "S");

			String estadoPedido = (request.getParameter("estadoPedido")==null)?"":(String)request.getParameter("estadoPedido");
			PesquisaAvancada pesquisaRelatorio = (PesquisaAvancada) session.getAttribute("pesquisaRelatorio");
			
			if(pesquisaRelatorio == null) {
				pesquisaRelatorio = new PesquisaAvancada();
				pesquisaRelatorio.setData_inicio("");
				pesquisaRelatorio.setData_fim("");
				pesquisaRelatorio.setTipo(Constants.TIPO_ALTERACAONOME_MORADA);
				pesquisaRelatorio.setEstados(new String[]{"2"});
			} else {
				pesquisaRelatorio.setEstados((request.getParameter("estadoPedido")==null)?(new String[]{""}):request.getParameterValues("estadoPedido"));
				pesquisaRelatorio.setData_inicio(data_inicio);
				pesquisaRelatorio.setData_fim(data_fim);
				pesquisaRelatorio.setTipo(tipoPedido);
			}		
			pesquisaRelatorio.setCodConservatoria(conserv);
			
			String nome_conserv="";
			if("Todas".equals(conserv)){
				nome_conserv = conserv;
			}else{
				try{
					Codigos cod = new Codigos();
					nome_conserv = cod.obtemNomeConservatoriaPorCodigo(conserv);
				}catch(Exception e){
					bErro=true;
					logger.error(e.getMessage(), e);
				}
			}
			
			session.setAttribute("listaConservatorias", bc.getOptionsConservatoria(conserv));
			session.setAttribute("pesquisaRelatorio", pesquisaRelatorio);
										
			String estadoPedidoDesc = "Todos";
			double totalValor = 0;
			int totalPedidos = 0;
			Relatorio relatorio = new Relatorio();
			
			Operacoes op = new Operacoes();
			
			if(!conserv.equals("") && !estadoPedido.equals("")){
				try{
					relatorio.setNomeConservatoria(nome_conserv);
					relatorio.setDataInicio(data_inicio);
					relatorio.setDataFim(data_fim);
					
					//calculo da tabela de valores a inserir no download 					
					ResultSet rs = op.obtemRelatorio(conserv, data_inicio, data_fim, tipoPedido);
					ArrayList<String[]> listaMontantes = new ArrayList<String[]>();
					while(rs.next()){	
						listaMontantes.add(new String[]{rs.getString(2),rs.getString(3),Utils.formatMoneyValues(rs.getString(4))});
						totalPedidos += rs.getInt(3); 
						totalValor += rs.getDouble(4);
						
						if(estadoPedido.equals(rs.getString(1))){
							estadoPedidoDesc = rs.getString(2);
						}
					}
					listaMontantes.add(new String[]{"",((Integer)totalPedidos).toString(),Utils.formatMoneyValues(((Double)totalValor).toString())});
					rs.close();
					op.closeConnection();
					relatorio.setMontantes(listaMontantes);
					relatorio.setEstadoPedidoDesc(estadoPedidoDesc);
										
					//lista de pedidos para apresentacao
					String estadosQuery ="";
					if(estadoPedido.equals("-1")){
						estadosQuery = "1,2,3,4,5,6,7,8,9";
					}else{
						estadosQuery = estadoPedido;
					}
					String tiposQuery ="";
					if(tipoPedido.equals(Constants.TIPO_TODOS)){
						tiposQuery = "'"+Constants.TIPO_COMPRAVENDA+"','"+Constants.TIPO_TRANSITORIO+"','"+Constants.TIPO_PENHORA+"','"+Constants.TIPO_APREENSAO+
									"','"+Constants.TIPO_RESERVA+"','"+Constants.TIPO_LOCACAO+"','"+Constants.TIPO_EXTINCAORESERVA+"','"+Constants.TIPO_EXTINCAOLOCACAO+
									"','"+Constants.TIPO_ALTERACAONOME+"','"+Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO+"','"+Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR+
									"','"+Constants.TIPO_ALTERACAOLOCACAO+"','"+Constants.TIPO_CANCELAMENTOMATRICULA+"','"+Constants.TIPO_CERTIDAOONLINE+
									"','"+Constants.TIPO_ALTERACAOMORADA+"','"+Constants.TIPO_REGISTOINICIAL+
									"','"+Constants.TIPO_HIPOTECALEGAL+"','"+Constants.TIPO_HIPOTECAJUDICIAL+"','"+Constants.TIPO_HIPOTECAVOLUNTARIA+
									"','"+Constants.TIPO_CANCELAMENTOHIPOTECA+"','"+Constants.TIPO_TRANSMISSAODOACAO+"','"+Constants.TIPO_TRANSMISSAOPARTILHAHERANCA+
									"','"+Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO+"','"+Constants.TIPO_SEGUNDAVIAMATRICULA+"','"+Constants.TIPO_REGISTOACCAO+
									"','"+Constants.TIPO_CANCELAMENTOREGISTOACCAO+"','"+Constants.TIPO_DECISAOJUDICIAL+"','"+Constants.TIPO_CANCELAMENTOPENHORA+
									"','"+Constants.TIPO_TRANSMISSAOFUSAO+"','"+Constants.TIPO_SUPRIMENTO+
                                                                        "','"+Constants.TIPO_CMP+
                                                                        "','"+Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL+"','"+Constants.TIPO_CERTIFICADOMATRICULAESPECIAL+
                                                                        "','"+Constants.TIPO_COMPRAVENDA_ALDESPECIAL+"'";  
					}else if(tipoPedido.equals(Constants.TIPO_ALTERACAONOME_MORADA)){
						tiposQuery = "'"+Constants.TIPO_ALTERACAONOME+"','"+Constants.TIPO_ALTERACAOMORADA+"'";
					}else{
						tiposQuery = "'"+tipoPedido+"'";
					}
					
					ArrayList<VoPedidosRegisto> pedidosRelatorio = new ArrayList<VoPedidosRegisto>(); 
					pedidosRelatorio = op.listaPedidosRelatorio(estadosQuery, conserv, data_inicio, data_fim, tiposQuery);					
					op.closeConnection();
					session.setAttribute("listaTotalBackoffice", pedidosRelatorio);
					
					//lista de pedidos para download
					ArrayList<String[]> listaResultados = new ArrayList<String[]>();
					Iterator<VoPedidosRegisto> it = pedidosRelatorio.iterator();
					while(it.hasNext()) {
						VoPedidosRegisto i = it.next();
					
						listaResultados.add(new String[]{i.getNumPedido(),Apr.date(i.getDataPedido()),Utils.formatMoneyValues(i.getValorTotal()),Apr.date(i.getDataPagamento()),
								Apr.date(i.getDataPublicacao()),i.getEstadoApr(),i.getMatricula(),Apr.value(i.getNumApresentacao()),Apr.datetime(i.getDataApresentacao()),i.getTipoPedidoApr()});
					}
					relatorio.setResultados(listaResultados);					
					session.setAttribute("relatorio_backoffice", relatorio);
					
				}catch(Exception e){
					bErro=true;
					logger.error(e.getMessage(), e);
				} finally {
					try {
						op.closeConnection();
					} catch (AutoOnlineException e) {
					}
				}
			}	 
			if(bErro){
				return ErrorPageCommand.execute(request,response);
			}		
		
		} else if(tipoStats.equals("E")){	//tab Estatistica
			
			page = getEstatisticas(request, response, conserv, data_inicio, data_fim, tipoPedido);
		
		} else if(tipoStats.equals("C")){	//tab Contabilidade			
		
			page = "/Conservatorias/contabilidade.jsp";
			
			String nome_conserv="";			
			if("Todas".equals(conserv)){
				nome_conserv = conserv;
			
			} else {
				try{
					Codigos cod = new Codigos();
					nome_conserv = cod.obtemNomeConservatoriaPorCodigo(conserv);
				}catch(Exception e){
					logger.error(e.getMessage(), e);
					return ErrorPageCommand.execute(request,response);
				}
			}
			
			String listaConservatorias="";
			if(!("SA").equals(perfil)){
				//utilizadores e administradores das conservatorias
				listaConservatorias = "<option selected value='"+conserv+"'>" + nome_conserv + "</option>";
			
			} else {
				//administradores gerais
				listaConservatorias = bc.getOptionsConservatoria(conserv);
				listaConservatorias += "<option "+("Todas".equals(conserv)?"selected":"")+" value='Todas'>Todas</option>";
			}						
			
			session.setAttribute("listaConservatorias", listaConservatorias);
			
			if(!conserv.equals("")){
				try{				
					//pesquisa de Contabilidade em sessao
					PesquisaAvancada pesquisa = new PesquisaAvancada();
					if((data_inicio.equals("") || data_fim.equals("")) && session.getAttribute("pesquisaContabilidade")!=null){
						pesquisa = (PesquisaAvancada) session.getAttribute("pesquisaContabilidade");
						data_inicio = pesquisa.getData_inicio();
						data_fim = pesquisa.getData_fim();
					}		
					
					if(!(("").equals(data_inicio) || ("").equals(data_fim))){
						
						pesquisa.setData_inicio(data_inicio);
						pesquisa.setData_fim(data_fim);
						session.setAttribute("pesquisaContabilidade", pesquisa);
											
						Operacoes op = new Operacoes();
						Object[] array = new Object[]{2,7,9,8,3,4,5,6};
						
						int numTotalCompraVenda=0; int numTotalTransitorio=0; int numTotalPenhora=0; int numTotalCertidao=0;
						int numTotalReserva=0; int numTotalLocacao=0; int numTotalExtincaoReserva=0; int numTotalExtincaoLocacao=0;
						int numTotalAlteracaoNome=0; int numTotalTransLocacaoLocatario=0; int numTotalTransLocacaoLocador=0; int numTotalAlteracaoLocacao=0;
						@SuppressWarnings("unused")
						int numTotalCancelaMatricula=0; int numTotalAlteracaoMorada=0; int numTotalRegistoInicial=0;
						int numTotalHipotecaLegal=0; int numTotalHipotecaJudicial=0; int numTotalHipotecaVoluntaria=0; int numTotalCancelamentoHipoteca=0;
						int numTotalTransDoacao=0; int numTotalTransPartilhaHeranca=0; int numTotalTransPartilhaDivorcio=0; int numTotalSegundaViaMatricula=0;
						int numTotalRegistoAccao=0; int numTotalCancelaRegistoAccao=0; int numTotalDecisaoJudicial=0; int numTotalCancelamentoPenhora=0;
						int numTotalTransFusao=0; int numTotalSuprimentos=0;
                                                int numTotalTransferenciaPropriedadeEspecial = 0;int numTotalCertificadoMatriculaEspecial = 0;  
                                                int numTotalTransferenciaALDEspecial = 0;
                                                int numTotalCMP=0;
	
						double emolTotalCompraVenda=0.0; double emolTotalTransitorio=0.0; double emolTotalPenhora=0.0; double emolTotalReserva=0.0;
						double emolTotalLocacao=0.0; double emolTotalExtincaoReserva=0.0; double emolTotalExtincaoLocacao=0.0; double emolTotalAlteracaoNome=0.0;
						double emolTotalTransLocacaoLocatario=0.0; double emolTotalTransLocacaoLocador=0.0; double emolTotalAlteracaoLocacao=0.0; 
						@SuppressWarnings("unused")
						double emolTotalCancelaMatricula=0.0; double emolTotalAlteracaoMorada=0.0; double emolTotalRegistoInicial=0.0;	
						double emolTotalHipotecaLegal=0.0; double emolTotalHipotecaJudicial=0.0; double emolTotalHipotecaVoluntaria=0.0;
						double emolTotalCancelamentoHipoteca=0.0; double emolTotalTransDoacao=0.0; double emolTotalTransPartilhaHeranca=0.0;
						double emolTotalTransPartilhaDivorcio=0.0; double emolTotalSegundaViaMatricula=0.0; double emolTotalRegistoAccao=0.0;
						double emolTotalCancelaRegistoAccao=0.0; double emolTotalDecisaoJudicial=0.0; double emolTotalCancelamentoPenhora=0.0;
						double emolTotalTransFusao=0.0; double emolTotalSuprimentos=0.0;
                                                double emolTotalTransferenciaPropriedadeEspecial = 0.0; double emolTotalCertificadoMatriculaEspecial = 0.0;
                                                double emolTotalTransferenciaALDEspecial = 0.0;
                                                double emolTotalCMP=0.0;
						
						String listaPedido = "";
						
						if("Todas".equals(conserv)){
							listaPedido = op.validaValoresPedidos(conserv,data_inicio,data_fim);
						}
						
						ArrayList<Conservatoria> conservatorias = op.criaListaConservatorias();
						HashMap<String, Contabilidade> result = op.contabilidade(pesquisa, array, nome_conserv);
						ArrayList<Contabilidade> listaTotal = new ArrayList<Contabilidade>();
									
						// para cada conservatoria
						for(int i=0;i<conservatorias.size();i++){
							if(result.get(conservatorias.get(i).getNome())!=null){
								Contabilidade cont = (Contabilidade)result.get(conservatorias.get(i).getNome());
								listaTotal.add(cont);
								
								numTotalCompraVenda += cont.getNumCompraVenda();
								numTotalTransitorio += cont.getNumTransitorio();
								numTotalPenhora += cont.getNumPenhora();
								numTotalCertidao += cont.getNumCertidao();	
								numTotalReserva += cont.getNumReserva();
								numTotalLocacao += cont.getNumLocacao();
								numTotalExtincaoReserva += cont.getNumExtincaoReserva();
								numTotalExtincaoLocacao += cont.getNumExtincaoLocacao();
								numTotalAlteracaoNome += cont.getNumAlteracaoNome();
								numTotalAlteracaoMorada += cont.getNumAlteracaoMorada();
								numTotalTransLocacaoLocatario+= cont.getNumTransLocacaoLocatario();
								numTotalTransLocacaoLocador += cont.getNumTransLocacaoLocador();
								numTotalAlteracaoLocacao += cont.getNumAlteracaoLocacao();
								//numTotalCancelaMatricula += cont.getNumCancelaMatricula();
								numTotalRegistoInicial += cont.getNumRegistoInicial();
								numTotalHipotecaLegal += cont.getNumHipotecaLegal();
								numTotalHipotecaJudicial += cont.getNumHipotecaJudicial();
								numTotalHipotecaVoluntaria += cont.getNumHipotecaVoluntaria();
								numTotalCancelamentoHipoteca += cont.getNumCancelamentoHipoteca();
								numTotalTransDoacao += cont.getNumTransDoacao();
								numTotalTransPartilhaHeranca += cont.getNumTransPartilhaHeranca();
								numTotalTransPartilhaDivorcio += cont.getNumTransPartilhaDivorcio();
								numTotalSegundaViaMatricula += cont.getNumSegundaViaMatricula();
								numTotalRegistoAccao += cont.getNumRegistoAccao();
								numTotalCancelaRegistoAccao += cont.getNumCancelaRegistoAccao();
								numTotalDecisaoJudicial += cont.getNumDecisaoJudicial();
								numTotalCancelamentoPenhora += cont.getNumCancelamentoPenhora();
								numTotalTransFusao += cont.getNumTransFusao();
								numTotalSuprimentos += cont.getNumSuprimentos();
                                                                numTotalTransferenciaPropriedadeEspecial += cont.getNumTransferenciaPropriedadeEspecial();
                                                                numTotalCertificadoMatriculaEspecial += cont.getNumCertificadoMatriculaEspecial();
                                                                numTotalTransferenciaALDEspecial += cont.getNumTransferenciaALDEspecial();
                                                                numTotalCMP += cont.getNumCMP(); //added @ 28/06/2016
	
								emolTotalCompraVenda += cont.getValorCompraVenda();
								emolTotalTransitorio += cont.getValorTransitorio();
								emolTotalPenhora += cont.getValorPenhora();
								emolTotalReserva += cont.getValorReserva();
								emolTotalLocacao += cont.getValorLocacao();
								emolTotalExtincaoReserva += cont.getValorExtincaoReserva();
								emolTotalExtincaoLocacao += cont.getValorExtincaoLocacao();
								emolTotalAlteracaoNome += cont.getValorAlteracaoNome();
								emolTotalAlteracaoMorada += cont.getValorAlteracaoMorada();
								emolTotalTransLocacaoLocatario += cont.getValorTransLocacaoLocatario();
								emolTotalTransLocacaoLocador += cont.getValorTransLocacaoLocador();
								emolTotalAlteracaoLocacao += cont.getValorAlteracaoLocacao();
								//emolTotalCancelaMatricula += cont.getValorCancelaMatricula();
								emolTotalRegistoInicial += cont.getValorRegistoInicial();
								emolTotalHipotecaLegal += cont.getValorHipotecaLegal();
								emolTotalHipotecaJudicial += cont.getValorHipotecaJudicial();
								emolTotalHipotecaVoluntaria += cont.getValorHipotecaVoluntaria();
								emolTotalCancelamentoHipoteca += cont.getValorCancelamentoHipoteca();
								emolTotalTransDoacao += cont.getValorTransDoacao();
								emolTotalTransPartilhaHeranca += cont.getValorTransPartilhaHeranca();
								emolTotalTransPartilhaDivorcio += cont.getValorTransPartilhaDivorcio();
								emolTotalSegundaViaMatricula += cont.getValorSegundaViaMatricula();
								emolTotalRegistoAccao += cont.getValorRegistoAccao();
								emolTotalCancelaRegistoAccao += cont.getValorCancelaRegistoAccao();
								emolTotalDecisaoJudicial += cont.getValorDecisaoJudicial();
								emolTotalCancelamentoPenhora += cont.getValorCancelamentoPenhora();
								emolTotalTransFusao += cont.getValorTransFusao();
								emolTotalSuprimentos += cont.getValorSuprimentos();
                                                                emolTotalTransferenciaPropriedadeEspecial += cont.getValorTransferenciaPropriedadeEspecial();
                                                                emolTotalCertificadoMatriculaEspecial += cont.getValorCertificadoMatriculaEspecial();
                                                                emolTotalTransferenciaALDEspecial += cont.getValorTransferenciaALDEspecial();
                                                                emolTotalCMP += cont.getValorCMP(); //added @ 28/06/2016
							}
						}
						
						if(("SA").equals(perfil)){
							//totais
							Contabilidade contTotal = new Contabilidade();
							Contabilidade contCertidoes = new Contabilidade();
		
							contTotal.setNumCompraVenda(numTotalCompraVenda);
							contTotal.setNumTransitorio(numTotalTransitorio);
							contTotal.setNumPenhora(numTotalPenhora);
							contTotal.setNumReserva(numTotalReserva);
							contTotal.setNumLocacao(numTotalLocacao);
							contTotal.setNumExtincaoReserva(numTotalExtincaoReserva);
							contTotal.setNumExtincaoLocacao(numTotalExtincaoLocacao);
							contTotal.setNumAlteracaoNome(numTotalAlteracaoNome);
							contTotal.setNumAlteracaoMorada(numTotalAlteracaoMorada);
							contTotal.setNumTransLocacaoLocatario(numTotalTransLocacaoLocatario);
							contTotal.setNumTransLocacaoLocador(numTotalTransLocacaoLocador);
							contTotal.setNumAlteracaoLocacao(numTotalAlteracaoLocacao);
							//contTotal.setNumCancelaMatricula(numTotalCancelaMatricula);
							contTotal.setNumRegistoInicial(numTotalRegistoInicial);
							contTotal.setNumHipotecaLegal(numTotalHipotecaLegal);
							contTotal.setNumHipotecaJudicial(numTotalHipotecaJudicial);
							contTotal.setNumHipotecaVoluntaria(numTotalHipotecaVoluntaria);
							contTotal.setNumCancelamentoHipoteca(numTotalCancelamentoHipoteca);
							contTotal.setNumTransDoacao(numTotalTransDoacao);
							contTotal.setNumTransPartilhaHeranca(numTotalTransPartilhaHeranca);
							contTotal.setNumTransPartilhaDivorcio(numTotalTransPartilhaDivorcio);
							contTotal.setNumSegundaViaMatricula(numTotalSegundaViaMatricula);
							contTotal.setNumRegistoAccao(numTotalRegistoAccao);
							contTotal.setNumCancelaRegistoAccao(numTotalCancelaRegistoAccao);
							contTotal.setNumDecisaoJudicial(numTotalDecisaoJudicial);
							contTotal.setNumCancelamentoPenhora(numTotalCancelamentoPenhora);
							contTotal.setNumTransFusao(numTotalTransFusao);
							contTotal.setNumSuprimentos(numTotalSuprimentos);
                                                        contTotal.setNumTransferenciaPropriedadeEspecial(numTotalTransferenciaPropriedadeEspecial);
                                                        contTotal.setNumCertificadoMatriculaEspecial(numTotalCertificadoMatriculaEspecial);
                                                        contTotal.setNumTransferenciaALDEspecial(numTotalTransferenciaALDEspecial);
                                                        contTotal.setNumCMP(numTotalCMP); //added @ 28/06/2016
							
							contTotal.setValorCompraVenda(emolTotalCompraVenda);
							contTotal.setValorTransitorio(emolTotalTransitorio);
							contTotal.setValorPenhora(emolTotalPenhora);
							contTotal.setValorReserva(emolTotalReserva);
							contTotal.setValorLocacao(emolTotalLocacao);
							contTotal.setValorExtincaoReserva(emolTotalExtincaoReserva);
							contTotal.setValorExtincaoLocacao(emolTotalExtincaoLocacao);
							contTotal.setValorAlteracaoNome(emolTotalAlteracaoNome);
							contTotal.setValorAlteracaoMorada(emolTotalAlteracaoMorada);
							contTotal.setValorTransLocacaoLocatario(emolTotalTransLocacaoLocatario);
							contTotal.setValorTransLocacaoLocador(emolTotalTransLocacaoLocador);
							contTotal.setValorAlteracaoLocacao(emolTotalAlteracaoLocacao);
							//contTotal.setValorCancelaMatricula(emolTotalCancelaMatricula);
							contTotal.setValorRegistoInicial(emolTotalRegistoInicial);
							contTotal.setValorHipotecaLegal(emolTotalHipotecaLegal);
							contTotal.setValorHipotecaJudicial(emolTotalHipotecaJudicial);
							contTotal.setValorHipotecaVoluntaria(emolTotalHipotecaVoluntaria);
							contTotal.setValorCancelamentoHipoteca(emolTotalCancelamentoHipoteca);
							contTotal.setValorTransDoacao(emolTotalTransDoacao);
							contTotal.setValorTransPartilhaHeranca(emolTotalTransPartilhaHeranca);
							contTotal.setValorTransPartilhaDivorcio(emolTotalTransPartilhaDivorcio);
							contTotal.setValorSegundaViaMatricula(emolTotalSegundaViaMatricula);
							contTotal.setValorRegistoAccao(emolTotalRegistoAccao);
							contTotal.setValorCancelaRegistoAccao(emolTotalCancelaRegistoAccao);
							contTotal.setValorDecisaoJudicial(emolTotalDecisaoJudicial);
							contTotal.setValorCancelamentoPenhora(emolTotalCancelamentoPenhora);
							contTotal.setValorTransFusao(emolTotalTransFusao);
							contTotal.setValorSuprimentos(emolTotalSuprimentos);
                                                        contTotal.setValorTransferenciaPropriedadeEspecial(emolTotalTransferenciaPropriedadeEspecial);
                                                        contTotal.setValorCertificadoMatriculaEspecial(emolTotalCertificadoMatriculaEspecial);
                                                        contTotal.setValorTransferenciaALDEspecial(emolTotalTransferenciaALDEspecial);
                                                        contTotal.setValorCMP(emolTotalCMP); //added @ 28/06/2016                                                        
						
							contTotal.setNumTotal(numTotalCompraVenda+numTotalTransitorio+numTotalPenhora+numTotalReserva+numTotalLocacao+numTotalExtincaoReserva+
													numTotalExtincaoLocacao+numTotalAlteracaoNome+numTotalAlteracaoMorada+numTotalTransLocacaoLocatario+
													numTotalTransLocacaoLocador+numTotalAlteracaoLocacao/*+numTotalCancelaMatricula*/+numTotalRegistoInicial+
													numTotalHipotecaLegal+numTotalHipotecaJudicial+numTotalHipotecaVoluntaria+numTotalCancelamentoHipoteca+
													numTotalTransDoacao+numTotalTransPartilhaHeranca+numTotalTransPartilhaDivorcio+numTotalSegundaViaMatricula+
													numTotalRegistoAccao+numTotalCancelaRegistoAccao+numTotalDecisaoJudicial+numTotalCancelamentoPenhora+
													numTotalTransFusao+numTotalSuprimentos+
                                                                                                        numTotalTransferenciaPropriedadeEspecial + numTotalCertificadoMatriculaEspecial+
                                                                                                        numTotalTransferenciaALDEspecial+
                                                                                                        numTotalCMP);

							contTotal.setNomeConservatoria("Total (por tipo de pedido)");
							listaTotal.add(contTotal);
						
							contCertidoes.setNumTotal(numTotalCertidao);
							contCertidoes.setNomeConservatoria("Total de Certidões");
							listaTotal.add(contCertidoes);
							
							// Contagem dos pedidos pagos fora do prazo
							Contabilidade contPagosForaPrazo = op.obtemPedidosPagosForaPrazo(pesquisa, conserv);
							listaTotal.add(contPagosForaPrazo);
						}
										
						session.setAttribute("listaTotalContabilidade", listaTotal);
						
						//lista de pedidos para download
						Relatorio relatorio = new Relatorio();
						ArrayList<String[]> listaResultados = new ArrayList<String[]>();
						Iterator<Contabilidade> it = listaTotal.iterator();
						while(it.hasNext()) {
							Contabilidade i = it.next();
						
							listaResultados.add(new String[]{
									i.getNomeConservatoria(),
									Integer.toString(i.getNumAlteracaoLocacao()),
									i.getValorAlteracaoLocacao(true),
									/*Integer.toString(i.getNumCancelaMatricula()),
									i.getValorCancelaMatricula(true),*/
									Integer.toString(i.getNumCompraVenda()),
									i.getValorCompraVenda(true),
									Integer.toString(i.getNumExtincaoLocacao()),
									i.getValorExtincaoLocacao(true),
									Integer.toString(i.getNumExtincaoReserva()),
									i.getValorExtincaoReserva(true),
									Integer.toString(i.getNumLocacao()),
									i.getValorLocacao(true),
									Integer.toString(i.getNumPenhora()),
									i.getValorPenhora(true),
									Integer.toString(i.getNumAlteracaoNome()),
									i.getValorAlteracaoNome(true),
									Integer.toString(i.getNumAlteracaoMorada()),
									i.getValorAlteracaoMorada(true),
									Integer.toString(i.getNumReserva()),
									i.getValorReserva(true),
									Integer.toString(i.getNumTransitorio()),
									i.getValorTransitorio(true),
									Integer.toString(i.getNumTransLocacaoLocador()),
									i.getValorTransLocacaoLocador(true),
									Integer.toString(i.getNumTransLocacaoLocatario()),
									i.getValorTransLocacaoLocatario(true),
									Integer.toString(i.getNumRegistoInicial()),
									i.getValorRegistoInicial(true),
									Integer.toString(i.getNumHipotecaLegal()),
									i.getValorHipotecaLegal(true),								
									Integer.toString(i.getNumHipotecaJudicial()),
									i.getValorHipotecaJudicial(true),								
									Integer.toString(i.getNumHipotecaVoluntaria()),
									i.getValorHipotecaVoluntaria(true),								
									Integer.toString(i.getNumCancelamentoHipoteca()),
									i.getValorCancelamentoHipoteca(true),								
									Integer.toString(i.getNumTransDoacao()),
									i.getValorTransDoacao(true),								
									Integer.toString(i.getNumTransPartilhaHeranca()),
									i.getValorTransPartilhaHeranca(true),								
									Integer.toString(i.getNumTransPartilhaDivorcio()),
									i.getValorTransPartilhaDivorcio(true),								
									Integer.toString(i.getNumSegundaViaMatricula()),
									i.getValorSegundaViaMatricula(true),								
									Integer.toString(i.getNumRegistoAccao()),
									i.getValorRegistoAccao(true),
									Integer.toString(i.getNumCancelaRegistoAccao()),
									i.getValorCancelaRegistoAccao(true),
									Integer.toString(i.getNumDecisaoJudicial()),
									i.getValorDecisaoJudicial(true),
									Integer.toString(i.getNumCancelamentoPenhora()),
									i.getValorCancelamentoPenhora(true),
									Integer.toString(i.getNumTransFusao()),
									i.getValorTransFusao(true),
                                                                        Integer.toString(i.getNumTransferenciaPropriedadeEspecial()),
                                                                        i.getValorTransferenciaPropriedadeEspecial(true),
                                                                        Integer.toString(i.getNumCertificadoMatriculaEspecial()),
                                                                        i.getValorCertificadoMatriculaEspecial(true),
                                                                        Integer.toString(i.getNumTransferenciaALDEspecial()),
                                                                        i.getValorTransferenciaALDEspecial(true),                                                                               
									Integer.toString(i.getNumSuprimentos()),
									i.getValorSuprimentos(true),
                                                                        // added 29/06/2016
                                                                        Integer.toString(i.getNumCMP()),
                                                                        i.getValorCMP(true),
                                                                        // end 
									Integer.toString(i.getNumTotal()),
									i.getValorTotalCons(true)
									});
							
						}
						relatorio.setDataInicio(data_inicio);
						relatorio.setDataFim(data_fim);
						relatorio.setResultados(listaResultados);					
						session.setAttribute("relatorio_contabilidade", relatorio);													
						session.setAttribute("alerta_pedidos", listaPedido);
	
					}
				}catch(Exception e){
					logger.error(e.getMessage(), e);
					bErro=true;
				}
			}
			if(bErro){
				return ErrorPageCommand.execute(request,response);
			}
		}
			
		return page;	
	}
	
	public static String executeBack(HttpServletRequest request, HttpServletResponse response) {
		
		String page = "/Conservatorias/backoffice.jsp";		
		return page;
	}
	
	private static String getEstatisticas(HttpServletRequest request, HttpServletResponse response, String conserv, String data_inicio, String data_fim, String tipoPedido) {
		
		String page = "/Conservatorias/estatistica.jsp";
		
		HttpSession session = request.getSession();
		
		BusinessConservatorias bc = new BusinessConservatorias();
		session.setAttribute("listaConservatorias", bc.getOptionsConservatoria(conserv));
		
		String lista_pedidos = "";
		String perfil = (session.getAttribute("perfil")==null)?"":(String)session.getAttribute("perfil");
		
		int N_Pedidos_Totais_A=0; int N_Pedidos_Totais_C=0; int N_Pedidos_Totais_S=0; int N_Pedidos_Totais_R=0; int N_Pedidos_Totais_N=0; int N_Pedidos_Totais_NIF=0;
		int N_Pedidos_Recusados_A=0; int N_Pedidos_Recusados_C=0; int N_Pedidos_Recusados_S=0; int N_Pedidos_Recusados_R=0; int N_Pedidos_Recusados_N=0; int N_Pedidos_Recusados_NIF=0;
		int N_Pedidos_Concluidos_A=0; int N_Pedidos_Concluidos_C=0; int N_Pedidos_Concluidos_S=0; int N_Pedidos_Concluidos_R=0; int N_Pedidos_Concluidos_N=0; int N_Pedidos_Concluidos_NIF=0;
		int N_Pedidos_Cancelados_A=0; int N_Pedidos_Cancelados_C=0; int N_Pedidos_Cancelados_S=0; int N_Pedidos_Cancelados_R=0; int N_Pedidos_Cancelados_N=0;  int N_Pedidos_Cancelados_NIF=0;
		
		//int Recusas_A=0; int Recusas_C=0; int Recusas_S=0; int Recusas_R=0; int Recusas_N=0; int Recusas_NIF=0;
		int Rejeicoes_A=0; int Rejeicoes_C=0; int Rejeicoes_S=0; int Rejeicoes_R=0; int Rejeicoes_N=0; int Rejeicoes_NIF=0;
		
		int Totais_Pedidos=0; int Totais_Recusas=0; int Totais_Rejeicoes=0; int Totais_Cancelados=0; int Totais_Concluidos=0;
				
		if(!conserv.equals("")){
			
			Operacoes op = new Operacoes();
			try {
				
				for(int step = 1; step < 4; step++) {
					ResultSet rs = op.getEstatistica(conserv, data_inicio, data_fim, tipoPedido, step);
					
					while(rs.next()){
						String tipo = rs.getString(1); 
						String estado = rs.getString(2);
						int num = rs.getInt(3);
						
						if(tipo.equals(Constants.TIPO_CERT_ADVOGADO)){
							if(estado.equals("3")){
								N_Pedidos_Recusados_A += num;
							}else if(estado.equals("4")){
								N_Pedidos_Concluidos_A += num;
							}else if(estado.equals("5")){
								N_Pedidos_Cancelados_A += num;
							}
							N_Pedidos_Totais_A += num;
						}
						else if(tipo.equals(Constants.TIPO_CERT_CIDADAO)){
							if(estado.equals("3")){
								N_Pedidos_Recusados_C += num;
							}else if(estado.equals("4")){
								N_Pedidos_Concluidos_C += num;
							}else if(estado.equals("5")){
								N_Pedidos_Cancelados_C += num;
							}
							N_Pedidos_Totais_C += num;
						}
						else if(tipo.equals(Constants.TIPO_CERT_SOLICITADOR)){
							if(estado.equals("3")){
								N_Pedidos_Recusados_S += num;
							}else if(estado.equals("4")){
								N_Pedidos_Concluidos_S += num;
							}else if(estado.equals("5")){
								N_Pedidos_Cancelados_S += num;
							}
							N_Pedidos_Totais_S += num;
						}
						else if(tipo.equals(Constants.TIPO_CERT_REVENDEDOR)){
							if(estado.equals("3")){
								N_Pedidos_Recusados_R += num;
							}else if(estado.equals("4")){
								N_Pedidos_Concluidos_R += num;
							}else if(estado.equals("5")){
								N_Pedidos_Cancelados_R += num;
							}
							N_Pedidos_Totais_R += num;
						}
						else if(tipo.equals(Constants.TIPO_CERT_NOTARIO)){
							if(estado.equals("3")){
								N_Pedidos_Recusados_N += num;
							}else if(estado.equals("4")){
								N_Pedidos_Concluidos_N += num;
							}else if(estado.equals("5")){
								N_Pedidos_Cancelados_N += num;
							}
							N_Pedidos_Totais_N += num;
						}
						else if(tipo.equals(Constants.TIPO_CERT_CONTRIBUINTE)){
							if(estado.equals("3")){
								N_Pedidos_Recusados_NIF += num;
							}else if(estado.equals("4")){
								N_Pedidos_Concluidos_NIF += num;
							}else if(estado.equals("5")){
								N_Pedidos_Cancelados_NIF += num;
							}
							N_Pedidos_Totais_NIF += num;
						}
						
						Totais_Pedidos += num;
					}
					rs.close();
					op.closeConnection();					
				}	
				
				//executa calculo de certidoes permanentes para administrador geral
				int Totais_Certidao = 0; int Total_Certidao_Canceladas = 0; int Total_Certidao_Concluidas = 0;				
				if(Constants.PERFIL_SUPERADMIN.equals(perfil)){
					BusinessPesquisas bp = new BusinessPesquisas();
					List<Integer[]> listaCertidoes = new ArrayList<Integer[]>();
					PesquisaAvancada pesquisa = new PesquisaAvancada();
					pesquisa.setData_inicio(data_inicio);
					pesquisa.setData_fim(data_fim);
					pesquisa.setTipo(Constants.TIPO_CERTIDAOONLINE);
					pesquisa.setArquivo("");
					pesquisa.setCodConservatoria("");
					pesquisa.setMatricula("");
					pesquisa.setNumPedido("");
					
					listaCertidoes = bp.numCertidoes(pesquisa);
					
					for (Iterator<Integer[]> iterator = listaCertidoes.iterator(); iterator.hasNext();) {
						Integer[] array = (Integer[]) iterator.next();
						
						if(Constants.CANCELADO==array[0]){
							Total_Certidao_Canceladas=array[1];
						} else if(Constants.CONCLUIDO==array[0]){
							Total_Certidao_Concluidas=array[1];
						}
						Totais_Certidao += array[1];
					}									
				}				
					
				Totais_Cancelados = N_Pedidos_Cancelados_A + N_Pedidos_Cancelados_C + N_Pedidos_Cancelados_S + N_Pedidos_Cancelados_R + N_Pedidos_Cancelados_N + N_Pedidos_Cancelados_NIF;
				Totais_Concluidos = N_Pedidos_Concluidos_A + N_Pedidos_Concluidos_C + N_Pedidos_Concluidos_S + N_Pedidos_Concluidos_R + N_Pedidos_Concluidos_N + N_Pedidos_Concluidos_NIF;
				Totais_Recusas = N_Pedidos_Recusados_A + N_Pedidos_Recusados_C + N_Pedidos_Recusados_S + N_Pedidos_Recusados_R + N_Pedidos_Recusados_N + N_Pedidos_Recusados_NIF;
				Totais_Rejeicoes = Rejeicoes_A + Rejeicoes_C + Rejeicoes_S + Rejeicoes_R + Rejeicoes_N + Rejeicoes_NIF;
								
				lista_pedidos +="<tr><td>----</td><td>"+N_Pedidos_Totais_A+"</td><td>----</td><td>----</td>" +
				                    "<td>"+N_Pedidos_Recusados_A+"</td><td>"+Rejeicoes_A+"</td>" +
					                "<td>"+N_Pedidos_Cancelados_A+"</td><td>"+N_Pedidos_Concluidos_A+"</td>" +
					                "<td>----</td><td>advogado</td>" +
					            "</tr>"+
								"<tr><td>----</td><td>"+N_Pedidos_Totais_C+"</td><td>----</td><td>----</td>" +
                   					"<td>"+N_Pedidos_Recusados_C+"</td><td>"+Rejeicoes_C+"</td>" +
	                   				"<td>"+N_Pedidos_Cancelados_C+"</td><td>"+N_Pedidos_Concluidos_C+"</td>" +
	                    			"<td>----</td><td>cidadão</td>" +
	                  			"</tr>"+
								"<tr><td>----</td><td>"+N_Pedidos_Totais_S+"</td><td>----</td><td>----</td>" +
			                  		"<td>"+N_Pedidos_Recusados_S+"</td><td>"+Rejeicoes_S+"</td>" +
				                  	"<td>"+N_Pedidos_Cancelados_S+"</td><td>"+N_Pedidos_Concluidos_S+"</td>" +
				                    "<td>----</td><td>solicitador</td>" +
				              	"</tr>"+
								"<tr><td>----</td><td>"+N_Pedidos_Totais_R+"</td><td>----</td><td>----</td>" +
                 					"<td>"+N_Pedidos_Recusados_R+"</td><td>"+Rejeicoes_R+"</td>" +
	                   				"<td>"+N_Pedidos_Cancelados_R+"</td><td>"+N_Pedidos_Concluidos_R+"</td>" +
	                    			"<td>----</td><td>revendedor</td>" +
	                  			"</tr>"+
	                  			"<tr><td>----</td><td>"+N_Pedidos_Totais_N+"</td><td>----</td><td>----</td>" +
	             					"<td>"+N_Pedidos_Recusados_N+"</td><td>"+Rejeicoes_N+"</td>" +
	                   				"<td>"+N_Pedidos_Cancelados_N+"</td><td>"+N_Pedidos_Concluidos_N+"</td>" +
	                    			"<td>----</td><td>notário</td>" +
	                  			"</tr>"+
	                  			"<tr><td>----</td><td>"+N_Pedidos_Totais_NIF+"</td><td>----</td><td>----</td>" +
	             					"<td>"+N_Pedidos_Recusados_NIF+"</td><td>"+Rejeicoes_NIF+"</td>" +
	                   				"<td>"+N_Pedidos_Cancelados_NIF+"</td><td>"+N_Pedidos_Concluidos_NIF+"</td>" +
	                    			"<td>----</td><td>contribuintes</td>" +
	                  			"</tr>"+
								"<tr><td>TOTAL</td><td>"+Totais_Pedidos+"</td><td>----</td><td>----</td>" +
 	                  				"<td>"+Totais_Recusas+"</td><td>"+Totais_Rejeicoes+"</td>" +
                     				"<td>"+Totais_Cancelados+"</td><td>"+Totais_Concluidos+"</td>" +
                      				"<td>----</td><td>----</td>" +
                  				"</tr>";
				
				if(Constants.PERFIL_SUPERADMIN.equals(perfil)){
					lista_pedidos += "<tr><td>TOTAL CERTIDÕES</td><td>"+Totais_Certidao+"</td><td>----</td><td>----</td>" +
					      				"<td>----</td><td>----</td>" +
					     				"<td>"+Total_Certidao_Canceladas+"</td><td>"+Total_Certidao_Concluidas+"</td>" +
					      				"<td>----</td><td>----</td>" +
					  				"</tr>";					
				}								
					
				session.setAttribute("tabelaEstatistica", lista_pedidos);

				//bean relatorio usado para download
				Relatorio relatorio = new Relatorio();
				relatorio.setDataInicio(data_inicio);
				relatorio.setDataFim(data_fim);				
				ArrayList<String[]> listaResultados = new ArrayList<String[]>();
				listaResultados.add(new String[]{"",""+N_Pedidos_Totais_A,"","",""+N_Pedidos_Recusados_A,""+Rejeicoes_A,""+N_Pedidos_Cancelados_A,
													""+N_Pedidos_Concluidos_A,"","advogado"});
				listaResultados.add(new String[]{"",""+N_Pedidos_Totais_C,"","",""+N_Pedidos_Recusados_C,""+Rejeicoes_C,""+N_Pedidos_Cancelados_C,
													""+N_Pedidos_Concluidos_C,"","cidadão"});
				listaResultados.add(new String[]{"",""+N_Pedidos_Totais_S,"","",""+N_Pedidos_Recusados_S,""+Rejeicoes_S,""+N_Pedidos_Cancelados_S,
													""+N_Pedidos_Concluidos_S,"","solicitador"});
				listaResultados.add(new String[]{"",""+N_Pedidos_Totais_R,"","",""+N_Pedidos_Recusados_R,""+Rejeicoes_R,""+N_Pedidos_Cancelados_R,
													""+N_Pedidos_Concluidos_R,"","revendedor"});
				listaResultados.add(new String[]{"",""+N_Pedidos_Totais_N,"","",""+N_Pedidos_Recusados_N,""+Rejeicoes_N,""+N_Pedidos_Cancelados_N,
													""+N_Pedidos_Concluidos_N,"","notário"});
				listaResultados.add(new String[]{"",""+N_Pedidos_Totais_NIF,"","",""+N_Pedidos_Recusados_NIF,""+Rejeicoes_NIF,""+N_Pedidos_Cancelados_NIF,
													""+N_Pedidos_Concluidos_NIF,"","contribuintes"});
				listaResultados.add(new String[]{"TOTAL",""+Totais_Pedidos,"","",""+Totais_Recusas,""+Totais_Rejeicoes,""+Totais_Cancelados,
													""+Totais_Concluidos,"",""});
				if(Constants.PERFIL_SUPERADMIN.equals(perfil)){
					listaResultados.add(new String[]{"TOTAL CERTIDÕES",""+Totais_Certidao,"","","","",""+Total_Certidao_Canceladas,
							""+Total_Certidao_Concluidas,"",""});					
				}
				relatorio.setResultados(listaResultados);
				session.setAttribute("relatorio_estatistica", relatorio);	
				
			}catch(Exception e){
				logger.error(e.getMessage(), e);
				bErro=true;
			} finally {
				try {
					op.closeConnection();
				} catch (AutoOnlineException e) {
				}
			}				
		}	 
		if(bErro){
			return ErrorPageCommand.execute(request,response);
		}	
		
		return page;
	}
}
