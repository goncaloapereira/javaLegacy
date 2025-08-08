package autoonline.validacoesexternas;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.Properties;

import javax.naming.InitialContext;
import javax.sql.DataSource;

import novabase.itij.autoonline.data.TbCodigosPostais;

import org.apache.cayenne.access.DataContext;
import org.apache.cayenne.exp.Expression;
import org.apache.cayenne.exp.ExpressionFactory;
import org.apache.cayenne.query.SelectQuery;
import org.apache.log4j.Logger;

import application.properties.AppProperties;
import autoonline.exception.AutoOnlineException;
public class OperacoesExt {

	private static Logger logger = Logger.getLogger(OperacoesExt.class);
	
	private Connection con = null;
	private Statement stm = null;
	private String sqlDebug="";
	private String jdbc="";
	AppProperties app = new AppProperties();
	private Properties appProperties = new Properties();

	public OperacoesExt() {
		appProperties = app.getProperties();
		jdbc=appProperties.getProperty("AO_JDBC_SQL");
		sqlDebug=appProperties.getProperty("AO_DEBUG_SQL");
	}

	@SuppressWarnings("unchecked")
	public boolean validaCodigoPostal(String cp4, String cp3) throws AutoOnlineException{
		
		DataContext ctx = DataContext.createDataContext();
		
		Expression qualifier = ExpressionFactory.matchExp(TbCodigosPostais.CP4_PROPERTY, cp4);
		qualifier = qualifier.andExp(ExpressionFactory.matchExp(TbCodigosPostais.CP3_PROPERTY, cp3));
		
		SelectQuery select = new SelectQuery(TbCodigosPostais.class, qualifier);
		List<TbCodigosPostais> result = ctx.performQuery(select);
		
		if(result == null || result.size() == 0) {
			return false;
		}
		
		return true;
		
	}

	public boolean validaCertidaoComercial(String idCertidao) throws AutoOnlineException{
		try{
			String sql="SELECT ID "+
						"FROM tb_CpCertidoes "+
						"WHERE ID='"+idCertidao+"'";
			
			ResultSet rs = doSelect(sql,jdbc);
			
			if(rs.next()){
				rs.close();
				con.close();
				return true;
			}else{
				rs.close();
				con.close();
				return false;
			}
		}
		catch(Exception e){
			try{
				con.close();
			}catch(SQLException sqle){}
			throw new AutoOnlineException(e.getMessage());
		}
	}

	public boolean validaCedulaProfissional(String cedula) throws AutoOnlineException{
		try{
			String sql="SELECT NUM_ORDEM "+
						"FROM tb_Mandatario "+
						"WHERE UPPER(NUM_ORDEM)='"+cedula+"' AND ACTIVO=1";
			
			ResultSet rs = doSelect(sql,jdbc);
			
			if(rs.next()){
				rs.close();
				con.close();
				return true;
			}else{
				rs.close();
				con.close();
				return false;
			}
		}
		catch(Exception e){
			try{
				con.close();
			}catch(SQLException sqle){}
			throw new AutoOnlineException(e.getMessage());
		}
	}
	
	/**
	 * Efectua o select necessário
	 */
	private ResultSet doSelect(String select, String jdbcName) throws AutoOnlineException{
		try{
			if(stm == null)
				stm = criaStatement(jdbcName);
			
			if(sqlDebug.equals("Y")){
				logger.debug("SQL: "+select);
			}

			return stm.executeQuery(select);
		}
		catch(Exception e){
			logger.error("SQL: "+select,e.getCause());
			throw new AutoOnlineException(e.getMessage());
		}
	}
	
	/**
	 * Executa statment's que não retornem resultado, tais como: Delete, Update, Insert, etc.
	 */
	private Statement criaStatement(String jdbcName) throws AutoOnlineException{
		try{
			InitialContext ctx = new InitialContext();
			DataSource ds;
			ds = (DataSource) ctx.lookup(jdbcName);
			con = ds.getConnection();
			return con.createStatement();
		}
		catch(Exception e){
			throw new AutoOnlineException(e.getMessage());
		}
	}
	
	public void closeConnection() throws AutoOnlineException{
		try{
			con.close();
		}catch (Exception e) {
			throw new AutoOnlineException(e.getMessage());
		}
	}
	
	public static void main(String[] args) {
		
		
		try {
			System.out.println(new OperacoesExt().validaCodigoPostal("1000", "990"));
		} catch (AutoOnlineException e) {
			e.printStackTrace();
		} 
		
		
		
	}

}
