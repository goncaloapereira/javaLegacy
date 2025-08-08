/**
 * 
 */
package novabase.itij.autoonline.download;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Comparator;
import java.util.List;

import novabase.itij.autoonline.bean.Relatorio;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.hssf.util.Region;

import application.properties.Constants;

public class Report {
	
	private short maxColunmNum;
	private short rownum;
	private HSSFWorkbook workBook;
	private HSSFSheet sheet;
	private HSSFCellStyle styleTable;
	private HSSFFont fontTable;

	public Report() {
		workBook = new HSSFWorkbook();
		sheet = workBook.createSheet();
		rownum = 0;

		createFontsAndStyles();
	}

	private void createFontsAndStyles() {
		// Table font and style
		fontTable = workBook.createFont();
		fontTable.setFontHeightInPoints((short) 8);
		fontTable.setFontName(HSSFFont.FONT_ARIAL);
		fontTable.setColor(HSSFColor.BLACK.index);

		styleTable = workBook.createCellStyle();
		styleTable.setDataFormat(HSSFDataFormat.getBuiltinFormat("text"));
		styleTable.setFont(fontTable);
		styleTable.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		styleTable.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
	}

	private void createRowTitle(String text) {

		HSSFRow row = sheet.createRow(rownum);

		HSSFCellStyle style = workBook.createCellStyle();
		style.setDataFormat(HSSFDataFormat.getBuiltinFormat("text"));

		HSSFFont font = workBook.createFont();
		font.setFontHeightInPoints((short) 20);
		font.setFontName(HSSFFont.FONT_ARIAL);
		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		font.setColor(HSSFColor.PALE_BLUE.index);

		style.setFont(font);
		style.setFillBackgroundColor(HSSFColor.GREY_40_PERCENT.index);
		style.setFillForegroundColor(HSSFColor.GREY_40_PERCENT.index);
		style.setFillPattern((short) HSSFCellStyle.SOLID_FOREGROUND);

		HSSFCell cell = row.createCell((short) 0);
		cell.setCellValue(text);

		cell.setCellStyle(style);

		sheet.addMergedRegion(new Region(rownum, (short) 0, rownum,
				(short) (maxColunmNum - 1)));
	}

	public void createRowTitle(String text, HSSFWorkbook workBook, HSSFSheet sheet, short rownum, short maxColunmNum) {

		HSSFRow row = sheet.createRow(rownum);

		HSSFCellStyle style = workBook.createCellStyle();
		style.setDataFormat(HSSFDataFormat.getBuiltinFormat("text"));

		HSSFFont font = workBook.createFont();
		font.setFontHeightInPoints((short) 20);
		font.setFontName(HSSFFont.FONT_ARIAL);
		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		font.setColor(HSSFColor.PALE_BLUE.index);

		style.setFont(font);
		style.setFillBackgroundColor(HSSFColor.GREY_40_PERCENT.index);
		style.setFillForegroundColor(HSSFColor.GREY_40_PERCENT.index);
		style.setFillPattern((short) HSSFCellStyle.SOLID_FOREGROUND);

		HSSFCell cell = row.createCell((short) 0);
		cell.setCellValue(text);

		cell.setCellStyle(style);

		sheet.addMergedRegion(new Region(rownum, (short) 0, rownum,
				(short) (maxColunmNum - 1)));
	}
	
	private void createRowSubTitle(String text) {

		HSSFRow row = sheet.createRow(rownum);

		HSSFCellStyle style = workBook.createCellStyle();
		style.setDataFormat(HSSFDataFormat.getBuiltinFormat("text"));

		HSSFFont font = workBook.createFont();
		font.setFontHeightInPoints((short) 18);
		font.setFontName(HSSFFont.FONT_ARIAL);
		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		font.setColor(HSSFColor.BLACK.index);

		style.setFont(font);
		style.setFillBackgroundColor(HSSFColor.PALE_BLUE.index);
		style.setFillForegroundColor(HSSFColor.PALE_BLUE.index);
		style.setFillPattern((short) HSSFCellStyle.SOLID_FOREGROUND);
		style.setAlignment(HSSFCellStyle.ALIGN_CENTER);

		HSSFCell cell = row.createCell((short) 0);
		cell.setCellValue(text);

		cell.setCellStyle(style);

		sheet.addMergedRegion(new Region(rownum, (short) 0, rownum,
				(short) (short) (maxColunmNum - 1)));
	}

	public void createRowSubTitle(String text, HSSFWorkbook workBook, HSSFSheet sheet, short rownum, short maxColunmNum) {

		HSSFRow row = sheet.createRow(rownum);

		HSSFCellStyle style = workBook.createCellStyle();
		style.setDataFormat(HSSFDataFormat.getBuiltinFormat("text"));

		HSSFFont font = workBook.createFont();
		font.setFontHeightInPoints((short) 18);
		font.setFontName(HSSFFont.FONT_ARIAL);
		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		font.setColor(HSSFColor.BLACK.index);

		style.setFont(font);
		style.setFillBackgroundColor(HSSFColor.PALE_BLUE.index);
		style.setFillForegroundColor(HSSFColor.PALE_BLUE.index);
		style.setFillPattern((short) HSSFCellStyle.SOLID_FOREGROUND);
		style.setAlignment(HSSFCellStyle.ALIGN_LEFT);

		HSSFCell cell = row.createCell((short) 0);
		cell.setCellValue(text);

		cell.setCellStyle(style);

		sheet.addMergedRegion(new Region(rownum, (short) 0, rownum,
				(short) (short) (maxColunmNum - 1)));
	}
	
	private void createRowHeader(String text) {
		HSSFRow row = sheet.createRow(rownum);

		HSSFCellStyle style = workBook.createCellStyle();
		style.setDataFormat(HSSFDataFormat.getBuiltinFormat("text"));

		HSSFFont font = workBook.createFont();
		font.setFontHeightInPoints((short) 10);
		font.setFontName(HSSFFont.FONT_ARIAL);
		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		font.setColor(HSSFColor.BLACK.index);

		style.setFont(font);
		style.setFillBackgroundColor(HSSFColor.PALE_BLUE.index);
		style.setFillForegroundColor(HSSFColor.PALE_BLUE.index);
		style.setFillPattern((short) HSSFCellStyle.SOLID_FOREGROUND);
		style.setLeftBorderColor(HSSFColor.WHITE.index);
		style.setRightBorderColor(HSSFColor.WHITE.index);
		style.setTopBorderColor(HSSFColor.WHITE.index);
		style.setBottomBorderColor(HSSFColor.WHITE.index);
		style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style.setBorderBottom(HSSFCellStyle.BORDER_THIN);

		HSSFCell cellText = row.createCell((short) 0);
		cellText.setCellValue(text);
		cellText.setCellStyle(style);

		for (short i = 1; i < maxColunmNum; i++) {
			HSSFCell cell = row.createCell(i);
			cell.setCellValue("");
			cell.setCellStyle(style);
		}

		sheet.addMergedRegion(new Region(rownum, (short) 0, rownum,
				(short) (short) (maxColunmNum - 1)));
	}

	private void createRowTableHeader(String[] text) {
		HSSFRow row = sheet.createRow(rownum);

		HSSFCellStyle style = workBook.createCellStyle();
		style.setDataFormat(HSSFDataFormat.getBuiltinFormat("text"));

		HSSFFont font = workBook.createFont();
		font.setFontHeightInPoints((short) 8);
		font.setFontName(HSSFFont.FONT_ARIAL);
		// font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		font.setColor(HSSFColor.BLACK.index);

		style.setFont(font);
		style.setFillBackgroundColor(HSSFColor.PALE_BLUE.index);
		style.setFillForegroundColor(HSSFColor.PALE_BLUE.index);
		style.setFillPattern((short) HSSFCellStyle.SOLID_FOREGROUND);
		style.setLeftBorderColor(HSSFColor.BLACK.index);
		style.setRightBorderColor(HSSFColor.BLACK.index);
		style.setTopBorderColor(HSSFColor.BLACK.index);
		style.setBottomBorderColor(HSSFColor.BLACK.index);
		style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		style.setVerticalAlignment(HSSFCellStyle.ALIGN_FILL);
		row.setHeight((short) 600);

		for (short i = 0; i < text.length; i++) {
			HSSFCell cell = row.createCell(i);
			cell.setCellValue(text[i]);
			cell.setCellStyle(style);

		}

		for (short i = (short) text.length; i < maxColunmNum; i++) {
			HSSFCell cell = row.createCell(i);
			cell.setCellValue("");
			cell.setCellStyle(style);
		}

	}

	public void createRowTableHeader(String[] text, HSSFWorkbook workBook, HSSFSheet sheet, short rownum, short maxColunmNum) {
		HSSFRow row = sheet.createRow(rownum);

		HSSFCellStyle style = workBook.createCellStyle();
		style.setDataFormat(HSSFDataFormat.getBuiltinFormat("text"));

		HSSFFont font = workBook.createFont();
		font.setFontHeightInPoints((short) 8);
		font.setFontName(HSSFFont.FONT_ARIAL);
		// font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		font.setColor(HSSFColor.BLACK.index);

		style.setFont(font);
		style.setFillBackgroundColor(HSSFColor.PALE_BLUE.index);
		style.setFillForegroundColor(HSSFColor.PALE_BLUE.index);
		style.setFillPattern((short) HSSFCellStyle.SOLID_FOREGROUND);
		style.setLeftBorderColor(HSSFColor.BLACK.index);
		style.setRightBorderColor(HSSFColor.BLACK.index);
		style.setTopBorderColor(HSSFColor.BLACK.index);
		style.setBottomBorderColor(HSSFColor.BLACK.index);
		style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		style.setVerticalAlignment(HSSFCellStyle.ALIGN_FILL);
		row.setHeight((short) 600);

		for (short i = 0; i < text.length; i++) {
			HSSFCell cell = row.createCell(i);
			cell.setCellValue(text[i]);
			cell.setCellStyle(style);

		}

		for (short i = (short) text.length; i < maxColunmNum; i++) {
			HSSFCell cell = row.createCell(i);
			cell.setCellValue("");
			cell.setCellStyle(style);
		}

	}
	
	private void createRowTable(String[] text) {

		HSSFRow row = sheet.createRow(rownum);
		// styleTable.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		for (short i = 0; i < text.length; i++) {
			HSSFCell cell = row.createCell(i);
			cell.setCellValue(text[i]);
			cell.setCellStyle(styleTable);

		}

		for (short i = (short) text.length; i < 8; i++) {
			HSSFCell cell = row.createCell(i);
			cell.setCellValue("");
			cell.setCellStyle(styleTable);
		}
	}

	public void createRowTable(String[] text, HSSFSheet sheet, short rownum, HSSFCellStyle styleTable) {

		HSSFRow row = sheet.createRow(rownum);
		// styleTable.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		for (short i = 0; i < text.length; i++) {
			HSSFCell cell = row.createCell(i);
			cell.setCellValue(text[i]);
			cell.setCellStyle(styleTable);

		}

		for (short i = (short) text.length; i < 8; i++) {
			HSSFCell cell = row.createCell(i);
			cell.setCellValue("");
			cell.setCellStyle(styleTable);
		}
	}
	
	public void createReport(OutputStream out, Relatorio relatorio, String tipo)
			throws IOException {

		if (tipo.equals("backoffice")) {
			maxColunmNum = 9;

			createRowTitle("Automóvel Online");
			rownum++;
			rownum++;
			createRowSubTitle("Dados de Relatório");
			rownum++;
			rownum++;
			createRowHeader("Conservatória: "
					+ relatorio.getNomeConservatoria());
			rownum++;
			createRowHeader("Data de Pagamento: de "
					+ relatorio.getDataInicio() + " a "
					+ relatorio.getDataFim());
			rownum++;
			createRowHeader("Estado do pedido: "
					+ relatorio.getEstadoPedidoDesc());
			rownum++;
			rownum++;
			rownum++;
			createRowTableHeader(new String[] { "Estado", "Pedidos",
					"Valor (€)" });
			rownum++;
			for (int i = 0; i < relatorio.getMontantes().size(); i++) {
				createRowTable(relatorio.getMontantes().get(i));
				rownum++;
			}
			rownum++;
			createRowTableHeader(new String[] { "Nº Pedido", "Data Pedido",
					"Emolumento (€)", "Data Pagamento", "Data Publicação",
					"Estado", "Matrícula", "Nº Apresentação", "Data Apresentação", "Tipo Pedido" });
			rownum++;
			for (int i = 0; i < relatorio.getResultados().size(); i++) {
				createRowTable(relatorio.getResultados().get(i));
				rownum++;
			}
			// columns width
			sheet.setColumnWidth((short) 0, (short) (512 * 6));
			sheet.setColumnWidth((short) 1, (short) (512 * 8));
			sheet.setColumnWidth((short) 2, (short) (512 * 6));
			sheet.setColumnWidth((short) 3, (short) (512 * 8));
			sheet.setColumnWidth((short) 4, (short) (512 * 8));
			sheet.setColumnWidth((short) 5, (short) (512 * 6));
			sheet.setColumnWidth((short) 6, (short) (512 * 5));
			sheet.setColumnWidth((short) 7, (short) (512 * 7));
                        sheet.setColumnWidth((short) 8, (short) (512 * 10));
			sheet.setColumnWidth((short) 9, (short) (512 * 25));
		} else if (tipo.equals("estatistica")) {
			maxColunmNum = 10;

			createRowTitle("Automóvel Online");
			rownum++;
			rownum++;
			createRowSubTitle("Dados Estatísticos");
			rownum++;
			rownum++;
			createRowHeader("Data de Pedido: de " + relatorio.getDataInicio()
					+ " a " + relatorio.getDataFim());
			rownum++;
			rownum++;
			rownum++;
			createRowTableHeader(new String[] { "Totais", "Pedidos",
					"Apresentações", "Apresentações Pendentes", "Recusas",
					"Rejeições", "Cancelados", "Concluídos",
					"Tempo médio de registo", "Qualidade do requerente" });
			rownum++;
			for (int i = 0; i < relatorio.getResultados().size(); i++) {
				createRowTable(relatorio.getResultados().get(i));
				rownum++;
			}
			// columns width
			sheet.setColumnWidth((short) 0, (short) (512 * 8));
			sheet.setColumnWidth((short) 1, (short) (512 * 6));
			sheet.setColumnWidth((short) 2, (short) (512 * 6));
			sheet.setColumnWidth((short) 3, (short) (512 * 6));
			sheet.setColumnWidth((short) 4, (short) (512 * 5));
			sheet.setColumnWidth((short) 5, (short) (512 * 5));
			sheet.setColumnWidth((short) 6, (short) (512 * 5));
			sheet.setColumnWidth((short) 7, (short) (512 * 5));
			sheet.setColumnWidth((short) 8, (short) (512 * 6));
			sheet.setColumnWidth((short) 9, (short) (512 * 6));
		} else if (tipo.equals("contabilidade")) {
			maxColunmNum = 65; // updated @ 29/06/2016 (before 63)

			createRowTitle("Automóvel Online");
			rownum++;
			rownum++;
			createRowSubTitle("Dados de Contabilidade");
			rownum++;
			rownum++;
			createRowHeader("Data de Publicação: de "
					+ relatorio.getDataInicio() + " a "
					+ relatorio.getDataFim());
			rownum++;
			rownum++;
			rownum++;
			createRowTableHeader(new String[] { "Conservatória",
					Constants.TIPO_ALTERACAOLOCACAO_DESC + " (#)",
					Constants.TIPO_ALTERACAOLOCACAO_DESC + " (€)",
					/*
					 * Constants.TIPO_CANCELAMENTOMATRICULA_DESC + " (#)",
					 * Constants.TIPO_CANCELAMENTOMATRICULA_DESC + " (€)",
					 */
					Constants.TIPO_COMPRAVENDA_DESC + " (#)",
					Constants.TIPO_COMPRAVENDA_DESC + " (€)",
					Constants.TIPO_EXTINCAOLOCACAO_DESC + " (#)",
					Constants.TIPO_EXTINCAOLOCACAO_DESC + " (€)",
					Constants.TIPO_EXTINCAORESERVA_DESC + " (#)",
					Constants.TIPO_EXTINCAORESERVA_DESC + " (€)",
					Constants.TIPO_LOCACAO_DESC + " (#)",
					Constants.TIPO_LOCACAO_DESC + " (€)",
					Constants.TIPO_PENHORA_DESC + " (#)",
					Constants.TIPO_PENHORA_DESC + " (€)",
					Constants.TIPO_ALTERACAONOME_DESC + " (#)",
					Constants.TIPO_ALTERACAONOME_DESC + " (€)",
					Constants.TIPO_ALTERACAOMORADA_DESC + " (#)",
					Constants.TIPO_ALTERACAOMORADA_DESC + " (€)",
					Constants.TIPO_RESERVA_DESC + " (#)",
					Constants.TIPO_RESERVA_DESC + " (€)",
					Constants.TIPO_TRANSITORIO_DESC + " (#)",
					Constants.TIPO_TRANSITORIO_DESC + " (€)",
					Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR_DESC + " (#)",
					Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR_DESC + " (€)",
					Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO_DESC + " (#)",
					Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO_DESC + " (€)",
					Constants.TIPO_REGISTOINICIAL_DESC + " (#)",
					Constants.TIPO_REGISTOINICIAL_DESC + " (€)",
					Constants.TIPO_HIPOTECALEGAL_DESC + " (#)",
					Constants.TIPO_HIPOTECALEGAL_DESC + " (€)",					
					Constants.TIPO_HIPOTECAJUDICIAL_DESC + " (#)",
					Constants.TIPO_HIPOTECAJUDICIAL_DESC + " (€)",				
					Constants.TIPO_HIPOTECAVOLUNTARIA_DESC + " (#)",
					Constants.TIPO_HIPOTECAVOLUNTARIA_DESC + " (€)",				
					Constants.TIPO_CANCELAMENTOHIPOTECA_DESC + " (#)",
					Constants.TIPO_CANCELAMENTOHIPOTECA_DESC + " (€)",					
					Constants.TIPO_TRANSMISSAODOACAO_DESC + " (#)",
					Constants.TIPO_TRANSMISSAODOACAO_DESC + " (€)",					
					Constants.TIPO_TRANSMISSAOPARTILHAHERANCA_DESC + " (#)",
					Constants.TIPO_TRANSMISSAOPARTILHAHERANCA_DESC + " (€)",				
					Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO_DESC + " (#)",
					Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO_DESC + " (€)",					
					Constants.TIPO_SEGUNDAVIAMATRICULA_DESC + " (#)",
					Constants.TIPO_SEGUNDAVIAMATRICULA_DESC + " (€)",					
					Constants.TIPO_REGISTOACCAO_DESC + " (#)",
					Constants.TIPO_REGISTOACCAO_DESC + " (€)",					
					Constants.TIPO_CANCELAMENTOREGISTOACCAO_DESC + " (#)",
					Constants.TIPO_CANCELAMENTOREGISTOACCAO_DESC + " (€)",
					Constants.TIPO_DECISAOJUDICIAL_DESC + " (#)",
					Constants.TIPO_DECISAOJUDICIAL_DESC + " (€)",
					Constants.TIPO_CANCELAMENTOPENHORA_DESC + " (#)",
					Constants.TIPO_CANCELAMENTOPENHORA_DESC + " (€)",
					Constants.TIPO_TRANSMISSAOFUSAO_DESC + " (#)",
					Constants.TIPO_TRANSMISSAOFUSAO_DESC + " (€)",
                                        Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL_DESC + " (#)",
                                        Constants.TIPO_COMPRAVENDA_TRANSFERENCIAPROPRIEDADEESPECIAL_DESC + " (€)",
                                        Constants.TIPO_CERTIFICADOMATRICULAESPECIAL_DESC + " (#)",
                                        Constants.TIPO_CERTIFICADOMATRICULAESPECIAL_DESC + " (€)",
                                        Constants.TIPO_COMPRAVENDA_ALDESPECIAL_DESC + " (#)",
                                        Constants.TIPO_COMPRAVENDA_ALDESPECIAL_DESC + " (€)",
					Constants.TIPO_SUPRIMENTO_DESC + " (#)",
					Constants.TIPO_SUPRIMENTO_DESC + " (€)",                                        
                                        Constants.TIPO_CMP_DESC + " (#)",
                                        Constants.TIPO_CMP_DESC + " (€)",                                        
					"Total de Pedidos", 
					"Total de Emolumentos" 
					 });
			rownum++;

			List<String[]> reportRowList = relatorio.getResultados();

			orderReportRows(reportRowList);

			for (int i = 0; i < reportRowList.size(); i++) {
				createRowTable(reportRowList.get(i));
				rownum++;
			}
			// columns width
			for (int i = 0; i < maxColunmNum; i++) {
				sheet.setColumnWidth((short) i, (short) (512 * 10));
			}
		}

		sheet.getPrintSetup().setLandscape(true);

		// write the workbook to the output stream
		// close our file (don't blow out our file handles)
		workBook.write(out);
	}

	private static void orderReportRows(List<String[]> reportRowList) {
		//String[] lisbon = null;
		String[] instituteToken = null;
		String[] institute2Token = null;
		String[] tptp = null; // "Total (por tipo de pedido)"
		String[] tdc = null; // "Total de Certidões"
		String[] tppfp = null; // "Total de Pedidos pagos fora do prazo"
		String temp = null;
		String[] tempArray = null;
		
		for (int i = 0; i < reportRowList.size(); i++) {
			tempArray = reportRowList.get(i);
			temp = tempArray[0].trim();
			if (temp.compareTo("Instituto de Registos de Notariado") == 0) {
				instituteToken = tempArray;
				reportRowList.remove(i);
				i--;
				continue;
			}
			if (temp.compareTo("Instituto de Registos e Notariado") == 0) {
				institute2Token = tempArray;
				reportRowList.remove(i);
				i--;
			}
			if (temp.compareTo("Total (por tipo de pedido)") == 0) {
				tptp = tempArray;
				reportRowList.remove(i);
				i--;
			}
			if (temp.compareTo("Total de Certidões") == 0) {
				tdc = tempArray;
				reportRowList.remove(i);
				i--;
			}
			if (temp.compareTo("Total de Pedidos pagos fora do prazo") == 0) {
				tppfp = tempArray;
				reportRowList.remove(i);
				i--;
			}
		}

		if (instituteToken != null){
			reportRowList.add(instituteToken);
		} else if (institute2Token != null){
			reportRowList.add(institute2Token);
		} 
		if (tptp != null){
			reportRowList.add(tptp);
		}
		if (tdc != null){
			reportRowList.add(tdc);
		}
		if (tppfp != null){
			reportRowList.add(tppfp);
		}
	}

	public static class CompareReportRows implements Comparator<String[]> {
		public int compare(String[] arg0, String[] arg1) {
			//String temp1 = replaceAccent(conservatoryCityName(arg0[0]).toLowerCase());
			//String temp2 = replaceAccent(conservatoryCityName(arg1[0]).toLowerCase());
			String temp1 = arg0[1];
			String temp2 = arg1[1];

			return temp1.compareTo(temp2);
		}

		protected static String replaceAccent(String accented) {
			char[] acentuados = new char[] { 'ç', 'á', 'à', 'ã', 'â', 'ä', 'é', 'è',
					'ê', 'ë', 'í', 'ì', 'î', 'ï', 'ó', 'ò', 'õ', 'ô', 'ö', 'ú',
					'ù', 'û', 'ü' };
			char[] naoAcentuados = new char[] { 'c', 'a', 'a', 'a', 'a', 'a', 'e',
					'e', 'e', 'e', 'i', 'i', 'i', 'i', 'o', 'o', 'o', 'o', 'o',
					'u', 'u', 'u', 'u' };

			for (int i = 0; i < acentuados.length; i++) {
				accented = accented.replace(acentuados[i], naoAcentuados[i]);
				accented = accented.replace(Character
						.toUpperCase(acentuados[i]), Character
						.toUpperCase(naoAcentuados[i]));
			}
			return accented;
		}

	}

	protected static String conservatoryCityName(String name) {
		String[] arrayTitle = new String[] {
				"Conservatória do Registo Civil, Predial, Comercial, Automóveis e Serviços Notariais de",
				"Conservatória do Registo Civil, Predial, Comercial e Automóvel e Serviços Notariais",
				"Conservatória dos Registos Predial, Comercial, Automóveis e Serviços Notariais de",
				"Conservatória do Registos Civil, Predial, Comercial e de Automóveis da",
				"Conservatória dos Registos Predial, Comercial, Navios e Automóveis de",
				"Conservatória dos Registos Civil, Predial, Comercial e Automóveis de",
				"Conservatória do Registo Civil, Predial, Comercial e Automóveis de",
				"Conservatória do Registo Civil, Predial, Comercial e Automóvel de",
				"Conservatória dos Registos Predial, Comercial e de Automóveis de",
				"Conservatória do Registo Predial, Comercial, e de Automóveis de",
				"Conservatória do Registo Civil, Predial, Comercial e Notário de",
				"Conservatória Registo Civil, Predial, Comercial e Automóvel de",
				"Conservatória do Registo Predial, Comercial e de Automóveis de",
				"Conservatória dos Registos  Predial, Comercial e Automóvel  de",
				"Conservatória dos Registos Predial, Comercial e Automóveis de",
				"Conservatória do Registo Predial Comercial e de Automóveis de",
				"Conservatória dos Registos Predial, Comercial e Automóvel da",
				"Conservatória dos Registos Predial, Comercial e Automóvel de",
				"Conservatória do Registo Predial, Comercial e Automóveis de",
				"Conservatória do Registo Predial, Comercial e Automóvel de",
				"Conservatória dos Registos Civil, Predial e Comercial de",
				"Conservatória Registo Predial, Comercial e Automóveis de",
				"Conservatória dos Registos Comercial e de Automóveis de",
				"Conservatória do Registo Civil e Predial e Cartório de",
				"Conservatória do Registo Civil, Predial e Comercial de",
				"Conservatória do Registo Civil, Predial e Comercial da",
				"Conservatória dos Registos Comercial e Automóveis de",
				"2ª Conservatória do Registo Predial e Comercial da",
				"2ª Conservatória do Registo Predial e Automóvel de",
				"Conservatória dos Registos Predial e Comercial da",
				"Conservatória dos Registos Predial e Comercial de",
				"Conservatória do Registo Predial e Comercial de",
				"Conservatória do Registo Civil e Automóveis de",
				"Conservatória do Registo Predial, Comercial de",
				"Conservatória dos Registos Civil e Predial de",
				"Conservatória do Registo Civil e Predial de",
				"Conservatória Registo Predial e Comercial",
				"Conservatória do Registo de Automóveis do",
				"2ª Conservatória dos Registos Predial de",
				"1.ª Conservatória do Registo Predial de",
				"1ª Conservatória do Registo Predial da",
				"2ª Conservatória do Registo Predial de",
				"Conservatória do Registo Automóvel de",
				"Conservatória de registo Comercial de",
				"Conservatória do Registo Comercial de",
				"Conservatória do Registo Predial de" };
		name = name.trim();
		for (int i = 0; i < arrayTitle.length; i++) {
			if (name.startsWith(arrayTitle[i])) {
				int prefixSize = arrayTitle[i].length();
				return name.substring(prefixSize, name.length()).trim();
			}
		}
		return name;
	}

	/**
	 * @param args
	 */
	public static void main(String[] args) {

		try {
			// create a new file
			FileOutputStream out = new FileOutputStream("d:/tmp/workbook.xls");
			Relatorio relatorio = new Relatorio();
			// create a new workbook
			new Report().createReport(out, relatorio, "backoffice");

			out.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
