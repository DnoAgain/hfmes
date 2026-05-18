package com.proiot.utils.others;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;

public class DateTool {
     public java.sql.Date getDateFromFormate(String datestr,String dateformate) throws ParseException {
		
		SimpleDateFormat sf=new SimpleDateFormat(
				dateformate);
		java.util.Date  d1=sf.parse(datestr);
		return new java.sql.Date(d1.getTime());  
	}
     public java.sql.Timestamp getDateEnd(String datestr,String dateformate) throws ParseException {
 		
 		SimpleDateFormat sf=new SimpleDateFormat(
 				dateformate);
 		java.util.Date  d1=sf.parse(datestr);
 		Calendar cal= Calendar.getInstance();
 		cal.setTime(d1);
 		cal.set(Calendar.HOUR, 23);
 		cal.set(Calendar.MINUTE,59);
 		d1=cal.getTime();
 		System.out.println(d1.toString());
 		java.sql.Timestamp ds= new java.sql.Timestamp(d1.getTime());
 		System.out.println(ds.toString());
 		return ds;
 	}
     public static void main(String args[]) {
    	     DateTool dt= new DateTool();
    	     
    	     try {
			java.sql.Timestamp d=dt.getDateEnd("2020-04-28T00:00:00", "yyyy-MM-dd'T'HH:mm:ss");
				System.out.println(d.toString());
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
     }
}
