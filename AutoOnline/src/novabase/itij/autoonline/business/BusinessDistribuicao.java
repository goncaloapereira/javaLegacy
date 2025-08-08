/**
 * 
 */
package novabase.itij.autoonline.business;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.cayenne.exp.Expression;
import org.apache.cayenne.exp.ExpressionFactory;
import org.apache.cayenne.query.NamedQuery;
import org.apache.cayenne.query.SQLTemplate;
import org.apache.cayenne.query.SelectQuery;
import org.apache.log4j.Logger;
import autoonline.exception.AutoOnlineException;
import novabase.itij.autoonline.data.Distribuicao;

/**
 * @author NB16723
 *
 */
public class BusinessDistribuicao extends BusinessCommon {

	private static Logger logger = Logger.getLogger(BusinessDistribuicao.class);
			
	/**
	 * 
	 */
	public BusinessDistribuicao() {
		super();
	}

	@SuppressWarnings("unchecked")
	public ArrayList<Distribuicao> obtemListaDistribuicao() throws AutoOnlineException
	{
		ArrayList<Distribuicao> result = new ArrayList<Distribuicao>();
		
		SelectQuery select = new SelectQuery(Distribuicao.class);
		
		List<Distribuicao> distribuicao = ctx.performQuery(select);
		result.addAll(distribuicao);
		
		return result;		
	}
	
	@SuppressWarnings("unchecked")
	public ArrayList<Distribuicao> obtemListaDistribuicao(String codConservatoria) throws AutoOnlineException
	{
		ArrayList<Distribuicao> result = new ArrayList<Distribuicao>();

		Expression qualifier = ExpressionFactory.matchExp(Distribuicao.COD_CONSERVATORIA_PROPERTY, codConservatoria);
		
		SelectQuery select = new SelectQuery(Distribuicao.class, qualifier);
		
		List<Distribuicao> distribuicao = ctx.performQuery(select);
		result.addAll(distribuicao);
		
		return result;		
	}
	
	public void actualizaListaDistribuicao(ArrayList<Distribuicao> listaDistribuicao) throws AutoOnlineException
	{
		int contUpdate = 0;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
		String criadoEm = sdf.format(new Date());
		
		try
		{
			for (int i = 0; i < listaDistribuicao.size(); i++)
			{
				Distribuicao distribuicao = listaDistribuicao.get(i);
				String updateQuery = 
					"UPDATE DISTRIBUICAO " +
					"SET PERCENTAGEM = '" + distribuicao.getPercentagem().toString().replace('.',',') + "', " +
							"CRIADO_POR = '" + distribuicao.getCriadoPor() + "', " +
							"CRIADO_EM = TO_DATE('" + criadoEm + "', 'YYYY/MM/DD HH24:MI:SS'), " +
							"N_PEDIDOS_DIST = 0 " +
					"WHERE COD_CONSERVATORIA = '" + distribuicao.getCodConservatoria() + "' " +
					"AND TIPO_PEDIDO ='" + distribuicao.getTipoPedido() + "'";
				
				logger.error(updateQuery);
				//System.out.println(updateQuery);
				
				SQLTemplate update = new SQLTemplate(Distribuicao.class, updateQuery);
				int[] updateCounts = ctx.performNonSelectingQuery(update);
				
				if(updateCounts != null && updateCounts.length == 1 && updateCounts[0] == 1)
				{
					contUpdate++;
				}
				else
				{
					ctx.rollbackChanges();
					throw new AutoOnlineException();
				}
			}
		}
		catch (Exception e)
		{
			ctx.rollbackChanges();
			throw new AutoOnlineException();
		}

		logger.error("Updates previstos: "+listaDistribuicao.size()+"; Updates Realizados: "+contUpdate);
		//System.out.println("Updates previstos: "+listaDistribuicao.size()+"; Updates Realizados: "+contUpdate);
		
		ctx.commitChanges();
	}                   
	
	public void criaBackupDistribuicao()
	{
		ctx.performQuery(new NamedQuery("CreateBackupTableDistribuicao"));
		ctx.commitChanges();
		
		logger.error("Criação de backup da tabela DISTRIBUICAO terminado com sucessso.");
		//System.out.println("Criação de backup da tabela DISTRIBUICAO terminado com sucessso.");
	}
}
