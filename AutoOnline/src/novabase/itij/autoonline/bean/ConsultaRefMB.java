/**
 * 
 */
package novabase.itij.autoonline.bean;

import java.io.Serializable;

/**
 * @author NB15762
 *
 */
public class ConsultaRefMB implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4914590049931129769L;
	
	private String numPedido;
	private String matricula;
	private String marca;
	private String numQuadro;
	private String entidade;
	private String referencia;
	private String valorPagamento;
	private String dataLimitePagamento;
	private String tipo;
	
	/**
	 * 
	 */
	public ConsultaRefMB() {
		
	}

	public String getNumPedido() {
		return numPedido;
	}

	public void setNumPedido(String numPedido) {
		this.numPedido = numPedido;
	}

	public String getMatricula() {
		return matricula;
	}

	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getNumQuadro() {
		return numQuadro;
	}

	public void setNumQuadro(String numQuadro) {
		this.numQuadro = numQuadro;
	}

	public String getEntidade() {
		return entidade;
	}

	public void setEntidade(String entidade) {
		this.entidade = entidade;
	}

	public String getReferencia() {
		return referencia;
	}

	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}

	public String getValorPagamento() {
		return valorPagamento;
	}

	public void setValorPagamento(String valorPagamento) {
		this.valorPagamento = valorPagamento;
	}

	public String getDataLimitePagamento() {
		return dataLimitePagamento;
	}

	public void setDataLimitePagamento(String dataLimitePagamento) {
		this.dataLimitePagamento = dataLimitePagamento;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getTipo() {
		return tipo;
	}
	

}
