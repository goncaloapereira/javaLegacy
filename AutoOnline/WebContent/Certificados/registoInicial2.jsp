<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@page import="novabase.itij.autoonline.data.VoPedidosRegisto"%>
<%@page import="application.properties.Constants"%> 
<%  
	String timestamp = "";
	if (request.getParameter("requestTimestamp") == null) {
        timestamp = (String) request.getAttribute("requestTimestamp");
        //System.out.println("foi buscar ao attribute="+request.getAttribute("requestTimestamp"));
	}else{
        timestamp = (String) request.getParameter("requestTimestamp");
        //System.out.println("foi buscar ao parameter="+request.getParameter("requestTimestamp"));
	}

	String mensagemErro=(request.getAttribute("mensagemErro")==null)?"":(String)request.getAttribute("mensagemErro");
	String limite=(request.getAttribute("limite")==null)?"":(String)request.getAttribute("limite");
	int erroMatriculas=(request.getAttribute("erroMatriculas")==null)?0:(Integer)request.getAttribute("erroMatriculas");
	
	String stringValorTotal = (String)request.getAttribute("stringValorTotal");
	String tableClean = (String)request.getAttribute("tableClean");
	String tableTotal = (String)request.getAttribute("tableTotal");
	String limpar = "<span class=\"go\"><a href=\"CertificadosController?action=removeregistoinicial&requestTimestamp=" + 
							timestamp + "\">" + tableClean + "</a></span>";
	String footer = limpar + "<br/><br/><strong>" + tableTotal + "</strong> " + stringValorTotal + " euros";
%>
<%@include file='header.jsp'%>
<div class="corpo">
	<div class="middle_2col">
		<a style="POSITION:absolute" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
		<div class="path">
			<fmt:message bundle="${content}" key="geral.backto" /> <a href="CertificadosController?action=homepage"><fmt:message bundle="${content}" key="geral.homepage" /></a> &raquo; <a href="CertificadosController?action=servicosonline"><fmt:message bundle="${content}" key="pedido.servicos" /></a>
			 &raquo; <fmt:message bundle="${content}" key="criacao.newrequest" /> <strong>(<fmt:message bundle="${content}" key="pedido.pregistoinicial" />)</strong>
  		</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		
		<h2>2- <fmt:message bundle="${content}" key="criacao.registoinicialstep2" /></h2>
		<div class="breakline1"></div>
		
		 <% if(!mensagemErro.equals("")){ 
        	String code = "";
         %>

			<div class="error">
				<span class="obrigatorio">
				
					 <%	if(mensagemErro.substring(0,6).equals("error.")){
							if(mensagemErro.substring(6,13).equals("message")){
								if(mensagemErro.length()-13 == 2){
									code = " E0" + mensagemErro.substring(13,mensagemErro.length()) + " - ";
								}else if(mensagemErro.length()-13 == 1){
									code = " E00" + mensagemErro.substring(13,mensagemErro.length()) + " - ";
								}else{
									code = " E" + mensagemErro.substring(13,mensagemErro.length()) + " - ";
								}
							}
						}
		       		 %>			       		 
		       		<b><%out.println(code);code = "";%>	</b> 	       		   		 		
					<fmt:message bundle="${content}" key="<%=mensagemErro %>">
						<fmt:param><%=limite %></fmt:param>
						<fmt:param><%=Constants.LIMITE_MATRICULAS %></fmt:param>
					</fmt:message>
				</span>
			</div>
			
			
		<%} %>
		
		        
        <h3><fmt:message bundle="${content}" key="criacao.porficheiro" />&nbsp;(<a href="../conteudos/exemploMatriculas.txt" target="_blank"><fmt:message bundle="${content}" key="pedido.example" /></a>)</h3>
		<form action="CertificadosController?action=registoinicial2&readDoc=1&requestTimestamp=<%= timestamp %>" name="anexo" method="post" enctype="multipart/form-data"> 	
			
			<fmt:message bundle="${content}" key="criacao.selectfile" /><br/>
			<label for="fileupload">&nbsp;</label>
			<input id="fileupload" type="file" size="20" maxlength="100" name="fname" /> 
			<input type="submit" value="Upload" />
		</form>
				
		<br/>
		
		<form action="CertificadosController?action=registoinicial2&requestTimestamp=<%= timestamp %>" method="post" name="init">
	        <input type="hidden" name="insere" id="insere" value="S" />
	        <input type="hidden" name="continuar" id="continuar" value="2" />
	        <input type="hidden" name="erroMatriculas" id="erroMatriculas" value="<%=erroMatriculas %>" />
	        <h3><fmt:message bundle="${content}" key="criacao.pormatricula" /></h3>
			<div class="corpo_coluna">
				<label for="matricula"><fmt:message bundle="${content}" key="vd.matricula" /></label>
				<br/>
				<input name="matricula" id="matricula" size="8" type="text" value="" maxlength="8" />
				<span class="go">
					<span onclick="javascript:document.forms.init.submit();" onkeypress="javascript:document.forms.init.submit();" title="<fmt:message bundle="${content}" key="geral.add" />"><fmt:message bundle="${content}" key="geral.add" /> 
						<img src="../includes/images/add.gif" alt="<fmt:message bundle="${content}" key="geral.add" />" />
					</span>
				</span>
				<div class="exemplo">XX-XX-XX</div>				
			</div>		
		 	
		    <div class="breakdotline1"></div>
	        <div class="breakline1"></div>	    
				
			<%String link = "CertificadosController?action=displayInicial2&requestTimestamp="+timestamp;%>
				
			<div class="caixa">		
			<display:table requestURI="<%= link %>" excludedParams="*" id="row" name="sessionScope.listaPedidos" export="false" pagesize="<%=Constants.LIMITE_MATRICULAS %>" sort="list" class="dados" cellpadding="0" cellspacing="0" defaultsort="2" defaultorder="ascending" >
				<display:column style="text-align: center" title="" sortable="false">
					<span class="go"><a href="CertificadosController?action=removeregistoinicial&requestTimestamp=<%= timestamp %>&matricula=<%= ((VoPedidosRegisto)pageContext.getAttribute("row")).getMatricula() %>"><img src="../includes/images/remove.gif" alt="<fmt:message bundle="${content}" key="geral.remove" />" /></a></span>
				</display:column>
				<display:column style="text-align: center" property="matricula" titleKey="vd.matricula" sortable="true" sortName="matricula"/>
				<display:column style="text-align: left" property="marca" titleKey="vd.marca" sortable="true" sortName="marca"/>
				<display:column style="text-align: center" property="dataNegocio" titleKey="pedido.date" sortable="true" sortName="dataNegocio" decorator="novabase.itij.autoonline.displaytag.DateColumnDecorator"/>
				<display:column style="text-align: right" property="valor" titleKey="pedido.value" sortable="true" sortName="valor" decorator="novabase.itij.autoonline.displaytag.MoneyColumnDecorator"/>
				<display:column style="text-align: right" property="valorImpostoSelo" titleKey="pedido.tax2" sortable="true" sortName="valorImpostoSelo" decorator="novabase.itij.autoonline.displaytag.MoneyColumnDecorator"/>
				<display:column style="text-align: right" property="valorAgravamento" titleKey="pedido.aggravation" sortable="true" sortName="valorAgravamento" decorator="novabase.itij.autoonline.displaytag.MoneyColumnDecorator"/>
				<display:column style="text-align: right" property="valorReducao" titleKey="pedido.reduction" sortable="true" sortName="valorReducao" decorator="novabase.itij.autoonline.displaytag.MoneyColumnDecorator"/>
				<display:column style="text-align: right" property="valorTotal" titleKey="pedido.totalcost" sortable="true" sortName="valorTotal" decorator="novabase.itij.autoonline.displaytag.MoneyColumnDecorator"/>
				<display:column style="text-align: center" titleKey="criacao.tablestate" sortable="false">
					<%if(((VoPedidosRegisto)pageContext.getAttribute("row")) != null && ((VoPedidosRegisto)pageContext.getAttribute("row")).isErroMatricula()){%>
						<img src="../includes/images/close.png" alt="<fmt:message bundle="${content}" key="geral.remove" />" onmouseover="Tip('<fmt:message bundle="${content}" key="<%=((VoPedidosRegisto)pageContext.getAttribute(\"row\")).getDescricaoErro() %>" />', WIDTH, 200, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()" />
					<%}else{%>
						<img src="../includes/images/my_place_current.png" alt="<fmt:message bundle="${content}" key="geral.add" />" />
					<%} %>
				</display:column>
				
				<display:setProperty name="basic.msg.empty_list" value="" />
				<display:setProperty name="basic.msg.empty_list_row" value="" />
				<display:setProperty name="paging.banner.no_items_found" value="" />
				<display:setProperty name="paging.banner.onepage" value="" />
				<display:setProperty name="paging.banner.one_item_found" value="<%=footer %>" />
				<display:setProperty name="paging.banner.all_items_found" value="<%=footer %>" />
				<display:setProperty name="paging.banner.some_items_found" value="<%=footer %>" />
				<display:setProperty name="basic.empty.showtable" value="true" />
			</display:table>
			</div>			
	    </form>
	    
	    <div class="breakdotline1"></div>
	    <div class="breakline1"></div>
		
		<div class="text_right">
   			<span class="go"><a href="CertificadosController?action=servicosonline"><img src="../includes/images/remove.gif" alt="<fmt:message bundle="${content}" key="geral.cancel" />" /> <fmt:message bundle="${content}" key="geral.cancel" /></a></span>
   			<span class="go"><a href="CertificadosController?action=registoinicial1&requestTimestamp=<%= timestamp %>"><img src="../includes/images/go_back.gif" alt="<fmt:message bundle="${content}" key="geral.back" />"  /> <fmt:message bundle="${content}" key="geral.back" /> </a></span>
   			<span class="go"><a href="javascript:validaMatriculas();"><fmt:message bundle="${content}" key="geral.continue" /> <img src="../includes/images/go.gif" alt="<fmt:message bundle="${content}" key="geral.continue" />" /></a></span>
   		</div>    
	</div>
	
	<div class="right">
		<br/>
		<div class="Heading_caixa2">
	  		<h2><fmt:message bundle="${content}" key="geral.steps" /></h2>
		</div>
		<div class="corpo_caixa">
			<ul class="etapas">
		  		<li><span>1</span><fmt:message bundle="${content}" key="criacao.registoinicialstep1" /></li>
		  		<li class="etapa"><span>2</span><fmt:message bundle="${content}" key="criacao.registoinicialstep2" /></li>
		  		<li><span>3</span><fmt:message bundle="${content}" key="criacao.registoinicialstep3" /></li>
		  		<li><span>4</span><fmt:message bundle="${content}" key="criacao.registoinicialstep4" /></li>
			</ul>
	  	</div>
	</div>
</div>
<%@include file='footer.jsp'%>