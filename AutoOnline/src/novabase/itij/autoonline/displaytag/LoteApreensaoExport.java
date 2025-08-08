package novabase.itij.autoonline.displaytag;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.text.SimpleDateFormat;

import javax.servlet.jsp.JspException;

import novabase.ea.utils.htmltopdf.HtmlToPdf;
import novabase.itij.autoonline.Apr;
import novabase.itij.autoonline.data.VoIntervenientes;
import novabase.itij.autoonline.data.VoPedidosRegisto;

import org.apache.log4j.Logger;
import org.displaytag.export.BinaryExportView;
import org.displaytag.model.Row;
import org.displaytag.model.RowIterator;
import org.displaytag.model.TableModel;

import autoonline.pedido.Operacoes;

@SuppressWarnings("deprecation")
public class LoteApreensaoExport implements BinaryExportView {

	private static Logger logger = Logger.getLogger(LoteApreensaoExport.class);
	
	 private static final String MODELO_DGV = "1406";
	 private static final String MODELO_IMTT = "9";
	 
	 private static String modelo = MODELO_IMTT; 
   
	/**
	  * TableModel to render.
	  */
	 private TableModel model;

	 /**
	  * export full list?
	  */
	 private boolean exportFull;

	 /**
	  * include header in export?
	  */
	 private boolean header;

	 /**
	  * decorate export?
	  */
	 @SuppressWarnings("unused")
	private boolean decorated;

	
	public String getMimeType() {
		// Auto-generated method stub
		return "application/pdf";
	}

	public void setParameters(TableModel tableModel, boolean exportFullList, boolean includeHeader,
			boolean decorateValues) {

		this.model = tableModel;
		this.exportFull = exportFullList;
		this.header = includeHeader;
		this.decorated = decorateValues;

		
	}

	public void doExport(OutputStream out) throws IOException, JspException {
		

		
		RowIterator rowIterator = this.model.getRowIterator(this.exportFull);
        
		String bodyStyle;
		if(MODELO_DGV.equals(modelo)) {
			bodyStyle = "<body style=\"font-family: Verdana, Arial, Helvetica, sans-serif; font-size: 7pt; font-style: normal; color: #000099;\">";
		} else {
			bodyStyle = "<body style=\"font-family: Verdana, Arial, Helvetica, sans-serif; font-size: 0.8em\">";
		}
		
        String resultadoFinal="<?xml version=\"1.0\" encoding=\"ISO-8859-1\"?>"+
		"<!DOCTYPE html PUBLIC \"-//W3C//DTD XHTML 1.0 Transitional//EN\" \"http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd\">"+
		"<html xmlns=\"http://www.w3.org/1999/xhtml\">"+
		"<head>"+
		"<meta http-equiv=\"Content-Type\" content=\"text/html; charset=iso-8859-1\" />"+
		"<title>Modelo " + modelo +"</title>"+
		"</head>"+
		bodyStyle;
        
//        System.out.println(resultadoFinal);
        
        String template = obtemTemplate();
        String matriculas="<p><br /></p><p><br /></p><p><br /></p><p><br /></p><p><br /></p><p><br /></p><p><br /></p>"+
        				"<p>Lista de matrículas do lote de Pedidos de Apreensão</p>";
        
        
        // iterator on rows
        while (rowIterator.hasNext())
        {
            Row row = rowIterator.next();
            
            
            try {
				VoPedidosRegisto pedidoApreensao = (VoPedidosRegisto) row.getObject();
				
				VoIntervenientes proprietario = (VoIntervenientes)pedidoApreensao.getPedidoToIntervenientes().get(0);
				if("RA".equals(proprietario.getQualidade())) {
					proprietario = (VoIntervenientes)pedidoApreensao.getPedidoToIntervenientes().get(1);
				}
				
				//passagem do estado do pedido para concluído
				if(header) {
					Operacoes op = new Operacoes("_UNKNOWN_");
					op.actualizaEstadoApreensao(pedidoApreensao.getNumPedido(), "");
				}
				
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
				matriculas += "<p>"+pedidoApreensao.getMatricula()+"</p>";
				
			} catch (RuntimeException e) {
				logger.error("",e);
			}
 
        }
        
        resultadoFinal += matriculas;
        resultadoFinal += "</body></html>";
        
		//out.println(resultadoFinal);
		ByteArrayInputStream bais = new ByteArrayInputStream(resultadoFinal.getBytes());

		try{
			HtmlToPdf.generate(bais, out);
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
		InputStream file = LoteApreensaoExport.class.getClassLoader().getResourceAsStream(templatePath);
		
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
	
	public static String getFilename() {
		return "Modelo " + modelo + " - Lote de Pedidos de Apreensão.pdf";
	}

}
