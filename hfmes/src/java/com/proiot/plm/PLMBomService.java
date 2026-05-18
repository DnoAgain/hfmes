package com.proiot.plm;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.LoggerFactory;

import com.proiot.switchgear.domain.ProductBom;
import com.proiot.switchgear.domain.SwitchgearBom;

public class PLMBomService {
	static String driver = "oracle.jdbc.OracleDriver";
	static String dburl = "jdbc:oracle:thin:@172.88.56.3:1521/easdb";
	static String dbuser="mescx";
	static String dbpwd="Daqo2021";
	private static Connection dbConn;
	public  static Connection getConnection(String databaseUrl, String user, String password)
			throws Exception {
		if(dbConn==null ) {
			Class.forName(driver);
			dbConn = DriverManager.getConnection(databaseUrl, user, password);
		}
		if(dbConn.isClosed()) {
			Class.forName(driver);
			dbConn = DriverManager.getConnection(databaseUrl, user, password);
		}
		
         return dbConn;
	}
	public  PLMBomService() {
		try {
			dbConn = getConnection(dburl, dbuser, dbpwd);
			initPrepare() ;
		} catch (Exception e) {
			
			e.printStackTrace();
		} 
	}
	public void initPrepare() throws SQLException {
		getSecondCircuitPS=dbConn.prepareStatement(getSecondCircuitSql);
		getFirstBomPS=dbConn.prepareStatement(getFirstBomSql);
		getSecondBomPS=dbConn.prepareStatement(getSecondBomSql);
		getSubBomPS=dbConn.prepareStatement(getSubBomSql);
		getCustomerPS=dbConn.prepareStatement(getCustomerSql);
		getWbsCodesPS=dbConn.prepareStatement(getWbsCodesSql);
	}
	
	
	
	private PreparedStatement  getSecondCircuitPS;
	private  String  getSecondCircuitSql="select CFBlueprint from DQEAS.CT_DES_DesignBomEntry where CFMATERIAL=? ";
	/** UnitNo "  cabinet  NO in switch**/
	public String getSecondBluePrint(String materialNo) {
		
		//String sql="select CFBlueprint from DQEAS.CT_DES_DesignBomEntry where CFMATERIAL='D11223/0122G01T02' ";
		String bluePrint="";
		try {
			getSecondCircuitPS.setString(1, materialNo);
			ResultSet rs=getSecondCircuitPS.executeQuery();
			while(rs.next()) {
				System.out.println(rs.getString(1));
				bluePrint=rs.getString(1);
			}
			rs.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("second blueprint="+bluePrint);
		return bluePrint;
	}
	
	String ys="select a.cfmaterialnum ,a.cfmaterialname,a.cfmaterialmodel ,a.CFConsumeFixQty,b.FName_l2 " 
			 + "from DQEAS.CT_DES_DesignBomEntry  a "
			 + "LEFT OUTER JOIN DQEAS.T_BD_MeasureUnit b on  a.cfunitid=b.fid "   
			 + " where fparentid = (select fid from DQEAS.CT_DES_DesignBom where fnumber='D11220/0122G03T04Y01') "
			 + " order by a.fseq ";
	
	private PreparedStatement  getFirstBomPS;
	private String  getFirstBomSql="select a.cfmaterial ,a.cfmaterialname,a.cfmaterialmodel ,a.CFConsumeFixQty,b.FName_l2, " 
			 + "a.cfmaterial ,a.cfblueprint  from DQEAS.CT_DES_DesignBomEntry  a "
			 + "LEFT OUTER JOIN DQEAS.T_BD_MeasureUnit b on  a.cfunitid=b.fid "   
			 + " where fparentid = (select fid from DQEAS.CT_DES_DesignBom where fnumber=?) "
			 + " order by a.fseq ";
	/** UnitNo "  cabinet  NO in switch**/
	public ArrayList<SwitchgearBom> getFirstBom(String materialNo1) {
		
		ArrayList<SwitchgearBom> bomList =new ArrayList<SwitchgearBom>();
		try {
			getFirstBomPS.setString(1, materialNo1);
			ResultSet rs=getFirstBomPS.executeQuery();
			while(rs.next()) {
				SwitchgearBom bom=new SwitchgearBom();
				bom.setMaterialCoding(rs.getString(1));
				bom.setMaterialName(rs.getString(2));
				bom.setMaterialModel(rs.getString(3));
				bom.setConsumQuato(rs.getDouble(4));
				bom.setMaterialUnit(rs.getString(5));
				bom.setBlueprint(rs.getString(7));
				System.out.println(bom.toString());
				if(rs.getString(1)==null) {
					bom.setMaterialCoding(rs.getString(6));
				}
				bomList.add(bom);
			}
			rs.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("first bom list size="+bomList.size());
		return bomList;
	}
	String es="select a.cfmaterialnum ,a.cfmaterialname,a.cfmaterialmodel ,a.CFConsumeFixQty,b.FName_l2 " 
			 + "from DQEAS.CT_DES_DesignBomEntry  a "
			 + "LEFT OUTER JOIN DQEAS.T_BD_MeasureUnit b on  a.cfunitid=b.fid "   
			 + " where fparentid = (select fid from DQEAS.CT_DES_DesignBom where fnumber='D11220/0122G03T04E01') "
	         + " order by a.fseq ";
	
	private PreparedStatement  getSecondBomPS;
	private String  getSecondBomSql="select a.cfmaterial,a.cfmaterialname,a.cfmaterialmodel ,a.CFConsumeFixQty,b.FName_l2, " 
			 + " a.cfmaterial from DQEAS.CT_DES_DesignBomEntry  a "
			 + "LEFT OUTER JOIN DQEAS.T_BD_MeasureUnit b on  a.cfunitid=b.fid "   
			 + " where fparentid = (select fid from DQEAS.CT_DES_DesignBom where fnumber=? or fnumber=? ) "
			 + " order by a.fseq ";
	/** UnitNo "  cabinet  NO in switch**/
	public ArrayList<SwitchgearBom> getSecondBom(String materialNo1, String materialNo2) {
		
		ArrayList<SwitchgearBom> bomList =new ArrayList<SwitchgearBom>();
		try {
			getSecondBomPS.setString(1, materialNo1);
			getSecondBomPS.setString(2, materialNo2);
			ResultSet rs=getSecondBomPS.executeQuery();
			while(rs.next()) {
				SwitchgearBom bom=new SwitchgearBom();
				bom.setMaterialCoding(rs.getString(1));
				bom.setMaterialName(rs.getString(2));
				bom.setMaterialModel(rs.getString(3));
				bom.setConsumQuato(rs.getDouble(4));
				bom.setMaterialUnit(rs.getString(5));
				if(rs.getString(1)==null) {
					bom.setMaterialCoding(rs.getString(6));
				}
				bomList.add(bom);
			}
			rs.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("sec bom list size="+bomList.size());
		return bomList;
	}
	private PreparedStatement  getWbsCodesPS;
	private String getWbsCodesSql="select  cfordernuber from DQEAS.ct_rec_designtasks t where t.cfordernuber       like ? group by cfordernuber";
	public ArrayList<String> getWbsCodes(String wbsPrefix){
		ArrayList<String> retList =new ArrayList<String >();
		try {
		   getWbsCodesPS.setString(1, wbsPrefix+"%");
		   ResultSet rs=getWbsCodesPS.executeQuery();
			while(rs.next()) {
				retList.add(rs.getString(1));
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return retList;
	}
	private PreparedStatement  getSubBomPS;
	private String  getSubBomSql="select a.cfmaterial ,a.cfmaterialname,a.cfmaterialmodel ,a.CFConsumeFixQty,b.FName_l2, " 
			 + "a.cfmaterial ,a.cfblueprint ,a.CFREMARKS  from DQEAS.CT_DES_DesignBomEntry  a "
			 + "LEFT OUTER JOIN DQEAS.T_BD_MeasureUnit b on  a.cfunitid=b.fid "   
			 + " where fparentid = (select fid from DQEAS.CT_DES_DesignBom where fnumber=?) "
			 + " order by a.fseq ";
	/** UnitNo "  cabinet  NO in switch**/
	public ArrayList<ProductBom> getSubBom(String materialNo1) {
		
		ArrayList<ProductBom> bomList =new ArrayList<ProductBom>();
		try {
			getSubBomPS.setString(1, materialNo1);
			ResultSet rs=getSubBomPS.executeQuery();
			while(rs.next()) {
				ProductBom bom=new ProductBom();
				bom.setMaterialNo(rs.getString(1));
				bom.setNameCn(rs.getString(2));
				bom.setMaterialDescription(rs.getString(3));
				bom.setRequiredQty(rs.getFloat(4));
				bom.setBomUnit(rs.getString(5));
				bom.setProductSn(materialNo1);
				bom.setRemarks(rs.getString(8));
				System.out.println(bom.toString());
				
				bomList.add(bom);
			}
			rs.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("first bom list size="+bomList.size());
		return bomList;
	}
	
	private PreparedStatement  getCustomerPS;
	private String  getCustomerSql= "select cfproductname from ( "
          +"  select  cfordernuber,cfproductname from DQEAS.ct_rec_designtasks t where t.cfordernuber=? " 
        + " order by cfversion desc ) where rownum < 2 ";
	public String getCustomer(String wbs) {
		
		String customer="";
		try {
			getCustomerPS.setString(1, wbs);
			ResultSet rs=getCustomerPS.executeQuery();
			while(rs.next()) {
				customer= rs.getString(1);
				
			}
			rs.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("customer="+customer);
		return customer;
	}
	
	public void closeDB() throws SQLException {
		getSecondCircuitPS.close();
		getFirstBomPS.close();
		getSecondBomPS.close();
		dbConn.close();
	}
	
	public void test() {
		String sn="P00285/0341G65";
		System.out.println(sn.substring(9,11));
	}
	public static void main(String args[]) {
		PLMBomService service =new PLMBomService();
		//service.getSecondBluePrint("P00285/0341G01");
		//service.getFirstBom("P00285/0341G01L03J");
		//service.getFirstBom("P00285/0341G01L03F");
		
		//service.getFirstBom("P00285/0341G01L01F");
		//service.getFirstBom("P00285/0341G01L02F");
		//service.getSecondBom("D11223/0122G01T02E01","D11223/0122G01T02R");
		//service.getSubBom("P00115/1227G05");
		//service.test();
		service.getSubBom("P00324/0141.W120");
		//service.getCustomer("P00298/0129");
		
	}
	
}
