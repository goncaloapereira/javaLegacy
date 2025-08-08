/**
 * 
 */
package novabase.itij.autoonline.business;

import java.util.List;

import novabase.itij.autoonline.data.VoDocumentos;

import org.apache.cayenne.DataRow;
import org.apache.cayenne.query.NamedQuery;

import application.properties.AppProperties;
import autoonline.exception.AutoOnlineException;

/**
 * @author NB15762
 * 
 */
public class BusinessDocuments extends BusinessBase {

	//private static Logger logger = Logger.getLogger(BusinessDocuments.class);

	/**
	 * 
	 */
	public BusinessDocuments() {
		super();
	}

	@SuppressWarnings("unchecked")
	public String getAttPath() throws AutoOnlineException {

		NamedQuery query = new NamedQuery("CreateFilePath");

		List<DataRow> list = ctx.performQuery(query);

		return (String) new AppProperties().getPropertyValue("AO_FILESYSTEM")
				+ "/" + list.get(0).get("ID");
	}

	/*public VoDocumentos insereDocumentoVoPedidosRegisto(String nome,
			String extensao, String pasta) throws AutoOnlineException {

		NamedQuery query = new NamedQuery("CreateDocumentPath");

		List<DataRow> list = ctx.performQuery(query);

		String numDoc = (String) list.get(0).get("ID");

		pasta = pasta.replace('\\', '/');
		String caminho = "";
		int tamanhoCaminho = (pasta + "/" + numDoc + "." + nome + "." + extensao)
				.length();
		if (tamanhoCaminho > 80) {
			caminho = pasta + "/" + numDoc + "."
					+ nome.substring(0, nome.length() - tamanhoCaminho + 80)
					+ "~." + extensao;
		} else {
			caminho = pasta + "/" + numDoc + "." + nome + "." + extensao;
		}

		// adiciona o documento ao pedido
		VoDocumentos doc = new VoDocumentos();
		//doc.setCaminho(caminho);
		doc.setCaminho(numDoc);
		doc.setNome(nome + "." + extensao);
		
		return doc;

	}*/
	
	@SuppressWarnings("unchecked")
	public VoDocumentos insereDocumentoVoPedidosRegisto(String nome,
			String extensao, String idFilenet) throws AutoOnlineException {

		NamedQuery query = new NamedQuery("CreateDocumentPath");

		List<DataRow> list = ctx.performQuery(query);

		String numDoc = (String) list.get(0).get("ID");
		
		// adiciona o documento ao pedido
		VoDocumentos doc = new VoDocumentos();
		doc.setCaminho(numDoc);
		doc.setNome(nome + "." + extensao);
		doc.setIdFilenet(idFilenet);
		
		return doc;
	
	}
}
