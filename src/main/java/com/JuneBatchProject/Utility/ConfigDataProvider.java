package com.JuneBatchProject.Utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigDataProvider {

	//configproperties - key, value
	//file, fileinputstream, properties
	
	Properties pro;
	public ConfigDataProvider() throws IOException   {
		
		String cpPath = System.getProperty("user.dir")+"\\Configure\\ConfigProperties";
		File src = new File(cpPath);
		
		try {
			FileInputStream file = new FileInputStream(src);
			pro = new Properties();
			pro.load(file);
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
     public String getBrowser() {
    	 
     return pro.getProperty("BrowserName");
	}
     
     public String getUrl() {
    	 
         return pro.getProperty("BaseUrl");
    	}

}
