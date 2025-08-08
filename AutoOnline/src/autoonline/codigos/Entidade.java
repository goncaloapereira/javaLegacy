package autoonline.codigos;

public class Entidade {
	
	private String codEntidade;
	private String nomeEntidade;
	private String codUtilizador;
	
	public Entidade() {
	}

	public String getCodEntidade() {
		return (codEntidade==null)?"":codEntidade;
	}

	public void setCodEntidade(String Codigo) {
		codEntidade = Codigo;
	}

	public String getNomeEntidade() {
		return (nomeEntidade==null)?"":nomeEntidade;
	}

	public void setNomeEntidade(String Nome) {
		nomeEntidade = Nome;
	}

	public String getCodUtilizador() {
		return (codUtilizador==null)?"":codUtilizador;
	}

	public void setCodUtilizador(String Codigo) {
		codUtilizador = Codigo;
	}
	
}
