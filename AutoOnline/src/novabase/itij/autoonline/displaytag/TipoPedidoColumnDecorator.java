/**
 * 
 */
package novabase.itij.autoonline.displaytag;

import javax.servlet.jsp.PageContext;

import org.displaytag.decorator.DisplaytagColumnDecorator;
import org.displaytag.exception.DecoratorException;
import org.displaytag.properties.MediaTypeEnum;

import application.properties.Constants;

/**
 * @author NB15762
 *
 */
public class TipoPedidoColumnDecorator implements DisplaytagColumnDecorator {

	/* (non-Javadoc)
	 * @see org.displaytag.decorator.DisplaytagColumnDecorator#decorate(java.lang.Object, javax.servlet.jsp.PageContext, org.displaytag.properties.MediaTypeEnum)
	 */
	public Object decorate(Object arg0, PageContext arg1, MediaTypeEnum arg2)
			throws DecoratorException {
		
		if (arg0 == null)
			return ("----");
		
		String tipo = (String) arg0;
		String tipoApr = "";
		
		try {
			if (tipo.equals(Constants.TIPO_COMPRAVENDA))
				tipoApr = Constants.TIPO_COMPRAVENDA_DESC;
			else if (tipo.equals(Constants.TIPO_PENHORA))
				tipoApr = Constants.TIPO_PENHORA_DESC;
			else if (tipo.equals(Constants.TIPO_CERTIDAOONLINE))
				tipoApr = Constants.TIPO_CERTIDAOONLINE_DESC;
			else if (tipo.equals(Constants.TIPO_TRANSITORIO))
				tipoApr = Constants.TIPO_TRANSITORIO_DESC;
			else if (tipo.equals(Constants.TIPO_APREENSAO))
				tipoApr = Constants.TIPO_APREENSAO_DESC;
			else if (tipo.equals(Constants.TIPO_RESERVA))
				tipoApr = Constants.TIPO_RESERVA_DESC;
			else if (tipo.equals(Constants.TIPO_LOCACAO))
				tipoApr = Constants.TIPO_LOCACAO_DESC;
			else if (tipo.equals(Constants.TIPO_EXTINCAORESERVA))
				tipoApr = Constants.TIPO_EXTINCAORESERVA_DESC;
			else if (tipo.equals(Constants.TIPO_EXTINCAOLOCACAO))
				tipoApr = Constants.TIPO_EXTINCAOLOCACAO_DESC;	
			else if (tipo.equals(Constants.TIPO_ALTERACAONOME))
				tipoApr = Constants.TIPO_ALTERACAONOME_DESC;
			else if (tipo.equals(Constants.TIPO_ALTERACAOMORADA))
				tipoApr = Constants.TIPO_ALTERACAOMORADA_DESC;
			else if (tipo.equals(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO))
				tipoApr = Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO_DESC;
			else if (tipo.equals(Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR))
				tipoApr = Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR_DESC;
			else if (tipo.equals(Constants.TIPO_ALTERACAOLOCACAO))
				tipoApr = Constants.TIPO_ALTERACAOLOCACAO_DESC;
			else if (tipo.equals(Constants.TIPO_CANCELAMENTOMATRICULA))
				tipoApr = Constants.TIPO_CANCELAMENTOMATRICULA_DESC;
			else if (tipo.equals(Constants.TIPO_REGISTOINICIAL))
				tipoApr = Constants.TIPO_REGISTOINICIAL_DESC;
			else if (tipo.equals(Constants.TIPO_HIPOTECALEGAL))
				tipoApr = Constants.TIPO_HIPOTECALEGAL_DESC;
			else if (tipo.equals(Constants.TIPO_HIPOTECAJUDICIAL))
				tipoApr = Constants.TIPO_HIPOTECAJUDICIAL_DESC;
			else if (tipo.equals(Constants.TIPO_HIPOTECAVOLUNTARIA))
				tipoApr = Constants.TIPO_HIPOTECAVOLUNTARIA_DESC;
			else if (tipo.equals(Constants.TIPO_CANCELAMENTOHIPOTECA))
				tipoApr = Constants.TIPO_CANCELAMENTOHIPOTECA_DESC;
			else if (tipo.equals(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA))
				tipoApr = Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA_DESC;
			else if (tipo.equals(Constants.TIPO_COMPRAVENDA_CANCELAMENTOHIPOTECA))
				tipoApr = Constants.TIPO_COMPRAVENDA_CANCELAMENTOHIPOTECA_DESC;
			else if (tipo.equals(Constants.TIPO_TRANSMISSAODOACAO))
				tipoApr = Constants.TIPO_TRANSMISSAODOACAO_DESC;
			else if (tipo.equals(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA))
				tipoApr = Constants.TIPO_TRANSMISSAOPARTILHAHERANCA_DESC;
			else if (tipo.equals(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO))
				tipoApr = Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO_DESC;
			else if (tipo.equals(Constants.TIPO_SEGUNDAVIAMATRICULA))
				tipoApr = Constants.TIPO_SEGUNDAVIAMATRICULA_DESC;
			else if (tipo.equals(Constants.TIPO_REGISTOACCAO))
				tipoApr = Constants.TIPO_REGISTOACCAO_DESC;
			else if (tipo.equals(Constants.TIPO_CANCELAMENTOREGISTOACCAO))
				tipoApr = Constants.TIPO_CANCELAMENTOREGISTOACCAO_DESC;
			else if (tipo.equals(Constants.TIPO_DECISAOJUDICIAL))
				tipoApr = Constants.TIPO_DECISAOJUDICIAL_DESC;
			else if (tipo.equals(Constants.TIPO_CANCELAMENTOPENHORA))
				tipoApr = Constants.TIPO_CANCELAMENTOPENHORA_DESC;
			else if (tipo.equals(Constants.TIPO_TRANSMISSAOFUSAO))
				tipoApr = Constants.TIPO_TRANSMISSAOFUSAO_DESC;
			else if (tipo.equals(Constants.TIPO_SUPRIMENTO))
				tipoApr = Constants.TIPO_SUPRIMENTO_DESC;
                        else if(Constants.TIPO_CMP.equals(tipo))
                                tipoApr = Constants.TIPO_CMP_DESC;
                        else if(tipo.equals(Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL))
                                tipoApr = Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL_DESC;
                        else if(tipo.equals(Constants.TIPO_CERTIFICADOMATRICULAESPECIAL))               
                                tipoApr =  Constants.TIPO_CERTIFICADOMATRICULAESPECIAL_DESC;
                        else if(tipo.equals(Constants.TIPO_COMPRAVENDA_ALDESPECIAL)){
                                tipoApr = Constants.TIPO_COMPRAVENDA_ALDESPECIAL_DESC;
                        }
		} catch(Exception e) {
			return tipo;
		}
		return tipoApr;
	}

}
