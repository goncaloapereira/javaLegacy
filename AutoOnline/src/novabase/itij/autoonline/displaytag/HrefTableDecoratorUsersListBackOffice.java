package novabase.itij.autoonline.displaytag;

import novabase.itij.autoonline.data.Utilizadores;

import org.displaytag.decorator.TableDecorator;

public class HrefTableDecoratorUsersListBackOffice extends TableDecorator{ 
	
	public String getLink(){
		
		try {
			Utilizadores utilizador = (Utilizadores) getCurrentRowObject();
			String codigoUser = utilizador.getLogin();

			return "<a href=\"ConservatoriasController?codigoUser="+ codigoUser +"&action=usersConsultarDetalheAdmin\">"+ codigoUser + "</a>";
		} catch (Exception e) {
			
		}
		
		return null;
        
    }


}
