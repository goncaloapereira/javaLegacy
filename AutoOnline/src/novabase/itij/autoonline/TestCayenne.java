package novabase.itij.autoonline;

/*import java.util.List;
import novabase.itij.autoonline.data.VoPedidosRegisto;

import org.apache.cayenne.access.DataContext;
import org.apache.cayenne.exp.Expression;
import org.apache.cayenne.exp.ExpressionFactory;
import org.apache.cayenne.query.SelectQuery;
import org.apache.log4j.BasicConfigurator;*/

public class TestCayenne {
/*
	public static void add() {
		DataContext ctx = DataContext.createDataContext();

		TesteNomes nome = new TesteNomes();
		nome.setPrimeiroNome("Joaquim");
		nome.setUltimoNome("Carvalhal");
		
		ctx.registerNewObject(nome);
		
		TesteMorada morada = new TesteMorada();
		morada.setMorada("Rua dos Clérigos");
		morada.setCodPostal4("1234");
		morada.setCodPostal3("567");
		morada.setLocalidade("Alcaide de Freitas");
		morada.setToTesteNomes(nome);

		ctx.registerNewObject(morada);
		
		TesteMorada morada2 = new TesteMorada();
		morada2.setMorada("Av. Passos Manuel");
		morada2.setCodPostal4("322");
		morada2.setCodPostal3("999");
		morada2.setLocalidade("Alguidar de Baixo");
		morada2.setToTesteNomes(nome);
		
		ctx.registerNewObject(morada2);
		
		ctx.commitChanges();
		
	}
	*/
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		/*BasicConfigurator.configure();
		
		DataContext context = DataContext.createDataContext();
		
		Expression exp = ExpressionFactory.matchExp(VoPedidosRegisto.NUM_PEDIDO_PROPERTY, "1220/2008");
		SelectQuery query = new SelectQuery(VoPedidosRegisto.class, exp);
		List<VoPedidosRegisto> list = context.performQuery(query);
		VoPedidosRegisto pedido = list.get(0);
		
		System.out.println(pedido.getTipoPedidoApr());*/

	}

}
