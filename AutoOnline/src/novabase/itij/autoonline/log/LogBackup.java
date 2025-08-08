package novabase.itij.autoonline.log;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import java.util.Calendar;
import java.util.zip.*;

import org.apache.commons.io.filefilter.WildcardFileFilter;

public class LogBackup {

	public void doBackup(String logFileName, String logFileType, String tomcatLogsDirectory)
	{
		//obter os ficheiros
		File dir = new File(tomcatLogsDirectory);
		FileFilter fileFilter = new WildcardFileFilter(logFileName+"*."+logFileType);
		File[] files = dir.listFiles(fileFilter);
		//validar se existem ficheiros
		if (files.length > 0)
		{
			int BUFFER = 2048;
			String zipName = logFileName + "_" + Calendar.getInstance().get(Calendar.YEAR) + (Calendar.getInstance().get(Calendar.MONTH) + 1) + ".zip";
			File zipFile = new File(tomcatLogsDirectory+"\\"+logFileName+"\\"+zipName);
			
			//validar se já foi feito o backup
			if(!zipFile.exists())
			{
				//criar ZIP
				try {
					BufferedInputStream origin = null;
					FileOutputStream dest = new FileOutputStream(tomcatLogsDirectory+"\\"+logFileName+"\\"+zipName);
					ZipOutputStream out = new ZipOutputStream(new BufferedOutputStream(dest));
					byte data[] = new byte[BUFFER];

					//adicionar ficheiros ao zip
					for (int i=0; i<files.length; i++) {
						System.out.println("Adding: "+files[i]);
						FileInputStream fi = new FileInputStream(files[i]);
						origin = new BufferedInputStream(fi, BUFFER);
						ZipEntry entry = new ZipEntry(files[i].toString());
						out.putNextEntry(entry);
						int count;
						while((count = origin.read(data, 0, BUFFER)) != -1) {
							out.write(data, 0, count);
						}
						origin.close();
					}
					out.close();

					//confirmar a criação do ZIP ...
					if(zipFile.exists())
					{
						//... eliminar ficheiros originais
						for (int i=0; i<files.length; i++) {
							boolean success = files[i].delete();
							System.out.println("Deleting: "+files[i]);
	
							if (!success)
								throw new Exception();
						}
					}
				} catch(Exception e) {
					e.printStackTrace();
				}
			}
		}
	}
}
