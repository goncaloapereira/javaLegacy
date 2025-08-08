package novabase.itij.autoonline.bean;

import java.io.Serializable;
import java.util.ArrayList;

public class Relatorio implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -5351988086298235641L;
	private String nomeConservatoria;
	private String  dataInicio;
	private String  dataFim;
	private String estadoPedidoDesc;
	private ArrayList<String[]> montantes;
	private ArrayList<String[]> resultados;
	
	public String getNomeConservatoria() {
		return nomeConservatoria;
	}
	public void setNomeConservatoria(String nomeConservatoria) {
		this.nomeConservatoria = nomeConservatoria;
	}
	public String getDataInicio() {
		return dataInicio;
	}
	public void setDataInicio(String dataInicio) {
		this.dataInicio = dataInicio;
	}
	public String getDataFim() {
		return dataFim;
	}
	public void setDataFim(String dataFim) {
		this.dataFim = dataFim;
	}
	public String getEstadoPedidoDesc() {
		return estadoPedidoDesc;
	}
	public void setEstadoPedidoDesc(String estadoPedidoDesc) {
		this.estadoPedidoDesc = estadoPedidoDesc;
	}
	public ArrayList<String[]> getMontantes() {
		return montantes;
	}
	public void setMontantes(ArrayList<String[]> montantes) {
		this.montantes = montantes;
	}
	public ArrayList<String[]> getResultados() {
		return resultados;
	}
	public void setResultados(ArrayList<String[]> resultados) {
		this.resultados = resultados;
	}
}
