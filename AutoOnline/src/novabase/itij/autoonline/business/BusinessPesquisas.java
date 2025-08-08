/**
 * 
 */
package novabase.itij.autoonline.business;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;

import novabase.itij.autoonline.Utils;
import novabase.itij.autoonline.bean.EstatisticaCertidoes;
import novabase.itij.autoonline.bean.PesquisaAvancada;
import novabase.itij.autoonline.data.ChaveAcesso;
import novabase.itij.autoonline.data.Conteudo;
import novabase.itij.autoonline.data.Feriados;
import novabase.itij.autoonline.data.VoCentroArbitral;
import novabase.itij.autoonline.data.VoPedidosRegisto;

import org.apache.cayenne.DataRow;
import org.apache.cayenne.access.DataContext;
import org.apache.cayenne.exp.Expression;
import org.apache.cayenne.exp.ExpressionFactory;
import org.apache.cayenne.query.SQLTemplate;
import org.apache.cayenne.query.SelectQuery;

import application.properties.AppProperties;
import application.properties.Constants;
import org.apache.commons.lang.StringUtils;

public class BusinessPesquisas extends BusinessCommon {

	//private static Logger logger = Logger.getLogger(BusinessPesquisas.class);
	
	public BusinessPesquisas() {
		super();
	}
	
	public BusinessPesquisas(String utilizador) {
		super(utilizador);
	}
	
	@SuppressWarnings("unchecked")
	public ArrayList<VoPedidosRegisto> listaPedidosCASA(Date data_inicio, Date data_fim){
		
		Expression qualifier = ExpressionFactory.greaterOrEqualExp(VoCentroArbitral.CRIADO_EM_PROPERTY,data_inicio);
		qualifier = qualifier.andExp(ExpressionFactory.lessOrEqualExp(VoCentroArbitral.CRIADO_EM_PROPERTY, data_fim));
		SelectQuery select = new SelectQuery(VoCentroArbitral.class, qualifier);
		List<VoCentroArbitral> list = ctx.performQuery(select);
		ArrayList<VoPedidosRegisto> result = new ArrayList<VoPedidosRegisto>();
		
		for (int i = 0; i < list.size(); i++) {
			result.add(list.get(i).getCentroArbitralFromPedido().get(0));			
		}
		return result;
	}	
	
	@SuppressWarnings("unchecked")
	public List<VoPedidosRegisto> obtemPedidos(String codConservatoria, String perfil, Integer[] array, PesquisaAvancada pesquisa){
		
		Properties appProperties = new AppProperties().getProperties();
		SimpleDateFormat formater = new SimpleDateFormat("dd-MM-yyyy HH:mm");
		
		String[] tipos = null;
		// verificacao de qual o outro tipo de pedido de registo
		if(pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_EXTINCAORESERVA)){
			tipos = new String[]{Constants.TIPO_COMPRAVENDA, Constants.TIPO_EXTINCAORESERVA};
		} else if(pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_EXTINCAOLOCACAO)){
			tipos = new String[]{Constants.TIPO_COMPRAVENDA, Constants.TIPO_EXTINCAOLOCACAO};
		} else if(pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_LOCACAO)){
			tipos = new String[]{Constants.TIPO_COMPRAVENDA, Constants.TIPO_LOCACAO};
		} else if(pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_RESERVA)){
			tipos = new String[]{Constants.TIPO_COMPRAVENDA, Constants.TIPO_RESERVA};
		} else if(pesquisa.getTipo().equals(Constants.TIPO_ALTERACAONOME_MORADA)){
			tipos = new String[]{Constants.TIPO_ALTERACAONOME, Constants.TIPO_ALTERACAOMORADA};
		} else if(pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_HIPOTECAVOLUNTARIA)){
			tipos = new String[]{Constants.TIPO_COMPRAVENDA, Constants.TIPO_HIPOTECAVOLUNTARIA};
		} else if(pesquisa.getTipo().equals(Constants.TIPO_COMPRAVENDA_CANCELAMENTOHIPOTECA)){
			tipos = new String[]{Constants.TIPO_COMPRAVENDA, Constants.TIPO_CANCELAMENTOHIPOTECA};
		} else {
			tipos = new String[]{pesquisa.getTipo(), null};
		}
		
		
		Expression qualifier = ExpressionFactory.expTrue();
		if(!pesquisa.getNumPedido().equals("")){
			//criterio numPedido
			qualifier = qualifier.andExp(ExpressionFactory.matchExp(VoPedidosRegisto.NUM_PEDIDO_PROPERTY, pesquisa.getNumPedido()));
		
			if(Constants.PERFIL_IMTT.equals(perfil)){
				qualifier = qualifier.andExp(ExpressionFactory.inExp(VoPedidosRegisto.TIPO_PEDIDO_PROPERTY, new Object[]{(Constants.TIPO_APREENSAO)}));
			}
			
		} else if(!pesquisa.getReferencia().equals("") && !pesquisa.getEntidade().equals("")){
			
			SQLTemplate query = new SQLTemplate(VoPedidosRegisto.class,	
					"select v.* from vo_pedidos_registo v, vo_ref_mb_pedido r where v.id_ref_mb=r.id and r.entidade='"+ pesquisa.getEntidade() +"' and r.referencia='" + pesquisa.getReferencia() + "'");
				
			
			List<VoPedidosRegisto> listaPedidos = ctx.performQuery(query);

			
			return listaPedidos;
			
		} else {
			//criterio tipoPedido		
			if(!pesquisa.getTipo().equals(Constants.TIPO_TODOS)){
				if(pesquisa.getTipo().equals(Constants.TIPO_ALTERACAONOME_MORADA)){
					qualifier = qualifier.andExp(ExpressionFactory.inExp(VoPedidosRegisto.TIPO_PEDIDO_PROPERTY, (Object[])tipos));
				} else {
					qualifier = qualifier.andExp(ExpressionFactory.matchExp(VoPedidosRegisto.TIPO_PEDIDO_PROPERTY, tipos[0]));
					if(tipos[1]!=null){
						qualifier = qualifier.andExp(ExpressionFactory.matchExp(VoPedidosRegisto.COMPOSTO_COM_PROPERTY, tipos[1]));
					}
				}				
			}
			
			//criterio estadoPedido
			qualifier = qualifier.andExp(ExpressionFactory.inExp(VoPedidosRegisto.ESTADO_PROPERTY, (Object[])array));	
						
			//criterio matricula e data de pedido (inicio e fim)
			if(!pesquisa.getMatricula().equals("")){
				qualifier = qualifier.andExp(ExpressionFactory.matchExp(VoPedidosRegisto.MATRICULA_PROPERTY, pesquisa.getMatricula()));
			}
			
			if(!pesquisa.getData_inicio().equals("")){				
				try {
					Date data_inicio = formater.parse(pesquisa.getData_inicio() + " 00:00");
					qualifier = qualifier.andExp(ExpressionFactory.greaterOrEqualExp(VoPedidosRegisto.DATA_PEDIDO_PROPERTY, data_inicio));
				} catch (Exception e) {
				}
			}
			if(!pesquisa.getData_fim().equals("")){
				try {
					Date data_fim = formater.parse(pesquisa.getData_fim() + " 23:59");
					qualifier = qualifier.andExp(ExpressionFactory.lessOrEqualExp(VoPedidosRegisto.DATA_PEDIDO_PROPERTY, data_fim));
				} catch (Exception e) {
				}
			}  
		}
		
		if(!perfil.equals(Constants.PERFIL_SUPERADMIN) && !perfil.equals(Constants.PERFIL_IMTT) && !codConservatoria.equals("")){
			qualifier = qualifier.andExp(ExpressionFactory.matchExp(VoPedidosRegisto.COD_CONSERVATORIA_PROPERTY, codConservatoria));
		}
		else if(Constants.PERFIL_IMTT.equals(perfil)){
			qualifier = qualifier.andExp(ExpressionFactory.notInExp(VoPedidosRegisto.ESTADO_PROPERTY, new Object[]{((Integer)Constants.RECUSADO)}));
			try {
				qualifier = qualifier.andExp(ExpressionFactory.greaterOrEqualExp(VoPedidosRegisto.DATA_PEDIDO_PROPERTY, formater.parse("01-01-2009 00:00")));
			} catch (Exception e) {
			}
		}
		
		SelectQuery select = new SelectQuery(VoPedidosRegisto.class, qualifier);
		try {
			select.setFetchLimit(Integer.parseInt(appProperties.getProperty(Constants.AO_FETCH_LIMIT)));
		} catch (NumberFormatException e) {			
		}
		select.setRefreshingObjects(true);
		
		
		return ctx.performQuery(select);
		
	}
	
	@SuppressWarnings("unchecked")
	public static List<VoPedidosRegisto> findByNumPedido(String numPedido, DataContext ctx) {
		Expression exp = ExpressionFactory.matchExp(VoPedidosRegisto.NUM_PEDIDO_PROPERTY, numPedido);
		SelectQuery query = new SelectQuery(VoPedidosRegisto.class, exp);
		
		return (List<VoPedidosRegisto>) ctx.performQuery(query);
	}

	@SuppressWarnings("unchecked")
	public List<Feriados> obtemFeriadosNacionais()
	{
		Expression qualifier = ExpressionFactory.matchExp(Feriados.TIPO_FERIADO_PROPERTY, Constants.TIPO_FERIADO_NACIONAL);
		
		SelectQuery query = new SelectQuery(Feriados.class, qualifier);
		
		return ctx.performQuery(query);
	}
	
	@SuppressWarnings({ "unchecked", "deprecation" })
	public List<Integer[]> numCertidoes(PesquisaAvancada pesquisa){
		
		DataContext context = DataContext.getThreadDataContext();
		
		pesquisa.setData_inicio(pesquisa.getData_inicio()+ " 00:00");
		pesquisa.setData_fim(pesquisa.getData_fim()+ " 23:59");		
		
		HashMap<String, Date> params = new HashMap<String, Date>();
		params.put("inicio",(Date)pesquisa.getData_inicioDtTime(true));
		params.put("fim",(Date)pesquisa.getData_fimDtTime(true));

		List<DataRow> list = (List<DataRow>) context.performQuery("Certidoes",params,true);
		
		List<Integer[]> result = new ArrayList<Integer[]>();
		
		for (Iterator iterator = list.iterator(); iterator.hasNext();) {
			DataRow dataRow = (DataRow) iterator.next();
			
			Integer estado = Utils.bigDecimalToInt((BigDecimal)dataRow.get("ESTADO"));
			Integer num_certidoes = Utils.bigDecimalToInt((BigDecimal)dataRow.get("NUM_CERTIDOES"));
			
			if(Constants.REQUERIDO==estado || Constants.CONCLUIDO==estado || Constants.CANCELADO==estado){	

				result.add(new Integer[]{estado, num_certidoes});
			}			
		}
		
		return result;
	}

	@SuppressWarnings("unchecked")
	public List<ChaveAcesso> obtemCertidoesBackoffice(String matricula, String criadoPor)
	{	
		Properties appProperties = new AppProperties().getProperties();
	
		Expression qualifier = ExpressionFactory.expTrue();
		qualifier = qualifier.andExp(ExpressionFactory.matchExp(VoPedidosRegisto.MATRICULA_PROPERTY, matricula));
                if (StringUtils.isNotEmpty(criadoPor)){
                    qualifier = qualifier.andExp(ExpressionFactory.matchExp(VoPedidosRegisto.CRIADO_POR_PROPERTY, criadoPor));
                }
		qualifier = qualifier.andExp(ExpressionFactory.matchExp(VoPedidosRegisto.TIPO_PEDIDO_PROPERTY, Constants.TIPO_CERTIDAOONLINE));
		qualifier = qualifier.andExp(ExpressionFactory.matchExp(VoPedidosRegisto.ESTADO_PROPERTY, Constants.CONCLUIDO));
		qualifier = qualifier.andExp(ExpressionFactory.matchExp(VoPedidosRegisto.ORIGEM_CERTIDAO_PROPERTY, Constants.ORIGEM_CERTIDAO_BACKOFFICE));
		
		SelectQuery select = new SelectQuery(VoPedidosRegisto.class, qualifier);
		try {
			select.setFetchLimit(Integer.parseInt(appProperties.getProperty(Constants.AO_FETCH_LIMIT)));
		} catch (NumberFormatException e) {			
		}
		select.setRefreshingObjects(true);
		select.addOrdering(Conteudo.CRIADO_EM_PROPERTY, false);
		
		List<VoPedidosRegisto> listaPedidos = ctx.performQuery(select);
		
		List<ChaveAcesso> listaChaves = new ArrayList<ChaveAcesso>();
		
		if (listaPedidos != null)
		{
			for (VoPedidosRegisto voPedidosRegisto : listaPedidos) 
			{
				ChaveAcesso chave = voPedidosRegisto.getPedidoToChaveAcesso();
				listaChaves.add(chave);
			}
		}
		
		return listaChaves;
	}
	
	@SuppressWarnings("unchecked")
	public List<EstatisticaCertidoes> obtemEstatisticaCertidoesBackoffice(String dataInicio, String dataFim)
	{	
		ArrayList<EstatisticaCertidoes> estatisticaCertidoesList = new ArrayList<EstatisticaCertidoes>();
		String queryDataInicio = "";
		String queryDataFim = "";
		int totalCertidoes = 0;
		
		if(!dataInicio.equals(""))
		{				
			queryDataInicio = "and p.data_pedido > to_date('" + dataInicio + " 00:00', 'dd-MM-yyyy HH24:MI')";
		}
		
		if(!dataFim.equals(""))
		{				
			queryDataFim = "and p.data_pedido < to_date('" + dataFim + " 23:59', 'dd-MM-yyyy HH24:MI')";
		}
	
		SQLTemplate query = new SQLTemplate(VoPedidosRegisto.class, 	
				" select c.nome as CONSERVATORIA, count(*) as TOTAL" +
				" from vo_pedidos_registo p, conservatoria c " +
				" where p.tipo_pedido = '" + Constants.TIPO_CERTIDAOONLINE + "' " +
				" and p.estado = " + Constants.CONCLUIDO + " "+
				" and p.origem_certidao = '" + Constants.ORIGEM_CERTIDAO_BACKOFFICE + "' " +
				" and p.criado_por = c.codigo " +
				queryDataInicio +
				queryDataFim +
				" group by c.nome " +
				" order by TOTAL desc"
						);
		
		query.setFetchingDataRows(true);
		List<DataRow> list = ctx.performQuery(query);
		
		for (Iterator<DataRow> iterator = list.iterator(); iterator.hasNext();) 
		{
			EstatisticaCertidoes estatisticaCertidoes = new EstatisticaCertidoes();
			DataRow row = (DataRow) iterator.next();
			estatisticaCertidoes.setConservatoria((String) row.get("CONSERVATORIA"));
			estatisticaCertidoes.setTotal((String) row.get("TOTAL").toString());
			estatisticaCertidoesList.add(estatisticaCertidoes);
			
			totalCertidoes += Integer.parseInt(estatisticaCertidoes.getTotal());
		}
		
		EstatisticaCertidoes totalEstatisticaCertidoes = new EstatisticaCertidoes();
		totalEstatisticaCertidoes.setConservatoria("Todas");
		totalEstatisticaCertidoes.setTotal(totalCertidoes+"");
		estatisticaCertidoesList.add(totalEstatisticaCertidoes);
		
		return estatisticaCertidoesList;
	}
}
