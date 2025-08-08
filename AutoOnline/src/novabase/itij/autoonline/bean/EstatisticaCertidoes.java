/**
 * 
 */
package novabase.itij.autoonline.bean;

import java.io.Serializable;

/**
 * @author NB15759
 *
 */
public class EstatisticaCertidoes implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 6508203152777609561L;
	private String conservatoria;
	private String total;
	
	/**
	 * 
	 */
	public EstatisticaCertidoes() {
		
	}

	public void setConservatoria(String conservatoria) {
		this.conservatoria = conservatoria;
	}

	public String getConservatoria() {
		return conservatoria;
	}

	public void setTotal(String total) {
		this.total = total;
	}

	public String getTotal() {
		return total;
	}
}
