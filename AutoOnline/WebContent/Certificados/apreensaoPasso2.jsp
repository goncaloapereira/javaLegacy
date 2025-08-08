<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<%@page import="novabase.itij.autoonline.business.BusinessFileNet"%>
<%@page import="novabase.itij.autoonline.business.BusinessDocuments"%><fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@page import="autoonline.pedido.Operacoes"%>
<%@ page import="org.apache.commons.fileupload.*"%>
<%@ page import="org.apache.commons.fileupload.disk.*"%>
<%@ page import="org.apache.commons.fileupload.servlet.*"%>
<%@ page import="java.io.*"%>
<%@ page import="java.util.*"%>
<%@ page import="application.properties.AppProperties"%>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%@page import="novabase.itij.autoonline.data.VoDocumentos"%>

<% 	
	String timestamp = "";
	if (request.getParameter("requestTimestamp") == null) {
        timestamp = (String) request.getAttribute("requestTimestamp");
        //System.out.println("foi buscar ao attribute="+request.getAttribute("requestTimestamp"));
	}else{
        timestamp = (String) request.getParameter("requestTimestamp");
        //System.out.println("foi buscar ao parameter="+request.getParameter("requestTimestamp"));
	}

	if(session.getAttribute("certificado")==null){
		response.sendRedirect("validateCD.jsp?op=1&regime=A");
	}else{
		session.setAttribute("MenuOption","0");
		if(session.getAttribute("pedido")==null){
			response.sendRedirect("apreensaoPasso1.jsp");
		}else{
			VoPedidosRegisto pedido = (VoPedidosRegisto)session.getAttribute("pedido");
			ArrayList<VoDocumentos> docs = new ArrayList<VoDocumentos>();
			if(session.getAttribute("docs")!=null){
				docs = (ArrayList<VoDocumentos>)session.getAttribute("docs");
			}
			
			String opcao=(request.getParameter("submitFlagPA2")==null)?"":(String)request.getParameter("submitFlagPA2");
			String mensagem="";
			if(opcao.equals("1")){
				//Upload do ficheiro
				mensagem = "";
				AppProperties appP = new AppProperties();
				File file = new File(pedido.getAttPath());
				String ext = appP.getProperties().getProperty("AO_FILEEXT");
				String fileLimitStr = appP.getPropertyValue("AO_FILESIZE");
				long fileLimit = (fileLimitStr.equals(""))?0:Long.parseLong(fileLimitStr);
				
				//if(!file.exists())
				//	file.mkdirs();

				String pasta = file.getAbsolutePath();

				ServletFileUpload servletFileUpload = new ServletFileUpload(new DiskFileItemFactory());
				List fileItemsList = servletFileUpload.parseRequest(request);
				Iterator it = fileItemsList.iterator();
				
				while (it.hasNext()){
					FileItem fileItem = (FileItem)it.next();
					if (fileItem.isFormField()){
						/* The file item contains a simple name-value pair of a form field */
					}
					else{
						/* The file item contains an uploaded file */
					    long fileSize = fileItem.getSize();
						if(fileSize > fileLimit){
							mensagem="O tamanho do ficheiro excedeu o limite máximo.";
					    }else{
					    	String nomeDocumento="";
					    	String extensao="";

					    	String fileName = fileItem.getName();
					    	fileName = fileName.replace('\\', '/');
					    	String [] splFileName = fileName.split("/"); 
					    	
					    	if(splFileName.length>0){
					    		nomeDocumento=splFileName[splFileName.length-1];
					    		String [] splFileName2=nomeDocumento.replace(".","/").split("/");
					    		if(splFileName2.length>1){
					    			extensao = splFileName2[splFileName2.length-1];
					    			nomeDocumento = nomeDocumento.substring(0,nomeDocumento.length()-extensao.length()-1);
					    		}
					    	}
					    	//verifica extensoes
					    	if(!ext.equals("") && !(ext.toUpperCase()).contains(extensao.toUpperCase())){
					    		mensagem = "Não possivel o upload de ficheiros com extensão " + extensao;
					    	}else if (extensao.equals("")){
					    		mensagem = "Não possivel o upload de ficheiros sem extensão.";
					    	}else if ((nomeDocumento+"."+extensao).length()>40){
					    		mensagem = "O nome do ficheiro deverá ter no máximo 40 caracteres.";
					    	}else{
						    	docs = setInsereDocumento(nomeDocumento, extensao, pasta, docs, fileItem, mensagem);
						    	if(bErro){
						    		response.sendRedirect("error_page.jsp");
						    	}
						    	/*
						    	int aux = docs.size();
						    	String temp = pasta + "/" + nomeDocumento;
						    	File saveTo = new File(temp);
						    	fileItem.write(saveTo);
						    	File file2 = new File(((VoDocumentos)docs.get(aux-1)).getCaminho());
						    	saveTo.renameTo(file2);
						    	*/
					    	}
					    }
					}
			  	}

			}
			String documentos = "";
			documentos = getDocumentos(docs);
			session.setAttribute("pedido",pedido);
			session.setAttribute("docs",docs);
			
			int validateDoc =0;
			for(int i=0; i<docs.size();i++){
				VoDocumentos doc = new VoDocumentos();
				doc = docs.get(i);
				if((doc.getEstado()).equals("Pendente") || (doc.getEstado()).equals("Novo"))
					validateDoc++;
			}
				
%>			
			
<%@include file='header.jsp'%>
<script type="text/javascript"><!--//--><![CDATA[//><!--
function validateForm(){
	if (!FormCheckGeneric(document.anexo,'fname','Ficheiro','fname'))
		return void(0);
	
	document.forms.anexo.action="apreensaoPasso2.jsp?submitFlagPA2=1&requestTimestamp=" + timestamp;
	document.forms.anexo.submit();     
	return true;
}
//--><!]]></script>
<div class="corpo">
	<div class="middle_2col">
		<a style="POSITION:absolute" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
		<div class="path">
			voltar para: <!-- InstanceBeginEditable name="path" --><a href="../homepage.jsp">página inicial</a> &raquo; <a href="ServicosOnline.jsp">servi&ccedil;os online </a> &raquo; novo pedido de apreensão automóvel <!-- InstanceEndEditable -->
		</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		<h1>Novo Pedido de Apreensão Automóvel</h1>
		<p>&nbsp;</p>
		<% if(!mensagem.equals("")){ %>
			<div class="mensagem_aviso_top"><img src="../includes/images/msg_top_right.gif" alt=" " /></div>
			<div class="mensagem_aviso">
			<span class="obrigatorio"><%=mensagem%></span>
			</div>
			<div class="mensagem_aviso_bottom"><img src="../includes/images/msg_bottom_right.gif" alt=" " /></div><br />
		<%} %>
		
		<h2>2- Envio de Documentação </h2>
		<form name="anexo" method="post" enctype="multipart/form-data" onSubmit="javascript:validateForm();"> 	
			Seleccionar Ficheiro<span class="obrigatorio">*</span><br/>
			<label for="fileupload">&nbsp;</label>
			<input id="fileupload" type="file" size="20" maxlength="100" name="fname" /> 
			<input type="submit" value="Upload" />
		</form>
		<br class="break"/>
		<span  class="go">Em caso de dúvida consulte as Perguntas Frequentes<a href="../conteudos/faq.jsp" target="_blank"><img src="../includes/images/go.gif" alt="continuar"  /></a></span>
		
		<br class="break"/><br/> 
		<h3>Documentos Anexados</h3>
		<table class="dados" width="100%" border="0" cellspacing="0" cellpadding="0">
		  <tr>
		    <th>Nome </th>
		    <th class="text_center">Remover</th>
		  </tr>
		  <%=documentos %>
		</table>
		
		<form method="post" name="init">
		</form>				
		
		<br class="break"/><br/>
		<div class="break"></div> 
		
		<div class="text_right">
	     	<span class="go"><a href="ServicosOnline.jsp"><img src="../includes/images/remove.gif" alt="cancelar"  /> Cancelar</a></span>
	     	<span class="go"><a href="apreensaoPasso1.jsp?&requestTimestamp=<%= timestamp %>"><img src="../includes/images/go_back.gif" alt="voltar"  /> Voltar </a></span>
			<span class="go">
				<span onclick="javascript:submitFormPA2('<%=validateDoc %>','<%= timestamp %>');" onkeypress="javascript:submitFormPA2('<%=validateDoc %>','<%= timestamp %>');" title="continuar">Continuar <img src="../includes/images/go.gif" alt="continuar" /></span>
			</span>
		</div>
	</div>
	
	<div class="right">
		<br/>
		<div class="Heading_caixa2">
			<h2>Passos </h2>
		</div>
		<div class="corpo_caixa">
			<ul class="etapas">
		  		<li><span>1</span>Dados do Ve&iacute;culo e do Proprietário </li>
		  		<li class="etapa"><span>2</span>Envio de Documentação</li>
		  		<li><span>3</span>Confirmação</li>
		  		<li><span>4</span>Comprovativo</li>
			</ul>
		</div>
	</div>
</div>

<%@include file='footer.jsp'%>
<%
	}
}%>

<%!
boolean bErro = false;

public String getDocumentos(ArrayList<VoDocumentos> docs){
	String resultado = "";
	if(docs.size()>0){
		for(int i=0;i<docs.size();i++){
			VoDocumentos doc = new VoDocumentos();
			doc = (VoDocumentos)docs.get(i);
			if(doc.getEstado().equals("Pendente") || doc.getEstado().equals("Novo")){
				resultado += "<tr>" +
							"<td><a href='docs_openUrl.jsp?id="+i+"&VO=1'>"+doc.getNome()+"</a></td>" + 
							"<td class=\"text_center\"><a href='docs_update.jsp?id="+i+"&VO=1'><img src='../includes/images/remove.gif' alt='remover' /></a></td>" +
							"</tr>";
			}
		}
	}
	return resultado;
}

public ArrayList<VoDocumentos> setInsereDocumento(String nome, String extensao, String pasta, ArrayList<VoDocumentos> docs, FileItem fileItem, String mensagem){
	BusinessDocuments op = new BusinessDocuments();
	try{
		
		BusinessFileNet bfl = new BusinessFileNet();
		String idFilenet = bfl.uploadFile(fileItem.getInputStream(), fileItem.getContentType(),	nome+"."+extensao);
		
		if(idFilenet!=null){
			docs.add(op.insereDocumentoVoPedidosRegisto(nome, extensao, idFilenet));
		} else {
			mensagem = "Não foi possível guardar o documento. Tente de novo, por favor.";
		}
		
	}catch(Exception e){
		e.printStackTrace();
		bErro = true;
	};
	return docs;
}

%>