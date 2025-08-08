/**
 * 
 */
package novabase.itij.autoonline.business;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.cayenne.access.DataContext;
import org.apache.cayenne.query.SQLTemplate;
import org.apache.commons.fileupload.FileItem;
import org.apache.log4j.Logger;

import novabase.itij.autoonline.data.TbCodigosPostais;

public class BusinessPostais extends BusinessCommon {

	private static Logger logger = Logger.getLogger(BusinessPostais.class);
			
	/**
	 * 
	 */
	public BusinessPostais() {
		super();
	}

	/**
	 * @param utilizador
	 */
	public BusinessPostais(String utilizador) {
		super(utilizador);
		
	}
	
	/**
	 * Finds and returns records from TB_CODIGOS_POSTAIS
	 */
	@SuppressWarnings("unchecked")
	public static List<TbCodigosPostais> findCodigoPostal(String Cp4, String Cp3, String localidade) {
		
		DataContext ctx = DataContext.getThreadDataContext();
		
		SQLTemplate sqlTemplateQuery = new SQLTemplate(TbCodigosPostais.class, "select distinct cp.* from tb_codigos_postais cp " +
				"where cp.cp4 = '" + Cp4 + "' and cp.cp3 = '" + Cp3 + "' and upper(cp.cpalf) like upper('%" + localidade + "%')");
		
		List<TbCodigosPostais> codigoPostal = (List<TbCodigosPostais>) ctx.performQuery(sqlTemplateQuery);
		
		return codigoPostal;
		
	}
	
	/**
	 * Finds and returns records from TB_CODIGOS_POSTAIS
	 */
	@SuppressWarnings("unchecked")
	public static List<TbCodigosPostais> findCodigoPostal(String Cp4, String Cp3) {
		
		DataContext ctx = DataContext.getThreadDataContext();
		
		SQLTemplate sqlTemplateQuery = new SQLTemplate(TbCodigosPostais.class, "select distinct cp.* from tb_codigos_postais cp " +
				"where cp.cp4 = '" + Cp4 + "' and cp.cp3 = '" + Cp3 + "'");
		
		List<TbCodigosPostais> codigoPostal = (List<TbCodigosPostais>) ctx.performQuery(sqlTemplateQuery);
		
		return codigoPostal;
		
	}
	
	/**
	 * Deletes all records from TB_CODIGOS_POSTAIS
	 */
	public static void deleteCodigosPostais(DataContext ctx) {
				
		//SQLTemplate sqlTemplateQuery = new SQLTemplate(TbCodigosPostais.class, "select * from tb_codigos_postais");
		
		//List<TbCodigosPostais> codigosPostais = (List<TbCodigosPostais>) ctx.performQuery(sqlTemplateQuery);
		
		//ctx.deleteObjects(codigosPostais);
		
		SQLTemplate sqlTemplateQuery = new SQLTemplate(TbCodigosPostais.class, "delete from tb_codigos_postais");
		
		ctx.performNonSelectingQuery(sqlTemplateQuery);

	}

	/**
	 * Adds records to TB_CODIGOS_POSTAIS
	 */
	public static String addCodigoPostal(String Cp4, String Cp3, String localidade) {
		
		DataContext ctx = DataContext.createDataContext();
		
		try {
			TbCodigosPostais cp = new TbCodigosPostais();
			
			cp.setCp4(Cp4);
			cp.setCp3(Cp3);
			cp.setCpalf(localidade.toUpperCase());
			
			ctx.registerNewObject(cp);
			
			ctx.commitChanges();
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return "Serviço temporariamente indisponível. Por favor tente mais tarde.";
		}
		
		return "Código postal adicionado com sucesso.";
	
	}
	
	
	/**
	 * Changes records in TB_CODIGOS_POSTAIS
	 */
	@SuppressWarnings("unchecked")
	public static boolean changeCodigoPostal(String Cp4, String Cp3, String localidade) {
		
		DataContext ctx = DataContext.createDataContext();
		
		try {
			
			SQLTemplate sqlTemplateQuery = new SQLTemplate(TbCodigosPostais.class, "select distinct cp.* from tb_codigos_postais cp " +
					"where cp.cp4 = '" + Cp4 + "' and cp.cp3 = '" + Cp3 + "'");
			
			List<TbCodigosPostais> codigoPostal = (List<TbCodigosPostais>) ctx.performQuery(sqlTemplateQuery);
			
			Iterator<TbCodigosPostais> it = codigoPostal.iterator();
			
			while (it.hasNext()) {
				TbCodigosPostais cp = (TbCodigosPostais) it.next();
				
				cp.setCpalf(localidade.toUpperCase());
			}
			
			ctx.commitChanges();
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
		
		return true;
	
	}
	
	
	/**
	 * Adds records to TB_CODIGOS_POSTAIS
	 */
	public static boolean addCodigosPostais(FileItem fileItem, HttpServletRequest request) {
		  		
		DataContext ctx = DataContext.getThreadDataContext();
		
		HttpSession session = request.getSession();
		
		session.setAttribute("progress", "0");
		
		try {
			
    		BufferedReader in = new BufferedReader(new InputStreamReader(fileItem.getInputStream()));
    		String line = null;
    		
    		deleteCodigosPostais(ctx);
    		
			    		int x = 0;
    		
    		int count = 0;
			while((line = in.readLine()) != null) {
				String[] tmp = line.split(";");
				int i = 0;
				
				TbCodigosPostais cp = new TbCodigosPostais();
				
				cp.setDd(tmp[i++]);
				cp.setCc(tmp[i++]);
				cp.setLlll(tmp[i++]);
				cp.setLocalidade(tmp[i++]);
				cp.setArtCod(tmp[i++]);
				cp.setArtTipo(tmp[i++]);
				cp.setPriPre(tmp[i++]);
				cp.setArtTitulo(tmp[i++]);
				cp.setSegPrep(tmp[i++]);
				cp.setArtDesign(tmp[i++]);
				cp.setArtLocal(tmp[i++]);
				cp.setTroco(tmp[i++]);
				cp.setPorta(tmp[i++]);
				cp.setCliente(tmp[i++]);
				cp.setCp4(tmp[i++]);
				cp.setCp3(tmp[i++]);
				cp.setCpalf(tmp[i++]);

				ctx.registerNewObject(cp);
				
				count++;
			
//							if (count == 100) {
//								System.out.println("Vai em "+x+"00 linhas!!!");
//								x++;
//							}
				
				if(count == 100) {
					session.setAttribute("progress", x*count);
					System.out.println(session.getAttribute("progress"));
					ctx.commitChanges();
					count = 0;
					x++;
				}
				
				
			}
			
			ctx.commitChanges();
		} catch (Exception e) {
			ctx.rollbackChanges();
			logger.error(e.getMessage(),e);
			return false;
		}

		return true;
	
	}
	
}
