package autoonline.codigos;

import novabase.itij.autoonline.business.BusinessConservatorias;

public class Utilizador {

	private String codEntidade;
	private String codUtilizador;
	private String nomeUtilizador;
	private String pwd;
	private String novaPwd;
	private String email;
	private String perfil;
	private String dataLogin;
	private String codConservatoria;
	private String acedeArquivo;
	
	public Utilizador() {
	}

	public String getCodEntidade() {
		return (codEntidade==null)?"":codEntidade;
	}

	public void setCodEntidade(String Codigo) {
		codEntidade = Codigo;
	}

	public String getCodUtilizador() {
		return (codUtilizador==null)?"":codUtilizador;
	}

	public void setCodUtilizador(String Codigo) {
		codUtilizador = Codigo;
	}

	public String getNomeUtilizador() {
		return (nomeUtilizador==null)?"":nomeUtilizador;
	}

	public void setNomeUtilizador(String Nome) {
		nomeUtilizador = Nome;
	}

	public String getPassword() {
		return (pwd==null)?"":pwd;
	}

	public void setPassword(String Pwd) {
		pwd = Pwd;
	}

	public String getNovaPassword() {
		return (novaPwd==null)?"":novaPwd;
	}

	public void setNovaPassword(String Pwd) {
		novaPwd = Pwd;
	}

	public String getEmail() {
		return (email==null)?"":email;
	}

	public void setEmail(String inEmail) {
		email = inEmail;
	}
	public String getPerfil() {
		return (perfil==null)?"":perfil;
	}

	public void setPerfil(String inPerfil) {
		perfil = inPerfil;
	}
	public String getDataLogin() {
		return (dataLogin==null)?"":dataLogin;
	}

	public void setDataLogin(String data) {
		dataLogin = data;
	}
	
	public String getCodConservatoria() {
		return (codConservatoria==null)?"":codConservatoria;
	}
	public String getCodConservatoriaApr() {
		return (getCodConservatoria().equals(""))?"----":getCodConservatoria();
	}
	public void setCodConservatoria(String codConserv) {
		codConservatoria = codConserv;
	}
	
	public String getNomeConservatoria() {
		BusinessConservatorias bc = new BusinessConservatorias();
		String ret = "";
		try{
			ret = bc.obtemNomeConservatoriaPorCodigo(codConservatoria);
		}catch(Exception e){
			e.printStackTrace();
		}
		return ret;
	}
	
	public String getAcedeArquivo() {
		return (acedeArquivo==null)?"":acedeArquivo;
	}
	public void setAcedeArquivo(String acedeArq) {
		acedeArquivo = acedeArq;
	}

}
