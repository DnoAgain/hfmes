package com.proiot.utils.database;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;


public class ConvertTable {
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
	public  ArrayList getAllTables() throws Exception {
		Statement stmt = dbConn.createStatement();
		ArrayList tableList = new ArrayList();
		ResultSet rs = stmt
				.executeQuery("select tablename from pg_tables where schemaname='public'");
		while (rs.next()) {
			tableList.add(rs.getString(1));
		}
         stmt.close();
		return tableList;
	}

	/*
	 * This oracle table 
	 * select distinct a.TABLE_NAME , a.COLUMN_NAME, a.NULLABLE , a.DATA_TYPE ,
	 * a.DATA_LENGTH , a.DATA_PRECISION, a.DATA_SCALE , b.comments from
	 * user_tab_columns a left join user_col_comments b on
	 * a.TABLE_NAME=b.table_name where a.table_name=upper('tms_attemper_order')
	 * and a.COLUMN_NAME=b.column_name ;
	 * 
	 * 
    select distinct a.TABLE_NAME , a.COLUMN_NAME, a.NULLABLE , a.DATA_TYPE ,
    a.DATA_LENGTH , a.DATA_PRECISION, a.DATA_SCALE , b.comments from
    user_tab_columns a left join user_col_comments b on
    a.TABLE_NAME=b.table_name where a.table_name in (select table_name from user_tables)
    and a.COLUMN_NAME=b.column_name  order by a.TABLE_NAME , a.COLUMN_NAME;
	 */
	/*public ArrayList getTableColumns(String tableName) throws Exception {
		Statement stmt= dbConn.createStatement();
		ArrayList<DataField> fieldList= new ArrayList<DataField>();
		//select attname, atttypid   from pg_attribute where attname='code' and attrelid =(select relfilenode from pg_class where relname='city')
				
				
		StringBuffer queryBuffer= new StringBuffer();
		queryBuffer.append("select distinct a.TABLE_NAME  tableName, a.COLUMN_NAME columnName, a.NULLABLE  nullAble, a.DATA_TYPE  dataType,  a.DATA_LENGTH  dataLength, a.DATA_PRECISION dataPrecision, a.DATA_SCALE dataScale , b.comments  comments order by  a.COLUMN_NAME ");
		queryBuffer.append("  from 	  user_tab_columns a left join user_col_comments b on   a.TABLE_NAME=b.table_name where a.COLUMN_NAME=b.column_name ") ;
		queryBuffer.append("  and a.table_name=upper('");
		queryBuffer.append(tableName); 
		queryBuffer.append("')"); 
		
		
  
		ResultSet rs= stmt.executeQuery(queryBuffer.toString()); 
		while(rs.next()){
			DataField field= new DataField();		
			field.setTableName(rs.getString("tableName"));
			field.setFieldName(rs.getString("columnName")); 
			field.setDataType(rs.getString("dataType"));
			if(rs.getString("nullAble").equalsIgnoreCase("Y")){
				field.setNullAble(true);
			}else{
				field.setNullAble(false);
			}
			
			field.setScale(rs.getInt("dataScale"));
			field.setDataPrecision(rs.getInt("dataPrecision"));
			field.setDataLength(rs.getInt("dataLength")); 
			field.setComments(rs.getString("comments"));
			fieldList.add(field);
		}
		rs.close();
		stmt.close();
		
		return fieldList;
	}*/
	
	
	public ArrayList getTableColumns(String tableName) throws Exception {
		Statement stmt= dbConn.createStatement();
		ArrayList<DataField> fieldList= new ArrayList<DataField>();
		
		
		DatabaseMetaData dmd = dbConn.getMetaData();

		ResultSet rs = dmd.getColumns( null, "%", tableName, "%");
		while(rs.next()){
			DataField field= new DataField();		
			field.setFieldName(rs.getString("COLUMN_NAME"));
			field.setDataType(rs.getInt("DATA_TYPE"));
			field.setTableName(rs.getString("TABLE_NAME"));
			System.out.println("tablename:"+rs.getString("TABLE_NAME") + ",column:"+rs.getString("COLUMN_NAME") +
					",datatype:"+rs.getInt("DATA_TYPE") +" ,isnull" +rs.getInt("NULLABLE") +",size:"+rs.getInt("COLUMN_SIZE"));
			if(rs.getInt("NULLABLE")>0){
			       field.setNullAble(true);
			    }else{
			    	field.setNullAble(false);
			}
			if(rs.getInt("DATA_TYPE")==java.sql.Types.DECIMAL || rs.getInt("DATA_TYPE")==java.sql.Types.NUMERIC ){
				System.out.println("decimal:"+ rs.getInt("DECIMAL_DIGITS")+ ",radix:"+rs.getInt("NUM_PREC_RADIX"));
				field.setDataPrecision(rs.getInt("DECIMAL_DIGITS"));
				field.setRadix(rs.getInt("NUM_PREC_RADIX"));
			}
			fieldList.add(field);
		}
		
		
		
		rs.close();
		
		
		return fieldList;
	}
	
	public void ListDataTypes(){
		
		System.out.println("timestamp:"+java.sql.Types.TIMESTAMP);
		System.out.println("var char:"+java.sql.Types.VARCHAR);
		System.out.println("char:"+java.sql.Types.CHAR);
		System.out.println("integer:"+java.sql.Types.INTEGER);
		System.out.println("date:"+java.sql.Types.DATE);
		System.out.println("time:"+java.sql.Types.TIME);
		System.out.println("DECIMAL:"+java.sql.Types.DOUBLE);
		System.out.println("Money:"+java.sql.Types.DECIMAL);
		System.out.println("NUMERIC:"+java.sql.Types.NUMERIC);
		System.out.println("float:"+java.sql.Types.FLOAT);
		System.out.println("double:"+java.sql.Types.DOUBLE);
		System.out.println("small int:"+java.sql.Types.SMALLINT);
		System.out.println("big int:"+java.sql.Types.BIGINT);
		System.out.println("BOOLEAN:"+java.sql.Types.BOOLEAN);
		
}
	
	public static void main(String[] args){
		ConvertTable service = new ConvertTable();
		service.ListDataTypes();
		try{
			service.initConn("jdbc:postgresql://192.168.1.50:5432/ems", "ems_dev", "admin123");
			ArrayList tabs =  service.getAllTables();
			for(int i= 0 ;i< tabs.size(); i++){
				System.out.println("tabs:"+ tabs.get(i).toString());
				String tableName=  tabs.get(i).toString();
				ArrayList<DataField> fields = service.getTableColumns(tableName);
				for(int j= 0 ;j< fields.size();j++){
					DataField field = fields.get(j);
					//System.out.println(field.getTableName() + ","+ field.getFieldName() +  ",isnull:"+ field.isNullAble()+  ",dataType:"+ field.getDataType()+ " , dataLength:"+ field.getDataLength() + ", dataScale:"+ field.getScale()+ ", dataPrecision: "+ field.getDataPrecision()); 
					System.out.println(field.getTableName() + ","+ field.getFieldName() +  ",isnull:"+ field.isNullAble()+  ",dataType:"+ field.getDataType()+ " , dataLength:"+ field.getDataLength() + ", dataScale:"+ field.getScale()+ ", dataPrecision: "+ field.getDataPrecision());
				}
				
			}
			service.closeService(); 
		}catch(Exception e){
			e.printStackTrace();
		}
	}

}
