package tests;

import java.io.StringReader;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Comparator;

import javax.xml.parsers.DocumentBuilderFactory;

//import novabase.itij.autoonline.bean.ReferenciaMultibanco;
//import novabase.itij.autoonline.ws.WsServiceFactory;
//import novabase.itij.autoonline.ws.pagamentos.GetEstadoPagamentoMB_Detail;
//import novabase.itij.autoonline.ws.pagamentos.GetEstadoPagamentoMB_DetailResponse;
//import novabase.itij.autoonline.ws.pagamentos.GetEstadoPagamentoMB_DetailResult_type0;
//import novabase.itij.autoonline.ws.pagamentos.Service;
//import novabase.itij.autoonline.ws.pagamentos.ServiceStub;

import novabase.itij.autoonline.bean.ReferenciaMultibanco;
import novabase.itij.autoonline.ws.pagamentos.GetEstadoPagamentoMB_Detail;
import novabase.itij.autoonline.ws.pagamentos.GetEstadoPagamentoMB_DetailResponse;
import novabase.itij.autoonline.ws.pagamentos.GetEstadoPagamentoMB_DetailResult_type0;
import novabase.itij.autoonline.ws.pagamentos.Service;
import novabase.itij.autoonline.ws.pagamentos.ServiceStub;

import org.apache.axis2.AxisFault;
import org.apache.axis2.transport.http.HTTPConstants;
import org.apache.axis2.transport.http.HttpTransportProperties.ProxyProperties;
//import org.junit.Test;
import org.w3c.dom.Document;
import org.xml.sax.InputSource;

import application.properties.AppProperties;
import application.properties.Constants;

//import application.properties.AppProperties;
//import application.properties.Constants;



//import application.properties.AppProperties;
//import application.properties.Constants;


public class JDBCTest {

	private static ServiceStub wsPagamentosStub;
	
	public static Service getWsPagamentos() throws AxisFault {
		AppProperties props = new AppProperties();
		if(wsPagamentosStub == null) {
			wsPagamentosStub = new ServiceStub("http://10.254.251.12:8088/service.asmx");
			
			if(!"".equals(props.getPropertyValue(Constants.PROXY_HOST))) {
				ProxyProperties proxy = new ProxyProperties();
				proxy.setProxyName(props.getPropertyValue(Constants.PROXY_HOST));
				proxy.setProxyPort(Integer.parseInt(props.getPropertyValue(Constants.PROXY_PORT)));
		
				wsPagamentosStub._getServiceClient().getOptions().setProperty(HTTPConstants.PROXY, proxy);
			}
		}
		return wsPagamentosStub;
	}
	
	//@Test
	public void olaola() throws Exception {
		
		String[] refs = {"2068304"};
		
		//DateFormat df = new SimpleDateFormat("yyyy-MM-dd'T'hh:mm:ss");
		
		System.out.println(refs.length);
		
		for(int i=0;i<refs.length;i++){
			
			Service service = getWsPagamentos();
			GetEstadoPagamentoMB_Detail input = new GetEstadoPagamentoMB_Detail();
			input.setApplicationID("AO_CP");
			input.setTransactionID(Long.parseLong(refs[i]));
			
			GetEstadoPagamentoMB_DetailResponse output = service.getEstadoPagamentoMB_Detail(input);
			GetEstadoPagamentoMB_DetailResult_type0 result = output.getGetEstadoPagamentoMB_DetailResult();
			
			String resp = result.getExtraElement().toString();
			
			Document XMLDoc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new InputSource(new StringReader(resp)));		
	
			ReferenciaMultibanco refMb = new ReferenciaMultibanco();
			
			refMb.setState(XMLDoc.getDocumentElement().getElementsByTagName("StateName").item(0).getFirstChild().getNodeValue());
			refMb.setPaymentDate(XMLDoc.getDocumentElement().getElementsByTagName("Date").item(0).getFirstChild().getNodeValue());
			refMb.setValue(XMLDoc.getDocumentElement().getElementsByTagName("LastOperationAmount").item(0).getFirstChild().getNodeValue());
			//System.out.println(" "+refMb.getState()+" "+(refMb.getPaymentDate().toString().substring(0, 19)).replaceAll("T", " ")+"  "+refMb.getValue());
			System.out.println(refs[i]+" "+(refMb.getPaymentDate().toString().substring(0, 19)).replaceAll("T", " ")+ " " + refMb.getState() + " " + refMb.getValue());
		}
	}
	
/*	@Test
	public void test1() {
		Connection con = null;
		Statement stmt = null;
		String sql = "select @@version";
		//String sql = "SELECT column_name FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_NAME = 'tb_messages' ";

//		String sql = "select SendDate,SendDateConfirm,ReadDateConfirm,DeliveryDateConfirm,Error,ErrorMessage,Attempts,MessageFrom, MessageBody, DataCriacao from tb_messages with (readpast) " +
//				"where ProcessKey = 'autoonline' and messageto = 'pipopcorn@yahoo.com' order by DataCriacao asc ";
		try {
			// BD MAILS PROD
//			 Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
//			 con = DriverManager
//			 .getConnection(
//			 "jdbc:sqlserver://10.0.128.20:1433;databaseName=EmpresaOnlineDB",
//			 "cve", "cve2006+");
			 
			// BD MAILS DEV
			 Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
			 con = DriverManager
			 .getConnection(
			 "jdbc:sqlserver://10.0.0.146:1433;databaseName=EmpresaOnlineDB",
			 "cve", "H{!3Am% Dt");

			// BD DEVELOP
			// Class.forName("oracle.jdbc.driver.OracleDriver");
			// con = DriverManager
			// .getConnection(
			// "jdbc:oracle:thin:DSVDUAOL1_USER/DSV5DUA@//10.177.17.92:1521/DUAOL",
			// "DSVDUAOL1_USER", "DSV5DUA");

			//BD QULD
//			Class.forName("oracle.jdbc.driver.OracleDriver");
//			con = DriverManager
//					.getConnection(
//							"jdbc:oracle:thin:QLDDUAOL1_USER/QLD5DUA@//10.177.17.92:1521/DUAOL",
//							"QLDDUAOL1_USER", "QLD5DUA");

//			// BD PRD
//			Class.forName("oracle.jdbc.driver.OracleDriver");
//			con = DriverManager
//					.getConnection(
//							"jdbc:oracle:thin:duaol1_user/BLHtcm7OIi4VP8Cs5MQr@//10.177.17.94:1521/PRDDUAOL",
//							"duaol1_user", "BLHtcm7OIi4VP8Cs5MQr");

			
			stmt = con.createStatement();
			ResultSet set = stmt.executeQuery(sql);

			System.out.println("###################################");
			String name = "";
			int r = 0;
			//List<String> list = new ArrayList<String>();
			while (set.next()) {

				name = set.getString(1);
				System.out.println("name = "+name);
//				System.out.println("name = "+name);
				System.out.println("name = "+name+" | "+set.getString(2)+" | "+set.getString(3)+" | "+set.getString(4)+" | "+set.getString(5)+" | "+set.getString(6)+" | "+set.getString(7)+" | "+set.getString(8)+" | bpdy "+set.getString(9));
//				System.out.println("String compare = "+("rnpc.civilonline@dgrn.mj.pt".compareTo(set.getString(8))));
				
				*//**********//*
				//list.add(name);
				// System.out.println("name = " + conservatoryCityName(name));
				// if (!nameContainsAny(name)) {
				// r++;
				// System.out.println("1 = " + set.getString(1));
				// }
			}
//			Collections.shuffle(list);
//
//			for (int i = 0; i < list.size(); i++) {
//				System.out.println(list.get(i));
//			}
//			System.out.println("###################################");
//
//			String lisbon = null;
//			String instituteToken = null;
//			String institute2Token = null;
//			String temp = null;
//			for (int i = 0; i < list.size(); i++) {
//				temp = list.get(i).trim();
//				if (temp.compareTo("Instituto de Registos de Notariado") == 0) {
//					instituteToken = temp;
//					list.remove(i);
//					if (i == list.size())
//						break;
//				}
//				if (temp.compareTo("Instituto de Registos e Notariado") == 0) {
//					institute2Token = temp;
//					list.remove(i);
//					if (i == list.size())
//						break;
//				}
//				if (temp
//						.compareTo("Conservatória do Registo Automóvel de Lisboa") == 0) {
//					lisbon = temp;
//					list.remove(i);
//					if (i == list.size())
//						break;
//				}
//			}
//
//			Collections.sort(list, new CompareReportRows());
//
//			if (lisbon != null)
//				list.add(0, lisbon);
//			if (instituteToken != null)
//				list.add(instituteToken);
//			else if (institute2Token != null)
//				list.add(institute2Token);
//			
//			System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
//			for (int i = 0; i < list.size(); i++) {
//				System.out.println(conservatoryCityName(list.get(i)));
//			}
//			System.out.println("&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
//			// get Lisbon , Instituto de Registos de Notariado

		} catch (Exception e) {

			e.printStackTrace();
			Assert.fail();
		} finally {
			JDBCHelper.cleanStmAndConn(stmt, con);
		}
	}*/

	public class CompareReportRows implements Comparator<String> {

		public int compare(String arg0, String arg1) {
			arg0 = replaceAccent(conservatoryCityName(arg0).toLowerCase());
			arg1 = replaceAccent(conservatoryCityName(arg1).toLowerCase());

			return arg0.compareTo(arg1);
		}

		protected String replaceAccent(String accented) {
			char[] acentuados = new char[] { 'ç', 'á', 'à', 'ã', 'â', 'ä', 'é', 'è',
					'ê', 'ë', 'í', 'ì', 'î', 'ï', 'ó', 'ò', 'õ', 'ô', 'ö', 'ú',
					'ù', 'û', 'ü' };
			char[] naoAcentuados = new char[] { 'c', 'a', 'a', 'a', 'a', 'a', 'e',
					'e', 'e', 'e', 'i', 'i', 'i', 'i', 'o', 'o', 'o', 'o', 'o',
					'u', 'u', 'u', 'u' };

			for (int i = 0; i < acentuados.length; i++) {
				accented = accented.replace(acentuados[i], naoAcentuados[i]);
				accented = accented.replace(Character
						.toUpperCase(acentuados[i]), Character
						.toUpperCase(naoAcentuados[i]));
			}
			return accented;
		}
	}

	private String conservatoryCityName(String name) {
		String[] arrayTitle = new String[] {
				"Conservatória do Registo Civil, Predial, Comercial, Automóveis e Serviços Notariais de",
				"Conservatória do Registo Civil, Predial, Comercial e Automóvel e Serviços Notariais",
				"Conservatória dos Registos Predial, Comercial, Automóveis e Serviços Notariais de",
				"Conservatória do Registos Civil, Predial, Comercial e de Automóveis da",
				"Conservatória dos Registos Predial, Comercial, Navios e Automóveis de",
				"Conservatória dos Registos Civil, Predial, Comercial e Automóveis de",
				"Conservatória do Registo Civil, Predial, Comercial e Automóveis de",
				"Conservatória do Registo Civil, Predial, Comercial e Automóvel de",
				"Conservatória dos Registos Predial, Comercial e de Automóveis de",
				"Conservatória do Registo Predial, Comercial, e de Automóveis de",
				"Conservatória do Registo Civil, Predial, Comercial e Notário de",
				"Conservatória Registo Civil, Predial, Comercial e Automóvel de",
				"Conservatória do Registo Predial, Comercial e de Automóveis de",
				"Conservatória dos Registos  Predial, Comercial e Automóvel  de",
				"Conservatória dos Registos Predial, Comercial e Automóveis de",
				"Conservatória do Registo Predial Comercial e de Automóveis de",
				"Conservatória dos Registos Predial, Comercial e Automóvel da",
				"Conservatória dos Registos Predial, Comercial e Automóvel de",
				"Conservatória do Registo Predial, Comercial e Automóveis de",
				"Conservatória do Registo Predial, Comercial e Automóvel de",
				"Conservatória dos Registos Civil, Predial e Comercial de",
				"Conservatória dos Registos Comercial e de Automóveis de",
				"Conservatória do Registo Civil e Predial e Cartório de",
				"Conservatória do Registo Civil, Predial e Comercial de",
				"Conservatória do Registo Civil, Predial e Comercial da",
				"Conservatória dos Registos Comercial e Automóveis de",
				"2ª Conservatória do Registo Predial e Comercial da",
				"2ª Conservatória do Registo Predial e Automóvel de",
				"Conservatória dos Registos Predial e Comercial da",
				"Conservatória dos Registos Predial e Comercial de",
				"Conservatória do Registo Predial e Comercial de",
				"Conservatória do Registo Civil e Automóveis de",
				"Conservatória do Registo Predial, Comercial de",
				"Conservatória dos Registos Civil e Predial de",
				"Conservatória do Registo Civil e Predial de",
				"Conservatória Registo Predial e Comercial",
				"Conservatória do Registo de Automóveis do",
				"2ª Conservatória dos Registos Predial de",
				"1.ª Conservatória do Registo Predial de",
				"1ª Conservatória do Registo Predial da",
				"2ª Conservatória do Registo Predial de",
				"Conservatória do Registo Automóvel de",
				"Conservatória de registo Comercial de",
				"Conservatória do Registo Comercial de",
				"Conservatória do Registo Predial de" };
		name = name.trim();
		for (int i = 0; i < arrayTitle.length; i++) {
			if (name.startsWith(arrayTitle[i])) {
				int prefixSize = arrayTitle[i].length();
				return name.substring(prefixSize, name.length()).trim();
			}
		}
		return name;
	}

	@SuppressWarnings("unused")
	private boolean nameContainsAny(String name) {
		String[] arrayTitle = new String[] {
				"Conservatória do Registo Civil, Predial, Comercial, Automóveis e Serviços Notariais de",
				"Conservatória do Registo Civil, Predial, Comercial e Automóvel e Serviços Notariais",
				"Conservatória dos Registos Predial, Comercial, Automóveis e Serviços Notariais de",
				"Conservatória do Registos Civil, Predial, Comercial e de Automóveis da",
				"Conservatória dos Registos Predial, Comercial, Navios e Automóveis de",
				"Conservatória Registo Predial, Comercial e Automóveis de Oliveira de",
				"Conservatória dos Registos Civil, Predial, Comercial e Automóveis de",
				"Conservatória do Registo Civil, Predial, Comercial e Automóveis de",
				"Conservatória do Registo Civil, Predial, Comercial e Automóvel de",
				"Conservatória dos Registos Predial, Comercial e de Automóveis de",
				"Conservatória do Registo Predial, Comercial, e de Automóveis de",
				"Conservatória do Registo Civil, Predial, Comercial e Notário de",
				"Conservatória Registo Civil, Predial, Comercial e Automóvel de",
				"Conservatória do Registo Predial, Comercial e de Automóveis de",
				"Conservatória dos Registos  Predial, Comercial e Automóvel  de",
				"Conservatória dos Registos Predial, Comercial e Automóveis de",
				"Conservatória do Registo Predial Comercial e de Automóveis de",
				"Conservatória dos Registos Predial, Comercial e Automóvel da",
				"Conservatória dos Registos Predial, Comercial e Automóvel de",
				"Conservatória do Registo Predial, Comercial e Automóveis de",
				"Conservatória do Registo Predial, Comercial e Automóvel de",
				"Conservatória dos Registos Civil, Predial e Comercial de",
				"Conservatória dos Registos Comercial e de Automóveis de",
				"Conservatória do Registo Civil e Predial e Cartório de",
				"Conservatória do Registo Civil, Predial e Comercial de",
				"Conservatória do Registo Civil, Predial e Comercial da",
				"Conservatória dos Registos Comercial e Automóveis de",
				"2ª Conservatória do Registo Predial e Comercial da",
				"2ª Conservatória do Registo Predial e Automóvel de",
				"Conservatória dos Registos Predial e Comercial da",
				"Conservatória dos Registos Predial e Comercial de",
				"Conservatória do Registo Predial e Comercial de",
				"Conservatória do Registo Civil e Automóveis de",
				"Conservatória do Registo Predial, Comercial de",
				"Conservatória dos Registos Civil e Predial de",
				"Conservatória do Registo Civil e Predial de",
				"Conservatória Registo Predial e Comercial",
				"Conservatória do Registo de Automóveis do",
				"2ª Conservatória dos Registos Predial de",
				"1.ª Conservatória do Registo Predial de",
				"1ª Conservatória do Registo Predial da",
				"2ª Conservatória do Registo Predial de",
				"Conservatória do Registo Automóvel de",
				"Conservatória de registo Comercial de",
				"Conservatória do Registo Comercial de",
				"Conservatória do Registo Predial de" };
		name = name.trim();
		for (int i = 0; i < arrayTitle.length; i++) {
			if (name.startsWith(arrayTitle[i]))
				return true;
		}
		return false;
	}

	// @Test
	public void testtttttt() {
		String[] arrayTitle = new String[] {
				"Conservatória do Registo Automóvel de",
				"Conservatória do Registo Predial, Comercial e Automóvel de",
				"Conservatória do Registo Predial, Comercial, e de Automóveis de",
				"Conservatória dos Registos Predial e Comercial de",
				"Conservatória do Registo Predial e Comercial de",
				"2ª Conservatória dos Registos Predial de",
				"Conservatória do Registo Predial, Comercial e Automóveis de",
				"1ª Conservatória do Registo Predial da",
				"Conservatória dos Registos Civil, Predial e Comercial de",
				"Conservatória do Registo Civil, Predial, Comercial e Notário de",
				"Conservatória dos Registos Civil e Predial de",
				"Conservatória dos Registos Predial, Comercial e Automóveis de",
				"Conservatória do Registo Predial de",
				"2ª Conservatória do Registo Predial e Automóvel de",
				"1.ª Conservatória do Registo Predial de",
				"2ª Conservatória do Registo Predial de",
				"Conservatória do Registo Civil, Predial, Comercial e Automóvel de",
				"Conservatória do Registo Comercial de",
				"Conservatória dos Registos Predial e Comercial da",
				"Conservatória do Registo de Automóveis do",
				"Conservatória do Registo Civil, Predial, Comercial e Automóvel e Serviços Notariais",
				"Conservatória dos Registos Civil, Predial, Comercial e Automóveis de",
				"Conservatória dos Registos Predial, Comercial, Navios e Automóveis de",
				"Conservatória do Registo Civil, Predial e Comercial da",
				"Conservatória Registo Predial, Comercial e Automóveis de Oliveira de",
				"Conservatória do Registo Civil e Predial de",
				"Conservatória do Registo Predial, Comercial de",
				"Conservatória dos Registos Predial, Comercial, Automóveis e Serviços Notariais de",
				"Conservatória do Registo Civil, Predial, Comercial, Automóveis e Serviços Notariais de",
				"Conservatória do Registo Civil, Predial, Comercial e Automóveis de",
				"Conservatória do Registo Civil, Predial e Comercial de",
				"Conservatória do Registo Predial, Comercial e de Automóveis de",
				"Conservatória do Registo Civil e Predial e Cartório de",
				"Conservatória dos Registos Comercial e de Automóveis de",
				"Conservatória do Registo Predial Comercial e de Automóveis de",
				"Conservatória de registo Comercial de",
				"Conservatória dos Registos Comercial e Automóveis de",
				"Conservatória dos Registos Predial, Comercial e Automóvel da",
				"2ª Conservatória do Registo Predial e Comercial da",
				"Conservatória dos Registos Predial, Comercial e Automóvel de",
				"Conservatória dos Registos Predial, Comercial e de Automóveis de",
				"Conservatória do Registo Civil e Automóveis de",
				"Conservatória Registo Predial e Comercial",
				"Conservatória Registo Civil, Predial, Comercial e Automóvel de",
				"Conservatória do Registos Civil, Predial, Comercial e de Automóveis da",
				"Conservatória dos Registos  Predial, Comercial e Automóvel  de" };

		String temp = "";
		for (int i = 0; i < arrayTitle.length; i++) {
			for (int j = i + 1; j < arrayTitle.length; j++) {
				if (arrayTitle[i].length() < arrayTitle[j].length()) {
					temp = arrayTitle[i];
					arrayTitle[i] = arrayTitle[j];
					arrayTitle[j] = temp;
				}
			}
		}

		for (int i = 0; i < arrayTitle.length; i++) {
			System.out.println("\"" + arrayTitle[i] + "\",");
		}
	}
	
	//@Test
	public void feriados() throws Exception {
		
		int year = 2010;
		
		for (int in = 1; in <= 91; in++) {
			
			int a = year % 19;
			int b = year / 100;
			int c = year % 100;
			int d = b / 4;
			int e = b % 4;
			int f = (b + 8) / 25;
			int g = (b - f + 1) / 3;
			int h = (19 * a + b - d - g + 15) % 30;
			int i = c / 4;
			int k = c % 4;
			int l = (32 + 2 * e + 2 * i - h - k) % 7;
			int m = (a + 11 * h + 22 * l) / 451;
			int p = (h + l - 7 * m + 114) / 31;
			int q = (h + l - 7 * m + 114) % 31;
			
			Calendar pascoa = Calendar.getInstance();
			pascoa.set(year, p - 1, q + 1, 0, 0, 0);
			SimpleDateFormat formater = new SimpleDateFormat("dd-MM-yyyy");
			
			//Ano novo
			System.out.println("01-01-"+year);
			
			//Carnaval	
			Calendar carnaval = Calendar.getInstance();
			carnaval.set(Calendar.YEAR, year);
			carnaval.setTime(pascoa.getTime());
			carnaval.add(Calendar.DATE, - 47);
			System.out.println(formater.format(carnaval.getTime()));
			
			//Dia da Liberdade
			System.out.println("25-04-"+year);
			
			//Sexta-feira Santa		
			Calendar sextaSanta = Calendar.getInstance();
			sextaSanta.set(Calendar.YEAR, year);
			sextaSanta.setTime(pascoa.getTime());
			sextaSanta.add(Calendar.DATE, - 2);
			System.out.println(formater.format(sextaSanta.getTime()));
			
			//Páscoa
			System.out.println(formater.format(pascoa.getTime()));
			
			//Dia do Trabalhador
			System.out.println("01-05-"+year);
			
			//Corpo de Deus
			Calendar corpoDeus = Calendar.getInstance();
			corpoDeus.set(Calendar.YEAR, year);
			corpoDeus.setTime(pascoa.getTime());
			corpoDeus.add(Calendar.DATE, 60);
			System.out.println(formater.format(corpoDeus.getTime()));
			
			//Dia de Portugal
			System.out.println("10-06-"+year);
			
			//Assunção de Maria
			System.out.println("15-08-"+year);
			
			//Implantação da República
			System.out.println("05-10-"+year);
			
			//Todos os Santos
			System.out.println("01-11-"+year);
			
			//Restauração da Independência
			System.out.println("01-12-"+year);
			
			//Imaculada Conceição
			System.out.println("08-12-"+year);
			
			//Natal
			System.out.println("25-12-"+year);
			
			year++;
		}				
	}
}
