
package pt.mj.registoautomovel.ws;

import java.util.Calendar;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for obtemDadosPagamentoActo complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="obtemDadosPagamentoActo">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="matricula" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="codigoActo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="funcaoRevendedor" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="dataFacto" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "obtemDadosPagamentoActo", propOrder = {
    "matricula",
    "codigoActo",
    "funcaoRevendedor",
    "dataFacto"
})
public class ObtemDadosPagamentoActo {

    protected String matricula;
    protected String codigoActo;
    protected String funcaoRevendedor;
    protected Calendar dataFacto;

    /**
     * Gets the value of the matricula property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMatricula() {
        return matricula;
    }

    /**
     * Sets the value of the matricula property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMatricula(String value) {
        this.matricula = value;
    }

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
     * Gets the value of the funcaoRevendedor property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFuncaoRevendedor() {
        return funcaoRevendedor;
    }

    /**
     * Sets the value of the funcaoRevendedor property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFuncaoRevendedor(String value) {
        this.funcaoRevendedor = value;
    }

    /**
     * Gets the value of the dataFacto property.
     * 
     * @return
     *     possible object is
     *     {@link Calendar }
     *     
     */
    public Calendar getDataFacto() {
        return dataFacto;
    }

    /**
     * Sets the value of the dataFacto property.
     * 
     * @param value
     *     allowed object is
     *     {@link Calendar }
     *     
     */
    public void setDataFacto(Calendar value) {
        this.dataFacto = value;
    }

}
