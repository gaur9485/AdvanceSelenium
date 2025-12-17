package com.comcast.genericUtilities;

import java.io.FileInputStream;
import java.util.Properties;

public class PropertiesFileUtility {
	
	public String toReadDataFromPropertiesFile(String PROP_PATH,String key) throws Throwable {
		FileInputStream fis= new FileInputStream(PROP_PATH);
		Properties prop = new Properties();
		prop.load(fis);
		String value = prop.getProperty(key);
		return value;
	}
	
	
		
	}


