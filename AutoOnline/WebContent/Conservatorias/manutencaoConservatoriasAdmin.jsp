<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ page language="java" session="true" %>
<%@ taglib uri="http://displaytag.sf.net" prefix="display" %>
<%@page import="application.properties.Constants"%>
<%@page import="novabase.itij.autoonline.data.Conservatoria"%>
<%@page import="novabase.itij.autoonline.Apr"%>
<%
	String perfil = (String)session.getAttribute("perfil");
	String acedeArquivo = (String)session.getAttribute("acedearquivo");
	String mensagemUpdate = (String)request.getAttribute("mensagemUpdate");
	String listaConservatorias = (String)session.getAttribute("listaConservatorias");
	Conservatoria conservatoria = (Conservatoria)request.getAttribute("conservatoria");

	
	String inactivacao = (String)request.getAttribute("inactivacao");	
	String data_inicio_inactivacao = (String)request.getAttribute("data_inicio_inactivacao");
	String data_fim_inactivacao = (String)request.getAttribute("data_fim_inactivacao");
	String motivo_inactivacao = (String)request.getAttribute("motivo_inactivacao");
	
%>
<%@include file='header.jsp'%>

<%@page import="novabase.itij.autoonline.data.Feriados"%><form action="ConservatoriasController" method="post" name="init" id="init" >
<input type="hidden" name="action" id="action" value=manutencaoConservatorias />
<input type="hidden" name="entConservatoria" id="entConservatoria" value="<%=(conservatoria==null?"":conservatoria.getCodigo()) %>" />
<input type="hidden" name="inactivacao" id="inactivacao" value="false" />
<div class="corpo">
	<div class="middle_2col">
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>
		<div class="path">
			voltar para:
			<% if(perfil.equals(Constants.PERFIL_SUPERADMIN) || perfil.equals(Constants.PERFIL_ADMIN)){ %>
				<a href="ConservatoriasController?action=administracao">Conservatórias</a> &raquo; Manutenção de Conservatórias
			<% } else {%>
				Conservatórias
			<%} %>				
		</div>
		<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
		
		<ul class="menutab">
			<li><a href="ConservatoriasController?action=backpedidosconsulta">Pedidos</a></li>
			<li><a href="ConservatoriasController?action=stats&tipo=B">Relatório</a></li>
			<li><a href="ConservatoriasController?action=stats&tipo=E">Estatística</a></li>
			<li><a href="ConservatoriasController?action=stats&tipo=C">Contabilidade</a></li>
			<%if(acedeArquivo.equals("1")){ %>
				<li><a href="ConservatoriasController?action=backgestaoarquivo">Gestão de Arquivo</a></li>
			<% }%>
			<%if(perfil.equals(Constants.PERFIL_SUPERADMIN) || perfil.equals(Constants.PERFIL_ADMIN)) {%>
				<li class="selected">Administração</li>
			<%} %>
			<li><a href="ConservatoriasController?action=certidaoPermanente">Certidão</a></li>
			<li><a href="ConservatoriasController?action=consultaIMS">Consultas</a></li>
		</ul>
		
		<div class="breakline1"></div>
		<div class="breakline1"></div>	
		
		<h1>Manutenção de Conservatórias</span></h1>
		<div class="break"></div>
		<div class="breakline1"></div>
		
		<%if(perfil.equals(Constants.PERFIL_SUPERADMIN)) {%>
			<div class="corpo_coluna">
				<select name="codigoConserv" id="codigoConserv">
				    <%=listaConservatorias%>
	
		   	    </select>	
		   	     
			</div>
			<br class="break"/>
			<br/>
			<h4><a href="javascript:document.forms.init.submit();">Alterar Dados</a>
				<span class="go"><img src="../includes/images/go.gif" alt=" " /></span></h4>  
			<br/>
			<h4><a href="ConservatoriasController?action=criarConservatoria">Criar Conservatória</a>
				<span class="go"><img src="../includes/images/go.gif" alt=" " /></span></h4>
			<br/>
			<h4><a href="javascript:document.getElementById('inactivacao').value='permanente';document.forms.init.submit();">Eliminar Conservatória</a>
				<span class="go"><img src="../includes/images/go.gif" alt=" " /></span></h4>
			<br/>
			<h4><a href="javascript:document.getElementById('inactivacao').value='temporaria';document.forms.init.submit();">Inactivar Conservatória Temporariamente</a>
				<span class="go"><img src="../includes/images/go.gif" alt=" " /></span></h4>
			<br/>
			<h4><a href="javascript:document.getElementById('action').value='listarInactivacao';document.forms.init.submit();">Listar Períodos de Inactividade</a>
				<span class="go"><img src="../includes/images/go.gif" alt=" " /></span></h4>
			<br/>
		<%} %>
		

		<div class="corpo_coluna">
			<%if(conservatoria!=null) {%>
				<br/>
				<h4>Dados de <%=conservatoria.getNome() %></h4>
				<br/>
				<%if(mensagemUpdate!=null){ %>
					<div class='mensagem_aviso_top'><img src='../includes/images/msg_top_right.gif' alt=' ' /></div>
					<div class='mensagem_aviso'>
						<%=mensagemUpdate %>
					</div>
					<div class='mensagem_aviso_bottom'><img src='../includes/images/msg_bottom_right.gif' alt=' ' /></div>
					<br />
				<%} %>				

				<div class="caixa">
					Código:&nbsp;
					<%=Apr.value(conservatoria.getCodigo()) %>
				</div>
				<%if(!"permanente".equals(inactivacao) && !"temporaria".equals(inactivacao)){ %>
					
					<%if(perfil.equals(Constants.PERFIL_SUPERADMIN)){ %>
						<div class="caixa">
							Nome:&nbsp;
							<input type="text" value="<%=Apr.nullToEmpty(conservatoria.getNome()) %>" name="nomeCons" id="nomeCons" maxlength="160" size="100"></input>
						</div>
						<div class="caixa"> 
							<label for="arquivoCons">Arquivo:</label>
							<input class="radio" name="arquivoCons" type="radio" value="0" id="arquivoConsN" 
								<%if(conservatoria.getArquivo()==null || conservatoria.getArquivo()==0){%>checked="checked"<%}%> />
							<label for="arquivoConsN">Não</label>
							<input class="radio" name="arquivoCons" type="radio" value="1" id="arquivoConsS" 
								<%if(conservatoria.getArquivo()!=null && conservatoria.getArquivo()==1){%>checked="checked"<%}%> />
							<label for="arquivoConsS">Sim</label>
						</div>
						<div class="caixa">
							NIF:&nbsp;
							<input type="text" value="<%=Apr.nullToEmpty(conservatoria.getNif()) %>" name="nifCons" id="nifCons" maxlength="9" size="9"
								onkeypress="return ValidateInput('integer',document.init,'nifCons','Nif',0,9,0,true,event);"></input>
						</div>
						<div class="caixa">
							Email:&nbsp;
							<input type="text" value="<%=Apr.nullToEmpty(conservatoria.getEmail()) %>" name="emailCons" id="emailCons" maxlength="50" size="35"></input>
						</div>
						<div class="caixa">
							Morada:&nbsp;
							<input type="text" value="<%=Apr.nullToEmpty(conservatoria.getMorada()) %>" name="moradaCons" id="moradaCons" maxlength="300" size="50"></input>
						</div>
					<%} else if(perfil.equals(Constants.PERFIL_ADMIN)){ %>
						<div class="caixa">
							Nome:&nbsp;
							<%=Apr.value(conservatoria.getNome()) %>
						</div>
						<div class="caixa"> 
							Arquivo:
							<%if(conservatoria.getArquivo()==null || conservatoria.getArquivo()==0){%>
								Não
							<%} else if(conservatoria.getArquivo()!=null && conservatoria.getArquivo()==1){%>
								Sim
							<%}%>
						</div>
						<div class="caixa">
							NIF:&nbsp;
							<%=Apr.value(conservatoria.getNif()) %>
						</div>
						<div class="caixa">
							Email:&nbsp;
							<%=Apr.value(conservatoria.getEmail()) %>
						</div>
						<div class="caixa">
							Morada:&nbsp;
							<%=Apr.value(conservatoria.getMorada()) %>
						</div>
					<%} %>
					<div class="caixa">
						Feriado Local:&nbsp;
						<input type="text" name="feriadoCons" value="<%=Apr.nullToEmpty(conservatoria.getFeriadoLocal()) %>" id="feriadoCons" maxlength="5" size="5" 
							onmouseover="Tip('dd-mm', WIDTH, 100, OFFSETX, -8, OFFSETY, 8)" onmouseout="UnTip()"></input>
					</div>
					<br/>
					<h4><a href="javascript:validaDadosConservatoria('<%=perfil %>');">Actualizar Dados da Conservatória</a>
						<span class="go"><img src="../includes/images/go.gif" alt=" " /></span></h4>
					<br/> 
				
				<%} else if(perfil.equals(Constants.PERFIL_SUPERADMIN)){ %>

					<div class="caixa">
						Nome:&nbsp;
						<%=Apr.nullToEmpty(conservatoria.getNome()) %>
					</div>
					<br/>
					<%if("permanente".equals(inactivacao)){ %>
						<h4><a href="javascript:validaInactivacaoConservatoria();">Confirmar Eliminação da Conservatória</a>
							<span class="go"><img src="../includes/images/go.gif" alt=" " /></span></h4>
						<br/>
					<%} else if("temporaria".equals(inactivacao)){ %>
						<h4>Período de Inactividade:</h4>
						<br/>
						<div class="corpo_coluna">
							<label for="data_inicio_inactivacao">Início:</label>
							<br/>
							<input name="data_inicio_inactivacao" id="data_inicio_inactivacao" type="text" value="<%=Apr.nullToEmpty(data_inicio_inactivacao) %>" maxlength="10" size="10" />
							<img src="../includes/images/scw.gif" class="calendariopic" alt="Abrir calendário" title="Abrir calendário" onclick="scwShow(scwID('data_inicio_inactivacao'),event);" />
							<div class="exemplo">DD-MM-AAAA</div>
						</div>
						<div class="corpo_coluna">
							<label for="data_fim_inactivacao">Fim:</label>
							<br/>
							<input name="data_fim_inactivacao" id="data_fim_inactivacao" type="text" value="<%=Apr.nullToEmpty(data_fim_inactivacao) %>" maxlength="10" size="10"/>
							<img src="../includes/images/scw.gif" class="calendariopic" alt="Abrir calendário" title="Abrir calendário" onclick="scwShow(scwID('data_fim_inactivacao'),event);" />
							<div class="exemplo">DD-MM-AAAA</div>
						</div>
						<br class="break" /><br/>
						<div class="corpo_coluna">
							<label for="motivo_inactivacao">Motivo:</label><br/>
							<textarea onblur="stripHTML(this)" id="motivo_inactivacao" name="motivo_inactivacao" rows="5" cols="70" ><%=Apr.nullToEmpty(motivo_inactivacao) %></textarea>
						</div>
						<br class="break"/><br/>
						<h4><a href="javascript:validaInactivacaoTemporaria();">Confirmar Inactivação Temporária da Conservatória</a>
							<span class="go"><img src="../includes/images/go.gif" alt=" " /></span></h4>
						<br/>
					<%} %>
				
				<%} %>
				
			<%} %>
		</div>
	</div>
	<div class="right">
		<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="../includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
		<br/>
	</div>
</div>
</form>
<%@include file='footer.jsp'%>