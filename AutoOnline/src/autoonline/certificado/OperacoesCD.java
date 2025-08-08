package autoonline.certificado;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.NoSuchProviderException;
import java.security.Security;
import java.security.cert.*;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Properties;
import java.util.StringTokenizer;

import novabase.itij.autoonline.bean.NifUser;
import novabase.itij.autoonline.business.CrlCache;
import novabase.itij.autoonline.data.VoCertificados;
import novabase.itij.autoonline.Utils;

import org.apache.cayenne.DataObjectUtils;
import org.apache.cayenne.access.DataContext;
import org.apache.cayenne.exp.Expression;
import org.apache.cayenne.exp.ExpressionFactory;
import org.apache.cayenne.query.SelectQuery;
import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.Level;
import org.apache.log4j.Logger;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.DERObject;
import org.bouncycastle.asn1.DERObjectIdentifier;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERPrintableString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERSet;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

import java.security.cert.X509Certificate;
import application.properties.AppProperties;
import autoonline.exception.AutoOnlineException;
import autoonline.validacoesexternas.OperacoesExt;
import java.util.Enumeration;
import java.util.List;

import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URLConnection;
import java.net.URL;
import java.net.Proxy.Type;
import java.rmi.RemoteException;
import novabase.itij.autoonline.CreateAuditoria;
import novabase.itij.autoonline.business.BusinessCertificados;
import novabase.itij.autoonline.ws.WsServiceFactory;
import org.apache.axis2.AxisFault;
import pt.mj.igfej.schemas.services.pr.utilizador.WsSrvPRUtilizadorStub;

public class OperacoesCD {
	
	private static Logger logger = Logger.getLogger(OperacoesCD.class);

	private Connection con = null;
	private String sqlDebug="";
	private String certif="";
	AppProperties app = new AppProperties();
	private static Properties appProperties = new Properties();
	
	public final String OID_CRLS = "2.5.29.31";
	
	public final String OID_DELTA_CRLS = "2.5.29.46";

	public OperacoesCD() {
		Security.addProvider(new BouncyCastleProvider());
		appProperties = app.getProperties();
		sqlDebug=appProperties.getProperty("AO_DEBUG_SQL");
		certif=appProperties.getProperty("AO_CERTIFICADO");
	}
	
	/***
 	 * Recupero los puntos de distribuci√≥n
 	 * 
 	 * @param certificadoX509
 	 * @return
 	 */
 	private List<String> getCrlsDistributionPointUrl(X509Certificate certificadoX509) throws CertificateParsingException {
 		try {
 			logger.info("Distribuition Points of CRL from certificate: " + certificadoX509.getSubjectDN());
 			// recupero la extensi√≥n OID 2.5.29.31 ( id-ce-cRLDistributionPoinds
 			// segun el RFC 3280 secci√≥n 4.2.1.14)
 
 			byte[] val1 = certificadoX509.getExtensionValue(OID_CRLS);
 			if (val1 == null) {
 				if (certificadoX509.getSubjectDN().getName().equals(certificadoX509.getIssuerDN().getName())) {
 					logger.info("Certificate is a Root Certificate: " + certificadoX509.getSubjectDN().getName());
 				} else {
 					logger.info("Certificate does not have Distribution Points: " + certificadoX509.getSubjectDN().getName());
 				}
 				return Collections.emptyList();
 			} else {
 				ASN1InputStream oAsnInStream = new ASN1InputStream(new ByteArrayInputStream(val1));
 				DERObject derObj = oAsnInStream.readObject();
 				DEROctetString dos = (DEROctetString) derObj;
 				byte[] val2 = dos.getOctets();
 				ASN1InputStream oAsnInStream2 = new ASN1InputStream(new ByteArrayInputStream(val2));
 				DERObject derObj2 = oAsnInStream2.readObject();
 				// Map<String,String> propiedades= new HashMap<String,String>();
 				List<String> urls = getDERValue(derObj2);
 				return urls;
 				/*
 				 * CertificadoHelper.getCurrentInstance().readPropiedadesOid(OID_CRLS,derObj2,propiedades);
 				 * if(log.isDebugEnabled())log.debug("Informaci√≥n sobre CRls del
 				 * certificado que ha sido recuperada: "+propiedades); // por
 				 * simplificar, aunque el certificado informe de varias crls que
 				 * utilizar. Solo trabajamos con la primera List listaCrls=new
 				 * ArrayList(1); listaCrls.add(propiedades.get(OID_CRLS));
 				 * return listaCrls;//listaCrls.addAll(getDERValue(derObj2))
 				 */}
 		} catch (Exception e) {
 			logger.error(e.getMessage(), e);
 			throw new CertificateParsingException(e.toString());
 		}
 	}
 	
 	/***
 	 * Parsea el objeto y devuelve un listado con las urls de punto de
 	 * distribuci√≥n de las CRLs
 	 * 
 	 * @param derObj
 	 * @return
 	 */
 	@SuppressWarnings("unchecked")
	private List<String> getDERValue(DERObject derObj) {
 		if (derObj instanceof DERSequence) {
 			List<String> list = new LinkedList<String>();
 			DERSequence seq = (DERSequence) derObj;
 			Enumeration<DERObject> enumeracion = seq.getObjects();
 			while (enumeracion.hasMoreElements()) {
 				DERObject nestedObj = enumeracion.nextElement();
 				List<String> appo = getDERValue(nestedObj);
 				if (appo != null) {
 					list.addAll(appo);
 				}
 			}
 			return list;
 		} else if (derObj instanceof DERTaggedObject) {
 			DERTaggedObject derTag = (DERTaggedObject) derObj;
 			if ((derTag.isExplicit() && !derTag.isEmpty()) || derTag.getObject() instanceof DERSequence) {
 				DERObject nestedObj = derTag.getObject();
 				List<String> ret = getDERValue(nestedObj);
 				return ret;
 			} else {
 				DEROctetString derOct = (DEROctetString) derTag.getObject();
 				String val = new String(derOct.getOctets());
 				List<String> ret = new LinkedList<String>();
 				ret.add(val);
 				return ret;
 			}
 		} else if (derObj instanceof DERSet) {
 			Enumeration<DERObject> enumSet = ((DERSet) derObj).getObjects();
 			List<String> list = new LinkedList<String>();
 			while (enumSet.hasMoreElements()) {
 				DERObject nestedObj = enumSet.nextElement();
 				List<String> appo = getDERValue(nestedObj);
 				if (appo != null) {
 					list.addAll(appo);
 				}
 			}
 			return list;
 		} else if (derObj instanceof DERObjectIdentifier) {
 			DERObjectIdentifier derId = (DERObjectIdentifier) derObj;
 			List<String> list = new LinkedList<String>();
 			list.add(derId.getId());
 			return list;
 		} else if (derObj instanceof DERPrintableString) {
 			// hemos localizado un par id-valor
 			String valor = ((DERPrintableString) derObj).getString();
 			List<String> list = new LinkedList<String>();
 			list.add(valor);
 			return list;
 		} else {
 			logger.error("ASN1 data type is not a know type : " + derObj);
 		}
 		return null;
 	}

 	/***
 	 * Recupera todas las crls que tiene publicadas dentro del cerficicado.
 	 * <p>
 	 * Si el certificado es ancert el metodo obtiene las urls desde las que
 	 * descargarse las crls y se las descarga.
 	 * <p>
 	 * Si el certificado es FNMT recupera la ruta dentro del ldap desde la que
 	 * descargarse las crls.
 	 * <p>
 	 * Si el certificado es de Viavansi se conecta a las crls y se las descarga.
 	 * TODO: En el futuro cachear las crls.
 	 * 
 	 * @param certificadoX509
 	 * @return
 	 * @throws CRLException
 	 * @throws NoSuchProviderException
 	 * @throws CertificateException
 	 */
 	public List<X509CRL> getCRLs(X509Certificate certificadoX509) throws CRLException, CertificateException, NoSuchProviderException {
 
 		// Intentamos recuperar las crls del certificado desde la cache, para
 		// minimizar los acccesos.
 		List<X509CRL> listCrlFromCache = CrlCache.getInstance().getCrlsFrom(certificadoX509);
 		if (listCrlFromCache == null) {
 			// Es necesaria la recuperaci√≥n de las CRLs
 			List<X509CRL> listCRLs;
 			
			// Es un certificado de ANCERT o de VIAVANSI con el punto de
			// distribuci√≥n correctamente indicado.
			listCRLs = getCrlsDistributionPoint(certificadoX509);
 			
			if(listCRLs.size() > 0) {
 			// A√±adimos a Cache
				CrlCache.getInstance().addToCache(certificadoX509, listCRLs);
			}
			
 			return listCRLs;
 		} else {
 			logger.info("Distribuition Points of CRL from certificate: " + certificadoX509.getSubjectDN());
 			logger.info("CRL Certificate exist and is valid in cache.");
 			return listCrlFromCache;
 		}
 	}
 
 	/***
 	 * Retorna el listado de CRLs para los certificados que tienen informaci√≥n
 	 * correcta sobre sus puntos de distrubici√≥n. 1.- Recupera las urls de los
 	 * puntos de distribuci√≥n de crls. 2.- Se descarga todas las crls.
 	 * 
 	 * @param certificadoX509
 	 * @return
 	 * @throws NoSuchProviderException
 	 * @throws CertificateException
 	 */
 	private List<X509CRL> getCrlsDistributionPoint(X509Certificate certificadoX509) throws CertificateException, NoSuchProviderException {
 		final CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");//, BouncyCastleProvider.PROVIDER_NAME);
                List<String> urls = null;
 		// recuperos los puntos de distribuci√≥n definidos del certificado.
 		urls = getCrlsDistributionPointUrl(certificadoX509);               
 		List<X509CRL> crls = new LinkedList<X509CRL>();
 		if (urls != null) {
 			// itero sobre las urls para ir obteniendo los listados
 			for (String hostURL : urls) {
 				logger.info("url ->" + hostURL);
 				try {
 					if (hostURL == null) {
 						logger.info("URL for CRL in incorrect.");
 
 					}else if (!hostURL.startsWith("http:") && !hostURL.startsWith("https:")) {
 						logger.info("URL for CRL in incorrect. "+hostURL);
 					} else {
                                            
                                                hostURL = hostURL.replace("www.multicert.com", "crl.multicert.com");
                                            
 						InputStream ioCrl = getIoCrlFromUrl(hostURL);

 						// leo el io para generar un fichero de crl
 						X509CRL crl = (X509CRL) certificateFactory.generateCRL(ioCrl); 						
 						
 						if (crl != null) {
 							crls.add(crl);
 							// log.debug("CRLer -->" + crl.get());
 							logger.info("Effective	From -->" + crl.getThisUpdate());
 							logger.info("Nextate    -->" + crl.getNextUpdate());
 						} else {
 							if(hostURL.startsWith("http:")) {
 								
 								logger.error("Going to try https for " + hostURL);
 								
 								hostURL = hostURL.replaceFirst("http:", "https:");
 								ioCrl = getIoCrlFromUrl(hostURL);

 		 						// leo el io para generar un fichero de crl
 		 						crl = (X509CRL) certificateFactory.generateCRL(ioCrl);
 		 						if (crl != null) {
 		 							crls.add(crl);
 		 							// log.debug("CRLer -->" + crl.get());
 		 							logger.info("Effective	From -->" + crl.getThisUpdate());
 		 							logger.info("Nextate    -->" + crl.getNextUpdate());
 		 						} else {
 		 							logger.error("Could not get CRL from host " + hostURL);
 		 						}
 							} else {
 								logger.error("Could not get CRL from host " + hostURL);
 							}
 						}
 						try {
 							ioCrl.close();
 						} catch (Exception e) {
 						    // No se ha podido cerrar la conexi√≥n con la crl, sin importancia.
 						}// no importa si no podemos cerrar la conexi√≥n(
 						// significa que ya esta cerrada)
 					}
 				} catch (CRLException e) {
 					logger.error("Could not connect to CRL host o CRL is not available." + e.getMessage(), e);
 				} catch (Exception e) {
 					logger.error("Could not connect to CRL host o CRL is not available." + e.getMessage(), e);
 				}
 			}
 		}
 		return crls;
 	}
 	
 	/***
 	 * Se conecta a la url indicada y se descarga las crls. No se esta usando
 	 * 
 	 * @param hostURL
 	 * @return
 	 * @throws CRLException
 	 *             No se ha podido recuperar el listado
 	 */
 	public InputStream getIoCrlFromUrl(String hostURL) throws CRLException {
 		
 		URL url;
 		try {
 			url = new URL(hostURL);
 			URLConnection conn = null;
 			
 			if(!("").equals(appProperties.getProperty("AO_PROXY_HOST"))){
				Proxy proxy = new Proxy(Type.HTTP, new InetSocketAddress(appProperties.getProperty("AO_PROXY_HOST"),  Integer.parseInt(appProperties.getProperty("AO_PROXY_PORT"))));
				conn = (URLConnection) url.openConnection(proxy);
 			} else {
 				conn = (URLConnection) url.openConnection();
			}
 			
 			conn.setReadTimeout(10000);
 			return conn.getInputStream();
 		} catch (MalformedURLException e) {
 			throw new CRLException("URL  host: " + hostURL + " is not valid", e);
 		} catch (IOException e) {
 			throw new CRLException("Could not connect to host: " + hostURL + " to get CRLs", e);
 		}
 
 	}
	
	private String validate(X509Certificate certificate) {
				
		try {
			CertificateFactory certFactory = CertificateFactory.getInstance("X.509");
			
			KeyStore ks = KeyStore.getInstance("JKS");
		    // load the contents of the KeyStore
		    ks.load(new FileInputStream(appProperties.getProperty("AO_KEYSTORE")), (appProperties.getProperty("AO_KEYSTORE_PASS")).toCharArray());
						
			List<X509Certificate> list = new ArrayList<X509Certificate>();
			list.add(certificate);
	
			CertPathValidator validator = CertPathValidator.getInstance("PKIX");
		    CertPath certPath = certFactory.generateCertPath(list);
			PKIXParameters parameters = new PKIXParameters(ks);
/*
			if(checkCRLFlag.equals("Y")){
				parameters.setRevocationEnabled(true);
			}else{
				parameters.setRevocationEnabled(false);
			}
*/			
			parameters.setRevocationEnabled(false);
			
				
				
			validator.validate(certPath, parameters);

			List<X509CRL> crls = getCRLs(certificate);
			
			if(crls.size() == 0) {
				logger.error("Could not get CRL for certificate.");
				return "N";
			}
			
			for (Iterator<X509CRL> iterator = crls.iterator(); iterator.hasNext();) {
				X509CRL x509crl = (X509CRL) iterator.next();
				
				if(x509crl.isRevoked(certificate)) {
					
					logger.error(x509crl.getRevokedCertificate(certificate));
					return "R";
				}
			}
			
			return "A";
			
		} catch (Exception e) {
			logger.error("[validate] "+e.getMessage());
			return "I";
		} /*catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
			return "I";
		} catch (InvalidAlgorit
 				hmParameterException e) {
			e.printStackTrace();
			return "I";
		} catch (KeyStoreException e) {
			e.printStackTrace();
			return "I";
		} catch (FileNotFoundException e) {
			e.printStackTrace();
			return "I";
		} catch (IOException e) {
			e.printStackTrace();
			return "I";
		} catch (CertPathBuilderException e) {
			e.printStackTrace();
		} catch (CertPathValidatorException e) {
			e.printStackTrace();
			return "I";			
		}	*/
	}
	
	public Certificado validateCD(X509Certificate cert) throws AutoOnlineException{
		
//		logger.error("Cache Size: " + CrlCache.getInstance().getCacheSize());
		
		int i=0;
		int j=0;
		int c=0;
		String subjectDN[];
		String subjectDNElement[];
		String aux="";
		String numDocumento="";
		String nome="";
		String nomeEmpresa="";
		String email="";
		String morada="";
		String cPostal="";
		String cPostal4="";
		String cPostal3="";
		String localidade="";
		String nif="";
		Certificado certificado = new Certificado();
		boolean inicio=false;

		certificado.setEstado(validate(cert));
		
		
		if(certificado.getEstado().equalsIgnoreCase("R")){
			try{
				
			
				certificado.setSubjectDN(cert.getSubjectX500Principal().toString().replaceAll("\"", ""));
				
				String[] tt = certificado.getSubjectDN().split(",");
		
				List<String> ttt = new ArrayList<String>();
				
				for (int k = 0; k < tt.length; k++) {
					
					if(tt[k].indexOf("=") > -1) {
						ttt.add(tt[k]);
					} else {
						ttt.set(ttt.size() - 1, ttt.get(ttt.size() - 1) + "," + tt[k]);
					}
				}
				
				subjectDN = ttt.toArray(new String[ttt.size()]);
	
				
				if(certificado.getSubjectDN().toUpperCase().indexOf("O=CART√O DE CIDAD√O") > 0 ||
						certificado.getSubjectDN().toUpperCase().indexOf("O=CART√O DO CIDAD√O") > 0){
					certificado.setTipo("C");
					logger.error("[validateCD] DeltaCRL=" + certificado.getSubjectDN());
				}
				
			}catch(Exception e){
				logger.error("[validateCD] certificadoRevogado=" + certificado.getSubjectDN(), e);
				throw new AutoOnlineException(e.getMessage());
			}
		}
		
		
		if(certificado.getEstado().equals("A")) {
			try{
				certificado.setSerialNumber(cert.getSerialNumber().toString());
				certificado.setSubjectDN(cert.getSubjectX500Principal().toString().replaceAll("\"", ""));
		
				String[] tt = certificado.getSubjectDN().split(",");
		
				List<String> ttt = new ArrayList<String>();
				
				for (int k = 0; k < tt.length; k++) {
					
					if(tt[k].indexOf("=") > -1) {
						ttt.add(tt[k]);
					} else {
						ttt.set(ttt.size() - 1, ttt.get(ttt.size() - 1) + "," + tt[k]);
					}
				}
				
				subjectDN = ttt.toArray(new String[ttt.size()]);
	
				if(sqlDebug.equals("Y")){
					logger.debug("SUBJECT DN: "+certificado.getSubjectDN());
				}
				
				if(certificado.getSubjectDN().toUpperCase().indexOf("OU=CERTIPOR - RA")>0){
					
					certificado.setTipo("R");
					certificado.setEstado("A");
					for(i=0;i<subjectDN.length;i++){
						subjectDNElement=subjectDN[i].split("=");
						if(subjectDNElement[0].trim().equalsIgnoreCase("CN")){
							nome = subjectDNElement[1];
						}else if(subjectDNElement[0].trim().equalsIgnoreCase("OU")){
							c+=1;
							if(c==3){			
								j = 0;
								aux = subjectDNElement[1];
								int tmp = aux.lastIndexOf("_");
								nomeEmpresa=aux.substring(0,tmp);
								numDocumento=aux.substring(tmp + 1).trim();
								
								// Validate Num Doc							
								if(!isNumDocValid(numDocumento, 0)) {
									certificado.setEstado("I");
								}
								
							}
							if(c==2){
								j = 0;
								aux = subjectDNElement[1];
								
								StringTokenizer st = new StringTokenizer(aux, "_");
								morada = st.nextToken();
								cPostal = st.nextToken();
								nif = st.nextToken().trim();
										
											
								try {
									cPostal4 = cPostal.substring(0, 4);
									cPostal3 = cPostal.substring(5, 8);
									localidade = cPostal.substring(9);
								} catch (StringIndexOutOfBoundsException e) {
									logger.error(certificado.getSerialNumber()+" : CÛdigo Postal n„o tem formato v·lido : "	+ cPostal);
									throw new AutoOnlineException("O formato do CÛdigo Postal do Certificado Digital È inv·lido");
								}	
							}
						}
					}
				}else if( (certificado.getSubjectDN().toUpperCase().indexOf("O=ANECRA - Ass. Nacional Empresas ComÈrcio e ReparaÁ„o".toUpperCase())>0 
						|| certificado.getSubjectDN().toUpperCase().indexOf("O=ARAC - Ass. dos Industriais de Aluguer de AutomÛveis sem Condutor".toUpperCase()) > 0 )
						&& (cert.getIssuerDN().toString().toUpperCase()).equals("CN=AuthentityCA, L=LISBOA, ST=LISBOA, O=AUTHENTITY, C=PT".toUpperCase())){
					
					certificado.setTipo("R");
					certificado.setEstado("A");
					for(i=0;i<subjectDN.length;i++){
						subjectDNElement=subjectDN[i].split("=");
						if(subjectDNElement[0].trim().equalsIgnoreCase("CN")){
							nome = subjectDNElement[1];
						}else if(subjectDNElement[0].trim().equalsIgnoreCase("OU")){
							c+=1;
							if(c==3){
								nomeEmpresa = subjectDNElement[1];
							}
							if(c==2){
								nif = subjectDNElement[1].substring(3).trim();
							}							
						}else if(subjectDNElement[0].trim().equalsIgnoreCase("SERIALNUMBER")){
							if(subjectDNElement[1].equals("")){
								certificado.setEstado("I");
								break;
							}
							numDocumento = subjectDNElement[1].trim();
							
							// Validate Num Doc							
							if(!isNumDocValid(numDocumento, 1)) {
								certificado.setEstado("I");
							}
							
						}else if(subjectDNElement[0].trim().equalsIgnoreCase("STREET")){
							morada = subjectDNElement[1];
						}else if(subjectDNElement[0].trim().equalsIgnoreCase("L")){
							j = 0;
							aux = subjectDNElement[1];
							
							StringTokenizer st = new StringTokenizer(aux, "_");
							cPostal = st.nextToken();
							String tempLocalidade=st.nextToken();
							localidade = tempLocalidade;
							cPostal4 = cPostal.substring(0, 4);
							cPostal3 = cPostal.substring(5, 8);
						}
					}
					
					if(!cert.getSubjectAlternativeNames().isEmpty()){
						String alt=cert.getSubjectAlternativeNames().toString();
							
						alt=alt.replace("[[", "").replace("]]", "");
						String altarray[]=alt.split(",");
						if(altarray[0].equals("1"))
							email=altarray[1];
						
					}
				}
				else if(certificado.getSubjectDN().toUpperCase().indexOf("O=CAMARA DOS SOLICITADORES")>0){
					certificado.setTipo("S");
					certificado.setEstado("A");
					for(i=0;i<subjectDN.length;i++){
						subjectDNElement=subjectDN[i].split("=");
						if(subjectDNElement[0].trim().equalsIgnoreCase("CN")){
							aux = subjectDNElement[1];
							j=0;
							while(!aux.substring(j, j+1).equals("-"))
								j+=1;
							numDocumento+=aux.substring(0, j);
							while(aux.substring(j, j+1).equals("-"))
								j+=1;
							nome=aux.substring(j);
						}else if(subjectDNElement[0].trim().equalsIgnoreCase("EMAILADDRESS")){
							email=subjectDNElement[1];
						}
					}
                                }else if(certificado.getSubjectDN().toUpperCase().indexOf("OU=ORDEM DOS ADVOGADOS - RA")>0){
					certificado.setTipo("A");
					certificado.setEstado("A");
					for(i=0;i<subjectDN.length;i++){
						subjectDNElement=subjectDN[i].split("=");
						if(subjectDNElement[0].trim().equals("OU")){
							c+=1;
							if(c==2){
								j = 0;
								aux = subjectDNElement[1];
								while(j<(aux.length()-1) && !aux.substring(j, j+1).equals("-")) j+=1;
								if (j>aux.length()) j= aux.length();
								//while(!aux.substring(j, j+1).equals("-")) 
								//  j+=1;
								////nome+=aux.substring(0, j);
								//while(!aux.substring(j, j+1).equals(" "))
								//  j+=1;
								while(j<(aux.length()-1) && !aux.substring(j, j+1).equals(" ")) j+=1;
								if (j>aux.length()) j= aux.length();
								numDocumento=aux.substring(j);
							}
						}else if(subjectDNElement[0].trim().equals("CN")){
							//j = 0;
							aux = subjectDNElement[1];
							//while(!aux.substring(j, j+1).equals("-"))
							//	j+=1;
							//if (j>aux.length()) j= aux.length();
							j= aux.indexOf("-"); //while(j<(aux.length()-1) && !aux.substring(j, j+1).equals("-")) j+=1;
							nome+=j<0?aux:aux.substring(0, j);
						}
					}                                     
                                        
					if(cert.getSubjectAlternativeNames() != null && !cert.getSubjectAlternativeNames().isEmpty()){
						String alt=cert.getSubjectAlternativeNames().toString();
	
						if(sqlDebug.equals("Y"))
							logger.debug("ALTERNATIVA NAME: "+alt);
						
						alt=alt.replace("[[", "").replace("]]", "");
						String altarray[]=alt.split(",");
						if(altarray[0].equals("1"))
							email=altarray[1];
						
					}
				
				}else if(certificado.getSubjectDN().toUpperCase().indexOf("T=NOTARIO")>0 && certificado.getSubjectDN().toUpperCase().indexOf("O=ORDEM DOS NOT¡RIOS")>0){
					certificado.setTipo("N");
					certificado.setEstado("A");
					for(i=0;i<subjectDN.length;i++){
						subjectDNElement=subjectDN[i].split("=");
			
						if(subjectDNElement[0].trim().equalsIgnoreCase("GIVENNAME"))
							nome=subjectDNElement[1]+" "+nome;
						else if(subjectDNElement[0].trim().equalsIgnoreCase("SURNAME"))
							nome=nome+" "+subjectDNElement[1];
						else if(subjectDNElement[0].trim().equalsIgnoreCase("SERIALNUMBER"))
							numDocumento=subjectDNElement[1].substring(3);
					}
					
					if(cert.getSubjectAlternativeNames() != null && !cert.getSubjectAlternativeNames().isEmpty()){
						String alt=cert.getSubjectAlternativeNames().toString();
	
						if(sqlDebug.equals("Y")){
							logger.debug("ALTERNATIVA NAME: "+alt);
						}
						
						alt=alt.replace("[[", "").replace("]]", "");
						String altarray[]=alt.split(",");
						if(altarray[0].equals("1"))
							email=altarray[1];
						
					}	
					
				}else if(certificado.getSubjectDN().toUpperCase().indexOf("O=CART√O DE CIDAD√O")>0 ||
						certificado.getSubjectDN().toUpperCase().indexOf("O=CART√O DO CIDAD√O")>0){
					certificado.setTipo("C");
					certificado.setEstado("A");
					for(i=0;i<subjectDN.length;i++){
						subjectDNElement=subjectDN[i].split("=");
						if(subjectDNElement[0].trim().equalsIgnoreCase("GIVENNAME"))
							nome=subjectDNElement[1]+" "+nome;
						else if(subjectDNElement[0].trim().equalsIgnoreCase("SURNAME"))
							nome=nome+" "+subjectDNElement[1];
						else if(subjectDNElement[0].trim().equalsIgnoreCase("SERIALNUMBER"))
							numDocumento=subjectDNElement[1].substring(2);
					}
					String bi = (numDocumento.trim()).toUpperCase();
                                        
                                        certificado.setDocumentoUtilizadorRaw(bi);

					if (bi.length() == 9){
						numDocumento = Utils.removeFirstZeros(bi.substring(0, 8));
					} else {
						numDocumento = Utils.removeFirstZeros(bi);
					}                                  
                                        
                                        }else if((cert.getIssuerDN().toString().toUpperCase()).indexOf("O=MULTICERT - ServiÁos de CertificaÁ„o ElectrÛnica S.A".toUpperCase())>0 &&
						certificado.getSubjectDN().toUpperCase().indexOf("SERIALNUMBER".toUpperCase())>0){
					
					certificado.setTipo("R");
					certificado.setEstado("A");
					//validar serialnumber e AX
										
					for(i=0;i<subjectDN.length;i++){
						subjectDNElement=subjectDN[i].split("=");
						if(subjectDNElement[0].trim().equalsIgnoreCase("CN")){
							nome = subjectDNElement[1];
						}else if(subjectDNElement[0].trim().equalsIgnoreCase("SERIALNUMBER")){
							numDocumento=subjectDNElement[1];
							// Validate Num Doc							
							if(!isNumDocValid(numDocumento, 0)) {
								certificado.setEstado("I");
							}
						}else if(subjectDNElement[0].trim().equalsIgnoreCase("OU") || subjectDNElement[0].trim().equalsIgnoreCase("O")){
							c+=1;
							if(c==3){			
								j = 0;
								//aux = subjectDNElement[1];
								//int tmp = aux.lastIndexOf("_");
								//nomeEmpresa=aux.substring(0,tmp);
								//numDocumento=aux.substring(tmp + 1).trim();
								nomeEmpresa=subjectDNElement[1];				
							}
							if(c==2){
								j = 0;
								aux = subjectDNElement[1];
								
                                                                final StringTokenizer st = new StringTokenizer(aux, "_");
                                                                
                                                                if (st.countTokens() == 3) {
                                                                    morada = st.nextToken();
                                                                    cPostal = st.nextToken();
                                                                    nif = st.nextToken().trim();

                                                                    try {
                                                                        cPostal4 = cPostal.substring(0, 4);
                                                                        cPostal3 = cPostal.substring(5, 8);
                                                                        localidade = cPostal.substring(9);
                                                                    } catch (StringIndexOutOfBoundsException e) {
                                                                        logger.error(certificado.getSerialNumber() + " : CÛdigo Postal n„o tem formato v·lido : " + cPostal);
                                                                        throw new AutoOnlineException("O formato do CÛdigo Postal do Certificado Digital È inv·lido");
                                                                    }
                                                                }
                                                                
							}
						}
					}
				
				}
		
				certificado.setNomeUtilizador(nome.trim().replace("  ", " "));
				certificado.setNomeEmpresa(nomeEmpresa.trim());
				certificado.setEmailUtilizador(email.trim());
				certificado.setDocumentoUtilizador((numDocumento.trim()).toUpperCase());
				certificado.setMorada(morada.trim());
				certificado.setCodigoPostal4(cPostal4.trim());
				certificado.setCodigoPostal3(cPostal3.trim());
				certificado.setLocalidade(localidade.trim());
				certificado.setNif(nif.trim());
				
				if (certificado.getDocumentoUtilizador().equals(""))
					certificado.setEstado("I");
				
				if(certificado.getTipo().equals(""))
					certificado.setTipo("x");
				else{
					if(certificado.getTipo().equals("A") && certificado.getEstado().equals("A")){
						OperacoesExt opExt = new OperacoesExt();
						if(!opExt.validaCedulaProfissional(certificado.getDocumentoUtilizador()))
							certificado.setEstado("I");
					}					
				}				
				
				if(certif.equals("I"))
					inicio = true;
				insereCertificado(certificado, inicio);		
				
			}catch(Exception e){
				logger.error("[validateCD] certificado="+certificado.getSubjectDN(), e);
				throw new AutoOnlineException(e.getMessage());
			}
		}else{

			logger.error("[validateCD] ExcepÁ„o:"+certificado.getEstado()+" validaÁ„o do certificado:"+cert.getSubjectX500Principal());
			
		}
		return certificado;
	}
	
	/**
	 * 
	 * @param numDoc
	 * @param ca - 0 -> Multicert; 1 -> Prologica
	 * @return
	 */
	public static boolean isNumDocValid(String numDoc, int ca) {
		
		boolean certificadoValido = false;
		StringTokenizer tok = null;
		
		switch (ca)
		{
		case 0:
			
			if(numDoc.length() != 10) {
				return false;
			}
			
			tok = new StringTokenizer(appProperties.getProperty("AO_CERTIFICADOS_REVENDEDORES_CERTIPOR"), ",");
			while (tok.hasMoreElements())
			{
				if(numDoc.startsWith(tok.nextToken()))
				{
					certificadoValido = true;
				}
			}
			if (!certificadoValido)
			{
				return false;
			}
			
			try {
				Integer.parseInt(numDoc.substring(2, 7));
				Integer.parseInt(numDoc.substring(8));
			} catch(NumberFormatException ex) {
				return false;
			}
			
			if(!numDoc.substring(7, 8).equals("A") && !numDoc.substring(7, 8).equals("N")) {
				return false;
			}
			
			break;
		case 1:
			
			if(numDoc.length() != 15) {
				return false;
			}
			
			tok = new StringTokenizer(appProperties.getProperty("AO_CERTIFICADOS_REVENDEDORES_PROLOGICA"), ",");
			while (tok.hasMoreElements())
			{
				if(numDoc.startsWith(tok.nextToken()))
				{
					certificadoValido = true;
				}
			}
			if (!certificadoValido)
			{
				return false;
			}
			
			break;
		default:
			break;
		}
		
		return true;
	}

	@SuppressWarnings("unchecked")
	public Certificado insereCertificado(Certificado certificado, boolean insere) throws AutoOnlineException {
		
		DataContext ctx = DataContext.getThreadDataContext();
		
		try {
			
			
			Expression exp = ExpressionFactory.matchExp(VoCertificados.NUM_DOCUMENTO_PROPERTY, certificado.getDocumentoUtilizador());
			exp = exp.andExp(ExpressionFactory.matchExp(VoCertificados.TIPO_PROPERTY, certificado.getTipo()));
			
			SelectQuery query = new SelectQuery(VoCertificados.class, exp);
			List<VoCertificados> list = ctx.performQuery(query);
			
			if(list == null || list.size() == 0) {
				// insert
				if(insere) {
					
					VoCertificados cert = (VoCertificados) ctx.newObject(VoCertificados.class);
					cert.setNumSerie(certificado.getSerialNumber());
					cert.setNome(certificado.getNomeUtilizador());
					cert.setMorada(certificado.getMorada());
					cert.setCodigoPostal4(certificado.getCodigoPostal4());
					cert.setCodigoPostal3(certificado.getCodigoPostal3());
					cert.setLocalidade(certificado.getLocalidade());
					cert.setEmail(certificado.getEmailUtilizador());
					cert.setEstado(certificado.getEstado());
					cert.setNumDocumento(certificado.getDocumentoUtilizador());
					cert.setTipo(certificado.getTipo());
					cert.setCriadoEm(new Date());
					cert.setCriadoPor("_LOGIN_");
					cert.setAlteradoEm(new Date());
					cert.setAlteradoPor("_LOGIN_");
					
					ctx.commitChanges();
					
					certificado.setDbID("" + DataObjectUtils.intPKForObject(cert));
				}
				
			} else {
				// update				
				VoCertificados cert = list.get(0);
				
				certificado.setDbID("" + DataObjectUtils.intPKForObject(cert));
				
				cert.setNumSerie(certificado.getSerialNumber());
				cert.setNome(certificado.getNomeUtilizador());
				cert.setMorada(certificado.getMorada());
				cert.setCodigoPostal4(certificado.getCodigoPostal4());
				cert.setCodigoPostal3(certificado.getCodigoPostal3());
				cert.setLocalidade(certificado.getLocalidade());
				cert.setEmail(certificado.getEmailUtilizador());
				cert.setEstado(certificado.getEstado());
				cert.setAlteradoEm(new Date());
				cert.setAlteradoPor("_LOGIN_");
				
				ctx.commitChanges();
			}
			
			return certificado;
		
		}catch(Exception e){
			ctx.rollbackChanges();
			logger.error("[insereCertificado] certNumDoc="+certificado.getDocumentoUtilizador()+" "+e, e.getCause());
			throw new AutoOnlineException(e.getMessage());
		}
		
	}
	
	@SuppressWarnings("unchecked")
	public NifUser insereNif(NifUser nifUser, boolean insere) throws AutoOnlineException {
		
		try {
			DataContext ctx = DataContext.getThreadDataContext();
			
			Expression exp = ExpressionFactory.matchExp(VoCertificados.NUM_DOCUMENTO_PROPERTY, nifUser.getNif());
			exp = exp.andExp(ExpressionFactory.matchExp(VoCertificados.TIPO_PROPERTY, nifUser.getTipo()));
			
			SelectQuery query = new SelectQuery(VoCertificados.class, exp);
			List<VoCertificados> list = ctx.performQuery(query);
			
			if(list == null || list.size() == 0) {
				// insert
				if(insere) {
					
					VoCertificados cert = (VoCertificados)ctx.newObject(VoCertificados.class);
					cert.setNumSerie("-1");
					cert.setNome(nifUser.getUserName());
					cert.setEstado(nifUser.getEstado());
					cert.setNumDocumento(nifUser.getNif());
					cert.setTipo(nifUser.getTipo());
					cert.setCriadoEm(new Date());
					cert.setCriadoPor("_LOGIN_");
					cert.setAlteradoEm(new Date());
					cert.setAlteradoPor("_LOGIN_");
					
					ctx.commitChanges();
					
					nifUser.setDbID("" + DataObjectUtils.intPKForObject(cert));
				}
				
			} else {
				// update				
				VoCertificados cert = list.get(0);
				
				nifUser.setDbID("" + DataObjectUtils.intPKForObject(cert));
				
				cert.setNome(nifUser.getUserName());
				cert.setEstado(nifUser.getEstado());
				cert.setAlteradoEm(new Date());
				cert.setAlteradoPor("_LOGIN_");
				
				ctx.commitChanges();
			}
			
			return nifUser;
		
		}catch(Exception e){
			logger.error("[insereNif] nif="+nifUser.getNif()+" "+e, e.getCause());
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
		
		Security.addProvider(new BouncyCastleProvider());
		BasicConfigurator.configure();
		
		Logger.getRootLogger().setLevel(Level.ERROR);
		
		OperacoesCD op = new OperacoesCD();
		
		File rootDir = new File("D:\\Projectos\\ITIJ\\certs"); 
		String[] cerFiles = rootDir.list(new FilenameFilter() {

			public boolean accept(File arg0, String arg1) {
				
				if(arg1.endsWith(".cer")) {
					return true;
				}
				
				return false;
			}		
		});
		
		for (int i = 0; i < cerFiles.length; i++) {
			try {
				
				logger.error("Cache Size: " + CrlCache.getInstance().getCacheSize());
			
				op.validateCD((X509Certificate) CertificateFactory
						.getInstance("X.509")
						.generateCertificate(
								new FileInputStream(rootDir + "\\" + 
										cerFiles[i])));
				
			} catch (Exception e) {
				logger.error(e.getMessage(), e);
			}
		}
	}

    /*
        OpereÁıes PR (para aceder ao utilizadorID do utilizador na base de dados PR
    */
    @SuppressWarnings("unchecked")
    public static Certificado insereCertificadoPR(Certificado certificado, boolean insere) throws AutoOnlineException {
        Certificado result = new Certificado();
        BusinessCertificados bc = new BusinessCertificados();

        String id = bc.getIdCertificadoByNumDocAndType(certificado.getDocumentoUtilizador(), certificado.getTipo());

        if(id != null && !"".equals(id)){
            result.setDbID(id);
            result.setDocumentoUtilizador(certificado.getDocumentoUtilizador());
            result.setNomeUtilizador(certificado.getNomeUtilizador());
            result.setTipo(certificado.getTipo());
            return result;
        }

        WsSrvPRUtilizadorStub.Utilizador utilizador = new WsSrvPRUtilizadorStub.Utilizador();
        utilizador.setUsername(certificado.getDocumentoUtilizador());
        utilizador.setNome((certificado.getNomeUtilizador()==null)?"N/D":certificado.getNomeUtilizador());
        utilizador.setTipoAutenticacao(new WsSrvPRUtilizadorStub.CodDesc());
        utilizador.getTipoAutenticacao().setCodigo(Utils.encodeTipoCertificado(certificado.getTipo()));
        result.setDbID(criaUtilizador(utilizador));

        return result; 

    }
    
    public static String criaUtilizador(WsSrvPRUtilizadorStub.Utilizador utilizador) throws AutoOnlineException{
        WsSrvPRUtilizadorStub.PRUtilizadorCriar criar = new WsSrvPRUtilizadorStub.PRUtilizadorCriar();
            
        WsSrvPRUtilizadorStub.ArgPRUtilizadorCriar argumentos = new WsSrvPRUtilizadorStub.ArgPRUtilizadorCriar();
        argumentos.setUtilizador(utilizador);

        WsSrvPRUtilizadorStub.TipoOutput tipo = new WsSrvPRUtilizadorStub.TipoOutput();
        tipo.setTipoOutput(0);

        criar.setAuditoria(CreateAuditoria.createAuditoriaUtilizador(null));
        criar.setArgumentos(argumentos);
        criar.setTipoOutput(tipo);

        try{
            WsSrvPRUtilizadorStub service = WsServiceFactory.getWsUtilizador();
            WsSrvPRUtilizadorStub.PRUtilizadorCriarResponse res = service.PRUtilizadorCriar(criar);
            if(res != null && res.getDados() != null && res.getDados().getUtilizador() != null){
                WsSrvPRUtilizadorStub.Utilizador user = res.getDados().getUtilizador();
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
