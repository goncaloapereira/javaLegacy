	<div class="footer">
	  	<ul>
			<li><a href="#"><fmt:message bundle="${content}" key="footer.about" /></a></li>
			<li><a href="#"><fmt:message bundle="${content}" key="footer.legal" /></a></li>
			<li><a href="#"><fmt:message bundle="${content}" key="footer.privacy" /></a></li>
			<li class="last"><img class="logoacess" src="<%= request.getContextPath() %>/includes/images/acessibilidade.gif" alt="<fmt:message bundle="${content}" key="footer.accessibilitydesc" />" />  [<a href="<%= request.getContextPath() %>/FrontOfficeController?action=acessibilidade"><fmt:message bundle="${content}" key="footer.accessibility" /></a>]</li>
		</ul>
		<ul class="logos_apoios">
			<li><img src="<%= request.getContextPath() %>/includes/images/qren.jpg" alt="QREN" /></li>
			<li><a href="http://www.portugal.gov.pt/pt/ministerios/mj.aspx" target="_blank"><img src="<%= request.getContextPath() %>/includes/images/minjustica.png" alt="<fmt:message bundle="${content}" key="footer.minjust" />" /></a></li>
			<li><a href="http://igfej.mj.pt" target="_blank"><img src="<%= request.getContextPath() %>/includes/images/igfej.png" alt="<fmt:message bundle="${content}" key="footer.itij" />" title="<fmt:message bundle="${content}" key="footer.itij" />" /></a></li>
			<li><a href="http://www.irn.mj.pt" target="_blank"><img src="<%= request.getContextPath() %>/includes/images/irn.gif" alt="<fmt:message bundle="${content}" key="footer.irn" />" /></a></li>
			<li><a href="http://www.ucma.gov.pt/simplex" target="_blank"><img src="<%= request.getContextPath() %>/includes/images/simplex07.gif" alt="<fmt:message bundle="${content}" key="footer.simplex" />" /></a></li>
			<li><a href="http://www.planotecnologico.pt" target="_blank"><img src="<%= request.getContextPath() %>/includes/images/logo_planotecnologico.gif" alt="<fmt:message bundle="${content}" key="footer.plteck" />" /></a></li>
			<li><img src="<%= request.getContextPath() %>/includes/images/justicainiciativa.gif" alt="<fmt:message bundle="${content}" key="footer.justinit" />" /></li>
		</ul>	
   
	  </div>
	</div>
</body>
<!-- InstanceEnd --></html>