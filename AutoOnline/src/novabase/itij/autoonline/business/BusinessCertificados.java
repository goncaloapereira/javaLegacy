/**
 * 
 */
package novabase.itij.autoonline.business;

import java.rmi.RemoteException;
import java.util.List;
import novabase.itij.autoonline.CreateAuditoria;
import novabase.itij.autoonline.EncodeDecodeUtils;

import novabase.itij.autoonline.data.VoCertificados;
import novabase.itij.autoonline.ws.WsServiceFactory;
import org.apache.axis2.AxisFault;

import org.apache.cayenne.exp.Expression;
import org.apache.cayenne.exp.ExpressionFactory;
import org.apache.cayenne.query.SQLTemplate;
import org.apache.cayenne.query.SelectQuery;
import pt.mj.igfej.schemas.services.pr.utilizador.WsSrvPRUtilizadorStub;
import pt.mj.igfej.schemas.services.pr.utilizador.WsSrvPRUtilizadorStub.ArgPRUtilizadorConsultar;
import pt.mj.igfej.schemas.services.pr.utilizador.WsSrvPRUtilizadorStub.PRUtilizadorConsultar;
import pt.mj.igfej.schemas.services.pr.utilizador.WsSrvPRUtilizadorStub.TipoOutput;

/**
 * @author NB15762
 *
 */
public class BusinessCertificados extends BusinessCommon {

	//private static Logger logger = Logger.getLogger(BusinessCertificados.class);
	
	/**
	 * 
	 */
	public BusinessCertificados() {
		super();
	}

	/**
	 * @param utilizador
	 */
	public BusinessCertificados(String utilizador) {
		super(utilizador);
	}
	
	@SuppressWarnings("unchecked")
	public VoCertificados findByNumDocAndType(String numDoc, String type) {
		
		Expression qualifier = ExpressionFactory.matchExp(VoCertificados.NUM_DOCUMENTO_PROPERTY, numDoc);
		qualifier.andExp(ExpressionFactory.matchExp(VoCertificados.TIPO_PROPERTY, type));
		
		SelectQuery query = new SelectQuery(VoCertificados.class, qualifier);
		
		List<VoCertificados> list = ctx.performQuery(query);
		
		if(list == null || list.size() == 0) {
			return null;
		}
		
		return list.get(0);
	}
	
	@SuppressWarnings("unchecked")
	public String getCertificadoInterveniente(int docId)
	{	
		SQLTemplate sqlTemplateQuery = new SQLTemplate(VoCertificados.class, "select * from vo_certificados c " +
				"where c.id = " + docId);
		
		List<VoCertificados> list = (List<VoCertificados>) ctx.performQuery(sqlTemplateQuery);
		
		if(list == null || list.size() == 0) {
			return "";
		}
		
		return list.get(0).getTipo();
	}

    /*
        Opereções PR (para aceder ao utilizadorID do utilizador na base de dados PR
    */
    public String getIdCertificadoByNumDocAndType(String numDoc, String type){
            
        PRUtilizadorConsultar pesquisa = new PRUtilizadorConsultar();

        ArgPRUtilizadorConsultar argumentos = new ArgPRUtilizadorConsultar();
        argumentos.setUsername(numDoc);
        argumentos.setTipoAutenticacao(EncodeDecodeUtils.decodeTipoAutenticacaoFromTipoCertificado(type));

        TipoOutput tipo = new TipoOutput();
        tipo.setTipoOutput(0);

        pesquisa.setAuditoria(CreateAuditoria.createAuditoriaUtilizador(null));
        pesquisa.setArgumentos(argumentos);
        pesquisa.setTipoOutput(tipo);

        try{
            WsSrvPRUtilizadorStub service = WsServiceFactory.getWsUtilizador();
            WsSrvPRUtilizadorStub.PRUtilizadorConsultarResponse res = service.PRUtilizadorConsultar(pesquisa);
            if(res != null && res.getDadosPesquisa() != null && res.getDadosPesquisa().getUtilizador() != null){
                WsSrvPRUtilizadorStub.Utilizador user = res.getDadosPesquisa().getUtilizador();
                return String.valueOf(user.getId());
            }else{
                return "";
            }

        } catch (AxisFault e) {
            e.printStackTrace();
        } catch (RemoteException e) {
            e.printStackTrace();
        } catch (Exception e){
            e.printStackTrace();
        }
        return "";	
		
    }
}
