package novabase.itij.autoonline.web.cmd;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import novabase.itij.autoonline.Apr;
import novabase.itij.autoonline.data.VoRefMbPedido;

import org.apache.cayenne.access.DataContext;
import org.apache.log4j.Logger;

import application.properties.Constants;
import autoonline.exception.AutoOnlineException;
import autoonline.pedido.Operacoes;

@SuppressWarnings("deprecation")
public class PedidoAlteraDetalheCommand {

	private static Logger logger = Logger.getLogger(PedidoAlteraDetalheCommand.class);
			
	public static String execute(HttpServletRequest request, HttpServletResponse response) {
		
		DataContext context = DataContext.getThreadDataContext();

		HttpSession session = request.getSession();

		//comparar em cada passo se existe outro pedido em sessao
		String timestamp = Apr.nullToEmpty(request.getParameter("requestTimestamp"));
		if (session.getAttribute("sessionTimestamp") != null && !timestamp.equals(session.getAttribute("sessionTimestamp"))) {
	        request.setAttribute("razao", "timestamp");
	        return ErrorPageCommand.execute(request,response);
		}
				
		String login = (String)session.getAttribute("login");
		String perfil = (session.getAttribute("perfil")==null)?"":(String)session.getAttribute("perfil");
		String numPedido=(request.getParameter("numPedido")==null)?"":(String)request.getParameter("numPedido");
		
		String tipoPedidoActo1 = (request.getParameter("tipoPedido")==null)?"":(String)request.getParameter("tipoPedido");
		String tipoPedidoActo2 = (request.getParameter("tipoPedidoActo2")==null)?"":(String)request.getParameter("tipoPedidoActo2");
		
		Integer estadoPedidoActo1=(request.getParameter("estadoPedido")==null)?null:Integer.parseInt(request.getParameter("estadoPedido"));
		Integer estadoPedidoActo2=(request.getParameter("estadoPedidoActo2")==null)?null:Integer.parseInt(request.getParameter("estadoPedidoActo2"));
		
		String motivoActo1 = (request.getParameter("observacoes")==null)?"":(String)request.getParameter("observacoes");
		String motivoActo2 = (request.getParameter("observacoesActo2")==null)?"":(String)request.getParameter("observacoesActo2");
				
		Integer nApresentacaoActo1 = null;
		Integer nApresentacaoActo2 = null;
		
		Integer nContaActo1 = null;
		Integer nContaActo2 = null;
		
		Date dtApresentacaoActo1 = null;
		Date dtApresentacaoActo2 = null;
		
		Date dtNotificacao = null;
		
		String motivoComunicacao = "";
		if ("".equals(motivoActo1) && "".equals(motivoActo2)){
			motivoComunicacao = "";
		}else if(!("".equals(motivoActo1)) && ("".equals(motivoActo2))){
			motivoComunicacao = motivoActo1;
		} else if (("".equals(motivoActo1)) && !("".equals(motivoActo2))){
			motivoComunicacao = motivoActo2;
		} else { 
			// So faz a concatenacao se ambos os motivos estiverem preenchidos
			motivoComunicacao = "<br />" +motivoActo1 + "<br /><br />" + motivoActo2;
		}
		
		int estadoComunicacao = 0;
		
		String descricaoAcerto = (request.getParameter("descricao_acerto")==null)?"":(String)request.getParameter("descricao_acerto");
		Double valorAcerto = null;
		
		SimpleDateFormat formater = new SimpleDateFormat("dd-MM-yyyy");
		SimpleDateFormat formaterTime = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
		
		try{
			if(request.getParameter("data_notificacao")!=null && (!Constants.PERFIL_ADMIN.equals(perfil) || (Constants.PERFIL_ADMIN.equals(perfil) && !("").equals((String)request.getParameter("data_notificacao"))))){
				if(!("").equals((String)request.getParameter("data_notificacao")))
					dtNotificacao = formater.parse((String)request.getParameter("data_notificacao"));
			}
			if(request.getParameter("valor_acerto")!=null && (!Constants.PERFIL_ADMIN.equals(perfil) || (Constants.PERFIL_ADMIN.equals(perfil) && !("").equals((String)request.getParameter("valor_acerto"))))){
				if(!("").equals((String)request.getParameter("valor_acerto")) && !"null".equals((String)request.getParameter("valor_acerto")))
					valorAcerto = Double.parseDouble(request.getParameter("valor_acerto").replace(",", "."));
				else
					valorAcerto = null;
			}
			
			if(Constants.PERFIL_ADMIN.equals(perfil)){
				if(request.getParameter("n_apresentacao")!=null && !("").equals((String)request.getParameter("n_apresentacao"))){
					nApresentacaoActo1 = Integer.parseInt(request.getParameter("n_apresentacao"));
				}
				if(request.getParameter("n_conta")!=null && !("").equals((String)request.getParameter("n_conta"))){
					nContaActo1 = Integer.parseInt(request.getParameter("n_conta"));
				}
				if(request.getParameter("data_apresentacao")!=null && !("").equals((String)request.getParameter("data_apresentacao"))){
					dtApresentacaoActo1 = formaterTime.parse((String)request.getParameter("data_apresentacao"));
				}				
				if(request.getParameter("n_apresentacaoActo2")!=null && !("").equals((String)request.getParameter("n_apresentacaoActo2"))){
					nApresentacaoActo2 = Integer.parseInt(request.getParameter("n_apresentacaoActo2"));
				}	
				if(request.getParameter("n_contaActo2")!=null && !("").equals((String)request.getParameter("n_contaActo2"))){
					nContaActo2 = Integer.parseInt(request.getParameter("n_contaActo2"));
				}
				if(request.getParameter("data_apresentacaoActo2")!=null && !("").equals((String)request.getParameter("data_apresentacaoActo2"))){
					dtApresentacaoActo2 = formaterTime.parse((String)request.getParameter("data_apresentacaoActo2"));
				}
			}			
			
		}catch(NumberFormatException e){
			logger.error(e.getMessage(), e);
			request.setAttribute("mensagemErro","error.message78");
			return ErrorPageCommand.execute(request,response);
		}catch(ParseException e){
			logger.error(e.getMessage(), e);
			request.setAttribute("mensagemErro","error.message79");
			return ErrorPageCommand.execute(request,response);
		}
		
		// Para os actos de 'reserva de propriedade', a data de apresentacao é a data de apresentacao do acto de 'compra e venda' associado
		Operacoes op1 = new Operacoes(login);			

		VoRefMbPedido refMb = null;
		List<String> numPedidosAssociados = null;
		try{
			// Cria pedidos de suprimento caso novo estado seja CORRECTIVO
			List<Map<String, String>> dadosSuprimentos = new ArrayList<Map<String, String>>();
			if(estadoPedidoActo1 == Constants.CORRECTIVO) {
				if("".equals(motivoActo1)) {
					request.setAttribute("mensagemErro","error.message86");
					return ErrorPageCommand.execute(request,response);
				}
				Map<String, String> dadosSuprimento = new HashMap<String, String>();
				dadosSuprimento.put("tipoPedido", tipoPedidoActo1);
				dadosSuprimento.put("motivo", motivoActo1);
				dadosSuprimentos.add(dadosSuprimento);
			}
			if(estadoPedidoActo2 != null && estadoPedidoActo2 == Constants.CORRECTIVO) {
				if("".equals(motivoActo2)) {
					request.setAttribute("mensagemErro","error.message86");
					return ErrorPageCommand.execute(request,response);
				}
				Map<String, String> dadosSuprimento = new HashMap<String, String>();
				dadosSuprimento.put("tipoPedido", tipoPedidoActo2);
				dadosSuprimento.put("motivo", motivoActo2);
				dadosSuprimentos.add(dadosSuprimento);
			}
			if(dadosSuprimentos.size() > 0) {
				numPedidosAssociados = new ArrayList<String>();
				refMb = op1.criaOuAlteraSuprimento(numPedido, dadosSuprimentos, numPedidosAssociados, false);
			}
		}catch(AutoOnlineException e){
			context.rollbackChanges();
			logger.error(e.getMessage(), e);
			request.setAttribute("mensagemErro",e.getErrorCode());
			return ErrorPageCommand.execute(request,response);					
		}catch(Exception e){
			context.rollbackChanges();
			logger.error(e.getMessage(), e);
			return ErrorPageCommand.execute(request,response);
		}
		
		
		try{
			// Actualiza o acto do pedido
			op1.alteraEstadoVoPedido(numPedido, tipoPedidoActo1, login, estadoPedidoActo1, motivoActo1, descricaoAcerto, valorAcerto, nApresentacaoActo1, nContaActo1, dtApresentacaoActo1, dtNotificacao, perfil, false);
		}catch(AutoOnlineException e){
			context.rollbackChanges();
			logger.error(e.getMessage(), e);
			request.setAttribute("mensagemErro",e.getErrorCode());
			return ErrorPageCommand.execute(request,response);
		}catch(Exception e){
			context.rollbackChanges();
			logger.error("Erro na alteração do estado do pedido: numPedido = "+numPedido+" | login = "+login+" | estadoPedidoActo1 = "+estadoPedidoActo1, e);
			request.setAttribute("mensagemErro","error.message80");
			return ErrorPageCommand.execute(request,response);
		}
		
		// Actualiza o segundo acto de um pedido com 2 actos
		if (!"".equals(tipoPedidoActo2) && (estadoPedidoActo2 != null)){
			Operacoes op2 = new Operacoes(login);			
			try{
				op2.alteraEstadoVoPedido(numPedido, tipoPedidoActo2, login, estadoPedidoActo2, motivoActo2, descricaoAcerto, valorAcerto, nApresentacaoActo2, nContaActo2, dtApresentacaoActo2, dtNotificacao, perfil, false);
			}catch(Exception e){
				context.rollbackChanges();
				logger.error(e.getMessage(), e);
				request.setAttribute("mensagemErro","error.message80");
				return ErrorPageCommand.execute(request,response);
			}
		}
		
		// Prepara a mensagem a enviar
		if (!"".equals(tipoPedidoActo2) && (estadoPedidoActo2 != null)){
			if((estadoPedidoActo1 == Constants.CORRECTIVO) || (estadoPedidoActo2 == Constants.CORRECTIVO))
				estadoComunicacao = Constants.CORRECTIVO;
			else if((estadoPedidoActo1 == Constants.CONCLUIDO) && (estadoPedidoActo2 == Constants.CONCLUIDO))
				estadoComunicacao = Constants.CONCLUIDO;
			else if((estadoPedidoActo1 == Constants.RECUSADO) || (estadoPedidoActo2 == Constants.RECUSADO))
				estadoComunicacao = Constants.RECUSADO;	
		}else{
			// se só existe um acto, envia o estado desse acto
			estadoComunicacao = estadoPedidoActo1;
		}
		// Envia a comunicacao da alteracao do estado, se nao for do tipo penhora
		if(!Constants.TIPO_PENHORA.equals(tipoPedidoActo1)){
			try{
				op1.enviaNotificacao(numPedido, numPedidosAssociados, tipoPedidoActo1, estadoComunicacao, 
									 motivoComunicacao, refMb);
			}catch(AutoOnlineException e){
				context.rollbackChanges();
				logger.error(e.getMessage(), e);
				request.setAttribute("mensagemErro",e.getErrorCode());
				return ErrorPageCommand.execute(request,response);					
			}catch(Exception e){
				context.rollbackChanges();
				logger.error(e.getMessage(), e);
				return ErrorPageCommand.execute(request,response);
			}
		}
		try {
			context.commitChanges();
		} catch (Exception e) {
			context.rollbackChanges();
			logger.error(e.getMessage(), e);
			return ErrorPageCommand.execute(request,response);
		}
		return PedidosConsultaAllCommand.executeBack(request, response);
	}
}
