package com.proiot.utils.database;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;


public class DataBaseExecutor {
	private Connection dbConn;

	public void initConn(String databaseUrl, String user, String password)
			throws Exception {
		dbConn = null;

		Class.forName("org.postgresql.Driver");
		dbConn = DriverManager.getConnection(databaseUrl, user, password);

	}
    public void closeService() throws Exception{
    	dbConn.close();
    }
    
    public void executeSQL(String sql){
    	try {
			Statement st=dbConn.createStatement();
			st.execute(sql);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
	
	
	public static void main(String[] args){
		DataBaseExecutor service = new DataBaseExecutor();
		
		try{
			service.initConn("jdbc:postgresql://localhost:5432/yihe", "ems_dev", "admin123");
			for(int i=200;i<=299;i++){
				
				String sql= "insert into w_dbdata (wdataname) values('W"+i+"')";
				System.out.println("sql="+sql);
				service.executeSQL(sql);
			}
			
			service.closeService(); 
		}catch(Exception e){
			e.printStackTrace();
		}
	}

}
