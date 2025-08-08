/**
 * 
 */
package novabase.itij.autoonline.load;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;

import novabase.itij.autoonline.data.TbCodigosPostais;

import org.apache.cayenne.access.DataContext;
import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.Level;
import org.apache.log4j.Logger;

public class LoadCodigosPostais {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		
		BasicConfigurator.configure();
		Logger.getRootLogger().setLevel(Level.ERROR);
		
		File f = new File("D:\\NovaBase\\ITIJ\\AutoOnline\\todos_cp.txt");
		Reader r = null;
		try {
			r = new FileReader(f);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
			
			System.exit(-1);
		}
		
		BufferedReader br = new BufferedReader(r);
		
		String line = null;
		
		DataContext ctx = DataContext.createDataContext();
		
		try {
			int count = 0;
			int count2 = 0;
			while((line = br.readLine()) != null) {
				
				String[] tmp = line.split(";");
				int i = 0;
				TbCodigosPostais cp = (TbCodigosPostais) ctx.newObject(TbCodigosPostais.class);
				
				cp.setDd(tmp[i++]);
				cp.setCc(tmp[i++]);
				cp.setLlll(tmp[i++]);
				cp.setLocalidade(tmp[i++]);
				cp.setArtCod(tmp[i++]);
				cp.setArtTipo(tmp[i++]);
				cp.setPriPre(tmp[i++]);
				cp.setArtTitulo(tmp[i++]);
				cp.setSegPrep(tmp[i++]);
				cp.setArtDesign(tmp[i++]);
				cp.setArtLocal(tmp[i++]);
				cp.setTroco(tmp[i++]);
				cp.setPorta(tmp[i++]);
				cp.setCliente(tmp[i++]);
				cp.setCp4(tmp[i++]);
				cp.setCp3(tmp[i++]);
				cp.setCpalf(tmp[i++]);
				
				ctx.registerNewObject(cp);
				count++;
				
				if(count == 1000) {
					ctx.commitChanges();
					count = 0;
					count2++;
					System.out.println(count2+"000 linhas");
				}
				
			}
			
			ctx.commitChanges();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		
		
		
		
	}

}
