package novabase.itij.autoonline.data;

import novabase.itij.autoonline.data.auto._Conteudo;

public class Conteudo extends _Conteudo {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -7533269185409743659L;

	public String getCorpoConteudoApr()
	{
		if (getCorpoConteudo().length() > 10)
			return getCorpoConteudo().substring(0, 9) + " ...";
		else 
			return getCorpoConteudo();
	}
	
	public String getEstadoApr()
	{
		return getEstado().equals("A") ? "Activo" : "Inactivo";
	}
	
	public String getValidadeApr()
	{
		return getValidade().equals("S") ? "Sim" : "Não";
	}

}
