package autoonline.pagamentos;

import java.io.Serializable;

import novabase.itij.autoonline.Utils;

public class DadosPagamento implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3873997210184220074L;
	private String data;
	private String idReferencia;
	private String idPedido;
	private String entidade;
	private String referencia;
	private String valor;
	private String estado;
	private String dataLimite;
	private String dataPagamento;
	private String valorPago;

	public DadosPagamento() {
	}

	public String getData() {
		return (data==null)?"":data;
	}
	public String getData(boolean gui) {
		return (getData().equals(""))?"----":getData();
	}
	public void setData(String Data) {
		this.data = Data;
	}
	public String getIdPedido() {
		return (idPedido==null)?"":idPedido;
	}
	public String getIdPedido(boolean gui) {
		return (getIdPedido().equals(""))?"----":getIdPedido();
	}
	public void setIdPedido(String IdPedido) {
		this.idPedido = IdPedido;
	}
	public String getIdReferencia() {
		return (idReferencia==null)?"":idReferencia;
	}
	public String getIdReferencia(boolean gui) {
		return (getIdReferencia().equals(""))?"----":getIdReferencia();
	}
	public void setIdReferencia(String IdReferencia) {
		this.idReferencia = IdReferencia;
	}
	public String getEntidade() {
		return (entidade==null)?"":entidade;
	}
	public String getEntidade(boolean gui) {
		return (getEntidade().equals(""))?"----":getEntidade();
	}
	public void setEntidade(String Entidade) {
		this.entidade = Entidade;
	}
	public String getReferencia() {
		return (referencia==null)?"":referencia;
	}
	public String getReferencia(boolean gui) {
		return (getReferencia().equals(""))?"----":getReferencia();
	}
	public void setReferencia(String Referencia) {
		this.referencia = Referencia;
	}
	public String getValor() {
		return (valor==null)?"0,00":valor.replace(".", ",");
	}
	public String getValor(boolean gui) {
		return Utils.formatMoneyValues(valor);

	}
	public void setValor(String Valor) {
		this.valor = Valor;
	}
	public String getValorPago() {
		return (valorPago==null)?"0,00":valorPago.replace(".", ",");
	}
	public String getValorPago(boolean gui) {
		return Utils.formatMoneyValues(valorPago);

	}
	public void setValorPago(String Valor) {
		this.valorPago = Valor;
	}
	public String getEstado() {
		return (estado==null)?"":estado;
	}
	public String getEstado(boolean gui) {
		return (getEstado().equals(""))?"----":getEstado();
	}
	public void setEstado(String Estado) {
		this.estado = Estado;
	}
	public String getDataLimite() {
		return (dataLimite==null)?"":dataLimite;
	}
	public String getDataLimite(boolean gui) {
		return (getDataLimite().equals(""))?"----":getDataLimite();
	}
	public void setDataLimite(String DataLimite) {
		this.dataLimite = DataLimite;
	}
	public String getDataPagamento() {
		return (dataPagamento==null)?"":dataPagamento;
	}
	public String getDataPagamento(boolean gui) {
		return (getDataPagamento().equals(""))?"----":getDataPagamento();
	}
	public void setDataPagamento(String DataPagamento) {
		this.dataPagamento = DataPagamento;
	}

}
