package novabase.itij.autoonline.web.cmd;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

import novabase.itij.autoonline.business.BusinessConservatorias;
import novabase.itij.autoonline.business.BusinessUtilizadores;
import novabase.itij.autoonline.data.Conservatoria;
import novabase.itij.autoonline.data.Utilizadores;

import application.properties.Constants;

public class UsersCommand {

    private final static Logger logger = Logger.getLogger(UsersCommand.class);

    public static String executeConsulta(HttpServletRequest request, HttpServletResponse response) {

        HttpSession session = request.getSession();

        String perfil = (session.getAttribute("perfil") == null) ? "" : (String) session.getAttribute("perfil");

        ArrayList<Utilizadores> utilizadores = new ArrayList<Utilizadores>();
        String listaConservatoriasUser = "";
        String codigoConserv = (String) request.getParameter("codigoConserv");

        BusinessUtilizadores bu = new BusinessUtilizadores();

        listaConservatoriasUser = obtemListaConserv(perfil, codigoConserv, (String) session.getAttribute("entidade"));

        try {
            if (codigoConserv != null) {
                utilizadores = bu.obtemListaUtilizadores(codigoConserv, perfil);
            }

        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            return ErrorPageCommand.execute(request, response);
        }

        session.setAttribute("listaConservatoriasUser", listaConservatoriasUser);
        session.setAttribute("listaUtilizadoresP", utilizadores);

        return "/Conservatorias/listaUtilizadoresAdmin.jsp";
    }

    public static String executeApaga(HttpServletRequest request, HttpServletResponse response) {

        HttpSession session = request.getSession();

        String codigoUser = (String) request.getParameter("codigoUser");
        BusinessUtilizadores bu = new BusinessUtilizadores();
        try {
            bu.apagaUtilizador(codigoUser, (String) session.getAttribute("login"));
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            return ErrorPageCommand.execute(request, response);
        }

        return "/Conservatorias/ConservatoriasController?action=usersConsulta";
    }

    public static String executeCria(HttpServletRequest request, HttpServletResponse response) {

        HttpSession session = request.getSession();

        String perfil = (session.getAttribute("perfil") == null) ? "" : (String) session.getAttribute("perfil");

        String msgCriacao = "";
        String codigoConserv = (String) request.getParameter("codigoConserv");
        String perfilUser = (request.getParameter("perfilUser") == null) ? "" : (String) request.getParameter("perfilUser");
        String listaConservatoriasUser = obtemListaConserv(perfil, codigoConserv, (String) session.getAttribute("entidade"));

        Utilizadores newUtilizador = new Utilizadores();

        String rparameter = (request.getParameter("rparameter") == null) ? "" : (String) request.getParameter("rparameter");
        if (rparameter.equals("1")) {
            BusinessUtilizadores bu = new BusinessUtilizadores();

            newUtilizador.setLogin(request.getParameter("codigo_utilizador"));
            newUtilizador.setNome(request.getParameter("nome_utilizador"));
            newUtilizador.setEmail(request.getParameter("email_utilizador"));
            newUtilizador.setPassword(request.getParameter("nova_password"));
            newUtilizador.setCodConservatoria(codigoConserv);
            newUtilizador.setPerfil(perfilUser);
            try {
                msgCriacao = bu.criaUtilizador(newUtilizador, (String) session.getAttribute("login"));
            } catch (Exception e) {
                logger.error(e.getMessage(), e);
                return ErrorPageCommand.execute(request, response);
            }
            if (msgCriacao.equals("")) {
                return "/Conservatorias/ConservatoriasController?action=usersConsulta";
            }
        }

        request.setAttribute("listaConservatoriasUser", listaConservatoriasUser);
        request.setAttribute("msgCriacao", msgCriacao);
        request.setAttribute("newUtilizador", newUtilizador);

        return "/Conservatorias/novoUtilizador.jsp";
    }

    public static String executePerfil(HttpServletRequest request, HttpServletResponse response) {

        HttpSession session = request.getSession();

        String mensagemErro = "";
        Utilizadores utilizador = new Utilizadores();
        BusinessUtilizadores bu = new BusinessUtilizadores();
        try {
            utilizador = bu.obtemDetalheUtilizador((String) session.getAttribute("login"));
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            return ErrorPageCommand.execute(request, response);
        }

        String rparameter = (request.getParameter("rparameter") == null) ? "" : (String) request.getParameter("rparameter");
        if (rparameter.equals("1")) {

            utilizador.setNome((request.getParameter("nome_utilizador")).replace("'", "''"));
            utilizador.setEmail(request.getParameter("email_utilizador"));
            try {
                mensagemErro = bu.alteraDetalheUtilizador(utilizador, request.getParameter("password_actual"), request.getParameter("nova_password"));

                // Sempre que altera a password, é obrigatório o login com a nova password
                if (mensagemErro != null && mensagemErro.equals("OK")) {
                    request.setAttribute("alteraPassword", "A sua password foi alterada com sucesso. Por favor, aceda ao BackOffice com a sua nova password.");
                    session.removeAttribute("alteraPassword");
                    return LoginCommand.execute(request, response);
                }
            } catch (Exception e) {
                logger.error(e.getMessage(), e);
                return ErrorPageCommand.execute(request, response);
            }

        }

        request.setAttribute("mensagemErro", mensagemErro);
        request.setAttribute("utilizador", utilizador);

        return "/Conservatorias/perfil_utilizador.jsp";
    }

    public static String executeResetPassword(HttpServletRequest request, HttpServletResponse response) {

        HttpSession session = request.getSession();

        String codigoUser = (String) request.getParameter("codigoUser");
        BusinessUtilizadores bu = new BusinessUtilizadores();
        try {
            bu.resetPasswordUtilizador(codigoUser, (String) session.getAttribute("login"));
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            return ErrorPageCommand.execute(request, response);
        }

        return "/Conservatorias/ConservatoriasController?action=usersConsulta";
    }

    public static String executeAtribuiPerfilAdmin(HttpServletRequest request, HttpServletResponse response) {

        HttpSession session = request.getSession();

        try {

            final String profile = (String) session.getAttribute("perfil");
            final String login = (String) session.getAttribute("login");
            final String userCode = (String) request.getParameter("codigoUser");

            if (!Constants.PERFIL_SUPERADMIN.equals(profile)) {
                throw new SecurityException("User " + login + " with profile: " + profile + " has no permissions to give super user privileges to: " + userCode);
            }

            new BusinessUtilizadores().atribuiPerfilAdmin(userCode, login);

        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            return ErrorPageCommand.execute(request, response);
        }

        return "/Conservatorias/ConservatoriasController?action=usersConsulta";
    }

    public static String executeConsultarDetalheUserAdmin(HttpServletRequest request, HttpServletResponse response) {
        String codigoUser = (String) request.getParameter("codigoUser");

        String mensagemErro = "";
        String conservatorias = "";
        String conservatoriaActual = "";
        Utilizadores utilizador = new Utilizadores();
        BusinessUtilizadores bu = new BusinessUtilizadores();
        BusinessConservatorias bc = new BusinessConservatorias();

        try {
            utilizador = bu.obtemDetalheUtilizador(codigoUser);
            conservatorias = bc.getOptionsConservatoria(null);
            conservatoriaActual = bc.obtemNomeConservatoriaPorCodigo(utilizador.getCodConservatoria());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            System.out.println(e.getMessage());
            return ErrorPageCommand.execute(request, response);
        }

        request.setAttribute("mensagemErro", mensagemErro);
        request.setAttribute("utilizador", utilizador);
        request.setAttribute("listaConservatorias", conservatorias);
        request.setAttribute("conservatoriaActual", conservatoriaActual);

        return "/Conservatorias/perfilUtilizadorEdicao.jsp";
    }

    public static String executeAlterarDadosAdmin(HttpServletRequest request, HttpServletResponse response) {

        HttpSession session = request.getSession();
        String login = (String) session.getAttribute("login");
        String codigoUser = (String) request.getParameter("login_utilizador");

        Utilizadores utilizador = new Utilizadores();
        BusinessUtilizadores bu = new BusinessUtilizadores();

        try {
            utilizador = bu.obtemDetalheUtilizador(codigoUser);

            utilizador.setNome(request.getParameter("nome_utilizador"));
            utilizador.setEmail(request.getParameter("email_utilizador"));
            utilizador.setEstado(request.getParameter("estado_utilizador"));
            if (request.getParameter("conservatoria") != null && request.getParameter("conservatoria") != "") {
                utilizador.setCodConservatoria(request.getParameter("conservatoria"));
            }

            bu.alteraUtilizador(utilizador, login);
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            return ErrorPageCommand.execute(request, response);
        }

        return "/Conservatorias/ConservatoriasController?action=usersConsulta";
    }

    private static String obtemListaConserv(String perfil, String codigoConserv, String entidade) {

        String listaConservatoriasUser = "";
        ArrayList<Conservatoria> listaConserv = new ArrayList<Conservatoria>();
        BusinessConservatorias bc = new BusinessConservatorias();

        try {

            if (perfil.equals(Constants.PERFIL_ADMIN)) {
                listaConserv = bc.obtemConservatorias(entidade);

            } else if (perfil.equals(Constants.PERFIL_SUPERADMIN)) {
                listaConserv = bc.obtemConservatorias();
            }

            String selected;
            for (int i = 0; i < listaConserv.size(); i++) {
                if (codigoConserv != null && codigoConserv.equals(listaConserv.get(i).getCodigo())) {
                    selected = "selected";
                } else {
                    selected = "";
                }
                listaConservatoriasUser += "<option " + selected + " value='" + listaConserv.get(i).getCodigo() + "'>" + listaConserv.get(i).getNome() + "</option>";
            }

        } catch (Exception e) {
            logger.error(e.getMessage(), e);
        }

        return listaConservatoriasUser;
    }
}
