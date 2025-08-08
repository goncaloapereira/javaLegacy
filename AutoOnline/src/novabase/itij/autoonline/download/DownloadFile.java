package novabase.itij.autoonline.download;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;

import javax.activation.DataHandler;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

import application.properties.Constants;
import autoonline.pedido.Operacoes;

import novabase.itij.autoonline.business.BusinessFileNet;
import novabase.itij.autoonline.data.VoDocumentos;
import novabase.itij.autoonline.data.VoPedidosRegisto;
 
/**
 * Servlet implementation class for Servlet: DownloadFile
 *
 */
 public class DownloadFile extends javax.servlet.http.HttpServlet implements javax.servlet.Servlet {
   
	static final long serialVersionUID = 1L;
	private static Logger logger = Logger.getLogger(DownloadFile.class);
   
    /* (non-Java-doc)
	 * @see javax.servlet.http.HttpServlet#HttpServlet()
	 */
	public DownloadFile() {
		super();
	}   	
	
	/* (non-Java-doc)
	 * @see javax.servlet.http.HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}  	
	
	/* (non-Java-doc)
	 * @see javax.servlet.http.HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	@SuppressWarnings("unchecked")
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			HttpSession session = request.getSession();
			
			if(session.getAttribute("entidade")==null && session.getAttribute("certificado")==null && session.getAttribute("NifUser")==null){
				response.sendRedirect("/login.jsp");
			
			} else {
				
				int id = Integer.parseInt(request.getParameter("id"));
				List<VoDocumentos> docs; 
	
				String numPedido = (request.getParameter("numPedido") == null) ? null : (String)request.getParameter("numPedido");
				if(numPedido == null) {
					VoPedidosRegisto pedido =(session.getAttribute("pedido")==null)?(VoPedidosRegisto)session.getAttribute("pedidoDetalhe"):(VoPedidosRegisto)session.getAttribute("pedido");
					docs = (List<VoDocumentos>)session.getAttribute("docs");				
					if(Constants.TIPO_TRANSITORIO.equals(pedido.getTipoPedido()) && pedido.getPedidoToDocumentos()!=null && docs == null){			
						docs = pedido.getPedidoToDocumentos();
					}				
				} else {
					Operacoes op = new Operacoes();
					docs = op.obtemDocumentosPedido(numPedido); 
				}
				
				
				//if(pedido.getPedidoToDocumentos()==null){
	//			docs = (List<VoDocumentos>)session.getAttribute("docs");				
	//			if(Constants.TIPO_TRANSITORIO.equals(pedido.getTipoPedido()) && pedido.getPedidoToDocumentos()!=null && docs == null){			
	//				docs = pedido.getPedidoToDocumentos();
	//			}				
				
				if(id<docs.size()){
						//if(docs.get(id).getEstado().equals("Pendente") || docs.get(id).getEstado().equals("Novo")){
						String caminho=docs.get(id).getCaminho();
						String nome_doc=docs.get(id).getNome();
						String idFilenet = docs.get(id).getIdFilenet();
						//System.out.println(caminho+ " "+nome_doc+" "+ idFilenet);
						
						//download do documento a partir do Filenet
						if(idFilenet!=null){
							
							try {
								BusinessFileNet bfn = new BusinessFileNet();
								Object[] obj = bfn.downloadFile(idFilenet);
								
								DataHandler dh = (DataHandler)obj[1];
								OutputStream servletOutputStream = response.getOutputStream();
								response.setContentType("application/download");
								response.setHeader("Content-Disposition","attachment; filename=\""+(String)obj[0]+"\"");
								dh.writeTo(servletOutputStream);
								servletOutputStream.flush();
								servletOutputStream.close();
								
							} catch (Exception e) {
								e.printStackTrace();
							}
						
						} else {
							
							try{	
								OutputStream servletOutputStream = response.getOutputStream();
								response.setContentType("application/download");
								response.setHeader("Content-Disposition","attachment; filename=\""+nome_doc+"\"");
								File file = new File(caminho);
								InputStream in =new FileInputStream(caminho);
								long length = file.length();
								byte[] bytes = new byte[(int) length];
								int offset = 0;
								int numRead = 0;
								while (offset < bytes.length && (numRead=in.read(bytes, offset, bytes.length-offset)) >= 0) 
								                offset += numRead;
								 
								servletOutputStream.write(bytes); 
								in.close();
								servletOutputStream.flush();
								servletOutputStream.close();
							}catch(Exception e){
								e.printStackTrace();
							}						
						}
						
	//				}
				}
			}
		} catch(RuntimeException e) {
			logger.error("Não foi possível fazer o download do ficheiro", e);
			throw e;
		}
	}   	  	    
}