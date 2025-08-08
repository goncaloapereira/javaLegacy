package novabase.itij.autoonline.stringoperations;

import java.io.BufferedReader;
import java.io.FileReader;

public class Localidade {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		String[] temp;
		String localidade = "";
		 
		/* delimiter */
		String delimiter = " ";
		
		String file = "D:\\conservatorias.txt";

		//Open a file reader first. It represents a stream to the file.
		java.io.FileReader fr;
		try {
			fr = new FileReader( file );
			java.io.BufferedReader reader = new BufferedReader( fr ) ;
			String line = null ;
			//Now read the file one at a time until you get a null indicating the end
			//of file.
			while( ( line = reader.readLine() ) != null )
			{
				/* given string will be split by the argument delimiter provided. */
				line = line.replaceAll(",", " ");
				line = line.replaceAll("'", "");
				temp = line.split(delimiter);
				
				
				/* print substrings */
				for(int i =0; i < temp.length ; i++)
				{
					if (!temp[i].equals("de") && !temp[i].equals("do") && !temp[i].equals("da") && !temp[i].equals("dos") && !temp[i].equals("das") && !temp[i].equals("e"))
					{
						if (!temp[i].equals("Conservatória") && 
							!temp[i].equals("Registo") &&
							!temp[i].equals("registo") &&
							!temp[i].equals("Registos") &&
							!temp[i].equals("Civil") &&
							!temp[i].equals("Predial") &&
							!temp[i].equals("Comercial") &&
							!temp[i].equals("Automóvel") &&
							!temp[i].equals("Automóveis") &&
							!temp[i].equals("Navios") &&
							!temp[i].equals("1ª") &&
							!temp[i].equals("1.ª") &&
							!temp[i].equals("2ª") &&
							!temp[i].equals("Serviços") &&
							!temp[i].equals("Cartório") &&
							!temp[i].equals("Notarial") &&
							!temp[i].equals("Notário") &&
							!temp[i].equals("Notariais")
							)
						{
							localidade += (temp[i]).toLowerCase();
						}
					}
				}
				
				System.out.println( localidade /* + "-" + line*/);
				localidade = "";
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
