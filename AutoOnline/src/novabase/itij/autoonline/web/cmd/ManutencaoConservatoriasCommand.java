package novabase.itij.autoonline.web.cmd;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.StringTokenizer;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.cayenne.access.DataContext;
import org.apache.cayenne.query.SQLTemplate;
import org.apache.log4j.Logger;

import novabase.itij.autoonline.business.BusinessConservatorias;
import novabase.itij.autoonline.data.Conservatoria;
import novabase.itij.autoonline.data.Feriados;

import application.properties.AppProperties;
import application.properties.Constants;
import autoonline.comunicacoes.Comunicacoes;

public class ManutencaoConservatoriasCommand {
	
	private static Logger logger = Logger.getLogger(ManutencaoConservatoriasCommand.class);
	static AppProperties properties = new AppProperties();
	
	public static String executeConsulta(HttpServletRequest request, HttpServletResponse response) {
		
		HttpSession session = request.getSession();		
		String perfil = (session.getAttribute("perfil")==null)?"":(String)session.getAttribute("perfil");
		//String action2 = request.getParameter("subaction");
			
		String codigoConserv = request.getParameter("codigoConserv");
		String entidade = null;
		if(Constants.PERFIL_ADMIN.equals(perfil)) {
			entidade = (String)session.getAttribute("entidade");
		}
	
		String listaConservatorias = null;
		Conservatoria conservatoria = null;
		//obtem dados da conservatoria e lista de conservatorias
		BusinessConservatorias bc = new BusinessConservatorias();	
		ArrayList<Conservatoria> listaConserv = new ArrayList<Conservatoria>();
		try{
			listaConserv = bc.obtemConservatorias(entidade);
			
		}catch (Exception e) {
			logger.error(e.getMessage(), e);
		}		
		
		if(listaConserv.size()==1){
			conservatoria = listaConserv.get(0);
		} else {		
			String selected;
			for (int i = 0; i < listaConserv.size(); i++) {
				if(codigoConserv!=null && codigoConserv.equals(listaConserv.get(i).getCodigo())){
					selected = "selected";
					conservatoria = listaConserv.get(i);
				} else {
					selected = "";
				}
				listaConservatorias += "<option " + selected + " value='" + listaConserv.get(i).getCodigo() + "'>" + listaConserv.get(i).getNome() + "</option>";
			}
		}		
		
		request.setAttribute("inactivacao", request.getParameter("inactivacao"));
		request.setAttribute("conservatoria", conservatoria);
		session.setAttribute("listaConservatorias", listaConservatorias);
				
		return "/Conservatorias/manutencaoConservatoriasAdmin.jsp";
	}
	
	public static String executeActualizarConservatoria(HttpServletRequest request, HttpServletResponse response) {
		
		HttpSession session = request.getSession();		
			
		String entidade = (String)request.getParameter("entConservatoria");
		BusinessConservatorias bc = new BusinessConservatorias();	
		ArrayList<Conservatoria> listaConserv = new ArrayList<Conservatoria>();
		try{
			//obtem conservatoria seleccionada para actualizacao
			listaConserv = bc.obtemConservatorias(entidade);			
		}catch (Exception e) {
			logger.error(e.getMessage(), e);
			return ErrorPageCommand.execute(request,response);
		}		
		Conservatoria conservatoria = null;
		if(listaConserv.size()==1){
			
			conservatoria = listaConserv.get(0);
			String feriadoAnterior = conservatoria.getFeriadoLocal();
				
			if(request.getParameter("nomeCons")!=null){
				conservatoria.setNome(request.getParameter("nomeCons"));
			}
			if(request.getParameter("arquivoCons")!=null){
				conservatoria.setArquivo(Integer.parseInt(request.getParameter("arquivoCons")));
			}
			if(request.getParameter("nifCons")!=null){
				conservatoria.setNif(request.getParameter("nifCons"));
			}
			if(request.getParameter("emailCons")!=null){
				conservatoria.setEmail(request.getParameter("emailCons"));
			}
			if(request.getParameter("moradaCons")!=null){
				conservatoria.setMorada(request.getParameter("moradaCons"));
			}
			conservatoria.setFeriadoLocal(request.getParameter("feriadoCons"));
						
			try {
				//actualiza conservatoria seleccionada
				bc.actualizaConservatoria(conservatoria, feriadoAnterior, (String)session.getAttribute("login"));				
				request.setAttribute("mensagemUpdate", "Os dados da Conservatória foram actualizados com sucesso.");
				if(!feriadoAnterior.equals(request.getParameter("feriadoCons"))){
					sendNotificationEmails(conservatoria.getNome(), (String)session.getAttribute("login"), feriadoAnterior, request.getParameter("feriadoCons"));
				}
				
			} catch (Exception e) {
				logger.error(e.getMessage(), e);
				request.setAttribute("mensagemUpdate", "Não foi possível actualizar os dados. Por favor, tente mais tarde.");
			}			
		
		} else {
			logger.error("Erro na obtenção da Conservatória a actualizar.");
			request.setAttribute("mensagemUpdate", "Não foi possível actualizar os dados. Por favor, tente mais tarde.");
		}
		
		request.setAttribute("conservatoria", conservatoria);		
		return "/Conservatorias/manutencaoConservatoriasAdmin.jsp";
	}
	
	public static String executeCriarConservatoria(HttpServletRequest request, HttpServletResponse response) {
		
		HttpSession session = request.getSession();		
		String perfil = (session.getAttribute("perfil")==null)?"":(String)session.getAttribute("perfil");		
		String msgCriacao="";
		
		if(Constants.PERFIL_SUPERADMIN.equals(perfil)) {
						
			Conservatoria novaConservatoria = new Conservatoria();
			Feriados novoFeriado = new Feriados();
			String localidadeCons = request.getParameter("localidadeCons");
			String feriadoCons = request.getParameter("feriadoCons");
			
			String rparameter = (request.getParameter("rparameter")==null)?"":(String)request.getParameter("rparameter");
			if (rparameter.equals("1")){
				
				novaConservatoria.setCodigo(request.getParameter("codigoCons"));
				novaConservatoria.setNome(request.getParameter("nomeCons"));
				novaConservatoria.setArquivo(Integer.parseInt(request.getParameter("arquivoCons")));
				novaConservatoria.setNif(request.getParameter("nifCons"));
				novaConservatoria.setEmail(request.getParameter("emailCons"));
				novaConservatoria.setMorada(request.getParameter("moradaCons"));
				novaConservatoria.setOrdenacao(request.getParameter("localidadeCons").toLowerCase().replaceAll(" ", ""));
				
				novoFeriado.setFeriado(feriadoCons);
				novoFeriado.setTipoFeriado("L");
				novoFeriado.setCodConservatoria(novaConservatoria.getCodigo());
				
				BusinessConservatorias bc = new BusinessConservatorias();
				try {
					//Cria Conservatoria
					msgCriacao = bc.criaConservatoria(novaConservatoria, novoFeriado, (String)session.getAttribute("login"));						
				} catch (Exception e) {
					logger.error(e.getMessage(), e);
					return ErrorPageCommand.execute(request,response);
				}
				if(msgCriacao.equals("")){
					return "/Conservatorias/ConservatoriasController?action=manutencaoConservatorias";
				}
			}
			
			request.setAttribute("msgCriacao", msgCriacao);
			request.setAttribute("feriadoCons", feriadoCons);
			request.setAttribute("localidadeCons", localidadeCons);
			request.setAttribute("novaConservatoria", novaConservatoria);
			return "/Conservatorias/criaConservatoria.jsp";
		
		} else {			
			return "/Conservatorias/manutencaoConservatoriasAdmin.jsp";
		}			
	}
	
	public static String executeInactivarConservatoria(HttpServletRequest request, HttpServletResponse response) {
		
		HttpSession session = request.getSession();		
		String perfil = (session.getAttribute("perfil")==null)?"":(String)session.getAttribute("perfil");
		
		if(Constants.PERFIL_SUPERADMIN.equals(perfil)) {
		
			String entidade = (String)request.getParameter("entConservatoria");
			BusinessConservatorias bc = new BusinessConservatorias();	
			ArrayList<Conservatoria> listaConserv = new ArrayList<Conservatoria>();
			try{
				//obtem conservatoria seleccionada para inactivacao
				listaConserv = bc.obtemConservatorias(entidade);			
			}catch (Exception e) {
				logger.error(e.getMessage(), e);
				return ErrorPageCommand.execute(request,response);
			}		
			Conservatoria conservatoria = null;
			if(listaConserv.size()==1){
				
				conservatoria = listaConserv.get(0);
				try {
					//inactiva conservatoria seleccionada
					bc.inactivaConservatoria(conservatoria, (String)session.getAttribute("login"));
					request.setAttribute("mensagemUpdate", "A Conservatória foi eliminada com sucesso.");
				} catch (Exception e) {
					logger.error(e.getMessage(), e);
					request.setAttribute("mensagemUpdate", "Não foi possível eliminar a Conservatória. Por favor, tente mais tarde.");
				}
				
			} else {
				logger.error("Erro na obtenção da Conservatória a actualizar.");
				request.setAttribute("mensagemUpdate", "Não foi possível eliminar a Conservatória. Por favor, tente mais tarde.");
			}
			
			//obtem nova lista de conservatorias
			String listaConservatorias = null;
			try{
				listaConserv = bc.obtemConservatorias();				
			}catch (Exception e) {
				logger.error(e.getMessage(), e);
			}
			for (int i = 0; i < listaConserv.size(); i++) {
				listaConservatorias += "<option value='" + listaConserv.get(i).getCodigo() + "'>" + listaConserv.get(i).getNome() + "</option>";
			}
			session.setAttribute("listaConservatorias", listaConservatorias);
		}		
		
		return "/Conservatorias/manutencaoConservatoriasAdmin.jsp";
	}	
	
	public static String executeInactivarTemporariamente(HttpServletRequest request, HttpServletResponse response) {
		
		HttpSession session = request.getSession();		
		String perfil = (session.getAttribute("perfil")==null)?"":(String)session.getAttribute("perfil");
		
		if(Constants.PERFIL_SUPERADMIN.equals(perfil)) {
		
			String entidade = request.getParameter("entConservatoria");
			String data_inicio_inactivacao = request.getParameter("data_inicio_inactivacao");
			String data_fim_inactivacao = request.getParameter("data_fim_inactivacao");
			String motivo_inactivacao = request.getParameter("motivo_inactivacao");
			
			BusinessConservatorias bc = new BusinessConservatorias();			
			try {
				//inactiva temporariamente a conservatoria para o periodo seleccionado
				bc.inactivaTemporariamente(entidade, data_inicio_inactivacao, data_fim_inactivacao, motivo_inactivacao, (String)session.getAttribute("login"));
				request.setAttribute("mensagemUpdate", "A Conservatória foi inactivada com sucesso.");
			} catch (Exception e) {
				logger.error(e.getMessage(), e);
				request.setAttribute("mensagemUpdate", "Não foi possível inactivar a Conservatória. Por favor, tente mais tarde.");
			}
			
			request.setAttribute("inactivacao", "temporaria");
			request.setAttribute("data_inicio_inactivacao", data_inicio_inactivacao);
			request.setAttribute("data_fim_inactivacao", data_fim_inactivacao);
			request.setAttribute("motivo_inactivacao", motivo_inactivacao);
			
			ArrayList<Conservatoria> listaConserv = new ArrayList<Conservatoria>();
			try{
				//obtem conservatoria seleccionada para inactivacao
				listaConserv = bc.obtemConservatorias(entidade);			
			}catch (Exception e) {
				logger.error(e.getMessage(), e);
				return ErrorPageCommand.execute(request,response);
			}		
			Conservatoria conservatoria = null;
			if(listaConserv.size()==1){				
				conservatoria = listaConserv.get(0);
			}			
			request.setAttribute("conservatoria", conservatoria);
		}		
		
		return "/Conservatorias/manutencaoConservatoriasAdmin.jsp";
	}
	
	
	public static String listarPeriodosInactivacao(HttpServletRequest request, HttpServletResponse response) {
		
		HttpSession session = request.getSession();		
		String perfil = (session.getAttribute("perfil")==null)?"":(String)session.getAttribute("perfil");
	
		if(Constants.PERFIL_SUPERADMIN.equals(perfil)) {
		
			String codigoConserv = (request.getParameter("codigoConserv")==null)?"":(String)request.getParameter("codigoConserv");
			//String listaConservatorias = (String) (session.getAttribute("listaConservatorias"));
			
			Calendar cal = Calendar.getInstance();
			SimpleDateFormat sdf = new SimpleDateFormat("ddMMyyyy");
			String dataActual =  sdf.format(cal.getTime());
			
			BusinessConservatorias bc = new BusinessConservatorias();
			
			try{
				//obtem feriados para listar períodos de inactivação de uma conservatória
				ArrayList<Feriados> feriados = bc.obtemDiasInactivacao(codigoConserv,dataActual);
				String descNome = bc.obtemNomeConservatoriaPorCodigo(codigoConserv);
				session.setAttribute("feriados", feriados);
				session.setAttribute("cescolhida",descNome);
				
			}catch (Exception e) {
				logger.error(e.getMessage(), e);
				return ErrorPageCommand.execute(request,response);
			}					
		}		
		
		return "/Conservatorias/listaFeriadosAdmin.jsp";
	}
	
	@SuppressWarnings("unchecked")
	public static String eliminarFeriado(HttpServletRequest request, HttpServletResponse response) {
				
		HttpSession session = request.getSession();		
		String id = request.getParameter("idFeriado");
		
		DataContext context = DataContext.getThreadDataContext();
			
		SQLTemplate sqlTemplateQuery = new SQLTemplate(Feriados.class, 
				"DELETE " +
	            "FROM FERIADOS " +
	            "WHERE ID='"+id+"'");
		
		context.performQuery(sqlTemplateQuery.createQuery(null));
		
		ArrayList<Feriados> feriados = (ArrayList<Feriados>) session.getAttribute("feriados");
		
		for(int i = 0;i < feriados.size();i++){
			if(Integer.toString(feriados.get(i).getId()).equals(id)){
				feriados.remove(i);
				break;
			}
		}
		
		session.setAttribute("feriados", feriados);
			  
		return "/Conservatorias/listaFeriadosAdmin.jsp";
	}

	protected static void sendNotificationEmails(String nomeCons, String user, String feriado1, String feriado2) {
		
		StringTokenizer tokens = new StringTokenizer(properties.getPropertyValue("AO_EMAIL_WARN_LOCAL_HOLIDAY"));		
		while (tokens.hasMoreElements()) {
			
			Calendar cal = Calendar.getInstance();
		    SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm");
		    String data = sdf.format(cal.getTime());

			String email = (String) tokens.nextElement();
			Comunicacoes com = new Comunicacoes(); 
			try {
				com.enviaTempalteAlteracaoFeriadoLocal(email,user,nomeCons,feriado1,feriado2,data);					
			} catch (Exception e) {
				logger.error("Error sending local holiday notification email emailAddr = "+email+
						" | user = "+user+" | nomeCons = "+nomeCons+" | feriado1 = "+feriado1+
						" | feriadoLocal = "+feriado2,e);
			}
		}
	}
}
