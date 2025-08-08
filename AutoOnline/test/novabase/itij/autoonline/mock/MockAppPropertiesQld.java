/*
 * Copyright (c) 2012, Instituto das Tecnologias de Informação na Justiça. All rights reserved.
 * ITIJ PROPRIETARY/CONFIDENTIAL. Use is subject to license terms. 
 */

package novabase.itij.autoonline.mock;

import java.io.IOException;
import java.util.Properties;

import mockit.Mock;
//import mockit.MockClass; Deprecated
import application.properties.AppProperties;

/**
 * Mock da classe AppProperties (QLD)
 * 
 * @author <a href="mailto:hfernandes@linkare.com">henrique.s.fernandes</a>
 */
//@MockClass(realClass = AppProperties.class, stubs = "<clinit>")
public class MockAppPropertiesQld {
	
	private static final String FILE = "application/properties/autoonline.properties.qld";
	private static final Properties properties = new Properties();
	static {
		try {
			properties.load(MockAppPropertiesQld.class.getClassLoader().getResourceAsStream(FILE));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	@Mock
	public String getPropertyValue(String key){
		return properties.getProperty(key);
	}
	
	@Mock
	public Properties getProperties(){
		return properties;
	}
	
}
