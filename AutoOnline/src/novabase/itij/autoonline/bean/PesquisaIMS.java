package novabase.itij.autoonline.bean;

import java.io.Serializable;

public class PesquisaIMS implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -5419217919878860947L;
	private String numID;
	private String nome;
	private String nif;
	private String matricula;
	private String propriedade;
	private String encargo;
	private String codPostal;
	private String localidade;
	private String morada;


	public String getNumID() {
		return numID;
	}
	public void setNumID(String numID) {
		this.numID = numID;
	}
	
	public String getNome() {
		return nome;
	}	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public String getNif() {
		return nif;
	}
	public void setNif(String nif) {
		this.nif = nif;
	}
	
	public String getMatricula() {
		return matricula;
	}
	public void setMatricula(String matricula) {
		this.matricula = matricula.toUpperCase();
	}
	
	public String getPropriedade(){
		return propriedade;
	}
	public void setPropriedade(String propriedade) {
		this.propriedade = propriedade;
	}
	
	public String getEncargo() {
		return encargo;
	}
	public void setEncargo(String encargo) {
		this.encargo = encargo;
	}
	
	public String getCodPostal() {
		return codPostal;
	}
	public void setCodPostal(String codPostal) {
		this.codPostal = codPostal;
	}
	
	public String getLocalidade() {
		return localidade;
	}
	public void setLocalidade(String localidade) {
		this.localidade = localidade;
	}
	
	public String getMorada() {
		return morada;
	}
	public void setMorada(String morada) {
		this.morada = morada;
	}
}
