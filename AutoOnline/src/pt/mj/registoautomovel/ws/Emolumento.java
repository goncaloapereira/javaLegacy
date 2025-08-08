
package pt.mj.registoautomovel.ws;

import java.math.BigDecimal;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Java class for emolumento complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="emolumento">
 *   &lt;complexContent>
 *     &lt;extension base="{http://ws.registoautomovel.mj.pt/}baseVO">
 *       &lt;sequence>
 *         &lt;element name="codigoActo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="dataFacto" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *         &lt;element name="taxaIsencao" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         &lt;element name="valorAgravamento" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         &lt;element name="valorBase" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         &lt;element name="valorImpostoSelo" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "emolumento", propOrder = {
    "codigoActo",
    "dataFacto",
    "taxaIsencao",
    "valorAgravamento",
    "valorBase",
    "valorImpostoSelo"
})
public class Emolumento
    extends BaseVO
{

    protected String codigoActo;
    protected XMLGregorianCalendar dataFacto;
    protected BigDecimal taxaIsencao;
    protected BigDecimal valorAgravamento;
    protected BigDecimal valorBase;
    protected BigDecimal valorImpostoSelo;

    /**
     * Gets the value of the codigoActo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodigoActo() {
        return codigoActo;
    }

    /**
     * Sets the value of the codigoActo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodigoActo(String value) {
        this.codigoActo = value;
    }

    /**
     * Gets the value of the dataFacto property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getDataFacto() {
        return dataFacto;
    }

    /**
     * Sets the value of the dataFacto property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setDataFacto(XMLGregorianCalendar value) {
        this.dataFacto = value;
    }

    /**
     * Gets the value of the taxaIsencao property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTaxaIsencao() {
        return taxaIsencao;
    }

    /**
     * Sets the value of the taxaIsencao property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTaxaIsencao(BigDecimal value) {
        this.taxaIsencao = value;
    }

    /**
     * Gets the value of the valorAgravamento property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getValorAgravamento() {
        return valorAgravamento;
    }

    /**
     * Sets the value of the valorAgravamento property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setValorAgravamento(BigDecimal value) {
        this.valorAgravamento = value;
    }

    /**
     * Gets the value of the valorBase property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getValorBase() {
        return valorBase;
    }

    /**
     * Sets the value of the valorBase property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setValorBase(BigDecimal value) {
        this.valorBase = value;
    }

    /**
     * Gets the value of the valorImpostoSelo property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getValorImpostoSelo() {
        return valorImpostoSelo;
    }

    /**
     * Sets the value of the valorImpostoSelo property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setValorImpostoSelo(BigDecimal value) {
        this.valorImpostoSelo = value;
    }

}
