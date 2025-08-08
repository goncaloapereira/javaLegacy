package novabase.itij.autoonline.web.cmd;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.apache.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import novabase.itij.autoonline.business.BusinessConservatorias;
import novabase.itij.autoonline.business.BusinessDistribuicao;
import novabase.itij.autoonline.data.Conservatoria;
import novabase.itij.autoonline.data.Distribuicao;

import application.properties.AppProperties;
import application.properties.Constants;
 
public class DistribuicaoPedidosCommand {

	private static Logger logger = Logger.getLogger(DistribuicaoPedidosCommand.class);

	public static String execute(HttpServletRequest request, HttpServletResponse response) {

		HttpSession session = request.getSession();
		String codigoConserv = (String)request.getParameter("conservatoria");
		String listaConservatorias = "";
		BusinessConservatorias bc = new BusinessConservatorias();

		listaConservatorias = bc.getOptionsConservatoria(codigoConserv);
		session.setAttribute("listaConservatorias", listaConservatorias);

		BusinessDistribuicao bd = new BusinessDistribuicao();
		ArrayList<Distribuicao> distribuicaoConservatoria = new ArrayList<Distribuicao>();

		try{			
			if(codigoConserv != null) {
				distribuicaoConservatoria = bd.obtemListaDistribuicao(codigoConserv);
			}

		}catch (Exception e) {
			logger.error(e.getMessage(), e);
			return ErrorPageCommand.execute(request,response);
		}

		session.setAttribute("distribuicaoConservatoria", distribuicaoConservatoria);	

		return "/Conservatorias/distribuicaoPedidos.jsp";
	}

	public static String executeDownload(HttpServletRequest request, HttpServletResponse response) {

		HttpSession session = request.getSession();

		BusinessDistribuicao bd = new BusinessDistribuicao();
		ArrayList<Distribuicao> distribuicao = new ArrayList<Distribuicao>();

		try{			
			distribuicao = bd.obtemListaDistribuicao();
		}catch (Exception e) {
			logger.error(e.getMessage(), e);
			return ErrorPageCommand.execute(request,response);
		}

		session.setAttribute("distribuicao", distribuicao);	

		return "/DownloadDistribuicao";
	}

	public static String executeUpload(HttpServletRequest request, HttpServletResponse response)
	{
		String mensagemErro = "";
		
		logger.error("___________________ INÍCIO da Rotina de Importação de Distribuição dos Pedidos ___________________");
		//System.out.println("___________________ INÍCIO da Rotina de Importação de Distribuição dos Pedidos ___________________");

		mensagemErro = uploadDoc(request, response);
		
		if(!mensagemErro.equals("")){
			request.setAttribute("mensagemErro",mensagemErro);
		}

		return "/Conservatorias/distribuicaoPedidos.jsp";
	}
	
	@SuppressWarnings("unchecked")
	public static String executeConfirmaUpdateDistribuicao(HttpServletRequest request, HttpServletResponse response)
	{
		HttpSession session = request.getSession();
		BusinessDistribuicao bd = new BusinessDistribuicao();
		ArrayList<Distribuicao> listaDistribuicaoFutura = (ArrayList<Distribuicao>) session.getAttribute("distribuicaoUpload");
		String mensagemErro = "";
		
		try
		{
			bd.criaBackupDistribuicao();
		}
		catch (Exception e) 
		{
			mensagemErro = "Atenção, ocorreu um erro na criação do backup da tabela DISTRIBUICAO.<br />O processo de inserção da nova Distribuição dos Pedidos não foi iniciado.";
			logger.error("FALHA DE BACKUP: Erro na criação do backup da tabela DISTRIBUICAO.");
			//System.out.println("FALHA DE BACKUP: Erro na criação do backup da tabela DISTRIBUICAO.");
			
			request.setAttribute("mensagemErro",mensagemErro);
			return "/Conservatorias/distribuicaoPedidos.jsp";
		}
		
		try
		{
			bd.actualizaListaDistribuicao(listaDistribuicaoFutura);
		}
		catch (Exception e) 
		{
			mensagemErro = "Atenção, a nova lista de Distribuição dos Pedidos não foi correctamente inserida na Base de Dados.<br />O processo de inserção da nova Distribuição dos Pedidos não foi concluído. Por favor, repita o processo de inserção da nova lista de Distribuição dos Pedidos.";
			logger.error("FALHA DE VALIDAÇÃO: A nova lista de Distribuição dos Pedidos não foi correctamente inserida na Base de Dados.");
			//System.out.println("FALHA DE VALIDAÇÃO: A nova lista de Distribuição dos Pedidos não foi correctamente inserida na Base de Dados.");
			
			request.setAttribute("mensagemErro",mensagemErro);
			return "/Conservatorias/distribuicaoPedidos.jsp";
		}
		
		mensagemErro = "O processo de inserção da nova Distribuição dos Pedidos foi concluído com sucesso.<br />Confirme as alterações efectuadas, exportando a nova Distribuição.";
		logger.error("___________________ FIM da Rotina de Importação de Distribuição dos Pedidos ___________________");
		System.out.println("___________________ FIM da Rotina de Importação de Distribuição dos Pedidos ___________________");
		
		request.setAttribute("mensagemErro",mensagemErro);
		return "/Conservatorias/distribuicaoPedidos.jsp";
	}
	
	@SuppressWarnings("unchecked")
	private static String uploadDoc(HttpServletRequest request, HttpServletResponse response)
	{
		HttpSession session = request.getSession();
		String mensagemErro = "";

		AppProperties appP = new AppProperties();
		String ext = "xls";
		String fileLimitStr = appP.getPropertyValue("AO_FILESIZE");
		long fileLimit = (fileLimitStr.equals(""))?0:Long.parseLong(fileLimitStr);

		ServletFileUpload servletFileUpload = new ServletFileUpload(new DiskFileItemFactory());
		servletFileUpload.setSizeMax(fileLimit);

		List fileItemsList = null;
		try {
			fileItemsList = servletFileUpload.parseRequest(request);
		} catch (Exception e) {
			logger.error(e.getMessage());
			return "Não foi possível realizar o upload do ficheiro Excel. Verifique que o tamanho não excede os " + fileLimit / (1024 * 1024) + " MB.";
		}			
		Iterator<FileItem> it = fileItemsList.iterator();

		while (it.hasNext()){
			FileItem fileItem = (FileItem)it.next();
			/* The file item contains an uploaded file */
			String nomeDocumento="";
			String extensao="";

			String fileName = fileItem.getName();
			fileName = fileName.replace('\\', '/');
			String [] splFileName = fileName.split("/"); 

			if(splFileName.length>0){
				nomeDocumento=splFileName[splFileName.length-1];
				String [] splFileName2=nomeDocumento.replace(".","/").split("/");
				if(splFileName2.length>1){
					extensao = splFileName2[splFileName2.length-1];
					nomeDocumento = (nomeDocumento.substring(0,nomeDocumento.length()-extensao.length()-1)).replace("'", "´");
				}
			}
			//verifica extensoes
			if(!ext.equals("") && !(ext.toUpperCase()).contains(extensao.toUpperCase())){
				mensagemErro = "Não é possivel o upload de ficheiros com extensão ." + extensao.toUpperCase() + ".";		    		
			}else if (extensao.equals("")){
				mensagemErro = "Não é possivel o upload de ficheiros sem extensão.";
			}else if ((nomeDocumento+"."+extensao).length()>40){
				mensagemErro = "O nome do ficheiro deverá ter no máximo 40 caracteres.";
			}else{			    	
				try{
					HSSFWorkbook wb = new HSSFWorkbook(fileItem.getInputStream());
					HSSFSheet sheet = wb.getSheetAt(0);
					String login = (String)session.getAttribute("login");
					validateExcelFile(sheet);
					ArrayList<Distribuicao> listaDistribuicao = readExcelFile(sheet, login);
					session.setAttribute("distribuicaoUpload", listaDistribuicao);
				}
				catch(Exception e)
				{
					mensagemErro = "Atenção, foram detectadas inconsistências na estrutura do ficheiro Excel.<br />O processo de inserção da nova Distribuição dos Pedidos não foi iniciado.";
				}
			}		    
		}

		return mensagemErro;
	}
	
	private static void validateExcelFile(HSSFSheet sheet) throws Exception 
	{	
		BusinessConservatorias bc = new BusinessConservatorias();
		ArrayList<Conservatoria> listaConservatoriasBD = bc.obtemConservatorias();
		HSSFRow row;
		int totalRow = sheet.getLastRowNum() + 1;
		ArrayList<String> conservatoriasImportadas = new ArrayList<String>();
		ArrayList<String> conservatoriasBD = new ArrayList<String>();
		
		try {
			// para cada uma das linhas da tabela do ficheiro Excel importado...
			for(int r = 0; r < totalRow; r++)
			{
				row = sheet.getRow(r);
				// ... guarda num array o codigo da conservatoria
				if(row != null && (row.getRowNum() >= Constants.DIST_TABLE_START_ROW)) 
				{
					// valida se a Conservatória não é null
					if (row.getCell(Constants.DIST_IDX_COD_CONS) != null && !row.getCell(Constants.DIST_IDX_COD_CONS).toString().equals(""))
					{	
						conservatoriasImportadas.add(row.getCell(Constants.DIST_IDX_COD_CONS).toString());
					}
				}
			}
			
			// para cada uma das conservatorias da BD
			for(int i = 0; i < listaConservatoriasBD.size(); i++)
			{
				// ... guarda num array o codigo da conservatoria
				if (!listaConservatoriasBD.get(i).getCodigo().equals(Constants.CONSERVATORIA_INICIAL))
				{
					conservatoriasBD.add(listaConservatoriasBD.get(i).getCodigo());
				}
			}
		}
		catch(Exception e){
			logger.error(e.getMessage(),e);
			System.out.println(e.getMessage());
			throw new Exception();
		}
		
		// Validação do número de conservatórias activas existentes na BD (retirando a conservatoria inicial) e no ficheiro Excel
		//System.out.println("Numero de Conservatorias activas na BD: "+conservatoriasBD.size());
		logger.error("Numero de Conservatorias activas na BD: "+conservatoriasBD.size());
		//System.out.println("Numero de Conservatorias importadas do ficheiro Excel: "+conservatoriasImportadas.size());
		logger.error("Numero de Conservatorias importadas do ficheiro Excel: "+conservatoriasImportadas.size());
		if (conservatoriasImportadas.size() != conservatoriasBD.size())
		{
			throw new Exception();
		}
		
		// Validação dos códigos da conservatória, de modo a encontrar conservatórias repetidas ou códigos "trocados"
		for (int i=0;i<conservatoriasBD.size();i++) {
			for (int j=0;j<conservatoriasImportadas.size(); j++) {
				if(conservatoriasBD.get(i).equals(conservatoriasImportadas.get(j)))
				{
					conservatoriasImportadas.remove(j);
				}
			}
		}
		//System.out.println("Numero de Conservatorias inconsistentes: "+conservatoriasImportadas.size());
		logger.error("Numero de Conservatorias inconsistentes: "+conservatoriasImportadas.size());
		if (conservatoriasImportadas.size() > 0)
		{
			throw new Exception();
		}
	}
	
	private static ArrayList<Distribuicao> readExcelFile(HSSFSheet sheet, String login) throws Exception 
	{	
		try {
			return extractExcelInfo(sheet, login);
		}
		catch(Exception e){
			logger.error(e.getMessage(),e);
			//System.out.println(e.getMessage());
			throw new Exception();
		}
	}

	private static ArrayList<Distribuicao> extractExcelInfo(HSSFSheet sheet, String login) throws Exception
	{		
		ArrayList<Distribuicao> listaDistribuicao = new ArrayList<Distribuicao>();
		HSSFRow row;
		int totalRow = sheet.getLastRowNum() + 1;
		String[] tiposPedido = {Constants.TIPO_ALTERACAOLOCACAO, Constants.TIPO_ALTERACAOMORADA, Constants.TIPO_ALTERACAONOME, Constants.TIPO_CANCELAMENTOHIPOTECA,
								Constants.TIPO_CANCELAMENTOMATRICULA, Constants.TIPO_CANCELAMENTOPENHORA, Constants.TIPO_CANCELAMENTOREGISTOACCAO,
								Constants.TIPO_DECISAOJUDICIAL, Constants.TIPO_EXTINCAOLOCACAO, Constants.TIPO_EXTINCAORESERVA, Constants.TIPO_HIPOTECAJUDICIAL,
								Constants.TIPO_HIPOTECALEGAL, Constants.TIPO_HIPOTECAVOLUNTARIA, Constants.TIPO_LOCACAO, Constants.TIPO_PENHORA, 
								Constants.TIPO_COMPRAVENDA, Constants.TIPO_REGISTOACCAO, Constants.TIPO_RESERVA, Constants.TIPO_REGISTOINICIAL, 
								Constants.TIPO_TRANSITORIO, Constants.TIPO_TRANSMISSAODOACAO, Constants.TIPO_TRANSMISSAOFUSAO, Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR,
								Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO, Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO, Constants.TIPO_TRANSMISSAOPARTILHAHERANCA,
								Constants.TIPO_SEGUNDAVIAMATRICULA};

		try {
			// para cada uma das linhas da tabela ...
			for(int r = 0; r < totalRow; r++)
			{
				row = sheet.getRow(r);
				// ... valida se corresponde à distribuição para uma Conservatória
				if(row != null && (row.getRowNum() >= Constants.DIST_TABLE_START_ROW)) 
				{
					// valida se a Conservatória e a percentagem não são null
					if (row.getCell(Constants.DIST_IDX_COD_CONS) != null && !row.getCell(Constants.DIST_IDX_COD_CONS).toString().equals("") &&
							row.getCell(Constants.DIST_IDX_DISTRIBUICAO) != null && !row.getCell(Constants.DIST_IDX_DISTRIBUICAO).toString().equals(""))
					{	
						String codConservatoria = row.getCell(Constants.DIST_IDX_COD_CONS).toString();
						Double percentagem = Double.parseDouble(row.getCell(Constants.DIST_IDX_DISTRIBUICAO).toString().replace(',', '.'));
						
						for (int i = 0; i < tiposPedido.length; i++)
						{
							Distribuicao distribuicao = new Distribuicao();
							distribuicao.setCriadoPor(login);
							distribuicao.setCodConservatoria(codConservatoria);
							distribuicao.setPercentagem(percentagem);
							distribuicao.setTipoPedido(tiposPedido[i]);
							listaDistribuicao.add(distribuicao);
						}
					}
					else
					{
						throw new Exception();
					}
				}
			}
		} catch (Exception e) 
		{
			logger.error("FALHA DE VALIDAÇÃO: a Conservatória e/ou a percentagem são null ou não convertível para double.");
			//System.out.println("FALHA DE VALIDAÇÃO: a Conservatória e/ou a percentagem são null ou não convertível para double.");
			throw new Exception();
		}
		
		return listaDistribuicao;
	}
	
	@SuppressWarnings("unused")
	private static ArrayList<Distribuicao> extractExcelInfoPorTipoPedido(HSSFSheet sheet, String login) throws Exception
	{		
		ArrayList<Distribuicao> listaDistribuicao = new ArrayList<Distribuicao>();
		HSSFRow row;
		int totalRow = sheet.getLastRowNum() + 1;

		try {
			// para cada uma das linhas da tabela ...
			for(int r = 0; r < totalRow; r++)
			{
				row = sheet.getRow(r);
				// ... valida se corresponde à distribuição para uma Conservatória
				if(row != null && (row.getRowNum() >= Constants.DIST_TABLE_START_ROW)) 
				{
					// para cada uma das colunas de percentagem de distribuição ...
					for (short idxTipoPedido = Constants.DIST_IDX_A; idxTipoPedido < Constants.DIST_EXCEL_COLS; idxTipoPedido++)
					{
						// ... valida se a Conservatória e a percentagem não são null
						if (row.getCell(Constants.DIST_IDX_COD_CONS) != null && !row.getCell(Constants.DIST_IDX_COD_CONS).toString().equals("") &&
								row.getCell(idxTipoPedido) != null && !row.getCell(idxTipoPedido).toString().equals(""))
						{	
							Distribuicao distribuicao = new Distribuicao();
							distribuicao.setCriadoPor(login);
							distribuicao.setCodConservatoria(row.getCell(Constants.DIST_IDX_COD_CONS).toString());
							distribuicao.setPercentagem(Double.parseDouble(row.getCell(idxTipoPedido).toString().replace(',', '.')));
							if (idxTipoPedido == Constants.DIST_IDX_A) {
								distribuicao.setTipoPedido(Constants.TIPO_APREENSAO);
							} else if (idxTipoPedido == Constants.DIST_IDX_AL) {
								distribuicao.setTipoPedido(Constants.TIPO_ALTERACAOLOCACAO);
							} else if (idxTipoPedido == Constants.DIST_IDX_AM) {
								distribuicao.setTipoPedido(Constants.TIPO_ALTERACAOMORADA);
							} else if (idxTipoPedido == Constants.DIST_IDX_AN) {
								distribuicao.setTipoPedido(Constants.TIPO_ALTERACAONOME);
							} else if (idxTipoPedido == Constants.DIST_IDX_CH) {
								distribuicao.setTipoPedido(Constants.TIPO_CANCELAMENTOHIPOTECA);
							} else if (idxTipoPedido == Constants.DIST_IDX_CM) {
								distribuicao.setTipoPedido(Constants.TIPO_CANCELAMENTOMATRICULA);
							} else if (idxTipoPedido == Constants.DIST_IDX_CP) {
								distribuicao.setTipoPedido(Constants.TIPO_CANCELAMENTOPENHORA);
							} else if (idxTipoPedido == Constants.DIST_IDX_CRA) {
								distribuicao.setTipoPedido(Constants.TIPO_CANCELAMENTOREGISTOACCAO);
							} else if (idxTipoPedido == Constants.DIST_IDX_DJ) {
								distribuicao.setTipoPedido(Constants.TIPO_DECISAOJUDICIAL);
							} else if (idxTipoPedido == Constants.DIST_IDX_EL) {
								distribuicao.setTipoPedido(Constants.TIPO_EXTINCAOLOCACAO);
							} else if (idxTipoPedido == Constants.DIST_IDX_ERE) {
								distribuicao.setTipoPedido(Constants.TIPO_EXTINCAORESERVA);
							} else if (idxTipoPedido == Constants.DIST_IDX_HJ) {
								distribuicao.setTipoPedido(Constants.TIPO_HIPOTECAJUDICIAL);
							} else if (idxTipoPedido == Constants.DIST_IDX_HL) {
								distribuicao.setTipoPedido(Constants.TIPO_HIPOTECALEGAL);
							} else if (idxTipoPedido == Constants.DIST_IDX_HV) {
								distribuicao.setTipoPedido(Constants.TIPO_HIPOTECAVOLUNTARIA);
							} else if (idxTipoPedido == Constants.DIST_IDX_L) {
								distribuicao.setTipoPedido(Constants.TIPO_LOCACAO);
							} else if (idxTipoPedido == Constants.DIST_IDX_P) {
								distribuicao.setTipoPedido(Constants.TIPO_PENHORA);
							} else if (idxTipoPedido == Constants.DIST_IDX_R) {
								distribuicao.setTipoPedido(Constants.TIPO_COMPRAVENDA);
							} else if (idxTipoPedido == Constants.DIST_IDX_RA) {
								distribuicao.setTipoPedido(Constants.TIPO_REGISTOACCAO);
							} else if (idxTipoPedido == Constants.DIST_IDX_RE) {
								distribuicao.setTipoPedido(Constants.TIPO_RESERVA);
							} else if (idxTipoPedido == Constants.DIST_IDX_RI) {
								distribuicao.setTipoPedido(Constants.TIPO_REGISTOINICIAL);
							} else if (idxTipoPedido == Constants.DIST_IDX_T) {
								distribuicao.setTipoPedido(Constants.TIPO_TRANSITORIO);
							} else if (idxTipoPedido == Constants.DIST_IDX_TD) {
								distribuicao.setTipoPedido(Constants.TIPO_TRANSMISSAODOACAO);
							} else if (idxTipoPedido == Constants.DIST_IDX_TF) {
								distribuicao.setTipoPedido(Constants.TIPO_TRANSMISSAOFUSAO);
							} else if (idxTipoPedido == Constants.DIST_IDX_TLD) {
								distribuicao.setTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR);
							} else if (idxTipoPedido == Constants.DIST_IDX_TLT) {
								distribuicao.setTipoPedido(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO);
							} else if (idxTipoPedido == Constants.DIST_IDX_TPD) {
								distribuicao.setTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO);
							} else if (idxTipoPedido == Constants.DIST_IDX_TPH) {
								distribuicao.setTipoPedido(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA);
							} else if (idxTipoPedido == Constants.DIST_IDX_SVM) {
								distribuicao.setTipoPedido(Constants.TIPO_SEGUNDAVIAMATRICULA);
							}
							// se não tiver Tipo de Pedido definido, não é adicionada
							if (distribuicao.getTipoPedido() != null && !distribuicao.getTipoPedido().equals(""))
							{
								listaDistribuicao.add(distribuicao);
							}
						}
						else
						{
							throw new Exception();
						}
					}
				}
			}
		} catch (Exception e) 
		{
			logger.error("FALHA DE VALIDAÇÃO: a Conservatória e/ou a percentagem são null ou não convertível para double.");
			//System.out.println("FALHA DE VALIDAÇÃO: a Conservatória e/ou a percentagem são null ou não convertível para double.");
			throw new Exception();
		}
		
		return listaDistribuicao;
	}
}