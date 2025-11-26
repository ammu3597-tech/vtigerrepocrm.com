package com.domainName.generic.databaseutility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

import com.mysql.jdbc.Driver;

public class DataBaseUtility {
	Connection con;
	public void getDataBaseConnetion(String url,String un,String pw) {
		try {
			Driver driver=new Driver();
			DriverManager.registerDriver(driver);
		 con=DriverManager.getConnection(url, un, pw);
		}catch(Exception e) {
		}
	}
	
	public void closeDataBaseConnetion() {
		try {
			con.close();
		}catch(Exception e) {
	}
	}
}
