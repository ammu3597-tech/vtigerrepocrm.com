package com.domainNmae.generic.fileutility;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class JsonUtility {
	public String getDataFromJsonUtility(String key) throws FileNotFoundException, Throwable, ParseException {
		FileReader fileR=new FileReader("./ConfigAppdata/dataApp.json");
		JSONParser parser=new JSONParser();
		Object obj = parser.parse(fileR);

		JSONObject a=(JSONObject)obj;
		String data=(String)a.get(key);
		return data;
	}

	public String getProperty(String string) {
		// TODO Auto-generated method stub
		return null;
	}

}
