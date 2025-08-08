package novabase.itij.autoonline.bean;

import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class PesquisaAvancada implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -5819217919878860946L;
	private String numPedido;
	private String matricula;
	private String data_inicio;
	private String data_fim;
	private String[] estados;
	private String tipo;
	private String codConservatoria;
	private String data_venda;
	private String arquivo;
	private String referencia;
	private String entidade;
	
		
	public String getCodConservatoria() {
		return codConservatoria;
	}
	public void setCodConservatoria(String codConservatoria) {
		this.codConservatoria = codConservatoria;
	}
	public String[] getEstados() {
		return estados;
	}
	public void setEstados(String[] estados) {
		this.estados = estados;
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
		this.matricula = matricula.toUpperCase();
	}
	public String getData_inicio(){
		return data_inicio;
	}
	public java.util.Date getData_inicioDt() {
		
		return getData_inicioDtTime(false);
	}
	public java.util.Date getData_inicioDtTime(boolean time) {
		SimpleDateFormat formater;
		if(time){
			formater = new SimpleDateFormat("dd-MM-yyyy HH:mm");
		}else{
			formater = new SimpleDateFormat("dd-MM-yyyy");
		}
		Date parsedDate = new Date();
		try {
			parsedDate = formater.parse(getData_inicio());
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return parsedDate;
    }
	public void setData_inicio(String dataInicio) {
		this.data_inicio = dataInicio;
	}
	public String getData_fim(){
		return data_fim;
	}
	public java.util.Date getData_fimDt() {
		
		return getData_fimDtTime(false);
	}
	public java.util.Date getData_fimDtTime(boolean time) {
		SimpleDateFormat formater;
		if(time){
			formater = new SimpleDateFormat("dd-MM-yyyy HH:mm");
		}else{
			formater = new SimpleDateFormat("dd-MM-yyyy");
		}
		Date parsedDate = new Date();
		try {
			parsedDate = formater.parse(getData_fim());
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return parsedDate;
    }
	public void setData_fim(String dataFim) {
		this.data_fim = dataFim;
	}
	
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	
	public java.util.Date getData_vendaDt() {
		
		return getData_vendaDtTime(false);
	}
	public java.util.Date getData_vendaDtTime(boolean time) {
		SimpleDateFormat formater;
		if(time){
			formater = new SimpleDateFormat("dd-MM-yyyy HH:mm");
		}else{
			formater = new SimpleDateFormat("dd-MM-yyyy");
		}
		Date parsedDate = new Date();
		try {
			parsedDate = formater.parse(getData_venda());
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return parsedDate;
    }
	public String getData_venda(){
		return data_venda;
	}
	
	
	public void setData_venda(String dataVen) {
		this.data_venda = dataVen;
	}
	
	public String getArquivo(){
		return arquivo;
	}
	public void setArquivo(String arq) {
		this.arquivo = arq;
	}
	
	public String getReferencia() {
		return referencia;
	}
	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}
	
	public String getEntidade() {
		return entidade;
	}
	public void setEntidade(String entidade) {
		this.entidade = entidade;
	}
}
