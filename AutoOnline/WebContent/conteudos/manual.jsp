<%@ page contentType="text/html; charset=UTF-8" %>
<%response.setCharacterEncoding("UTF-8"); 
request.setCharacterEncoding("UTF-8"); %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setBundle basename="novabase.itij.autoonline.properties.content" var="content"/>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<%@page import="application.properties.Constants"%>
<html xmlns="http://www.w3.org/1999/xhtml" xml:lang="pt" lang="pt">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<title><fmt:message bundle="${content}" key="header.title" /></title>

<link href="<%= request.getContextPath() %>/includes/styles.css" rel="stylesheet" type="text/css" />
<script src="<%= request.getContextPath() %>/includes/resizer.js" type="text/javascript"></script>
<script src="<%= request.getContextPath() %>/includes/popup.js" type="text/javascript"></script>
<script src="<%= request.getContextPath() %>/includes/areas.js" type="text/javascript"></script>
<script type="text/javascript"><!--//--><![CDATA[//><!--
history.forward();
//--><!]]></script>
</head>
<body>
<div class="mainwrapper" id="wrapper">
	<div class="top" id="top">
		<div class="image_banner">
		<a class="posabs" name="Apoio" href="#Menu" accesskey="1"><img src="<%= request.getContextPath() %>/includes/images/spacer.gif" width="1" height="1" alt="Menu de apoio, seleccione para saltar este menu" /></a>				
		<ul class="menuajuda">
			<%if(session.getAttribute("certificado")!=null){ %>
				<li class="first color"><a href="<%= request.getContextPath() %>/Certificados/CertificadosController?action=logout"><fmt:message bundle="${content}" key="header.logout" /></a></li>
				<li><a href="<%= request.getContextPath() %>/Certificados/CertificadosController?action=faq"><fmt:message bundle="${content}" key="header.faqs" /></a></li>
				<li><a href="<%= request.getContextPath() %>/Certificados/CertificadosController?action=contactos"><fmt:message bundle="${content}" key="header.contacts" /></a></li>
			<%}else if(session.getAttribute("NifUser")!=null){ %>
				<li class="first color"><a href="<%= request.getContextPath() %>/Contribuintes/ContribuintesController?action=logout"><fmt:message bundle="${content}" key="header.logout" /></a></li>
				<li><a href="<%= request.getContextPath() %>/Contribuintes/ContribuintesController?action=faq"><fmt:message bundle="${content}" key="header.faqs" /></a></li>
				<li><a href="<%= request.getContextPath() %>/Contribuintes/ContribuintesController?action=contactos"><fmt:message bundle="${content}" key="header.contacts" /></a></li>
			<%}else if(session.getAttribute("login")!=null){ %>
				<li class="first color"><a href="<%= request.getContextPath() %>/Conservatorias/ConservatoriasController?action=logout"><fmt:message bundle="${content}" key="header.logout" /></a></li>
				<li><a href="<%= request.getContextPath() %>/Conservatorias/ConservatoriasController?action=faq"><fmt:message bundle="${content}" key="header.faqs" /></a></li>
				<li><a href="<%= request.getContextPath() %>/Conservatorias/ConservatoriasController?action=contactos"><fmt:message bundle="${content}" key="header.contacts" /></a></li>
			<%}else{ %>
				<li class="first"><a href="<%= request.getContextPath() %>/FrontOfficeController?action=faq"><fmt:message bundle="${content}" key="header.faqs" /></a></li>
				<li><a href="<%= request.getContextPath() %>/FrontOfficeController?action=contactos"><fmt:message bundle="${content}" key="header.contacts" /></a></li>
			<%} %>
			<%if(Constants.LANGUAGE_PT.equals((String)session.getAttribute("language"))){ %>
				<li><a href="<%= request.getContextPath() %>/FrontOfficeController?action=changeLanguage&language=en_EN">English Version</a></li>
			<%}else if(Constants.LANGUAGE_EN.equals((String)session.getAttribute("language"))){ %>
				<li><a href="<%= request.getContextPath() %>/FrontOfficeController?action=changeLanguage&language=pt_PT">Versão Portuguesa</a></li>
			<%} %>			
		</ul>
		<div class="banner" id="manual">
			<a href="<%= request.getContextPath() %>/FrontOfficeController"><img src="<%= request.getContextPath() %>/includes/images/logo_autoonline.gif" alt="<fmt:message bundle="${content}" key="header.title" />" class="img_banner00" /></a><br/>
       	</div>
		<a class="posabs" name="Menu" href="#Corpo" accesskey="2"><img src="<%= request.getContextPath() %>/includes/images/spacer.gif" width="1" height="1" alt="Menu principal, seleccione para saltar este menu" /></a>				

	</div>
</div>




	  <div class="corpo">
		<div class="middle_2col">
		<a class="posabs" name="Corpo" href="#Dta" accesskey="4"><img src="<%= request.getContextPath() %>/includes/images/spacer.gif" width="1" height="1" alt="Zona central, seleccione para saltar esta zona" /></a>			
		<div class="path" >
			voltar para: <%if(session.getAttribute("login")!=null) {%><a href="../Conservatorias/ConservatoriasController?action=backpedidosconsulta">Conservatórias</a>
						<%}else{%><a href="../FrontOfficeController">página inicial</a><%} %> » manual de utilização <!-- InstanceEndEditable -->
		  </div>
			<img src="../includes/images/spacer.gif" width="369px" height="1px" alt=" " />
			<h1><!-- InstanceBeginEditable name="titulo" -->Manual de Utilização<!-- InstanceEndEditable --></h1>
			<!-- InstanceBeginEditable name="corpo" -->
		<p>Aplicação Cartão de Cidadão.</p>
		<br/>
		<ul class="lista">
		  <li><a href="#um">1. Introdução</a></li>
			  <ul class="lista">
				  <li><a href="#um1">1.1. O que é o Cartão de Cidadão</a></li>
		      </ul>
	      <li><a href="#dois">2. Aplicação Cartão de Cidadão</a></li>
	      	  <ul class="lista">
				  <li><a href="#dois1">2.1. Instalação</a></li>
					<ul class="lista">
					  <li><a href="#dois1-1">2.1.1. Microsoft Windows</a></li>
					  <li><a href="#dois1-2">2.1.2. Linux</a></li>
					  	<ul class="lista">
						  <li><a href="#dois1-2-1">2.1.2.1. Ubuntu</a></li>
						  <li><a href="#dois1-2-2">2.1.2.2. Caixa Mágica 11 / Linius 2006 e OpenSuse 10.1</a></li>
			      		</ul>
		      		</ul>
		      	  <li><a href="#dois2">2.2. Elementos do Cartão</a></li>
		      	  	<ul class="lista">
					  <li><a href="#dois2-1">2.2.1. Certificados</a></li>
					  <li><a href="#dois2-2">2.2.2. Códigos PIN</a></li>
					</ul>
				  <li><a href="#dois3">2.3. Funcionalidades</a></li>
		      	  	<ul class="lista">
					  <li><a href="#dois3-1">2.3.1. Aplicação da Área de Notificação</a></li>
					  	<ul class="lista">
						  <li><a href="#dois3-1-1">2.3.1.1. Configuração</a></li>
						  <li><a href="#dois3-1-2">2.3.1.2. Gestão de Certificados</a></li>
						  <li><a href="#dois3-1-3">2.3.1.3. Gestão de Códigos PIN</a></li>
			      		</ul>
			      	  <li><a href="#dois3-2">2.3.2. Aplicação Cartão de Cidadão</a></li>
			      	  	<ul class="lista">
						  <li><a href="#dois3-2-1">2.3.2.1. Consulta de dados do Cartão</a></li>
						  <li><a href="#dois3-2-2">2.3.2.2. Consulta Morada</a></li>
						  <li><a href="#dois3-2-3">2.3.2.3. Certificados</a></li>
						  <li><a href="#dois3-2-4">2.3.2.4. Códigos PIN</a></li>
						  <li><a href="#dois3-2-5">2.3.2.5. Bloco de Notas</a></li>
			      		</ul>
					</ul>
		      </ul>
	      <li><a href="#tres">3. O Cartão de Cidadão com Outras Aplicações</a></li>
	      	<ul class="lista">
				  <li><a href="#tres1">3.1.Assinatura de Documentos</a></li>
					<ul class="lista">
					  <li><a href="#tres1-1">3.1.1. Microsoft Word</a></li>
					  <li><a href="#tres1-2">3.1.2. Adobe Acrobat</a></li>
		      		</ul>
		      	  <li><a href="#tres2">3.2. Assinatura de E-Mails</a></li>
		      	  	<ul class="lista">
					  <li><a href="#tres2-1">3.2.1. Microsoft Outlook</a></li>
					  <li><a href="#tres2-2">3.2.2. Mozilla Thunderbird</a></li>
					</ul>
				  <li><a href="#tres3">3.3. Autenticação em Sítios Web</a></li>
		      	  	<ul class="lista">
					  <li><a href="#tres3-1">3.3.1. Internet Explorer</a></li>
					  <li><a href="#tres3-2">3.3.2. Mozilla Firefox</a></li>
					</ul>
		      </ul>
	      <li><a href="#quarto">4. O Leitor do Cartão de Cidadão</a></li>
	      	<ul class="lista">
				  <li><a href="#quarto1">4.1. O que é e para que serve o Leitor do Cartão de Cidadão</a></li>
		      	  <li><a href="#quarto2">4.2. Instalação do Leitor do Cartão de Cidadão</a></li>
		      </ul>
	    </ul>
		<!-- InstanceEndEditable -->
		
		<ul class="lista">
		  
		  	<br/>
			<div class="break"></div>
		  	<br/>
		  
		  <li id="um">
		  	<h2>1. Introdução</h2><br/>
		  	
		  	<h3 id="um1">1.1. O que é o Cartão de Cidadão</h3><br/>
		  	<p>O Cartão de Cidadão é o novo documento de identificação civil emitido pela República Portuguesa que:</p><br/>
			<p>• Substitui os principais cartões de identificação do cidadão perante a 
			Administração Pública (os direitos e deveres que o cidadão goza em cada um 
			destes organismos não estão expressos no documento):</p><br/>
			<p>o Bilhete de Identidade;</p>
			<p>o Cartão de Segurança Social;</p>
			<p>o Cartão do Contribuinte;</p>
			<p>o Cartão do Serviço Nacional de Saúde.</p><br/>
			<p>• Serve como documento oficial de identificação com valor legal em território 
			nacional e nos países onde o atual Bilhete de Identidade tem esta função, 
			servindo como documento de viagem no espaço Schengen;</p><br/>
			<p>• Possibilita, devido à sua vertente eletrónica, a autenticação eletrónica do 
			seu titular, bem como a assinatura eletrónica qualificada sobre documentos, 
			através da utilização de certificados digitais, permitindo a sua utilização com 
			igual valor legal nos canais não presenciais.</p><br/>
			<p><a href="#manual">voltar ao índice</a></p>
		  </li>
		  
		  	<br/>
			<div class="break"></div>
		  	<br/>
		  	
		  <li id="dois">
		  	<h2>2. Aplicação Cartão de Cidadão</h2><br/>
		  	
		  	<h3 id="dois1">2.1. Instalação</h3><br/>
		  	<p>A Aplicação Cartão de Cidadão é suportada nos seguintes sistemas operativos:</p><br/>
			<p>• Microsoft Windows XP</p>
			<p>• Microsoft Windows Server 2003</p>
			<p>• Microsoft Windows 2000 SP3</p>
			<p>• Red Hat Enterprise Linux WS 4 Update 4</p>
			<p>• OpenSuse 10.2</p>
			<p>• Ubuntu 6.10</p>
			<p>• Fedora Core 6</p>
			<p>• Caixa Mágica 11</p><br/>
			<p><a href="#manual">voltar ao índice</a></p><br/><br/>
			
			<h3 id="dois1-1">2.1.1. Microsoft Windows</h3><br/>

			<p>Nota: É necessário ter permissões de administrador no computador onde será instalada a Aplicação do Cartão de Cidadão</p><br/>
			<p>Execute o ficheiro de instalação e siga os seguintes passos:</p><br/>
			<p>1. Seleccione o idioma da instalação.</p>
			<p>2. O programa de configuração iniciará a preparação da instalação, após a qual 
			é apresentado o ecrã de boas vindas. Clique em "Seguinte".</p>
			<p>3. Após ler atentamente o contrato de licença, seleccione a opção "Aceito os 
			termos do contrato de licença" e clique em "Seguinte".</p>
			<p>4. O programa de configuração inicia a instalação e após terminar, clique em 
			"Concluir".</p><br/>
			<p>Os seguintes elementos são criados pela instalação da Aplicação Cartão de Cidadão:</p><br/>
			<p>• Grupo no Menu Iniciar</p>
			<p>• Atalho no Ambiente de Trabalho</p>
			<p>• Ícone na Área de Notificação</p><br/>
			<p><a href="#manual">voltar ao índice</a></p><br/><br/>
			
			<h3 id="dois1-2">2.1.2. Linux</h3><br/>
			
			<b id="dois1-2-1">2.1.2.1. Ubuntu</b><br/><br/>
			
			<p>Nota: É necessário ter permissões de super-utilizador (i.e. root) para instalar a Aplicação Cartão de Cidadão.</p><br/>
			<p>A aplicação Cartão de Cidadão necessita das seguintes aplicações e bibliotecas:</p><br/>
			<p>• Extração dos ficheiros de instalação:</p>
			<p>- Tar - <a href="http://www.gnu.org/software/tar/" target="_blank">http://www.gnu.org/software/tar/</a></p>
			<p>- Gzip - <a href="http://www.gzip.org/" target="_blank">http://www.gzip.org/</a></p><br/>
			<p>• Funcionamento:</p>
			<p>- Qt 4.2.2 (Core + GUI) - <a href="http://www.trolltech.com/products/qt/" target="_blank">http://www.trolltech.com/products/qt/</a></p>
			<p>- Pcsc-lite v1.3.2 - <a href="https://alioth.debian.org/projects/pcsclite/" target="_blank">https://alioth.debian.org/projects/pcsclite/</a></p>
			<p>- libjasper v1.701</p>
			<p>- libcrypto 0.98 (pode ser encontrado no pacote OpenSSL - <a href="http://www.openssl.org/source/" target="_blank">http://www.openssl.org/source/</a>)</p><br/>
			<p>Para instalar a Aplicação Cartão de Cidadão:</p><br/>
			<p>1. Extraia os ficheiros de instalação executando numa janela terminal: $ tar xfz xxxxxxxxxxxx.tar.gz</p>
			<p>2. O conteúdo é extraído para o diretório "Cartao_de_Cidadao".</p>
			<p>3. Aceda ao novo diretório e execute o script "install.sh" para iniciar a instalação: $ sudo ./install.sh</p><br/>
			<p>Para executar a aplicação: </p><br/>
			<p>• pteidgui – Executa a Aplicação Cartão de Cidadão</p>
			<p>• pteidtrayapplet – Executa a Aplicação da Área de Notificação</p><br/>
			<p><a href="#manual">voltar ao índice</a></p><br/><br/>
			
			<b id="dois1-2-2">2.1.2.2. Caixa Mágica 11 / Linius 2006 e OpenSuse 10.1</b><br/><br/>

			<p>Instalação automática da aplicação do Cartão de Cidadão</p><br/>
			<p>1. Abrir o gestor de pacotes (Synaptic) através do menu Sistema -> Synaptic.</p>
			<p>2. Insira a palavra-chave de administrador (root) quando solicitado e pressione OK.</p>
			<p>3. Confirmar que possui o repositório de Contribuições ativo no Synaptic. Para tal, seleccione a opção Repositórios a 
			partir do menu Configurações e ative (caso se encontre desativado) o repositório das contribuições.</p>
			<p>4. Pressione o botão Recarregar para atualizar as listas de pacotes e aguardar alguns instantes. Posteriormente, pressione 
			o botão Procurar e introduzir a expressão cartão_de_cidadao conforme ilustra a figura em baixo e pressionar Procurar.</p>
			<p>5. Após a pesquisa deverá surgir na aplicação o resultado da procura. Pressionar com o botão direito do rato sobre o pacote 
			cartão_de_cidadao e seleccionar a opção Marcar para instalação.</p>
			<p>6. Consoante os pacotes já instalados no sistema, o Synaptic poderá ter que instalar pacotes adicionais pelo que bastará 
			seleccionar a opção Marcar caso surja a janela Marcar alterações adicionais necessárias?</p>
			<p>7. Finalmente pressione o botão Aplicar para iniciar a instalação do(s) pacote(s). 
			Aguarde a conclusão da instalação e no final poderá fechar a aplicação Synaptic. 
			Poderá agora iniciar a aplicação através do menu Produtividade -> Portugal eID GUI.</p><br/>
			<p>Instalação manual do pacote cartão_de_cidadao</p><br/>
			<p>NOTA: Apenas deverá utilizar este método de instalação caso seja um utilizador 
			com experiência em sistemas Linux. </p><br/>
			<p>Para instalar manualmente o pacote do cartão de cidadão, efetue o download do 
			pacote rpm para Caixa Mágica 11 / Linius 2006 a partir da seção de downloads da 
			página <a href="http://www.cartaodecidadao.pt" target="_blank">www.cartaodecidadao.pt</a>.</p><br/>
			<p>Após efetuado o download do pacote abra uma consola e efetue os seguintes comandos:</p><br/>
			<p>sudo rpm –Uvh /"localização do pacote"/cartao_de_cidadao-1.13-0.i586.rpm</p><br/>
			<p>Insira a palavra-chave de administrador (root) quando for solicitado. Exemplo:</p><br/>
			<p>sudo rpm –Uvh /home/utilizador/Desktop/cartao_de_cidadao-1.13-0.i586.rpm</p><br/>
			<p>Caso as dependências deste pacote não se encontrem satisfeitas, a instalação falhará indicando quais os pacotes em falta 
			que deverão ser instalados. Caso contrário, o pacote será instalado e poderá iniciar a aplicação do Cartão de Cidadão a 
			partir do menu Produtividade -> Portugal eID GUI.</p><br/>
			<p><a href="#manual">voltar ao índice</a></p><br/><br/>

			<h3 id="dois2">2.2. Elementos do Cartão</h3><br/>

			<h3 id="dois2-1">2.2.1. Certificados</h3><br/>

			<p>A Certificação Digital permite que informações transitem pela Internet com maior 
			segurança assim como garantir, com certeza, quem foi o autor de uma transação ou de uma mensagem, 
			ou, ainda, manter dados confidenciais protegidos contra a leitura por pessoas não autorizadas.</p><br/>
			<p>Estes são só alguns exemplos do que pode fazer com um certificado digital:</p><br/>
			<p>• Assinar digitalmente qualquer arquivo de computador que seja um documento, e-mail ou programa 
			no caso de um documento, tendo a mesma validade jurídica de um documento assinado à mão.</p>
			<p>• Autenticação de cliente num servidor HTTPS (Apache, IIS).</p><br/>
			<p>O Cartão de Cidadão contém dois tipos de certificados que podem ser utilizados pelo cidadão:</p><br/>
			<p>• Autenticação: Permite autenticar o cidadão num sítio web seguro.</p>
			<p>• Assinatura: Permite assinar documentos e ficheiros, assegurando a sua integridade e 
			comprovando a identidade do autor.</p><br/>
			<p>Cada vez que um cartão é introduzido os certificados são automaticamente copiados 
			para o repositório de certificados do Windows.</p><br/>
			<p>Em ambiente Linux, visto não haver um repositório central de certificados, estes não são registados e são lidos do cartão. Por 
			este motivo todas as opções relativas a registo e remoção de certificados estão ausentes na versão Linux da Aplicação Cartão de Cidadão.</p><br/>
			<p><a href="#manual">voltar ao índice</a></p><br/><br/>
 
			<h3 id="dois2-2">2.2.2. Códigos PIN</h3><br/>

			<p>Um código PIN é uma palavra passe numérica composta por 4 a 8 dígitos que é 
			entregue ao possuidor do cartão e que permite autenticá-lo junto do sistema.</p><br/>
			<p>O código secreto é pessoal e intransmissível e deverá ser memorizado. Nunca, em 
			circunstância alguma, divulgue o código PIN. Assim que receber o código secreto memorize-o e destrua o envelope de informação 
			do mesmo. Caso pretenda guardá-lo, não o deixe em lugar visível e/ou facilmente acessível. Não deve igualmente 
			escrever o Código secreto no próprio cartão, nem em qualquer outro documento que tenha junto do cartão.</p><br/>
			<p>Se pretender alterar o código pessoal, não utilize conjugações de fácil apropriação (por exemplo, o ano de 
			nascimento ou o dia e mês de aniversário).</p><br/>
			<p>O Cartão de Cidadão inclui três Códigos PIN:</p><br/>
			<p>• PIN de Assinatura – Código solicitado quando desejar assinar digitalmente 
			um documento ou mensagem </p>
			<p>• PIN de Autenticação – Código solicitado para autenticação num sítio web ou 
			aplicação que utilize o Cartão de Cidadão, e para guardar informação na Pasta Pessoal</p>
			<p>• PIN de Morada – Código necessário para aceder à morada no Cartão de Cidadão</p><br/>
			<p><a href="#manual">voltar ao índice</a></p><br/><br/>
 
 			<h3 id="dois3">2.3. Funcionalidades</h3><br/>

			<h3 id="dois3-1">2.3.1. Aplicação da Área de Notificação</h3><br/>

			<p>A aplicação da Área de Notificação é iniciada automaticamente após a instalação e 
			cada vez que iniciar o Windows, e é representada por um ícone de um leitor de 
			cartões, na área de notificação do Windows. Através do ícone mostrado na área de notificação 
			poderá verificar o estado do leitor e do cartão:</p><br/>
			<p>• Cartão de Cidadão detetado</p>
			<p>• Leitor vazio</p>
			<p>• Nenhum leitor detetado</p>
			<p>• Cartão desconhecido ou inserido na posição incorreta</p><br/>
			<p>Ao clicar com botão direito do rato terá acesso ao menu:</p><br/>
			<p>Este menu permite-lhe configurar a aplicação da área de notificação, assim como 
			efetuar a gestão de Certificados no Windows e Códigos PIN do cartão.</p><br/>
			<p><a href="#manual">voltar ao índice</a></p><br/><br/>

 			<b id="dois3-1-1">2.3.1.1. Configuração</b><br/><br/>

			<p>Este ecrã permite-lhe definir a forma como os Certificados são registados e 
			removidos quando insere e remove o cartão, se deve ser mostrada a fotografia ao 
			inserir o cartão, e qual o leitor de cartão a ser usado.</p><br/>
			<p>Nota: Por omissão, apenas a opção de "Registar Certificados quando o Cartão for introduzido" está ativada.</p><br/>
			<p>As opções registo e remoção de certificados aplicam-se apenas aos certificados 
			pessoais, que serão registados ou removidos automaticamente do repositório de 
			certificados do Windows.</p><br/>
			<p>A seção de "Leitor de Cartão" permite-lhe seleccionar qual o leitor de cartões será utilizado pela aplicação de 
			Cartão de Cidadão. Caso nenhum leitor esteja disponível para seleção, certifique-se que o leitor se encontra bem 
			inserido na porta USB e se os controladores estão corretamente instalados no Windows.</p><br/>
			<p><a href="#manual">voltar ao índice</a></p><br/><br/>

 			<b id="dois3-1-2">2.3.1.2. Gestão de Certificados</b><br/><br/>

			<p>Neste ecrã poderá verificar quais os certificados pessoais de Cartão de Cidadão 
			registados no Windows:</p><br/>
			<p>Ao seleccionar um certificado tem opção de "Remover" (do repositório de 
			certificados do Windows) ou "Ver", que abrirá uma janela com informações 
			detalhadas sobre o certificado, tais como a versão ou a validade. </p><br/>
			<p>Nota: A remoção dos certificados do Repositório de Certificados do Windows 
			impossibilita a sua utilização por programas que recorram a esta store (i.e. Internet 
			Explorer, Microsoft Word).</p><br/>
			<p>Caso remova os certificados poderá voltar registá-los novamente através do 
			separador "Certificados" da Aplicação Cartão de Cidadão.</p><br/>
			<p><a href="#manual">voltar ao índice</a></p><br/><br/>
			
			<b id="dois3-1-3">2.3.1.3. Gestão de Códigos PIN</b><br/><br/>

			<p>Neste ecrã poderá testar e alterar os códigos PIN do Cartão de Cidadão assim 
			como verificar o número de tentativas restantes.</p><br/>
			<p>Seleccionar o tipo de PIN e clicar em "Introduzir Código PIN" permite-lhe 
			simular uma situação em que lhe é solicitado o PIN.</p><br/>
			<p>Ao clicar em "Alterar Código PIN" poderá alterar o código.</p><br/>
			<p><a href="#manual">voltar ao índice</a></p><br/><br/>

 			<h3 id="dois3-2">2.3.2. Aplicação Cartão de Cidadão</h3><br/>

			<p>A Aplicação Cartão de Cidadão pode ser iniciada através do Menu Iniciar do 
			Windows ou através do atalho no Ambiente de Trabalho. A barra de ferramentas tem três botões:</p><br/>
			<p>- Recarregar cartão: Instrui a aplicação a detetar novamente o cartão.</p>
			<p>- Sair da Aplicação: Encerra a aplicação.</p>
			<p>- Acerca: Informação acerca da versão da aplicação.</p><br/>
			<p>Para configurar a aplicação, aceda a Ferramentas | Parâmetros, onde poderá definir 
			qual o leitor a ser usado e limpar a informação que é guardada em memória cache (Ex: Fotografia):</p><br/>
			<p>O menu Idioma permite-lhe seleccionar o idioma da interface da Aplicação Cartão de Cidadão e da 
			Aplicação da Área de Notificação.</p><br/>
			<p><a href="#manual">voltar ao índice</a></p><br/><br/>

			<b id="dois3-2-1">2.3.2.1. Consulta de dados do Cartão</b><br/><br/>

			<p>Ao iniciar a aplicação verá o separador "Identificação Civil", que contém os dados identificativos do detentor do cartão.</p><br/>
			<p>O separador "Outros Dados" contém informações como o Nº de Identificação Fiscal, o Nº de Segurança Social ou o 
			Número de Utente do Serviço Nacional de Saúde, assim como informações sobre a emissão do Cartão.</p><br/>
			<p><a href="#manual">voltar ao índice</a></p><br/><br/>
			
			<b id="dois3-2-2">2.3.2.2. Consulta Morada</b><br/><br/>

			<p>O separador "Morada" permite-lhe consultar a morada do detentor do cartão.
			Ao clicar no separador "Morada" ser-lhe-á solicitado o Código PIN de Morada.</p><br/>
			<p>Insira o seu Código PIN e clique em "OK". A morada ficará disponível para consulta.</p><br/>
			<p><a href="#manual">voltar ao índice</a></p><br/><br/>

			<b id="dois3-2-3">2.3.2.3. Certificados</b><br/><br/>

			<p>Neste separador poderá verificar quais os certificados incluídos no cartão. Seleccione 
			um certificado e prima "Detalhes" para aceder a mais informações sobre o 
			certificado, tais como a Data de validade, entre outras.</p><br/>
			<p>Caso os certificados não tenham sido previamente registados poderá fazê-lo 
			seleccionando um certificado e premindo "Registar". Caso este botão não esteja 
			disponível, o certificado já foi registado. </p><br/>
			<p>Nota: É necessário registar os certificados em ambiente Windows para que aplicações que recorrem 
			à Certificate Store os puderem utilizar.</p><br/>
			<p><a href="#manual">voltar ao índice</a></p><br/><br/>
			
			<b id="dois3-2-4">2.3.2.4. Códigos PIN</b><br/><br/>

			<p>Ao seleccionar um tipo de código PIN, poderá verificar qual o estado do código,
			nomeadamente o número de tentativas restantes ou se este se encontra bloqueado.</p><br/>
			<p>Utilizando os botões disponíveis ao seleccionar um código PIN, poderá efetuar as seguintes ações:</p><br/>
			<p>• Verificar o Código PIN: Permite-lhe simular uma situação em que lhe é solicitado o código PIN e 
			verificar se código está correto</p>
			<p>• Alterar o Código PIN: Permite-lhe alterar o código PIN</p><br/>
			<p><a href="#manual">voltar ao índice</a></p><br/><br/>
			
			<b id="dois3-2-5">2.3.2.5. Bloco de Notas</b><br/><br/>

			<p>Esta pasta permite-lhe guardar até 1000 bytes de texto no seu Cartão de Cidadão.
			Cada caráter ocupa 1 byte enquanto que carateres acentuados ou certos símbolos
			poderão ocupar até 4 bytes.</p><br/>
			<p><a href="#manual">voltar ao índice</a></p>
 		</li>
		  
		  	<br/>
			<div class="break"></div>
		  	<br/>
		  	
		<li id="tres">
			<h2>3.O Cartão de Cidadão com Outras Aplicações</h2><br/>

			<h3 id="tres1">3.1. Assinatura de Documentos</h3><br/>
			
			<h3 id="tres1-1">3.1.1. Microsoft Word</h3><br/>
			
		  	<p>1. Após redigir e gravar o seu documento, aceda ao menu Ferramentas | Opções | Segurança.</p>
			<p>2. Clique em "Assinaturas Digitais" e "Adicionar". Seleccione o certificado de assinatura.</p>
			<p>3. Ser-lhe-á solicitado que insira o seu Código PIN de Assinatura. Insira o seu Código PIN de Assinatura e clique "OK".</p>
			<p>4. Poderá confirmar se o documento foi assinado através da barra de título e do Ícone no canto inferior direito.</p><br/>
			<p><a href="#manual">voltar ao índice</a></p><br/><br/>

			<h3 id="tres1-2">3.1.2. Adobe Acrobat</h3><br/>
			
		  	<p>Para configurar o Adobe Acrobat para assinar digitalmente documentos:</p><br/>
			<p>1. Aceda ao menu Edit | Preferences e clique em "Security" no menu lateral.</p>
			<p>2. Clique em "Advanced Preferences", abra o separador "Windows Integration" 
			e coloque um visto na opção "Enable import and use of identities from the 
			Windows Certificate Store".</p>
			<p>3. Abra um novo documento e clique em "Sign" e "Sign this Document…".</p>
			<p>4. No ecrã de aviso clique em "Continue Signing".</p>
			<p>5. Seleccione a forma como pretende adicionar a assinatura ao documento</p>
			<p>6. Seleccione o Certificado de Assinatura do Cartão de Cidadão e clique "OK".</p>
			<p>7. Seleccione o motivo para assinar o documento (facultativo) e clique em "Sign 
			and Save As", que lhe permite gravar o documento assinado como um novo documento.</p>
			<p>8. Seleccione a pasta onde guardar o novo documento e clique em "OK". Ser-
			lhe-á solicitado o seu Código PIN de Assinatura.</p>
			<p>9. Insira o Código PIN e clique "OK".</p><br/>
			<p><a href="#manual">voltar ao índice</a></p><br/><br/>
			
			<h3 id="tres2">3.2. Assinatura de E-Mails</h3><br/>
			
			<h3 id="tres2-1">3.2.1. Microsoft Outlook</h3><br/>
			
		  	<p>Antes de utilizar o Cartão de Cidadão com o Microsoft Outlook é necessário 
		  	instalar a Aplicação de Parametrização do Microsoft Outlook.</p><br/>
			<p>1. Clique em "Aplicação de Parametrização do Outlook" no grupo Cartão de 
			Cidadão | Utilitários no Menu Iniciar.</p>
			<p>2. Prima "Instalar" e "Terminar" quando a instalação for concluída.</p><br/>
			<p>Para assinar e-mail digitalmente no Microsoft Outlook siga os seguintes passos:</p><br/>
			<p>1. Abra o Outlook, e no menu Ferramentas | Opções | Segurança.</p>
			<p>2. Clique em "Definições". No campo "Nome das definições de segurança" 
			escreva "Cartão de Cidadão" (sem aspas).</p>
			<p>3. Em "Certificado de assinatura" clique em "Escolher" e seleccione o seu 
			Certificado de Assinatura.</p>
			<p>4. Clique "OK" e crie um novo e-mail. Clique no botão "Assinatura digital" 
			e envie o e-mail. Ser-lhe-á solicitado que insira o seu Código PIN de Assinatura.</p>
			<p>5. Insira o seu Código PIN e clique em "OK". O e-mail será enviado.</p><br/>
			<p><a href="#manual">voltar ao índice</a></p><br/><br/>
 
 			<h3 id="tres2-2">3.2.2. Mozilla Thunderbird</h3><br/>
			
		  	<p>Para assinar e-mail digitalmente no Mozilla Thunderbird siga os seguintes passos:</p><br/>
			<p>1. Windows – Aceda ao menu Ferramentas | Opções | Privacidade e clique em 
			“Disp. de segurança”. Linux – Aceda ao menu Editar | Preferências | Privacidade | Security e 
			prima “Disp. de segurança”.</p>
			<p>2. Clique em “Carregar” e no campo “Nome do módulo” escreva "Cartão de Cidadão” (sem aspas) e no campo "Nome de arquivo do módulo” escreva: 
			Windows – pteidpkcs11.dll. Linux – /usr/local/lib/libpteidpkcs11.so</p>
			<p>3. Aceda ao menu Ferramentas | Configurar contas | Segurança e clique em 
			"Seleccionar” na seção "Assinatura digital”. </p>
			<p>4. Seleccione o Certificado de Assinatura e clique "OK”.</p>
			<p>5. Ser-lhe-á perguntado se deseja configurar um certificado de encriptação. 
			Clique em "Cancelar”.</p>
			<p>6. Quando criar uma nova mensagem seleccione "Assinar digitalmente” no 
			botão "Segurança”.</p>
			<p>7. Quando clicar em "Enviar agora” ser-lhe-á solicitado o seu Código PIN de Assinatura. 
			Insira o PIN e clique "OK” para completar o envio do e-mail.</p><br/>
			<p><a href="#manual">voltar ao índice</a></p><br/><br/>
		
			<h3 id="tres3">3.3. Autenticação em Sítios Web</h3><br/>
			
			<h3 id="tres3-1">3.3.1. Internet Explorer</h3><br/>
			
		  	<p>Visto que o Internet Explorer utiliza o repositório de certificados do Windows não é necessária qualquer configuração prévia.
			Quando aceder a um sítio web que solicite um certificado de autenticação ser-lhe-á solicitado o Código PIN de Autenticação.</p><br/>
			<p><a href="#manual">voltar ao índice</a></p><br/><br/>
		
			<h3 id="tres3-2">3.3.2. Mozilla Firefox</h3><br/>
			
		  	<p>Para se autenticar em sítios web utilizando o Mozilla Firefox é necessário efetuar a seguinte configuração:</p><br/>
		  	<p>1. Windows –-Aceda ao menu Ferramentas | Opções |Avançado | Cifra e clique 
			em "Dispositivos de segurança". Linux – Aceda ao menu Editar| Preferências| Avançado | Cifra e clique em 
			"Dispositivos de segurança".</p>
			<p>2. Clique em "Carregar" e no campo "Nome do módulo" escreva "Cartão de 
			Cidadão" (sem aspas) e no campo "Nome do ficheiro do módulo" escreva: Windows – pteidpkcs11.dll
			Linux – /usr/local/lib/libpteidpkcs11.so</p>
			<p>3. Após clicar em "OK” ser-lhe-á solicitado que confirme e o botão "OK” estará 
			indisponível durante uns segundos Clique em "OK”.</p><br/>
			<p>Os passos seguintes aplicam-se apenas ao Firefox quando em ambiente Windows:</p><br/>
			<p>4. No menu Ferramentas | Opções |Avançado | Cifra clique em "Ver certificados” 
			e abra o separador "Autoridades”.</p>
			<p>5. Seleccione os certificados "Cartão de Cidadão…” e clique em "Editar”. 
			Coloque um visto nas opções "Este certificado pode identificar sítios web” e 
			"Este certificado pode identificar utilizador de correio eletrónico”. 
			Clique "OK”.</p>
			<p>6. Quando aceder a um site que necessite de um certificado de Autenticação ser-
			lhe-á solicitado o seu Código PIN de Autenticação: insira o Código PIN e clique em "OK".</p><br/>
			<p><a href="#manual">voltar ao índice</a></p>
		</li>		
		  
		  	<br/>
			<div class="break"></div>
		  	<br/>
		  	
		<li id="quarto">
			<h2>4.O Leitor do Cartão de Cidadão</h2><br/>

			<h3 id="quarto1">4.1.O que é e para que serve o Leitor do Cartão de Cidadão</h3><br/>
			
			<p>Para usar o Cartão de Cidadão através do computador pessoal é necessário que este possua um dispositivo de leitura.</p><br/>
			<p>O Leitor do Cartão de Cidadão é um periférico de um computador pessoal, que lê (e escreve, sempre que aplicável), por 
			contacto com o Chip, o seu conteúdo através de uma aplicação própria para o efeito. Tecnicamente é um leitor de SMARTCARDs, 
			não sendo exclusivo o seu uso pelo Cartão de Cidadão.</p><br/>
			<p>O Chip do Cartão não tem bateria (energia própria) pelo que a energia necessária ao seu funcionamento é fornecida pelo 
			Leitor, através do computador a que está ligado.</p><br/>
			<p>O Leitor é assim um instrumento de leitura e escrita (se permitido), de uso não 
			exclusivo (pode ler outros cartões SMARTCARD) do Cartão de Cidadão do seu 
			titular.</p><br/>
			<p>O Leitor é essencial para quem pretenda relacionar-se eletronicamente com entidades públicas e privadas 
			que disponibilizem ou venham a disponibilizar serviços eletrónicos através da Internet, a partir dum computador 
			pessoal. É igualmente essencial para que a aplicação do Cartão de Cidadão possa interagir localmente com o Cartão de Cidadão.</p><br/>
			<p>Para conhecer as características técnicas dos Leitores de Cartões de Cidadão, consulte o site <a href="http://www.cartaodecidadao.pt" target="_blank">www.cartaodecidadao.pt</a> e 
			seleccione na área de "Manuais Técnicos" o documento "Características Técnicas dos Leitores Base (Desktop) do Cartão de Cidadão".</p><br/>
			<p><a href="#manual">voltar ao índice</a></p><br/><br/>
			
			<h3 id="quarto2">4.2.Instalação do Leitor do Cartão de Cidadão</h3><br/>

			<p>Antes de adquirir o seu Leitor de SmartCard, certifique-se que ele é compatível com o Cartão de Cidadão 
			(ler nota final do ponto anterior). Se adquirir o Leitor ao Balcão do Cartão de Cidadão, essa garantia é 
			naturalmente assegurada e as indicações de instalação estão incluídas na respetiva caixa do equipamento. 
			Para instalação dos Drivers, caso seja necessária alguma ação, siga as instruções indicadas pela marca do 
			leitor de SmartCard.</p><br/>
			<p>Dica para os utilizadores de Caixa Mágica 11 / Linius 2006 e OpenSuse 10.1: caso não existam drivers na marca 
			do seu leitor de cartões, poderá tentar instalar os seguintes pacotes:</p><br/>
			<p>• pcsc-ccid.</p>
			<p>• pcsc-gempc.</p><br/>
			<p>Poderá instalar estes pacotes através do synaptic exatamente da mesma forma 
			utilizada para a instalação do pacote cartão_de_cidadao. Bastará alterar no 
			passo 3 a expressão a procurar, introduzindo (em vez de cartão_de_cidadao) 
			a expressão pcsc-ccid.</p><br/>
			<p><a href="#manual">voltar ao índice</a></p><br/><br/>	
		  </li>
	    </ul>	
		
		</div>
		<div class="right">
			<a class="posabs" name="Dta" href="#Apoio" accesskey="5"><img src="<%= request.getContextPath() %>/includes/images/spacer.gif" width="1" height="1" alt="Zona lateral direita, seleccione para saltar esta zona" /></a>
			
        
			
					<br/>
					<!-- InstanceBeginEditable name="dta" -->
		<!-- InstanceEndEditable -->
		</div>
	  </div>
<%if(session.getAttribute("certificado")!=null){ %>
	<%@include file='../Certificados/footer.jsp'%>
<%}else if(session.getAttribute("NifUser")!=null){ %>
	<%@include file='../Contribuintes/footer.jsp'%>
<%}else if(session.getAttribute("login")!=null){ %>
	<%@include file='../Conservatorias/footer.jsp'%>
<%}else{ %>
	<%@include file='../footer.jsp'%>
<%} %>