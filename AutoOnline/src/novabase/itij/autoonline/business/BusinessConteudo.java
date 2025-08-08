/**
 * 
 */
package novabase.itij.autoonline.business;

import static application.properties.Constants.LANGUAGE_EN;
import static application.properties.Constants.LANGUAGE_PT;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import novabase.itij.autoonline.data.Conteudo;

import org.apache.cayenne.DataObject;
import org.apache.cayenne.exp.Expression;
import org.apache.cayenne.exp.ExpressionFactory;
import org.apache.cayenne.query.SQLTemplate;
import org.apache.cayenne.query.SelectQuery;
import org.apache.log4j.Logger;

import autoonline.exception.AutoOnlineException;

/**
 * @author NB15759
 *
 */
public class BusinessConteudo extends BusinessCommon {

	private final static Logger logger = Logger.getLogger(BusinessConteudo.class);
			
	/**
	 * 
	 */
	public BusinessConteudo() {
		super();
	}
	
	private void cleanContextForDataObject(DataObject obj)
	{
		try {
			if(obj.getObjectId() != null) {

				List<DataObject> l = new ArrayList<DataObject>();
				l.add(obj);
				ctx.unregisterObjects(l);
			}
			
		} catch (RuntimeException e) {
			logger.info(e.getMessage(), e);
		}
	}

	@SuppressWarnings("unchecked")
	public ArrayList<Conteudo> obtemListaConteudoFAQ() throws AutoOnlineException
	{
		ArrayList<Conteudo> result = new ArrayList<Conteudo>();
		
		Expression qualifier = ExpressionFactory.matchExp(Conteudo.TIPO_CONTEUDO_PROPERTY, "F");
		qualifier = qualifier.andExp(ExpressionFactory.matchExp(Conteudo.ESTADO_PROPERTY, "A"));	
		
		SelectQuery select = new SelectQuery(Conteudo.class, qualifier);

		List<Conteudo> listaDocumentoFAQ = ctx.performQuery(select);
		result.addAll(listaDocumentoFAQ);
		
		return result;		
	}
	
	@SuppressWarnings("unchecked")
	public ArrayList<Conteudo> obtemListaConteudo(String tipoConteudo) throws AutoOnlineException
	{
		ArrayList<Conteudo> result = new ArrayList<Conteudo>();
		
		Expression qualifier = ExpressionFactory.matchExp(Conteudo.TIPO_CONTEUDO_PROPERTY, tipoConteudo);
		
		SelectQuery select = new SelectQuery(Conteudo.class, qualifier);
		select.addOrdering(Conteudo.CRIADO_EM_PROPERTY, false);

		List<Conteudo> listaConteudo = ctx.performQuery(select);
		result.addAll(listaConteudo);
		
		return result;		
	}
	
	@SuppressWarnings("unchecked")
	public Conteudo obtemConteudoFAQ(String idioma, String tipoDocumento) throws AutoOnlineException
	{
            
                idioma = LANGUAGE_PT.equals(idioma) || LANGUAGE_EN.equals(idioma) ? idioma : LANGUAGE_PT;
            
		Expression qualifier = ExpressionFactory.matchExp(Conteudo.TIPO_CONTEUDO_PROPERTY, "F");
		qualifier = qualifier.andExp(ExpressionFactory.matchExp(Conteudo.ESTADO_PROPERTY, "A"));
		qualifier = qualifier.andExp(ExpressionFactory.matchExp(Conteudo.IDIOMA_PROPERTY, idioma));
		qualifier = qualifier.andExp(ExpressionFactory.matchExp(Conteudo.TIPO_DOCUMENTO_PROPERTY, tipoDocumento));
		
		SelectQuery select = new SelectQuery(Conteudo.class, qualifier);

		List<Conteudo> listaDocumentoFAQ = ctx.performQuery(select);
		
		if (listaDocumentoFAQ.size() > 0)
			return listaDocumentoFAQ.get(0);
		else
			return null;				
	}
	
	@SuppressWarnings("unchecked")
	public Conteudo obtemConteudoById(String id) throws AutoOnlineException
	{		
		Expression qualifier = ExpressionFactory.matchExp(Conteudo.ID_PROPERTY, id);
		
		SelectQuery select = new SelectQuery(Conteudo.class, qualifier);

		List<Conteudo> listaConteudo = ctx.performQuery(select);
		
		if (listaConteudo.size() > 0)
			return listaConteudo.get(0);
		else
			return null;				
	}
	
	@SuppressWarnings("unchecked")
	public Conteudo obtemConteudoAviso(String idioma) throws AutoOnlineException
	{		
		Expression qualifier = ExpressionFactory.matchExp(Conteudo.TIPO_CONTEUDO_PROPERTY, "A");
		qualifier = qualifier.andExp(ExpressionFactory.matchExp(Conteudo.ESTADO_PROPERTY, "A"));
		qualifier = qualifier.andExp(ExpressionFactory.matchExp(Conteudo.IDIOMA_PROPERTY, idioma));
		
		SelectQuery select = new SelectQuery(Conteudo.class, qualifier);

		List<Conteudo> listaConteudoAviso = ctx.performQuery(select);
		
		if (listaConteudoAviso.size() > 0)
			return listaConteudoAviso.get(0);
		else
			return null;				
	}
	
	public void actualizaConteudoFAQ(Conteudo conteudoFAQ, String idFilenetFAQ, String nomeDocumentoFAQ, String login) throws AutoOnlineException
	{
		conteudoFAQ.setIdFilenet(idFilenetFAQ);
		conteudoFAQ.setNomeDocumento(nomeDocumentoFAQ);
		conteudoFAQ.setAlteradoPor(login);
		conteudoFAQ.setAlteradoEm(new Date());
		
		ctx.commitChanges();
	}
	
	public void criaConteudoFAQ(String idFilenetFAQ, String nomeDocumentoFAQ, String idioma, String tipoDocumento, String login) throws AutoOnlineException
	{
		Conteudo novoConteudoFAQ = new Conteudo();
		novoConteudoFAQ.setTipoConteudo("F");
		novoConteudoFAQ.setIdFilenet(idFilenetFAQ);
		novoConteudoFAQ.setNomeDocumento(nomeDocumentoFAQ);
		novoConteudoFAQ.setIdioma(idioma);
		novoConteudoFAQ.setTipoDocumento(tipoDocumento);
		novoConteudoFAQ.setEstado("A");
		novoConteudoFAQ.setValidade("N");
		novoConteudoFAQ.setCriadoEm(new Date());
		novoConteudoFAQ.setCriadoPor(login);
		novoConteudoFAQ.setAlteradoEm(new Date());
		novoConteudoFAQ.setAlteradoPor(login);
		
		cleanContextForDataObject(novoConteudoFAQ);			
		ctx.registerNewObject(novoConteudoFAQ);
		ctx.commitChanges();
	}
	
	public void criaConteudoNoticia(Conteudo novoConteudoNoticia, String login) throws AutoOnlineException
	{	
		if (novoConteudoNoticia.getEstado().equals("A"))
		{
			String updateQuery = "UPDATE CONTEUDO " +
					"SET ESTADO = 'I' " +
					"WHERE TIPO_CONTEUDO = 'N' " +
					"AND IDIOMA = '"+ novoConteudoNoticia.getIdioma() + "'";
			
			SQLTemplate update = new SQLTemplate(Conteudo.class, updateQuery);
			ctx.performNonSelectingQuery(update);
			ctx.commitChanges();
		}
		
		novoConteudoNoticia.setTipoConteudo("N");
		novoConteudoNoticia.setCriadoEm(new Date());
		novoConteudoNoticia.setCriadoPor(login);
		novoConteudoNoticia.setAlteradoEm(new Date());
		novoConteudoNoticia.setAlteradoPor(login);
		
		cleanContextForDataObject(novoConteudoNoticia);			
		ctx.registerNewObject(novoConteudoNoticia);
		ctx.commitChanges();
	}
	
	public void actualizaConteudoNoticia(Conteudo conteudoNoticia, String login) throws AutoOnlineException
	{	
		if (conteudoNoticia.getEstado().equals("A"))
		{
			String updateQuery = "UPDATE CONTEUDO " +
					"SET ESTADO = 'I' " +
					"WHERE TIPO_CONTEUDO = 'N' " +
					"AND IDIOMA = '"+ conteudoNoticia.getIdioma() + "'";
			
			SQLTemplate update = new SQLTemplate(Conteudo.class, updateQuery);
			ctx.performNonSelectingQuery(update);
			ctx.commitChanges();
			
			conteudoNoticia.setEstado("A");
		}

		conteudoNoticia.setAlteradoEm(new Date());
		conteudoNoticia.setAlteradoPor(login);
		
		ctx.commitChanges();
	}
	
	@SuppressWarnings("unchecked")
	public Conteudo obtemConteudoActivo(String idioma, String tipoConteudo) throws AutoOnlineException
	{	
		Conteudo conteudo = new Conteudo();
		Expression qualifier = ExpressionFactory.matchExp(Conteudo.TIPO_CONTEUDO_PROPERTY, tipoConteudo);
		qualifier = qualifier.andExp(ExpressionFactory.matchExp(Conteudo.ESTADO_PROPERTY, "A"));
		qualifier = qualifier.andExp(ExpressionFactory.matchExp(Conteudo.IDIOMA_PROPERTY, idioma));
		
		SelectQuery select = new SelectQuery(Conteudo.class, qualifier);

		List<Conteudo> listaConteudo = ctx.performQuery(select);
		
		if (listaConteudo.size() > 0)
			conteudo = listaConteudo.get(0);
		else
			return null;
		
		if (conteudo.getValidade().equals("S"))
		{
			Date now = new Date();
			
			//Se a data actual estiver entre as datas inicial e final
			if (now.after(conteudo.getDataInicialValidade()) && now.before(conteudo.getDataFinalValidade()))
			{
				return conteudo;
			}
		}
		else
		{
			return conteudo;
		}		
		
		return null;
	}
	
	public void actualizaConteudoAviso(Conteudo conteudoAviso, String login) throws AutoOnlineException
	{	
		conteudoAviso.setAlteradoEm(new Date());
		conteudoAviso.setAlteradoPor(login);
		
		ctx.commitChanges();
	}
}
