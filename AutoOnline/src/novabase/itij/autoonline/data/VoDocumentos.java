package novabase.itij.autoonline.data;

import pt.mj.igfej.schemas.data.documento.TipoDocumento;
import novabase.itij.autoonline.data.auto._VoDocumentos;

public class VoDocumentos extends _VoDocumentos {

	private TipoDocumento tipoDocumento;
	/**
	 * 
	 */
	private static final long serialVersionUID = 8783387272613409054L;
	public TipoDocumento getTipoDocumento() {
		return tipoDocumento;
	}
	public void setTipoDocumento(TipoDocumento tipoDocumento) {
		this.tipoDocumento = tipoDocumento;
	}
	
}



