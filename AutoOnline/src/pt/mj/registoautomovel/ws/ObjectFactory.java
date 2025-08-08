
package pt.mj.registoautomovel.ws;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the pt.mj.registoautomovel.ws package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _RegistoAutomovelException_QNAME = new QName("http://ws.registoautomovel.mj.pt/", "RegistoAutomovelException");
    private final static QName _ObtemDadosPagamentoActoResponse_QNAME = new QName("http://ws.registoautomovel.mj.pt/", "obtemDadosPagamentoActoResponse");
    private final static QName _ObtemDadosPagamentoActo_QNAME = new QName("http://ws.registoautomovel.mj.pt/", "obtemDadosPagamentoActo");
    private final static QName _AuthToken_QNAME = new QName("http://ws.registoautomovel.mj.pt/", "authToken");
    private final static QName _VerificaDadosVeiculoResponse_QNAME = new QName("http://ws.registoautomovel.mj.pt/", "verificaDadosVeiculoResponse");
    private final static QName _VerificaDadosVeiculo_QNAME = new QName("http://ws.registoautomovel.mj.pt/", "verificaDadosVeiculo");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: pt.mj.registoautomovel.ws
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link Veiculo }
     * 
     */
    public Veiculo createVeiculo() {
        return new Veiculo();
    }

    /**
     * Create an instance of {@link AuthToken }
     * 
     */
    public AuthToken createAuthToken() {
        return new AuthToken();
    }

    /**
     * Create an instance of {@link ObtemDadosPagamentoActoResponse }
     * 
     */
    public ObtemDadosPagamentoActoResponse createObtemDadosPagamentoActoResponse() {
        return new ObtemDadosPagamentoActoResponse();
    }

    /**
     * Create an instance of {@link VerificaDadosVeiculo }
     * 
     */
    public VerificaDadosVeiculo createVerificaDadosVeiculo() {
        return new VerificaDadosVeiculo();
    }

    /**
     * Create an instance of {@link ObtemDadosPagamentoActo }
     * 
     */
    public ObtemDadosPagamentoActo createObtemDadosPagamentoActo() {
        return new ObtemDadosPagamentoActo();
    }

    /**
     * Create an instance of {@link RegistoAutomovelException }
     * 
     */
    public RegistoAutomovelException createRegistoAutomovelException() {
        return new RegistoAutomovelException();
    }

    /**
     * Create an instance of {@link DadosPagamento }
     * 
     */
    public DadosPagamento createDadosPagamento() {
        return new DadosPagamento();
    }

    /**
     * Create an instance of {@link Emolumento }
     * 
     */
    public Emolumento createEmolumento() {
        return new Emolumento();
    }

    /**
     * Create an instance of {@link VerificaDadosVeiculoResponse }
     * 
     */
    public VerificaDadosVeiculoResponse createVerificaDadosVeiculoResponse() {
        return new VerificaDadosVeiculoResponse();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RegistoAutomovelException }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ws.registoautomovel.mj.pt/", name = "RegistoAutomovelException")
    public JAXBElement<RegistoAutomovelException> createRegistoAutomovelException(RegistoAutomovelException value) {
        return new JAXBElement<RegistoAutomovelException>(_RegistoAutomovelException_QNAME, RegistoAutomovelException.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtemDadosPagamentoActoResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ws.registoautomovel.mj.pt/", name = "obtemDadosPagamentoActoResponse")
    public JAXBElement<ObtemDadosPagamentoActoResponse> createObtemDadosPagamentoActoResponse(ObtemDadosPagamentoActoResponse value) {
        return new JAXBElement<ObtemDadosPagamentoActoResponse>(_ObtemDadosPagamentoActoResponse_QNAME, ObtemDadosPagamentoActoResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtemDadosPagamentoActo }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ws.registoautomovel.mj.pt/", name = "obtemDadosPagamentoActo")
    public JAXBElement<ObtemDadosPagamentoActo> createObtemDadosPagamentoActo(ObtemDadosPagamentoActo value) {
        return new JAXBElement<ObtemDadosPagamentoActo>(_ObtemDadosPagamentoActo_QNAME, ObtemDadosPagamentoActo.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AuthToken }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ws.registoautomovel.mj.pt/", name = "authToken")
    public JAXBElement<AuthToken> createAuthToken(AuthToken value) {
        return new JAXBElement<AuthToken>(_AuthToken_QNAME, AuthToken.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link VerificaDadosVeiculoResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ws.registoautomovel.mj.pt/", name = "verificaDadosVeiculoResponse")
    public JAXBElement<VerificaDadosVeiculoResponse> createVerificaDadosVeiculoResponse(VerificaDadosVeiculoResponse value) {
        return new JAXBElement<VerificaDadosVeiculoResponse>(_VerificaDadosVeiculoResponse_QNAME, VerificaDadosVeiculoResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link VerificaDadosVeiculo }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://ws.registoautomovel.mj.pt/", name = "verificaDadosVeiculo")
    public JAXBElement<VerificaDadosVeiculo> createVerificaDadosVeiculo(VerificaDadosVeiculo value) {
        return new JAXBElement<VerificaDadosVeiculo>(_VerificaDadosVeiculo_QNAME, VerificaDadosVeiculo.class, null, value);
    }

}
