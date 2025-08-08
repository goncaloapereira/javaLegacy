
package pt.mj.registoautomovel.ws;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for tipoEmolumento.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="tipoEmolumento">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="NORMAL"/>
 *     &lt;enumeration value="AGRAVAMENTO"/>
 *     &lt;enumeration value="URGENCIA"/>
 *     &lt;enumeration value="BONUS_REVENDEDOR"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "tipoEmolumento")
@XmlEnum
public enum TipoEmolumento {

    NORMAL,
    AGRAVAMENTO,
    URGENCIA,
    BONUS_REVENDEDOR;

    public String value() {
        return name();
    }

    public static TipoEmolumento fromValue(String v) {
        return valueOf(v);
    }

}
