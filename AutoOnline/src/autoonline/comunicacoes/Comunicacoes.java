package autoonline.comunicacoes;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.Statement;
import java.util.List;
import java.util.Properties;

import javax.naming.InitialContext;
import javax.sql.DataSource;

import novabase.itij.autoonline.Utils;
import novabase.itij.autoonline.data.VoRefMbPedido;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.Level;
import org.apache.log4j.Logger;

import application.properties.AppProperties;
import static application.properties.Constants.MAX_CMP_ARTICLE_CHARS;
import autoonline.exception.AutoOnlineException;
import novabase.itij.autoonline.bean.PesquisaPedido;
import novabase.itij.autoonline.data.VoIntervenientes;
import novabase.itij.autoonline.data.VoIntervenientes.VoIntervenientesList.IntervenienteType;
import novabase.itij.autoonline.data.VoNotificacao;
import novabase.itij.autoonline.data.VoPedidosRegisto;

/**
 * @author Administrator
 *
 */
public class Comunicacoes {
	
	private static Logger logger = Logger.getLogger(Comunicacoes.class);
	private Connection con = null;
	private Statement stm = null;
	private String sqlDebug="";
	private String jdbc="";
	private String emailSender="";
	AppProperties app = new AppProperties();
	private Properties appProperties = new Properties();
	
	/**
	 * 
	 */
	public Comunicacoes() {
		appProperties = app.getProperties();
		jdbc=appProperties.getProperty("AO_JDBC_SQL");
		sqlDebug=appProperties.getProperty("AO_DEBUG_SQL");
		emailSender=appProperties.getProperty("AO_EMAIL_SENDER");
	}
	
	/**
	 * Método responsável por efectuar a inserção dos dados de um pedido de preferência na BD
	 */
	private String enviaEmail(Email email, boolean byEmail, boolean bySMS) throws AutoOnlineException{
		try{
			//Importance - 2
			//ReadytoSent - 1
			//Channel - 0 (email) 1 (sms)
			//MessageFormat - 0 (email) 1 (sms)
			//DataUltimaActualizacao
			//DataCriacao
			//Versao - 1
			//EncryptMessage - 0
			//AddDigitalSignature - 0
			//RequestReadRecipient - 0
			//RequestDeliveryRecipient - 0
			//ProcessKey - Chave a inventar
			//Utilizador - NotImplemented
			//Error - 0
			
			if(byEmail && !email.getEmailTo().equals("")){
				String emailBody="";
				emailBody=email.getEmailBody().replace("'","''");

				if(email.getEmailFrom().equals("") && byEmail)
					email.setEmailFrom(emailSender);

				String insertEmail = "INSERT INTO tb_messages"+
									"(MessageFrom,MessageTo,MessageCC,MessageBCC,MessageSubject,MessageBody,Importance,ReadyToSend,Channel,MessageFormat,DataUltimaActualizacao,DataCriacao,Versao,EncryptMessage,AddDigitalSignature,RequestReadReceipt,RequestDeliveryReceipt,ProcessKey,Utilizador,Error) "+
									"VALUES('"+email.getEmailFrom()+"','"+email.getEmailTo()+"','"+email.getEmailCC()+"','"+email.getEmailBCC()+"','"+email.getEmailSubject()+"','"+emailBody+"',2,1,0,0,getdate(),getdate(),1,0,0,0,0,'autoonline','NotImplemented',0)"; 
				doUpdate(insertEmail);
			}
			
			if(bySMS && !email.getEmailToSMS().equals("")){
				String emailBodySMS="";
				emailBodySMS=email.getEmailBodySMS().replace("'","''");
				
				if(email.getEmailFromSMS().equals("") && bySMS)
					email.setEmailFromSMS("RNPC DUA");

				String insertEmail = "INSERT INTO tb_messages"+
									"(MessageFrom,MessageTo,MessageSubject,MessageBody,Importance,ReadyToSend,Channel,MessageFormat,DataUltimaActualizacao,DataCriacao,Versao,EncryptMessage,AddDigitalSignature,RequestReadReceipt,RequestDeliveryReceipt,ProcessKey,Utilizador,Error) "+
									"VALUES('"+email.getEmailFromSMS()+"','"+email.getEmailToSMS()+"','"+email.getEmailSubjectSMS()+"','"+emailBodySMS+"',2,1,1,1,getdate(),getdate(),1,0,0,0,0,'autoonline','NotImplemented',0)"; 
				doUpdate(insertEmail);
			}
			
			con.close();
			return ("");
		}
		catch(Exception e){
			logger.error("[enviaEmail] emailTo:"+email.getEmailTo()+" "+e, e.getCause());
			if(con != null) {
				closeConnection();
			}
			throw new AutoOnlineException(e.getMessage());
		}
	}
	
	private static String getFileData(String fPath) throws AutoOnlineException{
		
		try {
			InputStream is = Comunicacoes.class.getResourceAsStream(fPath);
			int x= is.available();
			byte b[]= new byte[x];
			is.read(b);
			is.close();
			
			return new String(b);
		} catch (IOException e) {
			logger.error("[getFileData] "+e, e.getCause());
			throw new AutoOnlineException(e.getMessage());
		}
	}
	
	public void enviaTempalteConfirmacao(String emailAddr, String numPedido) throws AutoOnlineException{
		try{
			String emailBody="";
			String templateFile="";
			Email email = new Email();
			email.setEmailTo(emailAddr);
			
			templateFile=appProperties.getProperty("AO_EMAIL_TEMPLATE01");
			String url=appProperties.getProperty("AO_URL");

			emailBody=getFileData(templateFile);
			emailBody=emailBody.replace("$NUM_PEDIDO$", numPedido);
			emailBody=emailBody.replace("$URL$", url);
			email.setEmailBody(emailBody);
			email.setEmailSubject("Aprovação do Pedido de Registo Automovel nº" + numPedido);
			enviaEmail(email,true,false);
		}
		catch(Exception e){
			logger.error("[enviaTempalteConfirmacao] "+e, e.getCause());
			throw new AutoOnlineException(e.getMessage());
		}
	}
	
	
	public void enviaTempaltePagamento(String emailAddr,String numPedido, String matricula, String marca, String entidade, String referencia, String montante, String dataLimite) throws AutoOnlineException{
		try{
			enviaTempaltePagamento(emailAddr, numPedido, matricula, marca, entidade, referencia, montante, dataLimite, "");
		}
		catch(Exception e){
			logger.error("[enviaTempaltePagamento] "+e, e.getCause());
			throw new AutoOnlineException(e.getMessage());
		}
	}

	public void enviaTempalteAlteracaoFeriadoLocal(String emailAddr,String user,
			String conservatoria, String feriado1, String feriado2, String data) throws AutoOnlineException{
		try{
			
			String emailBody="";
			String templateFile="";
			String url="";
			Email email = new Email();
			email.setEmailTo(emailAddr);
			
			templateFile=appProperties.getProperty("AO_EMAIL_TEMPLATE06");
			url=appProperties.getProperty("AO_URL");

			emailBody=getFileData(templateFile);
			emailBody=emailBody.replace("$USER$", user);
			emailBody=emailBody.replace("$CONS$", conservatoria);
			emailBody=emailBody.replace("$DATA$", data);
			emailBody=emailBody.replace("$FERIADO1$", feriado1);
			emailBody=emailBody.replace("$FERIADO2$", feriado2);
			emailBody=emailBody.replace("$URL$", url);
			email.setEmailBody(emailBody);
			email.setEmailSubject("Alerta de Alteração de Feriado Local");
			enviaEmail(email,true,false);
		}
		catch(Exception e){
			logger.error("[enviaTempalteFeriadoLocal] ", e);
			throw new AutoOnlineException(e.getMessage());
		}
	}

	public void enviaTempaltePagamento(String emailAddr,String numPedido, String matricula, String marca, String entidade, String referencia, String montante, String dataLimite, String chaveAcessoCertidao) throws AutoOnlineException{
		try{
			String emailBody="";
			String templateFile="";
			String url="";
			Email email = new Email();
			email.setEmailTo(emailAddr);
			
			templateFile=appProperties.getProperty("AO_EMAIL_TEMPLATE02");
			url=appProperties.getProperty("AO_URL");

			emailBody=getFileData(templateFile);
			emailBody=emailBody.replace("$NUM_PEDIDO$", numPedido);
			emailBody=emailBody.replace("$MATRICULA$", matricula);
			emailBody=emailBody.replace("$MARCA$", marca);
			emailBody=emailBody.replace("$ENTIDADE$", entidade);
			emailBody=emailBody.replace("$REFERENCIA$", referencia);
			emailBody=emailBody.replace("$MONTANTE$", Utils.formatMoneyValues(montante));
			emailBody=emailBody.replace("$DATA_LIMITE$", dataLimite);
			emailBody=emailBody.replace("$CHAVE$", chaveAcessoCertidao);
			emailBody=emailBody.replace("$URL$", url);
			email.setEmailBody(emailBody);
			email.setEmailSubject("Pagamento do Pedido de Registo Automóvel nº " + numPedido);
			enviaEmail(email,true,false);
		}
		catch(Exception e){
			logger.error("[enviaTempaltePagamento] "+e, e.getCause());
			throw new AutoOnlineException(e.getMessage());
		}
	}
	
	public void enviaTemplatePagamentoRegistoInicial(String emailAddr,String emailTabela, String entidade, String referencia, String montante, String dataLimite) throws AutoOnlineException{
		try{	
			String emailBody="";
			String templateFile="";
			String url="";
			Email email = new Email();
			email.setEmailTo(emailAddr);
			
			templateFile=appProperties.getProperty("AO_EMAIL_TEMPLATE04");
			url=appProperties.getProperty("AO_URL");
	
			emailBody=getFileData(templateFile);
			emailBody=emailBody.replace("$TABELA$", emailTabela);
			emailBody=emailBody.replace("$ENTIDADE$", entidade);
			emailBody=emailBody.replace("$REFERENCIA$", referencia);
			emailBody=emailBody.replace("$MONTANTE$", Utils.formatMoneyValues(montante));
			emailBody=emailBody.replace("$DATA_LIMITE$", dataLimite);
			emailBody=emailBody.replace("$URL$", url);
			email.setEmailBody(emailBody);
			email.setEmailSubject("Dados de Pagamento de Registo Automóvel");
			enviaEmail(email,true,false);
		}
		catch(Exception e){
			logger.error("[enviaTemplatePagamentoRegistoInicial] "+e, e.getCause());
			throw new AutoOnlineException(e.getMessage());
		}
	}
		
	public void enviaTemplateResultado(String emailAddr,String telemovel,String numPedido, List<String> numPedidosAssociados, 
										String estado, String motivo, VoRefMbPedido refMb) throws AutoOnlineException{
		try{
			String emailBody="";
			String numPedidosAssociadosStr = null;
			if(numPedidosAssociados != null && numPedidosAssociados.size() > 0) {
				numPedidosAssociadosStr = StringUtils.join(numPedidosAssociados.iterator(),',');
				numPedidosAssociadosStr = StringUtils.strip(numPedidosAssociadosStr, "[]");
			}
			
			String templateFile=appProperties.getProperty("AO_EMAIL_TEMPLATE03");
			if(refMb != null) {
				templateFile=appProperties.getProperty("AO_EMAIL_TEMPLATE07");
			}
			String url=appProperties.getProperty("AO_URL");
			
			if(!emailAddr.equals("") || !telemovel.equals("")){
				Email email = new Email();
				
				email.setEmailTo(emailAddr);
				email.setEmailToSMS(telemovel);
	
				emailBody=getFileData(templateFile);
				emailBody=emailBody.replace("$NUM_PEDIDO$", numPedido);
				if(numPedidosAssociadosStr != null) {
					emailBody=emailBody.replace("$NUM_PEDIDO_ASSOCIADO$", numPedidosAssociadosStr);
				}
				emailBody=emailBody.replace("$ESTADO$", estado);
				emailBody=emailBody.replace("$URL$", url);
				if(motivo.equals(""))
					emailBody=emailBody.replace("$MOTIVO$", "");
				else
					emailBody=emailBody.replace("$MOTIVO$", "Motivo: "+motivo);
				
				if(refMb != null) {
					emailBody=emailBody.replace("$ENTIDADE$", refMb.getEntidade());
					emailBody=emailBody.replace("$REFERENCIA$", refMb.getReferencia());
					emailBody=emailBody.replace("$MONTANTE$", Utils.formatMoneyValues(refMb.getValor()));
					emailBody=emailBody.replace("$DATA_LIMITE$", refMb.getDataLimiteApr());
				}
				
				email.setEmailBody(emailBody);
				String subject = "Estado do Pedido de Registo Automóvel nº " + numPedido;
				if(numPedidosAssociadosStr != null) {
					subject+=" e Associação do(s) Suprimento(s) nº " + numPedidosAssociadosStr;
				}
				email.setEmailSubject(subject);
				
				email.setEmailBodySMS("O pedido de registo automóvel "+numPedido+" foi actualizado para o estado "+estado);
				email.setEmailSubjectSMS("Registo Automóvel");
				
				enviaEmail(email,true,true);
			}
		}
		catch(Exception e){
			logger.error("[enviaTemplateResultado] "+e, e.getCause());
			throw new AutoOnlineException(e.getMessage(), e);
		}
	}
	
        public static void sendCMPTemplate(String emailAddr, VoPedidosRegisto pedido, List<VoPedidosRegisto> cmps, VoRefMbPedido refMb) throws AutoOnlineException{
            
           try{
                
                final Email email = new Email(emailAddr);
                final Properties props = AppProperties.getInstance();
                
                final String requestNumbers = VoPedidosRegisto.getNumerosPedido(cmps);
                
                email.setEmailBody(getFileData(props.getProperty("AO_EMAIL_TEMPLATE09")));
                email.setEmailBody(
                    email.getEmailBody().replace("$NUM_PEDIDO$", pedido.getNumPedido()                        
                        ).replace("$NUM_PEDIDO_CMP$", requestNumbers
                        ).replace("$MOTIVO$", cmps.get(0).getComentarios().substring(MAX_CMP_ARTICLE_CHARS, cmps.get(0).getComentarios().length()).trim()
                        ).replace("$ENTIDADE$", refMb.getEntidade()
                        ).replace("$REFERENCIA$",  refMb.getReferencia()
                        ).replace("$MONTANTE$", Utils.formatMoneyValues(refMb.getValor())
                        ).replace("$DATA_LIMITE$",refMb.getDataLimiteApr()
                        ).replace("$URL$", props.getProperty("AO_URL"))
                );
                
                email.setEmailSubject("Complemento(s) de Preparo(s) nº " + requestNumbers + " relativo ao Pedido de Registo Automóvel nº " + pedido.getNumPedido());
                        
                new Comunicacoes().enviaEmail(email, true, false);                
                
            } catch (Exception e) {
                logger.error("[sendCMPTemplate] ", e);
                throw new AutoOnlineException(e.getMessage());
            }
        }
        
	public void enviaTemplateInterrompeApresentacao(String emailAddr) throws AutoOnlineException{
		try{
			String emailBody="";

			String templateFile=appProperties.getProperty("AO_EMAIL_TEMPLATE05");
			String url=appProperties.getProperty("AO_URL");
			
			if(!emailAddr.equals("")){
				Email email = new Email();
				
				email.setEmailTo(emailAddr);
	
				emailBody=getFileData(templateFile);
				emailBody=emailBody.replace("$URL$", url);

				email.setEmailBody(emailBody);
				email.setEmailSubject("Interrupção da Apresentação Automática - AutoOnline");
				
				enviaEmail(email,true,true);
			}
		}
		catch(Exception e){
			logger.error("[enviaTemplateInterrompeApresentacao] ", e);
			throw new AutoOnlineException(e.getMessage());
		}
	}
        
        public static void sendNotificationTemplate(final PesquisaPedido notificationRequest) {
            
            try {
                
                
                VoIntervenientes interv; 
                
                // RP == null means Citizen Card
                if((interv = notificationRequest.getPedidoPesquisa().getPedidoToIntervenientes().getInterveniente(IntervenienteType.RP))==null){
                    interv = notificationRequest.getPedidoPesquisa().getPedidoToIntervenientes().getInterveniente(IntervenienteType.SP);
                }
                
                if (interv == null){
                    throw new NullPointerException("Interveniente RP/SP are null");
                }                
                
                final Email email = new Email(interv.getEmail());
                final Properties props = AppProperties.getInstance();
                final VoNotificacao notification = notificationRequest.getNotificacao();
                
                email.setEmailBody(getFileData(props.getProperty("AO_EMAIL_TEMPLATE08")));
                email.setEmailBody(
                    email.getEmailBody().replace("$NUM_NOTIFICACAO$", ""+notification.getId()
                        ).replace("$NUM_PEDIDO$", notification.getNumPedido()
                        ).replace("$MARCA$", notification.getMarca()
                        ).replace("$MATRICULA$", notification.getMatricula()
                        ).replace("$URL$", props.getProperty("AO_URL"))
                );
                
                email.setEmailSubject("Expedição da notificação nº " + notification.getId() + " do pedido de Registo Automóvel nº " + notification.getNumPedido());
                        
                new Comunicacoes().enviaEmail(email, true, false);                
                
            } catch (Exception e) {
                logger.error("[sendNotificationTemplate] ", e);
                //throw new AutoOnlineException(e.getMessage());
            }
            
        }
		
	/**
	 * Executa statment's que não retornem resultado, tais como: Delete, Update, Insert, etc.
	 */
	private void doUpdate(String sql) throws AutoOnlineException{
		try{
			if(stm == null)
				stm = criaStatement();
			
			if(sqlDebug.equals("Y")){
				logger.debug("SQL: "+sql);
			}

			stm.executeUpdate(sql);
		}
		catch(Exception e){
			logger.error("SQL: "+sql,e.getCause());
			//app.writeToLogFile(app.ERRO, "SQL: "+sql);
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
	
	public static void main(String[] args) {
		
		BasicConfigurator.configure();
		
		Logger.getRootLogger().setLevel(Level.DEBUG);
		
		Comunicacoes c = new Comunicacoes();
		try {
			logger.info(c.getFileData(new AppProperties().getPropertyValue("AO_EMAIL_TEMPLATE01")));
			logger.info(c.getFileData(new AppProperties().getPropertyValue("AO_EMAIL_TEMPLATE02")));
			logger.info(c.getFileData(new AppProperties().getPropertyValue("AO_EMAIL_TEMPLATE03")));
			logger.info(c.getFileData(new AppProperties().getPropertyValue("AO_EMAIL_TEMPLATE07")));
		} catch (AutoOnlineException e) {
			logger.error("",e);
		}
	}
}
