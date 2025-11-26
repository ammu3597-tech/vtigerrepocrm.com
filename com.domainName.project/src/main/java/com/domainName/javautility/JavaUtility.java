package com.domainName.javautility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	public int randomnum() {
		Random random=new Random();
		int randomNum=random.nextInt(1000);
		return randomNum;
	}
  public String Date() {
	  Date date=new Date();
		SimpleDateFormat sim=new SimpleDateFormat("yyyy-MM-dd");
		String startdate=sim.format(date);
		return startdate;
  }
	
  public String getCalender(int days) {
	  Date date=new Date();
		SimpleDateFormat sim=new SimpleDateFormat("yyyy-MM-dd");
	
		Calendar cal=Calendar.getInstance();
		cal.add(Calendar.DAY_OF_MONTH,days);
		String endDate=sim.format(cal.getTime());
		return endDate;
	  
  }

}

