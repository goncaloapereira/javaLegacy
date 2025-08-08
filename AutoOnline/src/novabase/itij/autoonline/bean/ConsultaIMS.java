/**
 * 
 */
package novabase.itij.autoonline.bean;

import java.io.Serializable;

public class ConsultaIMS implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4914590049931129769L;
	
	private String codConservatoria;
	private String userId;
	private String codTransaccao;
	private String numIdPesquisado;

	/**
	 * 
	 */
	public ConsultaIMS() {
		
	}

	public String getCodConservatoria() {
		return codConservatoria;
	}

	public void setCodConservatoria(String codConservatoria) {
		this.codConservatoria = codConservatoria;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getCodTransaccao() {
		return codTransaccao;
	}

	public void setCodTransaccao(String codTransaccao) {
		this.codTransaccao = codTransaccao;
	}

	public String getNumIdPesquisado() {
		return numIdPesquisado;
	}

	public void setNumIdPesquisado(String numIdPesquisado) {
		this.numIdPesquisado = numIdPesquisado;
	}
}
