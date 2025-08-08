
package pt.mj.registoautomovel.ws;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for dadosPagamento complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="dadosPagamento">
 *   &lt;complexContent>
 *     &lt;extension base="{http://ws.registoautomovel.mj.pt/}baseVO">
 *       &lt;sequence>
 *         &lt;element name="emolumento" type="{http://ws.registoautomovel.mj.pt/}emolumento" minOccurs="0"/>
 *         &lt;element name="situacao" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="veiculo" type="{http://ws.registoautomovel.mj.pt/}veiculo" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "dadosPagamento", propOrder = {
    "emolumento",
    "situacao",
    "veiculo"
})
public class DadosPagamento
    extends BaseVO
{

    protected Emolumento emolumento;
    protected String situacao;
    protected Veiculo veiculo;

    /**
     * Gets the value of the emolumento property.
     * 
     * @return
     *     possible object is
     *     {@link Emolumento }
     *     
     */
    public Emolumento getEmolumento() {
        return emolumento;
    }

    /**
     * Sets the value of the emolumento property.
     * 
     * @param value
     *     allowed object is
     *     {@link Emolumento }
     *     
     */
    public void setEmolumento(Emolumento value) {
        this.emolumento = value;
    }

    /**
     * Gets the value of the situacao property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSituacao() {
        return situacao;
    }

    /**
     * Sets the value of the situacao property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSituacao(String value) {
        this.situacao = value;
    }

    /**
     * Gets the value of the veiculo property.
     * 
     * @return
     *     possible object is
     *     {@link Veiculo }
     *     
     */
    public Veiculo getVeiculo() {
        return veiculo;
    }

    /**
     * Sets the value of the veiculo property.
     * 
     * @param value
     *     allowed object is
     *     {@link Veiculo }
     *     
     */
    public void setVeiculo(Veiculo value) {
        this.veiculo = value;
    }

}
