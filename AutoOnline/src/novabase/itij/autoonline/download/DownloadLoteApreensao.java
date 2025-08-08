package novabase.itij.autoonline.download;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import novabase.ea.utils.htmltopdf.HtmlToPdf;
import novabase.itij.autoonline.Apr;
import novabase.itij.autoonline.data.VoIntervenientes;
import novabase.itij.autoonline.data.VoPedidosRegisto;

import application.properties.Constants;
import autoonline.pedido.Operacoes;

/**
 * Servlet implementation class for Servlet: DownloadCertidao
 *
 */
 @SuppressWarnings("deprecation")
public class DownloadLoteApreensao extends javax.servlet.http.HttpServlet implements javax.servlet.Servlet {
   
	 //private static Logger logger = Logger.getLogger(DownloadLoteApreensao.class);
	 static final long serialVersionUID = 1L;
	 
	 private static final String MODELO_DGV = "1406";
	 private static final String MODELO_IMTT = "9";
	 
	 private static String modelo = MODELO_IMTT; 
   
    /* (non-Java-doc)
	 * @see javax.servlet.http.HttpServlet#HttpServlet()
	 */
	public DownloadLoteApreensao() {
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
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		VoPedidosRegisto pedidoApreensao = (VoPedidosRegisto)request.getAttribute("pedidoDetalhe");
		String perfil = (request.getSession().getAttribute("perfil")==null)?"":(String)request.getSession().getAttribute("perfil");
		String login = (request.getSession().getAttribute("login")==null)?"":(String)request.getSession().getAttribute("login");
		
		String bodyStyle;
		if(MODELO_DGV.equals(modelo)) {
			bodyStyle = "<body style=\"font-family: Verdana, Arial, Helvetica, sans-serif; font-size: 7pt; font-style: normal; color: #000099;\">";
		} else {
			bodyStyle = "<body style=\"margin-top: 0px;margin-left: 0px; font-size: 0.8em\">";
		}
		
		String resultadoFinal="<?xml version=\"1.0\" encoding=\"ISO-8859-1\"?>"+
								"<!DOCTYPE html PUBLIC \"-//W3C//DTD XHTML 1.0 Transitional//EN\" \"http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd\">"+
								"<html xmlns=\"http://www.w3.org/1999/xhtml\">"+
								"<head>"+
								"<meta http-equiv=\"Content-Type\" content=\"text/html; charset=iso-8859-1\" />"+
								"<title>Modelo " + modelo +"</title>"+
								"</head>"+
								bodyStyle;
		String template = obtemTemplate();
		
		VoIntervenientes proprietario = (VoIntervenientes)pedidoApreensao.getPedidoToIntervenientes().get(0);
		if("RA".equals(proprietario.getQualidade())) {
			proprietario = (VoIntervenientes)pedidoApreensao.getPedidoToIntervenientes().get(1);
		}
				
		//passagem do estado do pedido para concluído
		Operacoes op = new Operacoes(login);
		op.actualizaEstadoApreensao(pedidoApreensao.getNumPedido(), perfil);
				
		String temp = template;
		temp = temp.replaceAll("#NOME", proprietario.getNome());
		temp = temp.replaceAll("#MORADA", Apr.value(proprietario.getMorada()));
		temp = temp.replaceAll("#CODPOSTAL4", Apr.value(proprietario.getCodigoPostal4()));
		temp = temp.replaceAll("#CODPOSTAL3", Apr.value(proprietario.getCodigoPostal3()));
		temp = temp.replaceAll("#LOCALIDADE", Apr.value(proprietario.getLocalidade()));
		temp = temp.replaceAll("#NIF", Apr.value(proprietario.getNif()));
		temp = temp.replaceAll("#TIPODOCID", proprietario.getDocIdApr());
		temp = temp.replaceAll("#NUMDOCID", Apr.value(proprietario.getNumDocId()));
		temp = temp.replaceAll("#DATA", Apr.date(pedidoApreensao.getDataPedido()));
		temp = temp.replaceAll("#DIA", new SimpleDateFormat("dd").format(pedidoApreensao.getDataPedido()));
		temp = temp.replaceAll("#MES", new SimpleDateFormat("MM").format(pedidoApreensao.getDataPedido()));
		temp = temp.replaceAll("#ANO", new SimpleDateFormat("yyyy").format(pedidoApreensao.getDataPedido()));
		temp = temp.replaceAll("#MATRICULA", pedidoApreensao.getMatricula());
		temp = temp.replaceAll("#MARCA", pedidoApreensao.getMarca());
		temp = temp.replaceAll("#NUMQUADRO", pedidoApreensao.getNumQuadro());
		
		resultadoFinal += temp;
		
		resultadoFinal += "</body></html>";
		//out.println(resultadoFinal);
		ByteArrayInputStream bais = new ByteArrayInputStream(resultadoFinal.getBytes());
		response.setContentType("application/pdf");
		response.setHeader("Content-Disposition","attachment; filename=\"Modelo " + modelo + " - Pedido de Apreensão.pdf\"");
		try{
			HtmlToPdf.generate(bais, response.getOutputStream());
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return;	
	}   	 
	
	private String obtemTemplate() {
		String templatePath;
		if(MODELO_DGV.equals(modelo)) {
			templatePath = "/novabase/itij/autoonline/templates/templateApreensao.txt";
		} else {
			templatePath = "/novabase/itij/autoonline/templates/templateApreensao_mod9.txt";			
		}
		InputStream file = Constants.class.getClassLoader().getResourceAsStream(templatePath);
		
		BufferedReader reader = new BufferedReader(new InputStreamReader(file));
        StringBuilder sb = new StringBuilder();
        String line = null;
        try {
            while ((line = reader.readLine()) != null) {
                sb.append(line + "\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
            	file.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
 
        return sb.toString();
	}
 }