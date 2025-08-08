package novabase.itij.autoonline.web;

import java.io.IOException;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import novabase.itij.autoonline.web.cmd.ArquivoAlteraDetalheCommand;
import novabase.itij.autoonline.web.cmd.ArquivoDetalheCommand;
import novabase.itij.autoonline.web.cmd.CertificadoCommand;
import novabase.itij.autoonline.web.cmd.ConteudosAvisosCommand;
import novabase.itij.autoonline.web.cmd.ConteudosFAQsCommand;
import novabase.itij.autoonline.web.cmd.ConteudosNoticiasCommand;
import novabase.itij.autoonline.web.cmd.DistribuicaoPedidosCommand;
import novabase.itij.autoonline.web.cmd.DownloadCommand;
import novabase.itij.autoonline.web.cmd.GestaoArquivoCommand;
import novabase.itij.autoonline.web.cmd.GestaoPedidosCommand;
import novabase.itij.autoonline.web.cmd.LoginCommand;
import novabase.itij.autoonline.web.cmd.ManutencaoConservatoriasCommand;
import novabase.itij.autoonline.web.cmd.PedidoAlteraDetalheCommand;
import novabase.itij.autoonline.web.cmd.PedidoCertidaoCommand;
import novabase.itij.autoonline.web.cmd.PedidoDetalheResumidoCommand;
import novabase.itij.autoonline.web.cmd.PedidoPrintCommand;
import novabase.itij.autoonline.web.cmd.PedidosConsultaAllCommand;
import novabase.itij.autoonline.web.cmd.PedidosConsultaIMSCommand;
import novabase.itij.autoonline.web.cmd.PostaisCommand;
import novabase.itij.autoonline.web.cmd.StatsCASACommand;
import novabase.itij.autoonline.web.cmd.StatsCommand;
import novabase.itij.autoonline.web.cmd.UsersCommand;

import org.apache.log4j.Logger;

import application.properties.AppProperties;
import application.properties.Constants;
import novabase.itij.autoonline.web.cmd.GestaoNotificacoesCommand;
import novabase.itij.autoonline.web.cmd.NotificacaoDetalheCommand;
import novabase.itij.autoonline.web.cmd.PedidoComplementoPreparoCommand;

/**
 * Servlet implementation class for Servlet: ConservatoriasController
 *
 */
public class ConservatoriasController extends BaseController {

    private static final long serialVersionUID = 8008580711201039677L;
    private static Logger logger = Logger.getLogger(ConservatoriasController.class);

    /* (non-Java-doc)
     * @see javax.servlet.http.HttpServlet#HttpServlet()
     */
    public ConservatoriasController() {
        super();
    }

    protected void execute(String action, HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setCharacterEncoding("UTF-8");
        request.setCharacterEncoding("UTF-8");

        String page = "/Conservatorias/login.jsp";
        HttpSession session = request.getSession(true);
        String perfil = (String) session.getAttribute("perfil");
        //String id = (String) session.getAttribute("idFeriado");
        AppProperties appProperties = new AppProperties();

        if (action == null) {
            dispacth(page, request, response);
            return;
        }

        if (action.equals("login")) {
            if (session.getAttribute("perfil") != null) {
                if (Constants.PERFIL_CASA.equals(perfil) || Constants.PERFIL_GRAL.equals(perfil)) {
                    dispacth(StatsCASACommand.execute(request, response), request, response);
                } else {
                    dispacth(PedidosConsultaAllCommand.execute(request, response), request, response);
                }
                return;
            }
        } else if (action.equals("dologin")) {
            dispacth(LoginCommand.execute(request, response), request, response);
            return;
        }

        if (session.getAttribute("perfil") == null) {
            logger.info("Sessão expirada. Efectuar novo login");
            //request.setAttribute("errorMessage", "error.message68");
            dispacth(page, request, response);
            return;
        }

        if (action.equals("pedidosconsulta")) {
            removeSessions(request, response);
            dispacth(PedidosConsultaAllCommand.execute(request, response), request, response);
            return;
        }
        if (action.equals("pedidosconsultaIMS")) {
            removeSessions(request, response);
            dispacth(PedidosConsultaIMSCommand.execute(request, response), request, response);
            return;
        } else if (action.equals("backpedidosconsulta")) {
            removeSessions(request, response);
            if (Constants.PERFIL_CASA.equals(perfil) || Constants.PERFIL_GRAL.equals(perfil)) {
                dispacth("/Conservatorias/estatisticaCASA.jsp", request, response);
            } else {
                dispacth(PedidosConsultaAllCommand.executeBack(request, response), request, response);
            }
            return;
        } else if (action.equals("backrelatorio")) {
            removeSessionsDetalhe(request, response);
            dispacth(StatsCommand.executeBack(request, response), request, response);
            return;
        } else if (action.equals("displaytable")) {
            if (Constants.PERFIL_CASA.equals(perfil) || Constants.PERFIL_GRAL.equals(perfil)) {
                dispacth("/Conservatorias/estatisticaCASA.jsp", request, response);
            } else {
                dispacth("/Conservatorias/pedidosConsulta.jsp", request, response);
            }
            return;
        } else if (action.equals("pedidodetalhe")) {
            dispacth(PedidoDetalheResumidoCommand.execute(request, response), request, response);
            return;
        } else if (action.equals("alteradetalhe")) {
            dispacth(PedidoAlteraDetalheCommand.execute(request, response), request, response);
            return;
        }else if(action.equals("doComplementoPreparo")){
            dispacth(PedidoComplementoPreparoCommand.execute(request, response), request, response);
            return;
        } else if (action.equals("pedidoprint") || action.equals("verregistocomprovativo")) {
            dispacth(PedidoPrintCommand.execute(request, response), request, response);
            return;
        } else if (action.equals("stats")) {
            removeSessions(request, response);
            dispacth(StatsCommand.execute(request, response), request, response);
            return;
        } else if (action.equals("download")) {
            dispacth(DownloadCommand.execute(request, response), request, response);
            return;
        } else if (action.equals("usersConsulta")) {
            removeSessions(request, response);
            dispacth(UsersCommand.executeConsulta(request, response), request, response);
            return;
        } else if (action.equals("usersApaga")) {
            dispacth(UsersCommand.executeApaga(request, response), request, response);
            return;
        } else if (action.equals("usersCria")) {
            dispacth(UsersCommand.executeCria(request, response), request, response);
            return;
        } else if (action.equals("usersPerfil")) {
            dispacth(UsersCommand.executePerfil(request, response), request, response);
            return;
        } else if (action.equals("usersResetPass")) {
            dispacth(UsersCommand.executeResetPassword(request, response), request, response);
            return;
        } else if (action.equals("usersAtribuirPerfilAdmin")) {
            dispacth(UsersCommand.executeAtribuiPerfilAdmin(request, response), request, response);
            return;
        } else if (action.equals("usersConsultarDetalheAdmin")) {
            dispacth(UsersCommand.executeConsultarDetalheUserAdmin(request, response), request, response);
            return;
        } else if (action.equals("usersAlterarDadosAdmin")) {
            dispacth(UsersCommand.executeAlterarDadosAdmin(request, response), request, response);
            return;
        } else if (action.equals("gestaoPedidos")) {
            dispacth(GestaoPedidosCommand.execute(request, response), request, response);
            return;
        } else if (action.equals("gestaoPedidosAtrasoAmaAdmin")) {
            dispacth(GestaoPedidosCommand.executeAtrasoAmaAdmin(request, response), request, response);
            return;
        } else if (action.equals("logout")) {
            session.invalidate();
            response.sendRedirect(getServletContext().getContextPath());
            return;
        } else if (action.equals("contactos")) {
            response.sendRedirect(getServletContext().getContextPath() + "/conteudos/contactos.jsp");
            return;
        } else if (action.equals("faq")) {
            response.sendRedirect(getServletContext().getContextPath() + "/conteudos/faq.jsp");
            return;
        } else if (action.equals("acessibilidade")) {
            response.sendRedirect(getServletContext().getContextPath() + "/conteudos/acessibilidade.jsp");
            return;
        } else if (action.equals("gestaoarquivo")) {
            if ("0".equals((String) session.getAttribute("acedearquivo"))) {
                dispacth(PedidosConsultaAllCommand.execute(request, response), request, response);
                return;
            }
            dispacth(GestaoArquivoCommand.execute(request, response), request, response);
            return;
        } else if (action.equals("backgestaoarquivo")) {
            removeSessionsDetalhe(request, response);
            dispacth(GestaoArquivoCommand.executeBack(request, response), request, response);
            return;
        } else if (action.equals("arquivodetalhe")) {
            if ("0".equals((String) session.getAttribute("acedearquivo"))) {
                dispacth(PedidosConsultaAllCommand.execute(request, response), request, response);
                return;
            }
            dispacth(ArquivoDetalheCommand.execute(request, response), request, response);
            return;
        } else if (action.equals("displaytablearquivo")) {
            dispacth("/Conservatorias/gestaoArquivo.jsp", request, response);
            return;
        } else if (action.equals("arquivoalteradetalhe")) {
            dispacth(ArquivoAlteraDetalheCommand.execute(request, response), request, response);
            return;
        } else if (action.equals("pesquisaestatica")) {
            dispacth(GestaoArquivoCommand.executePesquisaEstatica(request, response), request, response);
            return;
        } else if (action.equals("statsCASA")) {
            dispacth(StatsCASACommand.execute(request, response), request, response);
            return;
        } else if (action.equals("postais")) {
            dispacth("/Conservatorias/postais.jsp", request, response);
            return;
        } else if (action.equals("certificados")) {
            removeSessions(request, response);
            dispacth("/Conservatorias/certificados.jsp", request, response);
            return;
        } else if (action.equals("documentossearch")) {
            dispacth(CertificadoCommand.executeSearch(request, response), request, response);
            return;
        } else if (action.equals("documentosalterar")) {
            dispacth(CertificadoCommand.executeChange(request, response), request, response);
            return;
        } else if (action.equals("postaisadd")) {
            dispacth(PostaisCommand.executeAdd(request, response), request, response);
            return;
        } else if (action.equals("postaissearch")) {
            dispacth(PostaisCommand.executeSearch(request, response), request, response);
            return;
        } else if (action.equals("postaisalterar")) {
            dispacth(PostaisCommand.executeChange(request, response), request, response);
            return;
        } else if (action.equals("administracao")) {
            dispacth("/Conservatorias/administracao.jsp", request, response);
            return;
        } else if (action.equals("manutencaoConservatorias")) {
            removeSessions(request, response);
            dispacth(ManutencaoConservatoriasCommand.executeConsulta(request, response), request, response);
            return;
        } else if (action.equals("actualizaConservatorias")) {
            dispacth(ManutencaoConservatoriasCommand.executeActualizarConservatoria(request, response), request, response);
            return;
        } else if (action.equals("consultaIMS")) {
            String enderecoAcessoSIFF = appProperties.getPropertyValue("AO_ENDERECO_ACESSO_SIFF");
            if (enderecoAcessoSIFF != null && !enderecoAcessoSIFF.isEmpty()) {
                request.setAttribute("enderecoAcessoSIFF", enderecoAcessoSIFF);
            }
            dispacth("/Conservatorias/consultaIMS.jsp", request, response);
            return;
        } else if (action.equals("consultaDetalheIMS")) {
            dispacth("/Conservatorias/consultaDetalheIMS.jsp", request, response);
            return;
        } else if (action.equals("criarConservatoria")) {
            dispacth(ManutencaoConservatoriasCommand.executeCriarConservatoria(request, response), request, response);
            return;
        } else if (action.equals("inactivarConservatoria")) {
            dispacth(ManutencaoConservatoriasCommand.executeInactivarConservatoria(request, response), request, response);
            return;
        } else if (action.equals("inactivarTemporariamente")) {
            dispacth(ManutencaoConservatoriasCommand.executeInactivarTemporariamente(request, response), request, response);
            return;
        } else if (action.equals("listarInactivacao")) {
            dispacth(ManutencaoConservatoriasCommand.listarPeriodosInactivacao(request, response), request, response);
            return;
        } else if (action.equals("eliminaInactivacao")) {
            dispacth(ManutencaoConservatoriasCommand.eliminarFeriado(request, response), request, response);
            return;
        } else if (action.equals("distribuicaoPedidos")) {
            removeSessions(request, response);
            dispacth(DistribuicaoPedidosCommand.execute(request, response), request, response);
            return;
        } else if (action.equals("uploadDistribuicao")) {
            dispacth(DistribuicaoPedidosCommand.executeUpload(request, response), request, response);
            return;
        } else if (action.equals("downloadDistribuicao")) {
            dispacth(DistribuicaoPedidosCommand.executeDownload(request, response), request, response);
            return;
        } else if (action.equals("confirmaUpdateDistribuicao")) {
            dispacth(DistribuicaoPedidosCommand.executeConfirmaUpdateDistribuicao(request, response), request, response);
            return;
        } else if (action.equals("certidaoPermanente")) {
            String timestamp = Long.toString(new Date().getTime());
            request.setAttribute("requestTimestamp", timestamp);
            session.setAttribute("sessionTimestamp", request.getAttribute("requestTimestamp"));
            dispacth("/Conservatorias/criacaoCertidao.jsp", request, response);
            return;
        } else if (action.equals("criarCertidaoPermanente")) {
            dispacth(PedidoCertidaoCommand.executeBackoffice(request, response), request, response);
            return;
        } else if (action.equals("pesquisarCertidaoPermanente")) {
            String timestamp = Long.toString(new Date().getTime());
            request.setAttribute("requestTimestamp", timestamp);
            session.setAttribute("sessionTimestamp", request.getAttribute("requestTimestamp"));
            dispacth(PedidoCertidaoCommand.executeBackofficePesquisar(request, response), request, response);
            return;
        } else if (action.equals("estatisticaCertidaoPermanente")) {
            dispacth(PedidoCertidaoCommand.executeBackofficeEstatistica(request, response), request, response);
            return;
        } else if (action.equals("displayEstatisticaCertidaoPermanente")) {
            dispacth("/Conservatorias/criacaoCertidao.jsp", request, response);
            return;
        } else if (action.equals("displayPesquisaCertidaoPermanente")) {
            dispacth("/Conservatorias/criacaoCertidao.jsp", request, response);
            return;
        } else if (action.equals("conteudos")) {
            dispacth("/Conservatorias/conteudos.jsp", request, response);
            return;
        } else if (action.equals("conteudosAvisos")) {
            dispacth(ConteudosAvisosCommand.execute(request, response), request, response);
            return;
        } else if (action.equals("conteudosFAQs")) {
            dispacth(ConteudosFAQsCommand.execute(request, response), request, response);
            return;
        } else if (action.equals("uploadConteudosFAQs")) {
            dispacth(ConteudosFAQsCommand.executeUpload(request, response), request, response);
            return;
        } else if (action.equals("updateConteudosFAQs")) {
            dispacth(ConteudosFAQsCommand.executeUpdate(request, response), request, response);
            return;
        } else if (action.equals("conteudosNoticias")) {
            dispacth(ConteudosNoticiasCommand.execute(request, response), request, response);
            return;
        } else if (action.equals("displayConteudosNoticias")) {
            dispacth("/Conservatorias/conteudosNoticias.jsp", request, response);
            return;
        } else if (action.equals("detalheConteudosNoticiasNova")) {
            dispacth("/Conservatorias/conteudosNoticiasDetalhe.jsp", request, response);
            return;
        } else if (action.equals("insertConteudosNoticias")) {
            dispacth(ConteudosNoticiasCommand.executeInsert(request, response), request, response);
            return;
        } else if (action.equals("detalheConteudosNoticias")) {
            dispacth(ConteudosNoticiasCommand.executeGetConteudoById(request, response), request, response);
            return;
        } else if (action.equals("updateConteudosNoticias")) {
            dispacth(ConteudosNoticiasCommand.executeUpdate(request, response), request, response);
            return;
        } else if (action.equals("updateConteudosAvisos")) {
            dispacth(ConteudosAvisosCommand.executeUpdate(request, response), request, response);
            return;
        } else if (action.equals("gestaonotificacoes")) {
            dispacth(GestaoNotificacoesCommand.execute(request, response), request, response);
            return;
        } else if (action.equals("backgestaonotificacoes")) {
            dispacth(GestaoNotificacoesCommand.executeBack(request, response), request, response);
            return;
        } else if (action.equals("displaytablenotificacoes")) {
            dispacth("/Conservatorias/gestaoNotificacoes.jsp", request, response);
            return;
        } else if (action.equals("notificacaodetalhe") || action.equals("efetuarNotificacao") || action.equals("cartanotificacao")
                || action.equals("ultimanotificacaodetalhe") || action.equals("confirmarNotificacao") || action.equals("inativarNotificacao") || action.equals("criarNotificacao")) {
            dispacth(NotificacaoDetalheCommand.execute(request, response), request, response);
            return;
        }

        dispacth(page, request, response);
        return;
    }

    public static void removeSessions(HttpServletRequest request, HttpServletResponse response) {

        HttpSession session = request.getSession();

        session.removeAttribute("tabelaEstatistica");
        session.removeAttribute("listaTotalBackoffice");
        session.removeAttribute("listaTotalContabilidade");
        session.removeAttribute("alerta_pedidos");
        session.removeAttribute("listaUtilizadoresP");
        session.removeAttribute("listaArquivo");
        session.removeAttribute("listaConservatorias");
        session.removeAttribute("listaCASAadesao");
        session.removeAttribute("distribuicaoUpload");
        session.removeAttribute("distribuicao");
        session.removeAttribute("listaConservatoriasUser");
        session.removeAttribute("listaChavesCertidoesBackoffice");
        session.removeAttribute("listaCertificados");
        session.removeAttribute("listaNotificacoes");

        removeSessionsDetalhe(request, response);
    }

    public static void removeSessionsDetalhe(HttpServletRequest request, HttpServletResponse response) {

        HttpSession session = request.getSession();

        session.removeAttribute("pedidoDetalhe");
        session.removeAttribute("pedido");
        session.removeAttribute("pedido2");
        session.removeAttribute("comprador");
        session.removeAttribute("vendedor");
        session.removeAttribute("repComprador");
        session.removeAttribute("repVendedor");
        session.removeAttribute("utilizador");
        session.removeAttribute("docs");
        session.removeAttribute("refMb");
        session.removeAttribute("requerente");
        session.removeAttribute("proprietario");
        session.removeAttribute("representante");
        session.removeAttribute("notificado");
        session.removeAttribute("favorecido");
        session.removeAttribute("factura");
        session.removeAttribute("sujActivo");
        session.removeAttribute("sujPassivo");
        session.removeAttribute("listaDocumentos");
        session.removeAttribute("representante_comprador");
        session.removeAttribute("validacoes");
        session.removeAttribute("intervSujA");
        session.removeAttribute("intervSujP");
        session.removeAttribute("intervSujL");
        session.removeAttribute("intervSujU");
        session.removeAttribute("intervRepA");
        session.removeAttribute("intervRepP");
        session.removeAttribute("intervRepL");
        session.removeAttribute("nomeConservatoriaArquivo");
        session.removeAttribute("codConservatoriaArquivo");
        session.removeAttribute("tipo");
    }
}
