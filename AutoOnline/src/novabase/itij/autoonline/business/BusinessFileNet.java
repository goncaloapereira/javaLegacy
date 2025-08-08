package novabase.itij.autoonline.business;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.rmi.RemoteException;

import javax.activation.DataHandler;
import javax.activation.MimetypesFileTypeMap;
import javax.mail.util.ByteArrayDataSource;

import novabase.itij.autoonline.ws.WsServiceFactory;
import novabase.itij.autoonline.ws.filenet.AddDocument;
import novabase.itij.autoonline.ws.filenet.AddDocumentDP;
import novabase.itij.autoonline.ws.filenet.AddDocumentDPResponse;
import novabase.itij.autoonline.ws.filenet.AddDocumentResponse;
import novabase.itij.autoonline.ws.filenet.AddDocumentWithMetadata;
import novabase.itij.autoonline.ws.filenet.AddDocumentWithMetadataResponse;
import novabase.itij.autoonline.ws.filenet.CEWSOperations;
import novabase.itij.autoonline.ws.filenet.Document;
import novabase.itij.autoonline.ws.filenet.GetDocument;
import novabase.itij.autoonline.ws.filenet.GetDocumentResponse;
import novabase.itij.autoonline.ws.filenet.ResponseDocument;

import org.apache.log4j.Logger;

import application.properties.AppProperties;
import application.properties.Constants;
import autoonline.exception.AutoOnlineException;

public class BusinessFileNet {

	private static Logger logger = Logger.getLogger(BusinessFileNet.class);
	private static AppProperties props = new AppProperties();

	/**
	 * 
	 * @param docIdFilenet
	 * @return Object[0] = String - Filename Object[1] = DataHandler - Downloaded File
	 * 
	 *  Note: to get file from DataHandler use DataHandler.write(outputStream )
	 * 
	 * @throws AutoOnlineException
	 */
	public Object[] downloadFile(String docIdFilenet)
			throws AutoOnlineException {
		GetDocument getDoc = new GetDocument();

		getDoc
				.setAppId(props
						.getPropertyValue(Constants.PROP_WS_FILENET_APPID));
		getDoc.setDocId(docIdFilenet);
		GetDocumentResponse resp = null;

		try {
			CEWSOperations service = WsServiceFactory.getWsFilenet();
			resp = service.getDocument(getDoc);
		} catch (RemoteException e) {
			logger.error(
					"Not able to download from Filenet Webservice | docIdFilenet = "
							+ docIdFilenet, e);
			throw new AutoOnlineException(
					"Not able to download from Filenet Webservice");
		}

		DataHandler hand = null;
		String name = null;

		try {
			ResponseDocument doc = resp.get_return();
				Document document = doc.getDocument();
				hand = document.getContent();
				name = document.getFileName();
				
		} catch (NullPointerException e) {
			logger
					.error(
							"Error reading response from filenet webservice. This may indicate that the supplied filetnet id does not exist  | docIdFilenet = "
									+ docIdFilenet, e);
			throw new AutoOnlineException(
					"Error reading response from filenet webservice. This may indicate that the supplied filetnet id does not exist");
		}

		return new Object[] { name, hand };

	}


	/**
	 * 
	 * @param file
	 * @param mimeType
	 * @return file net id
	 * @throws AutoOnlineException
	 */
	public String uploadFileDP(InputStream file, String mimeType, String fileName) throws AutoOnlineException {
		AddDocumentDP doc = new AddDocumentDP();
		doc.setAppId(props.getPropertyValue(Constants.PROP_WS_FILENET_APPID));
		
		doc.setContent(getDataHandler(file, mimeType));
		doc.setFileName(fileName);
		//doc.setParameters("convert=pdf");
		//if("application/pdf".equals(mimeType)){
		//	doc.setParameters("");
		//}
		doc.setParameters("");
		AddDocumentDPResponse resp = null;
		try {
			CEWSOperations service = WsServiceFactory.getWsFilenet();
			resp = service.addDocumentDP(doc);
		} catch (RemoteException e) {
			logger.error("Not able to upload from Filenet Webservice ", e);
			throw new AutoOnlineException("Not able to upload from Filenet Webservice");
		}
		String filenetId = null;
		try {
			filenetId = resp.get_return();
		} catch (NullPointerException e) {
			logger.error("The response from filenet webservice was null. This may indicate that the request was not well structured", e);
			throw new AutoOnlineException("The response from filenet webservice was null. This may indicate that the request was not well structured");
		}

		return filenetId;
	}

	public String uploadFile(InputStream file, String mimeType, String fileName) throws AutoOnlineException {
		return uploadFileDP(file, mimeType, fileName);
	}

	/**
	 * 
	 * @param file
	 * @param mimeType
	 * @return file net id
	 * @throws AutoOnlineException
	 */
	public String uploadFileNoConvertion(InputStream file, String mimeType, String fileName) throws AutoOnlineException {
		AddDocument doc = new AddDocument();
		doc.setAppId(props
				.getPropertyValue(Constants.PROP_WS_FILENET_APPID));
		
		doc.setContent(getDataHandler(file, mimeType));
		doc.setFileName(fileName);
		AddDocumentResponse resp = null;
		try {
			CEWSOperations service = WsServiceFactory.getWsFilenet();
			resp = service.addDocument(
					doc);
		} catch (RemoteException e) {
			logger.error(
					"Not able to upload from Filenet Webservice ", e);
			throw new AutoOnlineException(
					"Not able to upload from Filenet Webservice");
		}
		String filenetId = null;
		try {
			filenetId = resp.get_return();
		} catch (NullPointerException e) {
			logger
					.error(
							"The response from filenet webservice was null. This may indicate that the request was not well structured", e);
			throw new AutoOnlineException(
					"The response from filenet webservice was null. This may indicate that the request was not well structured");
		}

		return filenetId;
	}
	
	/**
	 * 
	 * @param file
	 * @param mimeType
	 * @param fileName
	 * @param docId
	 * @param numPedido
	 * @param estado
	 * @return file net id
	 * @throws AutoOnlineException
	 */
	public String uploadFileNoConvertion(InputStream file, String mimeType, String fileName, String docId,
			String numPedido, String estado) throws AutoOnlineException {
		AddDocumentWithMetadata docMeta = new AddDocumentWithMetadata();
		docMeta.setAppId(props
				.getPropertyValue(Constants.PROP_WS_FILENET_APPID));
		docMeta.setMetadata("fileName=" + fileName + "\ndocId=" + docId
				+ "\nidPedidoAO=" + numPedido + "\nidEstado=" + estado);
		docMeta.setContent(getDataHandler(file, mimeType));

		AddDocumentWithMetadataResponse resp = null;
		try {
			CEWSOperations service = WsServiceFactory.getWsFilenet();
			resp = service.addDocumentWithMetadata(
					docMeta);
		} catch (RemoteException e) {
			logger.error(
					"Not able to upload from Filenet Webservice | docId = "
							+ docId, e);
			throw new AutoOnlineException(
					"Not able to upload from Filenet Webservice");
		}
		String filenetId = null;
		try {
			filenetId = resp.get_return();
		} catch (NullPointerException e) {
			logger
					.error(
							"The response from filenet webservice was null. This may indicate that the request was not well structured | docId = "
									+ docId, e);
			throw new AutoOnlineException(
					"The response from filenet webservice was null. This may indicate that the request was not well structured");
		}

		return filenetId;
	}

	protected DataHandler getDataHandler(InputStream file, String mimeType) throws AutoOnlineException {
		try {
			DataHandler handler = new DataHandler(new ByteArrayDataSource(file,
					mimeType));
			return handler;
		} catch (Exception e) {
			logger.error(" ", e);
			throw new AutoOnlineException(
					"Error generating DataHandler for file");
		}
	}
	
	public DataHandler getDataHandler(String path) throws Exception {
		File file = new File(path);
		byte[] data = new byte[(int) file.length()];
		ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
		FileInputStream fileInputStream = new FileInputStream(file);
		int count = 0;
		while (fileInputStream.read(data) != -1) {
			byteArrayOutputStream.write(data, 0, count);
		}
		fileInputStream.close();
		byteArrayOutputStream.close();
		
		DataHandler handler = new DataHandler(new ByteArrayDataSource(data,
				new MimetypesFileTypeMap().getContentType(file)));
		return handler;
	}
}