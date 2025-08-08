package application.properties;

import java.util.Properties;
import java.io.IOException;

import org.apache.log4j.Logger;

public class AppProperties {

    private final Logger logger = Logger.getLogger(AppProperties.class);

    private boolean loaded = false;
    private Properties properties = new Properties();
    public final static int ERRO = 0;
    public final static int DEBUG = 1;
    protected static final String PATH = "application/properties/autoonline.properties";

    public AppProperties() {
    }

    public String getPropertyValue(String pName) {
        if (!this.loaded) {
            loadProperties(PATH);
        }
        return this.properties.getProperty(pName);
    }

    public Properties getProperties() {
        if (!this.loaded) {
            loadProperties(PATH);
        }
        return this.properties;
    }

    private void loadProperties(String fileProperties) {
        try {
            properties = new Properties();
            properties.load(AppProperties.class.getClassLoader().getResourceAsStream(fileProperties));
            loaded = true;

        } catch (IOException e) {
            logger.error(" ", e);
        }
    }

    private static class AppPropertiesSingletonHolder {

        private static final Properties INSTANCE = new AppProperties().getProperties();
    }

    public static Properties getInstance() {
        return AppPropertiesSingletonHolder.INSTANCE;
    }
}
