
package novabase.itij.autoonline.displaytag;

import java.util.Comparator;
import java.util.StringTokenizer;

public class LinkComparator implements Comparator<String> {

	public int compare(String arg0, String arg1) {

		try{
			arg0 = arg0.replaceAll("</a>", "");
			arg1 = arg1.replaceAll("</a>", "");
			
			StringTokenizer stok0 = new StringTokenizer(arg0, ">");
			StringTokenizer stok1 = new StringTokenizer(arg1, ">");
			
			// retira das Strings a particula XXX/XXXX</a>
			String alterArg0 = stok0.nextToken();
			alterArg0 = stok0.nextToken();
			String alterArg1 = stok1.nextToken();
			alterArg1 = stok1.nextToken();
			
			// retira das Strings a particula XXX/XXXX
			StringTokenizer st0 = new StringTokenizer(alterArg0, "/");
			StringTokenizer st1 = new StringTokenizer(alterArg1, "/");
			
			Integer numPedido0 = Integer.parseInt(st0.nextToken());
			Integer ano0 = Integer.parseInt(st0.nextToken());	
		
			Integer numPedido1 = Integer.parseInt(st1.nextToken());
			Integer ano1 = Integer.parseInt(st1.nextToken());
		
			int tmp = ano0.compareTo(ano1);
			if(tmp != 0) {
				// anos diferentes, ordena por ano
				return tmp; 
			}
			return numPedido0.compareTo(numPedido1);
		}catch (Exception e)
		{
			return 1;
		}
	}
}
