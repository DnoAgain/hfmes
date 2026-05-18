package com.proiot.mes.util;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.scheduling.quartz.QuartzJobBean;

public class MesTaskJob extends QuartzJobBean {
	private int timeout;
	/**
	* Setter called after the ExampleJob is instantiated
	* with the value from the JobDetailFactoryBean (5)
	*/
	public void setTimeout(int timeout) {
	    this.timeout = timeout;
	}
	
	@SuppressWarnings("deprecation")
	@Override
	protected void executeInternal(JobExecutionContext arg0)
			throws JobExecutionException {
		Date date =new Date();
		System.err.println(date.toLocaleString()+ "  MesTaskJob  is executing.");
        try {
			dowithMes();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public Connection getDBConnection(String databaseUrl, String user, String password)
			throws Exception {
		if(dbConn==null ) {
			Class.forName("org.postgresql.Driver");
			dbConn = DriverManager.getConnection(databaseUrl, user, password);
		}
		if(dbConn.isClosed()) {
			Class.forName("org.postgresql.Driver");
			dbConn = DriverManager.getConnection(databaseUrl, user, password);
		}
		
         return dbConn;
	}
	Connection dbConn=null;
	public void dowithMes() throws Exception {
		dbConn= getDBConnection(MesService.dbUrl,MesService.dbUser,MesService.dbPwd);
		doEverydayInit() ;
		//dowithSN() ;
		//dowithWork();
		dbConn.close();
	}
	
	public void doEverydayInit() {
		try {
			CallableStatement called=dbConn.prepareCall("select everyday_init()");
			called.execute();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public void dowithSN() throws Exception {
		SNApi snapi= new SNApi();
		snapi.initDBConn(dbConn);
		Calendar cal=Calendar.getInstance();
		java.util.Date utcDate=null;
		cal.add(Calendar.DATE, -7);
		for(int i=0;i<30;i++) {
			utcDate=new java.util.Date(cal.getTimeInMillis());
			snapi.getSnByDate(utcDate);
			cal.add(Calendar.DATE, 1);
		}
		
		
	}
	public void dowithWork() throws Exception {
		WorkApi instance= new WorkApi();
		
			instance.initDBConn(dbConn);
			instance.doWork();
			
			
		
		
	}
	
	/*public static void main(String args[]) {
		Calendar cal=Calendar.getInstance();
		java.util.Date utcDate=null;
		cal.add(Calendar.DATE, -7);
		for(int i=0;i<15;i++) {
			utcDate=new java.util.Date(cal.getTimeInMillis());
			System.out.println(cal.get(Calendar.DAY_OF_MONTH));
			cal.add(Calendar.DATE, 1);
			
		}
	}*/
	
	
	

}
