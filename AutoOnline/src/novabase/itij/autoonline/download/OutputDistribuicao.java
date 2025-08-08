/**
 * 
 */
package novabase.itij.autoonline.download;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

import novabase.itij.autoonline.business.BusinessConservatorias;
import novabase.itij.autoonline.data.Conservatoria;
import novabase.itij.autoonline.data.Distribuicao;
import application.properties.*;
import autoonline.exception.AutoOnlineException;

import org.apache.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;

public class OutputDistribuicao {

	private short rownum;
	private HSSFWorkbook workBook;
	private HSSFSheet sheet;
	private HSSFFont fontTable;
	private HSSFCellStyle styleTable;
	private Report output;
	
	private static Logger logger = Logger.getLogger(OutputDistribuicao.class);

	public OutputDistribuicao() 
	{
		rownum = 0;
		workBook = new HSSFWorkbook();
		sheet = workBook.createSheet("Distribuição");
				
		fontTable = workBook.createFont();
		fontTable.setFontHeightInPoints((short) 8);
		fontTable.setFontName(HSSFFont.FONT_ARIAL);
		fontTable.setColor(HSSFColor.BLACK.index);

		styleTable = workBook.createCellStyle();
		styleTable.setDataFormat(HSSFDataFormat.getBuiltinFormat("text"));
		styleTable.setFont(fontTable);
		styleTable.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		styleTable.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);

		output = new Report();
	}

	@SuppressWarnings("unused")
	private ArrayList<String[]> mapeiaDistribuicaoPorTipoPedido(ArrayList<Distribuicao> listaDistribuicao) throws AutoOnlineException
	{
		BusinessConservatorias bc = new BusinessConservatorias();
		ArrayList<Conservatoria> listaConservatorias = bc.obtemConservatorias();
		ArrayList<String[]> distribuicaoMapeada = new ArrayList<String[]>();
		
		for (int i = 0; i < listaConservatorias.size(); i++)
		{
			Conservatoria conservatoria = listaConservatorias.get(i);
			if (!conservatoria.getCodigo().equals(Constants.CONSERVATORIA_INICIAL)) // nao incluir esta conservatória 
			{
				String[] linhaExcel = new String[Constants.DIST_EXCEL_COLS];
				linhaExcel[Constants.DIST_IDX_NOME_CONS] = conservatoria.getNome();
				linhaExcel[Constants.DIST_IDX_COD_CONS] = conservatoria.getCodigo();
				for (int j = 0; j < listaDistribuicao.size(); j ++)
				{
					if (conservatoria.getCodigo().equals(listaDistribuicao.get(j).getCodConservatoria()))
					{
						Distribuicao distribuicao = listaDistribuicao.get(j);
						String percentagemDistribuicao = distribuicao.getPercentagem().toString().replace('.', ',');
						
						if (distribuicao.getTipoPedido().equals(Constants.TIPO_APREENSAO)){
							linhaExcel[Constants.DIST_IDX_A] = percentagemDistribuicao;
						}
						else if (distribuicao.getTipoPedido().equals(Constants.TIPO_ALTERACAOLOCACAO)){
							linhaExcel[Constants.DIST_IDX_AL] = percentagemDistribuicao;
						}
						else if (distribuicao.getTipoPedido().equals(Constants.TIPO_ALTERACAOMORADA)){
							linhaExcel[Constants.DIST_IDX_AM] = percentagemDistribuicao;
						}
						else if (distribuicao.getTipoPedido().equals(Constants.TIPO_ALTERACAONOME)){
							linhaExcel[Constants.DIST_IDX_AN] = percentagemDistribuicao;
						}
						else if (distribuicao.getTipoPedido().equals(Constants.TIPO_CANCELAMENTOHIPOTECA)){
							linhaExcel[Constants.DIST_IDX_CH] = percentagemDistribuicao;
						}
						else if (distribuicao.getTipoPedido().equals(Constants.TIPO_CANCELAMENTOMATRICULA)){
							linhaExcel[Constants.DIST_IDX_CM] = percentagemDistribuicao;
						}
						else if (distribuicao.getTipoPedido().equals(Constants.TIPO_CANCELAMENTOPENHORA)){
							linhaExcel[Constants.DIST_IDX_CP] = percentagemDistribuicao;
						}
						else if (distribuicao.getTipoPedido().equals(Constants.TIPO_CANCELAMENTOREGISTOACCAO)){
							linhaExcel[Constants.DIST_IDX_CRA] = percentagemDistribuicao;
						}
						else if (distribuicao.getTipoPedido().equals(Constants.TIPO_DECISAOJUDICIAL)){
							linhaExcel[Constants.DIST_IDX_DJ] = percentagemDistribuicao;
						}
						else if (distribuicao.getTipoPedido().equals(Constants.TIPO_EXTINCAOLOCACAO)){
							linhaExcel[Constants.DIST_IDX_EL] = percentagemDistribuicao;	
						}
						else if (distribuicao.getTipoPedido().equals(Constants.TIPO_EXTINCAORESERVA)){
							linhaExcel[Constants.DIST_IDX_ERE] = percentagemDistribuicao;	
						}
						else if (distribuicao.getTipoPedido().equals(Constants.TIPO_HIPOTECAJUDICIAL)){
							linhaExcel[Constants.DIST_IDX_HJ] = percentagemDistribuicao;
						}
						else if (distribuicao.getTipoPedido().equals(Constants.TIPO_HIPOTECALEGAL)){
							linhaExcel[Constants.DIST_IDX_HL] = percentagemDistribuicao;
						}
						else if (distribuicao.getTipoPedido().equals(Constants.TIPO_HIPOTECAVOLUNTARIA)){
							linhaExcel[Constants.DIST_IDX_HV] = percentagemDistribuicao;
						}
						else if (distribuicao.getTipoPedido().equals(Constants.TIPO_LOCACAO)){
							linhaExcel[Constants.DIST_IDX_L] = percentagemDistribuicao;
						}
						else if (distribuicao.getTipoPedido().equals(Constants.TIPO_PENHORA)){
							linhaExcel[Constants.DIST_IDX_P] = percentagemDistribuicao;
						}
						else if (distribuicao.getTipoPedido().equals(Constants.TIPO_COMPRAVENDA)){
							linhaExcel[Constants.DIST_IDX_R] = percentagemDistribuicao;
						}
						else if (distribuicao.getTipoPedido().equals(Constants.TIPO_REGISTOACCAO)){
							linhaExcel[Constants.DIST_IDX_RA] = percentagemDistribuicao;
						}
						else if (distribuicao.getTipoPedido().equals(Constants.TIPO_RESERVA)){
							linhaExcel[Constants.DIST_IDX_RE] = percentagemDistribuicao;
						}
						else if (distribuicao.getTipoPedido().equals(Constants.TIPO_REGISTOINICIAL)){
							linhaExcel[Constants.DIST_IDX_RI] = percentagemDistribuicao;
						}
						else if (distribuicao.getTipoPedido().equals(Constants.TIPO_TRANSITORIO)){
							linhaExcel[Constants.DIST_IDX_T] = percentagemDistribuicao;
						}
						else if (distribuicao.getTipoPedido().equals(Constants.TIPO_TRANSMISSAODOACAO)){
							linhaExcel[Constants.DIST_IDX_TD] = percentagemDistribuicao;
						}
						else if (distribuicao.getTipoPedido().equals(Constants.TIPO_TRANSMISSAOLOCACAO_LOCADOR)){
							linhaExcel[Constants.DIST_IDX_TLD] = percentagemDistribuicao;
						}
						else if (distribuicao.getTipoPedido().equals(Constants.TIPO_TRANSMISSAOLOCACAO_LOCATARIO)){
							linhaExcel[Constants.DIST_IDX_TLT] = percentagemDistribuicao;
						}
						else if (distribuicao.getTipoPedido().equals(Constants.TIPO_TRANSMISSAOPARTILHADIVORCIO)){
							linhaExcel[Constants.DIST_IDX_TPD] = percentagemDistribuicao;
						}
						else if (distribuicao.getTipoPedido().equals(Constants.TIPO_TRANSMISSAOPARTILHAHERANCA)){	
							linhaExcel[Constants.DIST_IDX_TPH] = percentagemDistribuicao;
						}
						else if (distribuicao.getTipoPedido().equals(Constants.TIPO_SEGUNDAVIAMATRICULA)){
							linhaExcel[Constants.DIST_IDX_SVM] = percentagemDistribuicao;
						}
						else if (distribuicao.getTipoPedido().equals(Constants.TIPO_TRANSMISSAOFUSAO)){
							linhaExcel[Constants.DIST_IDX_TF] = percentagemDistribuicao;
						}
					}
				}
				//distribuicaoMapeada.add(substituiVaziosPorZero(linhaExcel));
				distribuicaoMapeada.add(linhaExcel);
			}
		}
		return distribuicaoMapeada;
	}

	private ArrayList<String[]> mapeiaDistribuicao(ArrayList<Distribuicao> listaDistribuicao) throws AutoOnlineException
	{
		BusinessConservatorias bc = new BusinessConservatorias();
		ArrayList<Conservatoria> listaConservatorias = bc.obtemConservatorias();
		ArrayList<String[]> distribuicaoMapeada = new ArrayList<String[]>();
		
		for (int i = 0; i < listaConservatorias.size(); i++)
		{
			Conservatoria conservatoria = listaConservatorias.get(i);
			if (!conservatoria.getCodigo().equals(Constants.CONSERVATORIA_INICIAL)) // nao incluir esta conservatória 
			{
				String[] linhaExcel = new String[Constants.DIST_EXCEL_COLS];
				linhaExcel[Constants.DIST_IDX_NOME_CONS] = conservatoria.getNome();
				linhaExcel[Constants.DIST_IDX_COD_CONS] = conservatoria.getCodigo();
				for (int j = 0; j < listaDistribuicao.size(); j ++)
				{
					if (conservatoria.getCodigo().equals(listaDistribuicao.get(j).getCodConservatoria()) &&
							listaDistribuicao.get(j).getTipoPedido().equals(Constants.TIPO_COMPRAVENDA))
					{
						linhaExcel[Constants.DIST_IDX_DISTRIBUICAO] = listaDistribuicao.get(j).getPercentagem().toString().replace('.', ',');
					}
				}
				distribuicaoMapeada.add(linhaExcel);
			}
		}
		return distribuicaoMapeada;
	}
	
	public void createExcelFile(OutputStream out, ArrayList<Distribuicao> listaDistribuicao) throws IOException
	{
		output.createRowTitle("Automóvel Online", workBook, sheet, Constants.DIST_TITLE_ROW, Constants.DIST_EXCEL_COLS);

		output.createRowSubTitle("Distribuição de Pedidos", workBook, sheet, Constants.DIST_SUBTITLE_ROW, Constants.DIST_EXCEL_COLS);
	
		output.createRowTableHeader(new String[] { "Designação da Conservatória", "Código da Conservatória", "Distribuição"
				}, workBook, sheet, Constants.DIST_TABLE_HEADER_ROW, Constants.DIST_EXCEL_COLS);

		List<String[]> reportRowList = null;
		try {
			reportRowList = mapeiaDistribuicao(listaDistribuicao);
		} catch (AutoOnlineException e) {
			logger.error(e.getMessage(), e);
		}

		rownum = Constants.DIST_TABLE_START_ROW;
		for (int i = 0; i < reportRowList.size(); i++) {
			output.createRowTable(reportRowList.get(i), sheet, rownum, styleTable);
			rownum++;
		}
		
		/*
		// columns width
		for (int i = 0; i < Constants.DIST_EXCEL_COLS; i++) {
			sheet.setColumnWidth((short) i, (short) (512 * 10));
		}
		*/
		
		sheet.setColumnWidth(Constants.DIST_IDX_NOME_CONS, (short) (512 * 40));
		sheet.setColumnWidth(Constants.DIST_IDX_COD_CONS, (short) (512 * 10));
		sheet.setColumnWidth(Constants.DIST_IDX_DISTRIBUICAO, (short) (512 * 10));
		
		sheet.getPrintSetup().setLandscape(true);

		// write the workbook to the output stream
		// close our file (don't blow out our file handles)
		workBook.write(out);
	}
}
