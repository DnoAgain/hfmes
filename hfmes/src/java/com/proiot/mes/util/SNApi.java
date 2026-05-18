package com.proiot.mes.util;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.zip.GZIPInputStream;

import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

public class SNApi extends MesService{
	
	public Logger logger;	
	
	public SNApi() {
		logger= LoggerFactory.getLogger("MESLogger");	
	}
	public JSONArray getSNList(String token,String datestr) throws IOException  {

		JSONObject para= new JSONObject();
		para.put("PlannedStartDate", datestr);
		para.put("CompanyCode", companyCode);
		String  s= webapiPostWithJSON(token,wbsUrlBase,"WoRecords/GetWosByPlannedStartDate",
				para.toJSONString());
		System.out.println(" getSNList webapiPostWithJSON return source ="+s);
		
		JSONObject json=JSONObject.parseObject(s);
		System.out.println(" getSNList webapiPostWithJSON return="+json.getString("Code")+","+json.getString("Message"));
		
		JSONArray items= json.getJSONArray("data");
		if(items==null) return items;
		System.out.println("getSNList snarray items size="+items.size());
		for(int i=0;i<items.size();i++) {
			JSONObject item= items.getJSONObject(i);
			String projectName=item.getString("ProjectName");
			String wbs= item.getString("WBS");
			String wo=item.getString("WO");
			String mo=item.getString("MO");
			String sn=item.getString("SN");
			String sortNo=item.getString("Sort");
			String pline = item.getString("CompanyCode");
			String startDate=item.getString("PlannedStartDate");
			String endDate=item.getString("PlannedFinishDate");
			String shiftCode=item.getString("ShiftCode");
			System.out.println("projectName="+projectName+ ",WBS="+wbs+",WO="+wo+",mo="+mo+",sn="+sn );
			System.out.println("pline="+pline+",start="+startDate+",end="+endDate +",shiftCode="+shiftCode);
			String productCode=item.getString("ProductCode");
			String switchNo=item.getString("SwitchNo");
			String productFamilyCode=item.getString("ProductFamilyCode");
			System.out.println("productFamilyCode="+productFamilyCode+",productCode="+productCode+",switchNo="+switchNo);
			
		}
		return items;
		
		
	}
	
	public ArrayList<SNItem> removeDuplicationSN(JSONArray snitems) {
		ArrayList<SNItem> list= new ArrayList<SNItem>();
		if(snitems==null)return list;
		if(snitems.size()==0)return list;
		System.out.println("snitems size="+snitems.size());
		for(int i=0;i<snitems.size();i++) {
			//System.out.println("remove i="+i);
			JSONObject item= snitems.getJSONObject(i);
			String sn=item.getString("SN");
			if(checkSnExits(sn)) {
				System.out.println("get SN remove duplication i="+sn);
			   continue;
			}
			SNItem snitem= new SNItem();
			snitem.setSn(sn);
			String projectName=item.getString("ProjectName");
			snitem.setProjectName(projectName);
			String wbs= item.getString("WBS");
			snitem.setWbs(wbs);
			String wo=item.getString("WO");
			snitem.setWo(wo);
			String mo=item.getString("MO");
			snitem.setMo(mo);
			String pline = item.getString("CompanyCode");
			snitem.setPline(pline);
			String startDate=item.getString("PlannedStartDate");
			snitem.setStartDate(startDate);
			String endDate=item.getString("PlannedFinishDate");
			snitem.setEndDate(endDate);
			String shiftCode=item.getString("ShiftCode");
			snitem.setShiftCode(shiftCode);
			int sortNo=item.getIntValue("Sort");
			snitem.setSortNo(sortNo);
			System.out.println(sn+","+sortNo);
			//System.out.println("projectName="+projectName+ ",WBS="+wbs+",WO="+wo+",mo="+mo+",sn="+sn );
			//System.out.println("pline="+pline+",start="+startDate+",end="+endDate +",shiftCode="+shiftCode);
			String productCode=item.getString("ProductCode");
			snitem.setProductCode(productCode);
			String switchNo=item.getString("SwitchNo");
			snitem.setSwitchNo(switchNo);
			String productFamilyCode=item.getString("ProductFamilyCode");
			snitem.setProductFamilyCode(productFamilyCode);
			//System.out.println("productFamilyCode="+productFamilyCode+",productCode="+productCode+",switchNo="+switchNo);
			if(!checkDupliacate(list,snitem.getSn())) {
			    list.add(snitem);
			}
		}
		return list;
	}
	/***add by clark 20200908 ,due to MES produce deulicated SN**/
	private boolean checkDupliacate(ArrayList<SNItem> list, String sn) {
		for(SNItem item:list) {
			if(item.getSn().equalsIgnoreCase(sn))return true;
		}
		return false;
	}

	public JSONArray getBom(String token,String wo) {
		JSONObject para= new JSONObject();
		para.put("WO", wo);
		String  s= webapiGet(token,wbsUrlBase,"WoMaterialInfo/List?WO="+wo.trim());
		JSONObject json=JSONObject.parseObject(s);
		System.out.println("get bom return code="+json.getString("code"));
		JSONArray items= json.getJSONArray("data");
		for(int i=0;i<items.size();i++) {
			JSONObject item= items.getJSONObject(i);
			String materialNo=item.getString("MaterialNo");
			String processCode=item.getString("ProcessCode");
			String materialDescription=item.getString("MaterialDescription");
			String requiredQty=item.getString("RequiredQty");
			String keyed=item.getString("IsKey");
			String controlled=item.getString("IsControlled");
			String sn= item.getString("SN");
			System.out.println(sn+",processCode="+processCode+",materialNo="+materialNo +",MaterialDescription="+materialDescription+",requiredQty="+requiredQty+",key="+keyed+",controlled="+controlled);
			
		}
		return items;
		
	}
	public  ArrayList<BomItem> removeDuplicationBom(JSONArray items) {
		ArrayList<BomItem> list=new ArrayList<BomItem>();
		for(int i=0;i<items.size();i++) {
			
			JSONObject item= items.getJSONObject(i);
			if(item==null)continue;
			
			String materialNo=item.getString("MaterialNo");
			if(materialNo==null || materialNo.length()<8) {
				continue;
			}
			String materialDescription=item.getString("MaterialDescription");
			if(materialDescription==null) {
				continue;
			}
			String sn= item.getString("SN");
			if(sn==null) {
				continue;
			}
			if(checkBomExist(sn,materialNo)) {
				continue;
			}
			
			BomItem bom=new BomItem();
			bom.setWo(item.getString("WO"));
			bom.setMaterialNo(materialNo);
			bom.setMaterialDesc(materialDescription);
			String processCode=item.getString("ProcessCode");
			bom.setProcessCode(processCode);
			
			String requiredQty=item.getString("RequiredQty");
			bom.setRequiredQty(Float.valueOf(requiredQty));
			String keyed=item.getString("IsKey");
			if(keyed==null) {
				bom.setKeyed((short)0);
			}else {
			  bom.setKeyed(Short.valueOf(keyed));
			}
			String controlled=item.getString("IsControlled");
			if(controlled==null) {
				bom.setControlled((short)0);
			}else {
			  bom.setControlled(Short.valueOf(controlled));
			}
			bom.setProductSn(sn);
			System.out.println(sn+",processCode="+processCode+",materialNo="+materialNo +",MaterialDescription="+materialDescription+",requiredQty="+requiredQty+",key="+keyed+",controlled="+controlled);
			list.add(bom);
		}
		return list;
		
	}
	
	PreparedStatement checkSNPs=null;
	
	public void initDBConn(Connection dbConn) throws Exception {
		//dbConn= getDBConnection(dbUrl,dbUser,dbPwd);
		this.dbConn=dbConn;
		checkSNPs=dbConn.prepareStatement("select code from product_plan_switchgear where code=?");
		insertSNPs= dbConn.prepareStatement(insertSNSql);
		checkPlanPs= dbConn.prepareStatement("select code from product_plan where code=?");
		checkBomPs= dbConn.prepareStatement("select code from product_bom where product_sn=? and material_no=?");
		insertPlanPs=dbConn.prepareStatement(insertPlanSql);
		updateProductPlanPlanQtyPs=dbConn.prepareStatement(updateProductPlanPlanQtySql);
		insertBomPs=dbConn.prepareStatement(insertBomSql);
	}
	private boolean checkSnExits(String sn) {
		try {
			checkSNPs.setString(1, sn);
			ResultSet rs=checkSNPs.executeQuery();
			if(rs.next()) {
				rs.close();
				return true;
			}else {
				rs.close();
				return false;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}
	PreparedStatement insertSNPs= null;
	String insertSNSql="insert into product_plan_switchgear(code,qty, customer_name_cn,serial_type,wbs,wo,mo,switch_no,plan_start_datetime,plan_end_datetime,sort_no)values(?,?,?,?,?,?,?,?,?,?,?)"	;
	
	private void insertSNItems(String token,ArrayList<SNItem> snitems) throws SQLException, ParseException {
		if(snitems==null)return;
		if(snitems.size()==0)return;
		for(SNItem item:snitems) {
		  if(!checkPlanExit(item.getWbs())) {
			 insertPlan(item); 
		  }
		  if(checkSnExits(item.getSn())) {
			   continue;
			}
		  insertSNPs.setString(1, item.getSn());
		  insertSNPs.setInt(2, 1);
		  insertSNPs.setString(3, item.getProjectName());
		  //insertSNPs.setInt(4, Integer.valueOf(item.getProductCode()));
		  int serialType=Integer.valueOf(item.getProductCode());
		  /***because the K1,and K2**/
		  if(serialType>200)serialType=serialType-100;
		  insertSNPs.setInt(4, serialType);
		  insertSNPs.setString(5, item.getWbs());
		  insertSNPs.setString(6, item.getMo());
		  insertSNPs.setString(7, item.getWo());
		  insertSNPs.setString(8, item.getSwitchNo());
		  insertSNPs.setDate(9, getDateFromFormate(item.getStartDate(),"yyyy-MM-dd'T'HH:mm:ss"));
		  //insertSNPs.setDate(10, getDateFromFormate(item.getEndDate(),"yyyy-MM-dd'T'HH:mm:ss"));
		  insertSNPs.setTimestamp(10, getDateEndFormate(item.getEndDate(),"yyyy-MM-dd'T'HH:mm:ss"));
		  insertSNPs.setInt(11, item.getSortNo());
		  insertSNPs.execute();
		  updatePlanQty(item.getWbs());
		  
		}
		
	}
	PreparedStatement updateProductPlanPlanQtyPs=null;
	String updateProductPlanPlanQtySql="update product_plan set plan_qty=  (select count(*) from  product_plan_switchgear where wbs=?) where code=?";
	private void updatePlanQty(String wbs) throws SQLException {
		updateProductPlanPlanQtyPs.setString(1, wbs);
		updateProductPlanPlanQtyPs.setString(2, wbs);
		updateProductPlanPlanQtyPs.execute();
		
	}
	PreparedStatement insertPlanPs=null;
	String insertPlanSql="insert into product_plan(code,plan_start_time,plan_end_time,status,create_by,update_by) values(?,?,?,1,'mes','mes')";
	private void insertPlan(SNItem item) throws SQLException, ParseException {
		      insertPlanPs.setString(1, item.getWbs());
		      insertPlanPs.setDate(2, getDateFromFormate(item.getStartDate(),"yyyy-MM-dd'T'HH:mm:ss"));
		      insertPlanPs.setDate(3, getDateFromFormate(item.getEndDate(),"yyyy-MM-dd'T'HH:mm:ss"));
		      insertPlanPs.execute();
	}


    PreparedStatement checkPlanPs=null;
	private boolean checkPlanExit(String wbs) {
		try {
			checkPlanPs.setString(1, wbs);
			ResultSet rs=checkPlanPs.executeQuery();
			if(rs.next()) {
				rs.close();
				return true;
			}else {
				rs.close();
				return false;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}
	PreparedStatement checkBomPs=null;
	public boolean checkBomExist(String sn, String materialCode) {
		try {
			checkBomPs.setString(1, sn);
			checkBomPs.setString(2, materialCode);
			ResultSet rs=checkBomPs.executeQuery();
			if(rs.next()) {
				rs.close();
				return true;
			}else {
				rs.close();
				return false;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

	PreparedStatement insertBomPs=null;
	String insertBomSql="insert into product_bom(wo,product_sn,material_no,material_description,required_qty,bom_unit,keyed,controlled,process_code) values(?,?,?,?,?,?,?,?,?)";
	private void insertBom(BomItem item) throws SQLException, ParseException {
		System.out.println("insert item.getWo()="+item.getWo());      
		      insertBomPs.setString(1, item.getWo());
		      insertBomPs.setString(2, item.getProductSn());
		      insertBomPs.setString(3, item.getMaterialNo());
		      insertBomPs.setString(4, item.getMaterialDesc());
		      insertBomPs.setFloat(5,  item.getRequiredQty());
		      insertBomPs.setString(6, item.getBomUnit());
		      insertBomPs.setShort(7, item.getKeyed());
		      insertBomPs.setShort(8, item.getControlled());
		      insertBomPs.setString(9, item.getProcessCode());
		      
		      insertBomPs.execute();
			
		
	}

	/**from mes 
	 * @throws ParseException **/
	public java.sql.Date getDateFromFormate(String datestr,String dateformate) throws ParseException {
		
		SimpleDateFormat sf=new SimpleDateFormat(
				dateformate);
		java.util.Date  d1=sf.parse(datestr);
		return new java.sql.Date(d1.getTime());  
	}
	
   public  Timestamp getDateEndFormate(String datestr,String dateformate) throws ParseException {
		
		SimpleDateFormat sf=new SimpleDateFormat(
				dateformate);
		java.util.Date  d1=sf.parse(datestr);
		Calendar cal= Calendar.getInstance();
 		cal.setTime(d1);
 		cal.set(Calendar.HOUR, 23);
 		cal.set(Calendar.MINUTE,59);
 		d1=cal.getTime();
 		return new Timestamp(d1.getTime());
	}



	public void getSNListTodo(String token,String datestr) throws Exception {
		
			JSONArray snitems=getSNList(token,datestr);
			ArrayList<SNItem> list=removeDuplicationSN(snitems);
			System.out.println("actual snitems size= "+list.size());
			insertSNItems(token,list);
			for(SNItem item :list) {
				JSONArray arr=getBom(token,item.getWo());
				ArrayList<BomItem> bomlist=removeDuplicationBom(arr);
				for(BomItem bom:bomlist) {
					insertBom(bom);
				}
			}
		    
		
	}
	
     public void getSnByDate(java.util.Date checkdate) {
    	    
 		SimpleDateFormat sf=new SimpleDateFormat(
 				"yyyy-MM-dd");
 		String datestr= sf.format(checkdate);
 		logger.debug("ready to get SN datestr="+datestr);
 		
 		try {
 			String token=webapiLogin("ApiUser", "ApiUser", "EcoFA_SSO");
 			//initDBConn();
 			getSNListTodo(token,datestr);
 			
 		} catch (Exception e) {
 			// TODO Auto-generated catch block
 			e.printStackTrace();
 		}
     }


	public static void main(String args[]) {
		SNApi instance= new SNApi();
		try {
			String token=instance.webapiLogin("ApiUser", "ApiUser", "EcoFA_SSO");
			System.out.println("login token="+token);
			Connection dbConn=instance.getDBConnection(MesService.dbUrl,MesService.dbUser,MesService.dbPwd);
			instance.initDBConn(dbConn);
			instance.getSNListTodo(token,"2020-05-31");
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	
}
