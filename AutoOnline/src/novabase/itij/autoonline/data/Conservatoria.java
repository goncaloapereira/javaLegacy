package novabase.itij.autoonline.data;

import java.util.Iterator;

import novabase.itij.autoonline.data.auto._Conservatoria;

public class Conservatoria extends _Conservatoria {

	/**
	 * 
	 */
	private static final long serialVersionUID = 9183124148290782732L;

	@SuppressWarnings("unchecked")
	public String getFeriadoLocal() {
		if(super.getToFeriados()!=null){
			for (Iterator<Feriados> iterator = super.getToFeriados().iterator(); iterator.hasNext();) {
				Feriados feriado = (Feriados) iterator.next();
				if("L".equals(feriado.getTipoFeriado())){
					return feriado.getFeriado();
				}
			} 
		}			
		return "----";
	}
	
	@SuppressWarnings("unchecked")
	public void setFeriadoLocal(String feriadoLocal) {
		if(super.getToFeriados()!=null){
			for (Iterator<Feriados> iterator = super.getToFeriados().iterator(); iterator.hasNext();) {
				Feriados feriado = (Feriados) iterator.next();
				if("L".equals(feriado.getTipoFeriado())){
					feriado.setFeriado(feriadoLocal);
				}
			} 
		}
	}
}



