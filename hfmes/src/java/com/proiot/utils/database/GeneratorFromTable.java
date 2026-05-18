package com.proiot.utils.database;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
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

public class GeneratorFromTable {
	private Connection dbConn;

	public void initConn(String databaseUrl, String user, String password)
			throws Exception {
		dbConn = null;

		Class.forName("org.postgresql.Driver");
		dbConn = DriverManager.getConnection(databaseUrl, user, password);

	}

	public void closeService() throws Exception {
		dbConn.close();
	}

	public ArrayList<DataField> getTableColumns(String tableName)
			throws Exception {
		Statement stmt = dbConn.createStatement();
		ArrayList<DataField> fieldList = new ArrayList<DataField>();

		DatabaseMetaData dmd = dbConn.getMetaData();

		ResultSet rs = dmd.getColumns(null, "%", tableName, "%");
		while (rs.next()) {
			DataField field = new DataField();
			System.out.println("colunn--==="+rs.getMetaData().getColumnCount());
			int columns= rs.getMetaData().getColumnCount();
			/**
			 *取得Metadata 
			int i=1;
			for( i=1;i<=columns;i++){
				System.out.println("colun="+rs.getMetaData().getColumnName(i)+","+rs.getMetaData().getColumnTypeName(i));
			}***/
			
			int i=1;
			for( i=1;i<=columns;i++){
				System.out.println("getTableColumns colun="+rs.getMetaData().getColumnName(i)+","+rs.getMetaData().getColumnTypeName(i));
			}
			field.setFieldName(rs.getString("COLUMN_NAME"));
			field.setDataType(rs.getInt("DATA_TYPE"));
			field.setTableName(rs.getString("TABLE_NAME"));
			if (rs.getInt("NULLABLE") > 0) {
				field.setNullAble(true);
			} else {
				field.setNullAble(false);
			}
			if (rs.getInt("DATA_TYPE") == java.sql.Types.DECIMAL
					|| rs.getInt("DATA_TYPE") == java.sql.Types.NUMERIC) {
				field.setDataPrecision(rs.getInt("DECIMAL_DIGITS"));
				field.setRadix(rs.getInt("NUM_PREC_RADIX"));
			}
			
			field.setComments(rs.getString("REMARKS"));
			if(field.getComments()==null)field.setComments("BLANKFORREADY");
			
			field.setPropertyName(getPropertyNameFromFieldName(field.getFieldName()));
			field.setGetterName("get"+captureName(field.getPropertyName()));
			field.setSetterName("set"+captureName(field.getPropertyName()));
			fieldList.add(field);
		}
		rs.close();
		return fieldList;
	}

	
	
	/***以下滑线分割**/
	public  String getStringSplit(String source) {
		String dataName = "";
		if (source.indexOf("_") > 0) {
			String ds[] = StringUtils.split(source, "_");
			for(String temp: ds){
				//dataName = ds[0] + captureName(ds[1]);
				dataName = dataName+ captureName(temp);
			}
			
		} else {
			dataName =captureName(source);
		}

		return dataName;
	}
	
	
	public String getPropertyNameFromFieldName(String fieldName) {
		String dataName = "";
		if (fieldName.indexOf("_") > 0) {
			String ds[] = StringUtils.split(fieldName, "_");
			dataName = ds[0];
			for(int i=1;i<ds.length;i++)
			dataName = dataName + captureName(ds[i]);
		} else {
			dataName = fieldName;
		}

		return dataName;
	}

	/** 首字母变成大写 */
	public String captureName(String name) {
		char[] cs = name.toCharArray();
		if (cs[0] > 96)
			cs[0] -= 32;
		return String.valueOf(cs);
	}
	
    public String getClassNameFrom(String tableName){
    	String className= getStringSplit(tableName);
    	return className;
    	
    }
	public void listSqlTypes(){
		Class tClass= java.sql.Types.class;
		Field fs[]= tClass.getDeclaredFields();
		try{
		for(Field f: fs){
			System.out.println("standard sql types="+f.getName()+","+","+f.getInt(null));
		}
		}catch(Exception e){}
	}
   /***
    *  默认文件目录为${moduleBase}.domain,${moduleBase}.dao,${moduleBase}.service, ${moduleBase}.serviceImpl
    *  必须首先创建 
    *  
    * 
    * @param args
    */
	public static void main(String args[]) {
		String tableName = "product_error";
		String moduleBase = "com.proiot.process";		
		String rootMap="process";
		String pageGroupHeader="异常登记"; /***List 菜单组标题 **/
		String pageMenuHeader= "生产管理";

		GeneratorFromTable service = new GeneratorFromTable();
		service.listSqlTypes();
		String className =service.getClassNameFrom(tableName); 
		try {
			service.initConn("jdbc:postgresql://localhost:5432/xmhf",
					"proiotsmart", "smartproiot");

			ArrayList<DataField> fields = service.getTableColumns(tableName);
			for (int j = 0; j < fields.size(); j++) {
				DataField field = fields.get(j);
				System.out.println(field.getTableName() + ","
						+ field.getFieldName() + ",isnull:"
						+ field.isNullAble() + ",dataType:"
						+ field.getDataType() + " , dataLength:"
						+ field.getDataLength() + ", dataScale:"
						+ field.getScale() + ", dataPrecision: "
						+ field.getDataPrecision()+",remark:"
						+ field.getComments()+",propertyName:"+
						field.getPropertyName() +",gettname="+
						field.getGetterName() +",setter="+field.getSetterName());
			}
			service.closeService();
			if(fields.size()==0){
				System.out.println("no table found");
				return;
			}
			GenerateDomain domainGenerator = new GenerateDomain();
			domainGenerator.getJavaDomain(moduleBase, className, tableName, fields);
			
			GenerateController controller = new GenerateController();
			controller.getControllerFile(moduleBase, className, tableName, fields, rootMap);
			
			
			GenerateDao daoGenerator = new GenerateDao();			
			daoGenerator.getDaoFile(moduleBase, className, tableName, fields);
			GenerateService serviceGenerator = new GenerateService();
			serviceGenerator.getServiceFile(moduleBase, className, tableName, fields);
			GenerateServiceImpl serviceImplGernerator= new GenerateServiceImpl();
			serviceImplGernerator.getServiceImplFile(moduleBase, className, tableName, fields);
			
		    GenerateExcelView excelGenerator = new GenerateExcelView();
			excelGenerator.getExcelViewFile(moduleBase, className, tableName, fields, rootMap);
			GeneratePdfView pdfGenerator = new GeneratePdfView();
			pdfGenerator.getPdfViewFile(moduleBase, className, tableName, fields, rootMap);
			
			GenerateJsp jspGenerator= new GenerateJsp();
			jspGenerator.getPopupJspFiles(moduleBase, className, tableName, fields,rootMap,pageGroupHeader,pageMenuHeader); 
			
			
			} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
}
