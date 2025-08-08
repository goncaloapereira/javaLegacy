package autoonline.codigos;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.naming.InitialContext;
import javax.sql.DataSource;

import org.apache.log4j.Logger;

import java.util.Properties;

import application.properties.AppProperties;
import autoonline.exception.AutoOnlineException;


public class Codigos {

	private static Logger logger = Logger.getLogger(Codigos.class);
	
	private Connection con = null;
	private Statement stm = null;
	private String oracleuser = "";
	private String sqlDebug="";
	private String jdbc="";
	AppProperties app = new AppProperties();
	private Properties appProperties = new Properties();
	
	public Codigos() {
		appProperties = app.getProperties();
		oracleuser=appProperties.getProperty("AO_ORACLEUSER");
		jdbc=appProperties.getProperty("AO_JDBC");
		sqlDebug=appProperties.getProperty("AO_DEBUG_SQL");
	}

	/**
	 * Método responsável por obter a lista de códigos. 
	 * Deverá enviar como parametro o tipo de código:
	 * 	- DI - Destino da habitação para o pedido de intenção
	 * 	- EC - Estado Civil
	 *  - RB - Regime de Bens
	 *  - TI - Tipo de Intervenção
	 * 
	 * Será devolvido um ResultSet com os dados.
	 */
	public ResultSet obtemCodigos(String tipo) throws AutoOnlineException{

		return obtemCodigos(tipo, false);
	}
	
	public ResultSet obtemCodigos(String tipo, boolean semRevendedor) throws AutoOnlineException{

		try{
			String aux = "";
			if(semRevendedor){
				aux = "AND CODIGO<>3 ";
			}
			String select = "SELECT CODIGO, DESCRICAO "+
							"FROM "+ oracleuser +"CODIGOS "+
							"WHERE TIPO = '"+ tipo + "' "+
							"AND ESTADO = 'A' "+aux+
							"ORDER BY ORDEM";
		
			return doSelect(select);
		}
		catch(Exception e){
			throw new AutoOnlineException(e.getMessage());
		}
	}
	
	public ResultSet obtemCodigosApreensao() throws AutoOnlineException{

		try{
			String select = "SELECT CODIGO, DESCRICAO "+
							"FROM "+ oracleuser +"CODIGOS "+
							"WHERE TIPO = 'DO' "+
							"AND ESTADO = 'A' AND CODIGO=2"+
							"ORDER BY ORDEM";
		
			return doSelect(select);
		}
		catch(Exception e){
			throw new AutoOnlineException(e.getMessage());
		}
	}	
	
	/**
	 * Obtém as conservatorias da tabela de entidades
	 * @deprecated
     * @see BusinessConservatorias.obtemConservatorias()
	 */
	public ResultSet obtemConservatorias() throws AutoOnlineException{
	
		try{
			// Fase IV
			String select = "SELECT CODIGO, NOME FROM "+oracleuser+"CONSERVATORIA ORDER BY ORDENACAO";
			
			return doSelect(select);
		}
		catch(Exception e){
			logger.error("[obtemConservatorias] "+e, e.getCause());
			try{
				con.close();
			}catch(SQLException sqle){}
			throw new AutoOnlineException(e.getMessage());
		}
	}
	
	/**
	 * Obtém as conservatorias da tabela de entidades, com parâmetro "codConservatoria"
	 * @deprecated
     * @see BusinessConservatorias.obtemNomeConservatoriaPorCodigo(String codConservatoria)
	 */
	public String obtemNomeConservatoriaPorCodigo(String codConservatoria) throws AutoOnlineException{
		String ret = "";
		try{
			String select = "SELECT C.NOME " +
								"FROM "+oracleuser+"CONSERVATORIA C " +
								"WHERE C.CODIGO = '"+codConservatoria+"'";
			
			ResultSet rs = doSelect(select);
			while(rs.next()) {
				ret = rs.getString(1);
			}
			rs.close();
			con.close();
			return ret;
		}
		catch(Exception e){
			logger.error("[obtemNomeConservatoriaPorCodigo] "+e, e.getCause());
			try{
				con.close();
			}catch(SQLException sqle){}
			throw new AutoOnlineException(e.getMessage());
		}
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
			logger.error("SQL: "+select,e.getCause());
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
			con.close();
		}catch (Exception e) {
			throw new AutoOnlineException(e.getMessage());
		}
	}
}
