package com.proiot.test;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.io.*;
import java.lang.reflect.Field;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Repository;

import com.proiot.frame.domain.BaseObject;

public class SimpleDb {
	private Connection dbConn;

	public void initConn(String databaseUrl, String user, String password)
			throws Exception {
		dbConn = null;

		Class.forName("org.postgresql.Driver");
		dbConn = DriverManager.getConnection(databaseUrl, user, password);

	}
	
	public void doAnyJob() throws SQLException{
		
		String sql="select code  from productline_workstation where factory_code='YHDQ' and  mac_addr=?";
		ResultSet rs=null;
		PreparedStatement stmt = dbConn.prepareStatement(sql);
		String wcodes[]=new String[38];
		for(int i=1;i<=38;i++){
			stmt.setInt(1, i);
			rs=stmt.executeQuery();
			if(rs.next()){
				wcodes[i-1]=rs.getString(1);
				rs.close();
			}
		}
		stmt.close();
		sql="select name_cn from workstation_status_bits where mac_addr=1 and bitpos=?";
		
		stmt = dbConn.prepareStatement(sql);
		String ps[]= new String[12];
		for(int i=0;i<=11;i++){
			stmt.setInt(1, i);
			rs= stmt.executeQuery();
			if(rs.next()){
				ps[i]=rs.getString(1).substring(3);
				System.out.println(ps[i]);
				rs.close();
			}
			
		}
		stmt.close();
		sql="insert into workstation_status_bits(code, mac_addr,bitpos,name_cn) values(?,?,?,?)";
		String code="";
		String desc="";
		for(int i=2;i<=38;i++){
			code=wcodes[i-1];
			stmt = dbConn.prepareStatement(sql);
			for(int j=0;j<=11;j++){
				stmt.setString(1, code);
				stmt.setInt(2, i);
				stmt.setInt(3, j);
				stmt.setString(4, code+ps[j]);
				
				stmt.executeUpdate();
			}
		}
		stmt.close();
	}

	public void closeService() throws Exception {
		dbConn.close();
	}

	

	/** 首字母变成大写 */
	public String captureName(String name) {
		char[] cs = name.toCharArray();
		if (cs[0] > 96)
			cs[0] -= 32;
		return String.valueOf(cs);
	}
	
	
public void updateUnit() throws SQLException{
		
		String sql="update product_output_ring set rated_operate_voltage "+
				"=(select rated_operate_voltage " +
				"		 from product_plan_detail_ring where id=?) where plan_detail_id=? " ;
		ResultSet rs=null;
		PreparedStatement stmt = dbConn.prepareStatement(sql);
		int ids[]={4,12,16,17,18,19,20};
		for(int id:ids){
			stmt.setInt(1, id);
			stmt.setInt(2, id);
			stmt.executeUpdate();
		}
		
		stmt.close();
	}
  
	
   /***
    *  默认文件目录为${moduleBase}.domain,${moduleBase}.dao,${moduleBase}.service, ${moduleBase}.serviceImpl
    *  必须首先创建 
    *  
    * 
    * @param args
    */
	public static void main(String args[]) {
		
		
		
		
		SimpleDb service = new SimpleDb();
		
		
		try {
			service.initConn("jdbc:postgresql://127.0.0.1:5432/yihe",
					"ems_dev", "admin123");

			service.updateUnit();
			service.closeService();
			
			
			
			} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
}
