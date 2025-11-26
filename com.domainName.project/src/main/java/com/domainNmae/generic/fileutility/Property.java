package com.domainNmae.generic.fileutility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Property {
	public String getDataFromPropreties(String key) throws Throwable {
		FileInputStream fis=new FileInputStream("./ConfigAppdata/data.Properties");
		Properties pObj=new Properties();
		pObj.load(fis);
		String data=pObj.getProperty(key);
		return data;
	}

}
