package novabase.itij.autoonline.stringoperations;
import java.lang.String;
import java.io.*;
 
public class Username {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		
		//String str = args[0];
		String[] temp;
		String username = "";
		 
		/* delimiter */
		String delimiter = " ";
		
		String file = "D:\\nomes.txt";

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
				temp = line.split(delimiter);
				
				
				/* print substrings */
				for(int i =0; i < temp.length ; i++)
				{
					if (!temp[i].equals("de") && !temp[i].equals("do") && !temp[i].equals("da") && !temp[i].equals("dos") && !temp[i].equals("das") && !temp[i].equals("e"))
					{
						if (i != temp.length - 1)
						{
							username += (temp[i]).substring(0, 1).toLowerCase();
						}
						else
						{
							if (username.length() > 3)
							{	
								username = username.substring(0, 3);
							}	
							username += (temp[i]).toLowerCase().replaceAll("ç", "c").replaceAll("á", "a").replaceAll("ã", "a").replaceAll("õ", "o").replaceAll("ê", "e").replaceAll("í", "i").replaceAll("ó", "o").replaceAll("ú", "u").replaceAll("â", "a").replaceAll("'", "");
						}
					}
				}
				
				System.out.println( username/* + "-" + line*/);
				username = "";
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
