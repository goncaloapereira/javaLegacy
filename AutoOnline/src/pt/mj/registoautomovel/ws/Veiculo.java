
package pt.mj.registoautomovel.ws;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for veiculo complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="veiculo">
 *   &lt;complexContent>
 *     &lt;extension base="{http://ws.registoautomovel.mj.pt/}baseVO">
 *       &lt;sequence>
 *         &lt;element name="marca" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="matricula" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="quadro" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="situacaoMatricula" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="tipoIsencao" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="tipoMatricula" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="tipoVeiculo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "veiculo", propOrder = {
    "marca",
    "matricula",
    "quadro",
    "situacaoMatricula",
    "tipoIsencao",
    "tipoMatricula",
    "tipoVeiculo"
})
public class Veiculo
    extends BaseVO
{

    protected String marca;
    protected String matricula;
    protected String quadro;
    protected String situacaoMatricula;
    protected String tipoIsencao;
    protected String tipoMatricula;
    protected String tipoVeiculo;

    /**
     * Gets the value of the marca property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMarca() {
        return marca;
    }

    /**
     * Sets the value of the marca property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMarca(String value) {
        this.marca = value;
    }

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
     * Gets the value of the quadro property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getQuadro() {
        return quadro;
    }

    /**
     * Sets the value of the quadro property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setQuadro(String value) {
        this.quadro = value;
    }

    /**
     * Gets the value of the situacaoMatricula property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSituacaoMatricula() {
        return situacaoMatricula;
    }

    /**
     * Sets the value of the situacaoMatricula property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSituacaoMatricula(String value) {
        this.situacaoMatricula = value;
    }

    /**
     * Gets the value of the tipoIsencao property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTipoIsencao() {
        return tipoIsencao;
    }

    /**
     * Sets the value of the tipoIsencao property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTipoIsencao(String value) {
        this.tipoIsencao = value;
    }

    /**
     * Gets the value of the tipoMatricula property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTipoMatricula() {
        return tipoMatricula;
    }

    /**
     * Sets the value of the tipoMatricula property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTipoMatricula(String value) {
        this.tipoMatricula = value;
    }

    /**
     * Gets the value of the tipoVeiculo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTipoVeiculo() {
        return tipoVeiculo;
    }

    /**
     * Sets the value of the tipoVeiculo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTipoVeiculo(String value) {
        this.tipoVeiculo = value;
    }

}
