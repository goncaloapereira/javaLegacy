/**
 * 
 */
package novabase.itij.autoonline.web.cmd;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import mockit.Delegate;
import mockit.Mocked;
import mockit.NonStrictExpectations;
//import mockit.UsingMocksAndStubs; Deprecated
import novabase.itij.autoonline.bean.Validacoes;
import novabase.itij.autoonline.data.VoDocumentos;
import novabase.itij.autoonline.data.VoPedidosRegisto;
import novabase.itij.autoonline.mock.MockAppPropertiesQld;
import novabase.itij.autoonline.mock.MockUtils;

import org.junit.Before;

import application.properties.Constants;
import autoonline.certificado.Certificado;

/**
 * @author hfernandes
 */
//@UsingMocksAndStubs({MockUtils.class, MockAppPropertiesQld.class})
public class RegistoPedido4CommandTestBase {

	@Mocked HttpServletRequest request;
	
	@Mocked HttpServletResponse response;
	
	@Mocked HttpSession session;
	
	protected Certificado certificadoAny;
	
	protected VoPedidosRegisto pedido;
	
	protected VoPedidosRegisto pedido2;
	
	protected Validacoes validacoes;
	
	protected ArrayList<VoDocumentos> docs;
	
	/**
	 * @throws java.lang.Exception
	 */
	@Before
	public void setUp() throws Exception {
		
		certificadoAny = new Certificado();
		certificadoAny.setTipo("ANY");
		
		pedido = new VoPedidosRegisto();
		pedido.setValorImpostoSelo(0D);
		
		pedido2 = new VoPedidosRegisto();
		pedido2.setValorImpostoSelo(0D);
		
		docs = new ArrayList<VoDocumentos>();
		
		validacoes = new Validacoes();
		
		new NonStrictExpectations() {
			@SuppressWarnings({"rawtypes", "unused"})
			private final Delegate requestDelegate = new Delegate() {
				final Map<String, Object> attributes = new HashMap<String, Object>();

				Object getAttribute(String key) {
					return attributes.get(key);
				}

				void setAttribute(String key, Object value) {
					attributes.put(key, value);
				}
			};
			
			@SuppressWarnings({"rawtypes", "unused"})
			private final Delegate sessionDelegate = new Delegate() {
				final Map<String, Object> attributes = new HashMap<String, Object>();

				Object getAttribute(String key) {
					return attributes.get(key);
				}

				void setAttribute(String key, Object value) {
					attributes.put(key, value);
				}
			};

			{
				// mock request
				request.getAttribute(anyString); result = requestDelegate;
				request.setAttribute(anyString, any); result = requestDelegate;
				request.getSession(); result = session;
				
				// mock session
				session.getAttribute(anyString); result = sessionDelegate;
				session.setAttribute(anyString, any); result = sessionDelegate;
			}
		};
	}

	public static void prepareValidacoesTipoPedido(String tipoPedido, Validacoes validacoes) {
		if (Constants.TIPO_COMPRAVENDA.equals(tipoPedido)) {
			validacoes.setCompravenda(true);
		} else if (Constants.TIPO_COMPRAVENDA_RESERVA.equals(tipoPedido)) {
			validacoes.setCompravenda(true);
			validacoes.setReserva(true);
		} else if (Constants.TIPO_COMPRAVENDA_LOCACAO.equals(tipoPedido)) {
			validacoes.setCompravenda(true);
			validacoes.setLocacao(true);
		} else if (Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA.equals(tipoPedido)) {
			validacoes.setCompravenda(true);
			validacoes.setExtincaoReserva(true);
		} else if (Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO.equals(tipoPedido)) {
			validacoes.setCompravenda(true);
			validacoes.setExtincaoLocacao(true);
		} else if (Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA.equals(tipoPedido)) {
			validacoes.setCompravenda(true);
			validacoes.setHipotecaVoluntaria(true);
		} else if (Constants.TIPO_COMPRAVENDA_CANCELAMENTOHIPOTECA.equals(tipoPedido)) {
			validacoes.setCompravenda(true);
			validacoes.setCancelamentoHipoteca(true);
		} else if (Constants.TIPO_COMPRAVENDA_LOCACAO.equals(tipoPedido)) {
			validacoes.setCompravenda(true);
			validacoes.setLocacao(true);
		} else if (Constants.TIPO_LOCACAO.equals(tipoPedido)) {
			validacoes.setLocacao(true);
		} else if (Constants.TIPO_EXTINCAORESERVA.equals(tipoPedido)) {
			validacoes.setExtincaoReserva(true);
		} else if (Constants.TIPO_EXTINCAOLOCACAO.equals(tipoPedido)) {
			validacoes.setExtincaoLocacao(true);
		} else if (Constants.TIPO_ALTERACAONOME_MORADA.equals(tipoPedido)) {
			validacoes.setAlteracaoNomeMorada(true);
			validacoes.setAlteracaoNome(true);
			validacoes.setAlteracaoMorada(true);
		} else if (Constants.TIPO_ALTERACAONOME.equals(tipoPedido)) {
			validacoes.setAlteracaoNomeMorada(true);
			validacoes.setAlteracaoNome(true);
		} else if (Constants.TIPO_ALTERACAOMORADA.equals(tipoPedido)) {
			validacoes.setAlteracaoNomeMorada(true);
			validacoes.setAlteracaoMorada(true);
		} else if (Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO.equals(tipoPedido)) {
			validacoes.setTransmissaoLocatario(true);
		} else if (Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR.equals(tipoPedido)) {
			validacoes.setTransmissaoLocador(true);
		} else if (Constants.TIPO_ALTERACAOLOCACAO.equals(tipoPedido)) {
			validacoes.setAlteracaoLocacao(true);
		} else if (Constants.TIPO_HIPOTECALEGAL.equals(tipoPedido)) {
			validacoes.setHipotecaLegal(true);
		} else if (Constants.TIPO_HIPOTECAJUDICIAL.equals(tipoPedido)) {
			validacoes.setHipotecaJudicial(true);
		} else if (Constants.TIPO_HIPOTECAVOLUNTARIA.equals(tipoPedido)) {
			validacoes.setHipotecaVoluntaria(true);
		} else if (Constants.TIPO_CANCELAMENTOHIPOTECA.equals(tipoPedido)) {
			validacoes.setCancelamentoHipoteca(true);
		} else if (Constants.TIPO_TRANSMISSAODOACAO.equals(tipoPedido)) {
			validacoes.setTransmissaoDoacao(true);
		} else if (Constants.TIPO_TRANSMISSAOPARTILHAHERANCA.equals(tipoPedido)) {
			validacoes.setTransmissaoPartilhaHeranca(true);
		} else if (Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO.equals(tipoPedido)) {
			validacoes.setTransmissaoPartilhaDivorcio(true);
		} else if (Constants.TIPO_SEGUNDAVIAMATRICULA.equals(tipoPedido)) {
			validacoes.setSegundaViaMatricula(true);
		} else if (Constants.TIPO_REGISTOACCAO.equals(tipoPedido)) {
			validacoes.setRegistoAccao(true);
		} else if (Constants.TIPO_CANCELAMENTOREGISTOACCAO.equals(tipoPedido)) {
			validacoes.setCancelamentoRegistoAccao(true);
		} else if (Constants.TIPO_DECISAOJUDICIAL.equals(tipoPedido)) {
			validacoes.setDecisaoJudicial(true);
		} else if (Constants.TIPO_CANCELAMENTOPENHORA.equals(tipoPedido)) {
			validacoes.setCancelamentoPenhora(true);
		} else if (Constants.TIPO_TRANSMISSAOFUSAO.equals(tipoPedido)) {
			validacoes.setTransmissaoFusao(true);
		} else if (Constants.TIPO_CANCELAMENTOMATRICULA.equals(tipoPedido)) {
			validacoes.setCancelamentoMatricula(true);
		} 
	}
	
	protected void setPedido(double valor, String isencao, int numDias) {
		pedido.setIsencaoPagamento(isencao);
		
	}
	
	protected VoPedidosRegistoBuilder prepare(VoPedidosRegisto pedido) {
		return new VoPedidosRegistoBuilder(pedido);
	}
	
	public static class VoPedidosRegistoBuilder {

		private VoPedidosRegisto pedido;

		public VoPedidosRegistoBuilder(VoPedidosRegisto pedido) {
			this.pedido = pedido;
		}

		public VoPedidosRegistoBuilder emolumento(double valorEmolumento) {
			pedido.setValor(valorEmolumento);
			return this;
		}

		public VoPedidosRegistoBuilder diasParaSubmissao(int numDias) {
			pedido.setDataContrato(getIntervaloDias(numDias));
			pedido.setDataNegocio(pedido.getDataContrato());
			return this;
		}

		public VoPedidosRegistoBuilder isento(String isento) {
			pedido.setIsencaoPagamento(isento);
			return this;
		}
		
	}

	protected static Date getIntervaloDias(int numDias) {
		Calendar calendar = Calendar.getInstance();
		calendar.add(Calendar.DAY_OF_MONTH, -numDias);
		calendar.add(Calendar.MINUTE, -1);
		return calendar.getTime();
	}

	protected void mockInvocation() {
		new NonStrictExpectations() {
			{
				request.getParameter("requestTimestamp"); result = "123";
				session.getAttribute("sessionTimestamp"); result = "123";
				session.getAttribute("certificado"); result = certificadoAny;
				session.getAttribute("pedido"); result = pedido;
				session.getAttribute("pedido2"); result = pedido2;
				session.getAttribute("docs"); result = docs;
				session.getAttribute("validacoes"); result = validacoes;
			}
		};
	}

}
