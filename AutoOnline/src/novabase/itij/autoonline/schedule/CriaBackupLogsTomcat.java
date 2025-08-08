/**
 * 
 */
package novabase.itij.autoonline.schedule;

import java.util.Calendar;

import novabase.itij.autoonline.log.LogBackup;

import application.properties.AppProperties;
import application.properties.Constants;

public class CriaBackupLogsTomcat implements Runnable {
	//private Logger logger = Logger.getLogger(CriaBackupLogsTomcat.class);
	AppProperties properties = new AppProperties();
	
	public void run() 
	{
		//valida se é dia de criação de backup
		if (Calendar.getInstance().get(Calendar.DAY_OF_MONTH) == Constants.TOMCAT_LOGS_BACKUP_DAY)
		{
			LogBackup logbackup = new LogBackup();
			logbackup.doBackup("common_access_log", "txt", properties.getPropertyValue(Constants.TOMCAT_LOGS_DIRECTORY));
			logbackup.doBackup("catalina", "log", properties.getPropertyValue(Constants.TOMCAT_LOGS_DIRECTORY));
			logbackup.doBackup("admin", "log", properties.getPropertyValue(Constants.TOMCAT_LOGS_DIRECTORY));
			logbackup.doBackup("jakarta_service", "log", properties.getPropertyValue(Constants.TOMCAT_LOGS_DIRECTORY));
			logbackup.doBackup("localhost", "log", properties.getPropertyValue(Constants.TOMCAT_LOGS_DIRECTORY));
			logbackup.doBackup("manager", "log", properties.getPropertyValue(Constants.TOMCAT_LOGS_DIRECTORY));
			logbackup.doBackup("stderr", "log", properties.getPropertyValue(Constants.TOMCAT_LOGS_DIRECTORY));
			logbackup.doBackup("stdout", "log", properties.getPropertyValue(Constants.TOMCAT_LOGS_DIRECTORY));
		}
	}
}
