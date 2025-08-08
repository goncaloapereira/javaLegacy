package autoonline.pedido;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.math.BigDecimal;

import javax.naming.InitialContext;
import javax.sql.DataSource;

import org.apache.cayenne.DataObject;
import org.apache.cayenne.DataRow;
import org.apache.cayenne.access.DataContext;
import org.apache.cayenne.exp.Expression;
import org.apache.cayenne.exp.ExpressionFactory;
import org.apache.cayenne.query.SQLTemplate;
import org.apache.cayenne.query.SelectQuery;
import org.apache.log4j.Logger;

import autoonline.exception.AutoOnlineException;
import autoonline.comunicacoes.*;

import autoonline.certificado.Certificado;
import application.properties.*;
import novabase.itij.autoonline.Apr;
import novabase.itij.autoonline.Utils;
import novabase.itij.autoonline.bean.ConsultaIMS;
import novabase.itij.autoonline.bean.Contabilidade;
import novabase.itij.autoonline.bean.PesquisaAvancada;
import novabase.itij.autoonline.bean.PesquisaIMS;
import novabase.itij.autoonline.bean.ReferenciaMultibanco;
import novabase.itij.autoonline.business.BusinessPagamentos;
import novabase.itij.autoonline.data.*;

/**
 * @deprecated
 * @author NB15762
 *
 */
public class OperacoesIMS {
	
	private static Logger logger = Logger.getLogger(OperacoesIMS.class);
	
	private Connection con = null;
	private Statement stm = null;
	private String sqlDebug="";
	private String jdbc="";
	AppProperties app = new AppProperties();
	private Properties appProperties = new Properties();
	private String utilizador = ""; 

	public OperacoesIMS() {
		appProperties = app.getProperties();
		jdbc=appProperties.getProperty("AO_IMS_JDBC");
		sqlDebug=appProperties.getProperty("AO_DEBUG_SQL");
	}
	
	public OperacoesIMS(String utilizador) {
		this(); 
		this.utilizador = utilizador;
	}
	

	public List<PesquisaIMS> obtemMatriculaPorIdentificacao(String identificacao, ConsultaIMS cs)
	{
		
		List<PesquisaIMS> pesquisaIMS = new ArrayList<PesquisaIMS>();

		ResultSet rs;
		
		String sql = "select substr(r.dli_cchavek,9,9)  identificacao" +
					 ",substr(r.dli_cchavek,1,8)  matricula,r.ind_prop propriedade" +
					 ",r.ind_enc  encargos,i.num_fiscal num_fiscal,rtrim(i.dli_cnome,' ')  nome" +
					 ",r.cod_postal1|| ' '||r.cod_postal2 codigo_postal,r.localidade" +
					 ",r.morada from raadm1.braresdf_sraresid r,raadm1.braiddf_sraident i " +
					 "where i.dli_cnumidk = substr(r.dli_cchavek,9,9) " + 
					 "and  substr(r.dli_cchavek,9,9) ='" + identificacao + "' " +
					 "and ind_prop <> '0' order by 1,2";
		
		try {
			rs = doSelect(sql);
			while(rs.next())
			{
				if(!rs.getString(2).equalsIgnoreCase("999999  ")){
					
					PesquisaIMS elemento = new PesquisaIMS();
					elemento.setNumID(rs.getString(1));
					elemento.setMatricula(rs.getString(2));
					elemento.setPropriedade(rs.getString(3));
					elemento.setEncargo(rs.getString(4));
					elemento.setNif(rs.getString(5));
					elemento.setNome(rs.getString(6));
					elemento.setCodPostal(rs.getString(7));				
					elemento.setLocalidade(rs.getString(8));
					elemento.setMorada(rs.getString(9));
				
								
					pesquisaIMS.add(elemento);	
				
				}

			}
			
			
		} catch (Exception e) {
			logger.error("[IMS:consulta de Matrícula por Identificação] "+e, e.getCause());
		}
		
		try{
			 									

			String sql_insert = "INSERT INTO BRAESTDF_ONLINE" +
			 "(id,login, cod_conservatoria, cod_transaccao, id_pesquisado, data_acesso, alterado_em, alterado_por, criado_em, criado_por)" +
			 "VALUES"+
			 "(ID_BRAESTDF_ONLINE.NEXTVAL,'"+ cs.getUserId()+"','"+cs.getCodConservatoria()+
			 "','"+cs.getCodTransaccao()+"','"+cs.getNumIdPesquisado()+"',sysdate,sysdate,'"+ cs.getUserId()+"'," + "sysdate,'"+ cs.getUserId()+"')";
			
						
			rs = doSelect(sql_insert);
			rs.close();
			
		} catch (Exception e) {
			logger.error("[IMS:insert na consulta de Matrícula por Identificação] "+e, e.getCause());

		} finally {
			try{
				con.close();
			}catch(SQLException sqle){}
		}
		
		
		return pesquisaIMS;
	}
	
	/**
	 * Efectua o select necessário
	 */
	private ResultSet doSelect(String select) throws AutoOnlineException{
		try{
			if(stm == null)
				stm = criaStatement();
			
			if(sqlDebug.equals("Y")){
				logger.debug("SQL: "+select);
			}

			return stm.executeQuery(select);
		}
		catch(Exception e){
			logger.error("sql="+select+" "+e, e);
			throw new AutoOnlineException(e.getMessage());
		}
	}
	
	private Statement criaStatement() throws AutoOnlineException{
		try{
			InitialContext ctx = new InitialContext();
			DataSource ds;
			ds = (DataSource) ctx.lookup(jdbc);
			con = ds.getConnection();
			return con.createStatement();
		}
		catch(Exception e){
			throw new AutoOnlineException(e.getMessage());
		}
	}
	
	public void closeConnection() throws AutoOnlineException{
		try{
			stm.close();
		}catch (Exception e) {
		
		} finally {
			stm = null;
		}
		try{
			con.close();
		}catch (Exception e) {
		
		}
	}
	
}