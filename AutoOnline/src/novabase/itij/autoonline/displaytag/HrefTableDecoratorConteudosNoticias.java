package novabase.itij.autoonline.displaytag;

import novabase.itij.autoonline.data.Conteudo;
import org.displaytag.decorator.TableDecorator;

public class HrefTableDecoratorConteudosNoticias extends TableDecorator{ 
	
	public String getLink(){
		
		try
		{
			Conteudo conteudo = (Conteudo) getCurrentRowObject();
			Integer id = conteudo.getId();

			return "<a href=\"ConservatoriasController?action=detalheConteudosNoticias&to=edit&id=" + id + "\">"+ id + "</a>";
		
		} catch (Exception e) {
			
		}
		
		return null;
    }
}
