package novabase.itij.autoonline.stringoperations;
import java.lang.String;
import java.io.*;

import autoonline.desencrypter.DesEncrypter;

public class Password {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
			
		String file = "D:\\usernames.txt";
		DesEncrypter des = new DesEncrypter();
		//String pass = "";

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
				System.out.println(/*line + " - " + */des.encrypt(line.toUpperCase()));
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
