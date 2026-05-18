package com.proiot.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class SQLDo {

	public static void main(String args[]) {
		SQLDo sqldo = new SQLDo();
		try {
			
			
			sqldo. addBreakers();
			
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	private void addColumns() throws ClassNotFoundException, SQLException{
		Class.forName("org.postgresql.Driver");
		String databaseUrl = "jdbc:postgresql://localhost:5432/chuankai";
		String user = "postgres";
		String password = "admin123";
		Connection dbConn = DriverManager.getConnection(databaseUrl, user, password);
		Statement st= dbConn.createStatement();
		for(int i=0 ;i<=23;i++) {
			String sql="alter table rgv_status add column mreset_"+i  +"  boolean default false ";
			st.execute(sql);
			//sql="alter table product_door_flowed add column addr"+i  +"_out  timestamp without time zone ";
			//st.execute(sql);
			
		}
		//String sql="alter table rgv_status add column st0_outing  boolean default false ";
		//st.execute(sql);
		
		st.close();
		dbConn.close();
		
	}

	private void insertRouteDirect(int fromCell, int toCellFrom , int toCellTo) throws ClassNotFoundException, SQLException{
		Class.forName("org.postgresql.Driver");
		String databaseUrl = "jdbc:postgresql://localhost:5432/kangni";
		String user = "ems_dev";
		String password = "daqomole2018";
		String insertsql = " insert into wroute(from_cell_id, to_cell_id,loaded, step1,step2,step3,step4,step5,step6,step7,step8,step9,step10) values(?,?,?,?,?,?,?,?,?,?,?,?,?)";
		Connection dbConn = DriverManager.getConnection(databaseUrl, user, password);
		
		
		PreparedStatement ps = dbConn.prepareStatement(insertsql);
		for(int pos=toCellFrom; pos<=toCellTo;pos++) {
			for(int i=1;i<=13;i++)ps.setInt(i, 0);
			ps.setInt(1, fromCell);
			ps.setInt(2, pos);
			ps.setInt(3, 1);
			ps.setInt(4, 1075);
			ps.setInt(5, 1091);
			ps.setInt(6, pos);
			ps.execute();
		}
		
		
		
        
	    
		dbConn.close();
		
	}
	
	private void addBreakers() throws ClassNotFoundException, SQLException{
		Class.forName("org.postgresql.Driver");
		String databaseUrl = "jdbc:postgresql://172.11.33.253:5432/wzmj";
		String user = "postgres";
		String password = "admin123";
		Connection dbConn = DriverManager.getConnection(databaseUrl, user, password);
		Statement st= dbConn.createStatement();
		String sql="select  code,combine_type,customer_name_cn from product_plan_switchgear where wbs='P00285/0641'";
		ResultSet rs= st.executeQuery(sql);
		String wbs="P00285/0641";
		String sn="";
		int i=0;
		String cs="";
		int count=0;
		String bsn="";
		String customer="";
		ArrayList<String> inserts=new ArrayList<String>();
		while(rs.next()) {
			sn=rs.getString(1);
			cs=rs.getString(2);
			customer=rs.getString(3);
			count =getCount(cs,"V");
			
			System.out.println(sn+","+cs+","+count);
			
			for(i=1;i<=count;i++) {
			  bsn=sn+"V0"+i;
			  sql="insert into product_plan_breaker (code,wbs,customer_name_cn,version) values('"+bsn+"','"+wbs+"','"+customer+"',0)";
			  inserts.add(sql);
			}
		}
	    for(String ins:inserts) {
	    	    st.execute(ins);
	    }
		
		st.close();
		dbConn.close();
		
	}
	
	public int getCount(String str,String key){  
	   if(str == null || key == null || "".equals(str.trim()) || "".equals(key.trim())){  
		return 0;  
	   }  
	    int count = 0;  
	    int index = 0;  
	    while((index=str.indexOf(key,index))!=-1){  
		      index = index+key.length();  
		      count++;  
		   }  
		return count;  
		} 
	
	private void updateAlarmCode() throws ClassNotFoundException, SQLException{
		System.err.println("-211---");
		Class.forName("org.postgresql.Driver");
		String databaseUrl = "jdbc:postgresql://localhost:5432/xmhf";
		String user = "proiotsmart";
		String password = "smartproiot";
		
	}


}
