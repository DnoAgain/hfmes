package com.proiot.webservice;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

import javax.annotation.PostConstruct;
import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.alibaba.fastjson.JSONObject;
import com.proiot.utils.network.GetRequestJsonUtils;



@Controller
@RequestMapping(value = "/webservice")
public class ExportWebservice {
	//@Autowired
	//ProductOutputProfileServiceImpl profileService;
	protected Logger logger ;
	@PostConstruct
	public void setLogger(){
		 logger = LoggerFactory.getLogger("serviceLogger");		 
		 logger.info("serviceLogger is created:");

	}
	@RequestMapping(value = "/getProfileFromERP.ws", produces="text/html;charset=UTF-8")
	@ResponseBody 
	public String getProfileByid(String profileId) {
		logger.debug("webservice getprofile from erp");
		 
		
		
		 
		String s="{'sale_no':'1200000890','project_no':'10','product_no':'1000007264',"+
			    "'client_no':'100001','client_name':'安徽荣格地产','parent_mterial':'M3011',"+
					"'parent_material_name':'二门双趟淋浴屏风','item_no':'1410-M3011-01',"+
			    "'item_category':'0','item_name':'M1211左贴墙铝材','cad_no':'M1211-15',"+
					"'cad_name':'glass 01','cross_section':'JMH001','serial_no':'20171001001',"+
			    "'delivery_date':'2017-04-12','plan_end_date':'2017-04-01',"+
					"'laser_serial':'051707210001','remark':'','total_length':1900,"+
			    "'zhole_count':3,'zhole':"+
			   "[    {'x':80,'y':12.3,'z':13.1,'d1':4.5,'d2':4.5,'depth':1.2,'overdepth':5},"+
					"{'x':950,'y':12.3,'z':13.1,'d1':4.5,'d2':4.5,'depth':1.2,'overdepth':5},"+
			        "{'x':1800,'y':12.3,'z':13.1,'d1':4.5,'d2':4.5,'depth':1.2,'overdepth':5}],"+
					"'yholeplus_count':5,'yholeplus':"+
					"[{'x':8,'y':24.6,'z':20,'d1':4.5,'d2':4.5,'depth':1.5,'overdepth':5},"+
			        "{'x':125,'y':24.6,'z':20,'d1':4.5,'d2':4.5,'depth':1.5,'overdepth':5},"+
			        "{'x':675,'y':24.6,'z':20,'d1':4.5,'d2':4.5,'depth':1.5,'overdepth':5},"+
			        "{'x':1225,'y':24.6,'z':20,'d1':4.5,'d2':4.5,'depth':1.5,'overdepth':5},"+
			        "{'x':1775,'y':24.6,'z':20,'d1':4.5,'d2':4.5,'depth':1.5,'overdepth':5}],"+	
					"'yholedrease_count':5,'yholedcrease':"+
					"[{'x':8,'y':0,'z':20,'d1':4.5,'d2':4.5,'depth':1.5,'overdepth':5},"+
			        "{'x':125,'y':0,'z':20,'d1':4.5,'d2':4.5,'depth':1.5,'overdepth':5},"+
			        "{'x':675,'y':0,'z':20,'d1':4.5,'d2':4.5,'depth':1.5,'overdepth':5},"+
			        "{'x':1225,'y':0,'z':20,'d1':4.5,'d2':4.5,'depth':1.5,'overdepth':5},"+
			        "{'x':1775,'y':0,'z':20,'d1':4.5,'d2':4.5,'depth':1.5,'overdepth':5}],"+					
			         "'milliing_count':4,'milling':["+
					"{'x':1997,'y':10.6,'z':7.004,'depth':0,'df':0,'sn':1,'r':0},"+
					"{'x':1970,'y':10.6,'z':7.004,'depth':0,'df':0,'sn':1,'r':0},"+															
					"{'x':1997,'y':61.19,'z':7.004,'depth':0,'df':0,'sn':2,'r':0},"+	
					"{'x':1970,'y':61.19,'z':7.004,'depth':0,'df':0,'sn':2,'r':0}]"+
			         "}";
		return s;
	}
	
	
	
	@RequestMapping(value = "/GetWBSTodo.ws", produces="text/html;charset=UTF-8")
	@ResponseBody 
	public String getWBSTodo(String factoryId) {
		logger.debug("local webservice wbs to do from erp factoryId="+factoryId);
		 
		String ws1="[{'wbs':'11'}]";
				
		String ws="{'records':'5',"
				+ "'data':[{'WBS':'A01229/02.06.02',"
				+ "'MO':'000060000948','CabinetMaterial':'A01229/0206G01',"
				+ "'SapProduce':'3003','SN':'000060000948/3003/001',"
				+ "'SapCount':'1.000','MaterialModel':'抽屉回路3-160A/8E',"
				+ "'BluePrint':'TYPE 1','Status':'','CompleteDate':'',"
				+ "'Cabinet':{'Material':'A01229/0206G01',"
				+ "'MaterialName':'抽屉柜',"
				+ "'MaterialModel':'抽屉柜1',"
				+ "'Blueprint':null,'Unit':'个',"
				+ "'ConsumeFixQty':'1','Sjtype':'产成品',"
				+ "'Materiale':'自制件','ProduceType':'抽屉柜',"
				+ "'Remarks':null,'GXBH':'4000',"
				+ "'ParentId':'A01229/0206.W120'},"
				+ "'Drawer':{'Material':'A01229/0206G01T03',"
				+ "'MaterialName':'抽屉回路',"
				+ "'MaterialModel':'抽屉回路3-160A/8E',"
				+ "'Blueprint':'TYPE 1','Unit':'个',"
				+ "'ConsumeFixQty':'1','Sjtype':'非标部件',"
				+ "'Materiale':'虚拟件',"
				+ "'ProduceType':'抽屉回路',"
				+ "'Remarks':null,'GXBH':'3003',"
				+ "'ParentId':'A01229/0206G01'},"
				+ "'Components':[{'Material':'1000.000240',"
				+ "'MaterialName':'铜排',"
				+ "'MaterialModel':'R6*180  7.71kg/支',"
				+ "'Blueprint':null,"
				+ "'Unit':'支',"
				+ "'ConsumeFixQty':'2',"
				+ "'Sjtype':null,"
				+ "'Materiale':'外购件',"
				+ "'ProduceType':null,"
				+ "'Remarks':null,"
				+ "'GXBH':null,"
				+ "'ParentId':'A01229/0206G01T03'},"
				+ "{'Material':'1000.000248',"
				+ "'MaterialName':'铜排',"
				+ "'MaterialModel':'R6*70  3.1kg/支',"
				+ "'Blueprint':null,'Unit':'支',"
				+ "'ConsumeFixQty':'5','Sjtype':null,"
				+ "'Materiale':'外购件',"
				+ "'ProduceType':null,"
				+ "'Remarks':null,'GXBH':null,"
				+ "'ParentId':'A01229/0206G01T03'},"
				+ "{'Material':'1505.000110',"
				+ "'MaterialName':'不锈钢箱体',"
				+ "'MaterialModel':'IDL082005(宽800*高2000*深500)',"
				+ "'Blueprint':null,'Unit':'个',"
				+ "'ConsumeFixQty':'3',"
				+ "'Sjtype':null,'Materiale':'虚拟件',"
				+ "'ProduceType':null,'Remarks':null,"
				+ "'GXBH':null,'ParentId':'A01229/0206G01T03'},"
				+ "{'Material':'1505.000121','MaterialName':'ID',"
				+ "'MaterialModel':'IDB-800*1000*300 外购',"
				+ "'Blueprint':null,'Unit':'个',"
				+ "'ConsumeFixQty':'1',"
				+ "'Sjtype':null,"
				+ "'Materiale':'外购件',"
				+ "'ProduceType':null,"
				+ "'Remarks':null,'GXBH':null,"
				+ "'ParentId':'A01229/0206G01T03'},"
				+ "{'Material':'1505.001002',"
				+ "'MaterialName':'防爆插座箱',"
				+ "'MaterialModel':'防爆插座箱',"
				+ "'Blueprint':null,'Unit':'个',"
				+ "'ConsumeFixQty':'10',"
				+ "'Sjtype':null,'Materiale':'外购件',"
				+ "'ProduceType':null,"
				+ "'Remarks':null,"
				+ "'GXBH':null,'ParentId':'A01229/0206G01T03'},"
				+ "{'Material':'1505.001015',"
				+ "'MaterialName':'ID',"
				+ "'MaterialModel':'IDB-600*1200*300 外购',"
				+ "'Blueprint':null,'Unit':'个',"
				+ "'ConsumeFixQty':'1',"
				+ "'Sjtype':null,'Materiale':'外购件',"
				+ "'ProduceType':null,"
				+ "'Remarks':null,"
				+ "'GXBH':null,"
				+ "'ParentId':'A01229/0206G01T03'}]},"
				+ "{'WBS':'A01229/02.06.02','MO':'000060000948',"
				+ "'CabinetMaterial':'A01229/0206G01',"
				+ "'SapProduce':'3004','SN':'000060000948/3004/001',"
				+ "'SapCount':'1.000',"
				+ "'MaterialModel':'抽屉回路4-160A/8E',"
				+ "'BluePrint':'TYPE 1','Status':'',"
				+ "'CompleteDate':'',"
				+ "'Cabinet':{'Material':'A01229/0206G01',"
				+ "'MaterialName':'抽屉柜',"
				+ "'MaterialModel':'抽屉柜1',"
				+ "'Blueprint':null,'Unit':'个',"
				+ "'ConsumeFixQty':'1',"
				+ "'Sjtype':'产成品',"
				+ "'Materiale':'自制件',"
				+ "'ProduceType':'抽屉柜',"
				+ "'Remarks':null,"
				+ "'GXBH':'4000',"
				+ "'ParentId':'A01229/0206.W120'},"
				+ "'Drawer':{'Material':'A01229/0206G01T04',"
				+ "'MaterialName':'抽屉回路',"
				+ "'MaterialModel':'抽屉回路4-160A/8E',"
				+ "'Blueprint':'TYPE 1',"
				+ "'Unit':'个',"
				+ "'ConsumeFixQty':'1',"
				+ "'Sjtype':'非标部件',"
				+ "'Materiale':'虚拟件',"
				+ "'ProduceType':'抽屉回路',"
				+ "'Remarks':null,'GXBH':'3004',"
				+ "'ParentId':'A01229/0206G01'},"
				+ "'Components':[{'Material':'1000.000093',"
				+ "'MaterialName':'铜排',"
				+ "'MaterialModel':'10*150*3500 LT01021025ZKM',"
				+ "'Blueprint':null,'Unit':'支',"
				+ "'ConsumeFixQty':'1',"
				+ "'Sjtype':null,'Materiale':'外购件',"
				+ "'ProduceType':null,"
				+ "'Remarks':null,"
				+ "'GXBH':null,"
				+ "'ParentId':'A01229/0206G01T04'},"
				+ "{'Material':'1000.000240',"
				+ "'MaterialName':'铜排',"
				+ "'MaterialModel':'R6*180  7.71kg/支',"
				+ "'Blueprint':null,'Unit':'支',"
				+ "'ConsumeFixQty':'2',"
				+ "'Sjtype':null,"
				+ "'Materiale':'外购件',"
				+ "'ProduceType':null,"
				+ "'Remarks':null,"
				+ "'GXBH':null,"
				+ "'ParentId':'A01229/0206G01T04'},"
				+ "{'Material':'1000.000248',"
				+ "'MaterialName':'铜排',"
				+ "'MaterialModel':'R6*70  3.1kg/支',"
				+ "'Blueprint':null,"
				+ "'Unit':'支','ConsumeFixQty':'5',"
				+ "'Sjtype':null,'Materiale':'外购件',"
				+ "'ProduceType':null,"
				+ "'Remarks':null,"
				+ "'GXBH':null,"
				+ "'ParentId':'A01229/0206G01T04'},"
				+ "{'Material':'1505.000110',"
				+ "'MaterialName':'不锈钢箱体',"
				+ "'MaterialModel':'IDL082005(宽800*高2000*深500)',"
				+ "'Blueprint':null,"
				+ "'Unit':'个',"
				+ "'ConsumeFixQty':'3',"
				+ "'Sjtype':null,"
				+ "'Materiale':'虚拟件',"
				+ "'ProduceType':null,"
				+ "'Remarks':null,"
				+ "'GXBH':null,"
				+ "'ParentId':'A01229/0206G01T04'},"
				+ "{'Material':'1505.000121',"
				+ "'MaterialName':'ID',"
				+ "'MaterialModel':'IDB-800*1000*300 外购',"
				+ "'Blueprint':null,'Unit':'个',"
				+ "'ConsumeFixQty':'1',"
				+ "'Sjtype':null,'Materiale':'外购件',"
				+ "'ProduceType':null,"
				+ "'Remarks':null,"
				+ "'GXBH':null,"
				+ "'ParentId':'A01229/0206G01T04'},"
				+ "{'Material':'1505.001002',"
				+ "'MaterialName':'防爆插座箱',"
				+ "'MaterialModel':'防爆插座箱',"
				+ "'Blueprint':null,'Unit':'个',"
				+ "'ConsumeFixQty':'10',"
				+ "'Sjtype':null,"
				+ "'Materiale':'外购件',"
				+ "'ProduceType':null,"
				+ "'Remarks':null,"
				+ "'GXBH':null,"
				+ "'ParentId':'A01229/0206G01T04'},"
				+ "{'Material':'1505.001015',"
				+ "'MaterialName':'ID',"
				+ "'MaterialModel':'IDB-600*1200*300 外购',"
				+ "'Blueprint':null,"
				+ "'Unit':'个',"
				+ "'ConsumeFixQty':'1',"
				+ "'Sjtype':null,"
				+ "'Materiale':'外购件',"
				+ "'ProduceType':null,"
				+ "'Remarks':null,"
				+ "'GXBH':null,"
				+ "'ParentId':'A01229/0206G01T04'}]},"
				+ "{'WBS':'A01229/02.06.02',"
				+ "'MO':'000060000948',"
				+ "'CabinetMaterial':'A01229/0206G01',"
				+ "'SapProduce':'3005',"
				+ "'SN':'000060000948/3005/001',"
				+ "'SapCount':'1.000',"
				+ "'MaterialModel':'抽屉回路5-22KW/8E',"
				+ "'BluePrint':'D0701-02',"
				+ "'Status':'',"
				+ "'CompleteDate':'',"
				+ "'Cabinet':{'Material':'A01229/0206G01',"
				+ "'MaterialName':'抽屉柜',"
				+ "'MaterialModel':'抽屉柜1',"
				+ "'Blueprint':null,"
				+ "'Unit':'个',"
				+ "'ConsumeFixQty':'1',"
				+ "'Sjtype':'产成品',"
				+ "'Materiale':'自制件',"
				+ "'ProduceType':'抽屉柜',"
				+ "'Remarks':null,"
				+ "'GXBH':'4000',"
				+ "'ParentId':'A01229/0206.W120'},"
				+ "'Drawer':{'Material':'A01229/0206G01T05',"
				+ "'MaterialName':'抽屉回路',"
				+ "'MaterialModel':'抽屉回路5-22KW/8E',"
				+ "'Blueprint':'D0701-02',"
				+ "'Unit':'个',"
				+ "'ConsumeFixQty':'1',"
				+ "'Sjtype':'非标部件',"
				+ "'Materiale':'虚拟件',"
				+ "'ProduceType':'抽屉回路',"
				+ "'Remarks':null,"
				+ "'GXBH':'3005',"
				+ "'ParentId':'A01229/0206G01'},"
				+ "'Components':[{'Material':'1000.000093',"
				+ "'MaterialName':'铜排',"
				+ "'MaterialModel':'10*150*3500 LT01021025ZKM',"
				+ "'Blueprint':null,"
				+ "'Unit':'支','ConsumeFixQty':'1',"
				+ "'Sjtype':null,"
				+ "'Materiale':'外购件',"
				+ "'ProduceType':null,"
				+ "'Remarks':null,"
				+ "'GXBH':null,"
				+ "'ParentId':'A01229/0206G01T05'},"
				+ "{'Material':'1000.000240',"
				+ "'MaterialName':'铜排',"
				+ "'MaterialModel':'R6*180  7.71kg/支',"
				+ "'Blueprint':null,"
				+ "'Unit':'支',"
				+ "'ConsumeFixQty':'2',"
				+ "'Sjtype':null,"
				+ "'Materiale':'外购件',"
				+ "'ProduceType':null,"
				+ "'Remarks':null,"
				+ "'GXBH':null,"
				+ "'ParentId':'A01229/0206G01T05'},"
				+ "{'Material':'1000.000248',"
				+ "'MaterialName':'铜排',"
				+ "'MaterialModel':'R6*70  3.1kg/支',"
				+ "'Blueprint':null,"
				+ "'Unit':'支',"
				+ "'ConsumeFixQty':'5',"
				+ "'Sjtype':null,"
				+ "'Materiale':'外购件',"
				+ "'ProduceType':null,"
				+ "'Remarks':null,"
				+ "'GXBH':null,"
				+ "'ParentId':'A01229/0206G01T05'},"
				+ "{'Material':'1505.000110',"
				+ "'MaterialName':'不锈钢箱体',"
				+ "'MaterialModel':'IDL082005(宽800*高2000*深500)',"
				+ "'Blueprint':null,"
				+ "'Unit':'个',"
				+ "'ConsumeFixQty':'3',"
				+ "'Sjtype':null,"
				+ "'Materiale':'虚拟件',"
				+ "'ProduceType':null,"
				+ "'Remarks':null,"
				+ "'GXBH':null,"
				+ "'ParentId':'A01229/0206G01T05'},"
				+ "{'Material':'1505.000121',"
				+ "'MaterialName':'ID',"
				+ "'MaterialModel':'IDB-800*1000*300 外购',"
				+ "'Blueprint':null,'Unit':'个',"
				+ "'ConsumeFixQty':'1',"
				+ "'Sjtype':null,"
				+ "'Materiale':'外购件',"
				+ "'ProduceType':null,"
				+ "'Remarks':null,"
				+ "'GXBH':null,"
				+ "'ParentId':'A01229/0206G01T05'},"
				+ "{'Material':'1505.001002',"
				+ "'MaterialName':'防爆插座箱',"
				+ "'MaterialModel':'防爆插座箱',"
				+ "'Blueprint':null,'Unit':'个',"
				+ "'ConsumeFixQty':'10',"
				+ "'Sjtype':null,'Materiale':'外购件',"
				+ "'ProduceType':null,"
				+ "'Remarks':null,"
				+ "'GXBH':null,"
				+ "'ParentId':'A01229/0206G01T05'}]},"
				+ "{'WBS':'A01229/02.06.02',"
				+ "'MO':'000060000948',"
				+ "'CabinetMaterial':'A01229/0206G01',"
				+ "'SapProduce':'3001',"
				+ "'SN':'000060000948/3001/001',"
				+ "'SapCount':'1.000',"
				+ "'MaterialModel':'抽屉回路1-56KW/24E',"
				+ "'BluePrint':'D0701-02',"
				+ "'Status':'','CompleteDate':'',"
				+ "'Cabinet':{'Material':'A01229/0206G01',"
				+ "'MaterialName':'抽屉柜',"
				+ "'MaterialModel':'抽屉柜1',"
				+ "'Blueprint':null,"
				+ "'Unit':'个',"
				+ "'ConsumeFixQty':'1',"
				+ "'Sjtype':'产成品',"
				+ "'Materiale':'自制件',"
				+ "'ProduceType':'抽屉柜',"
				+ "'Remarks':null,"
				+ "'GXBH':'4000',"
				+ "'ParentId':'A01229/0206.W120'},"
				+ "'Drawer':{'Material':'A01229/0206G01T01',"
				+ "'MaterialName':'抽屉回路',"
				+ "'MaterialModel':'抽屉回路1-56KW/24E',"
				+ "'Blueprint':'D0701-02',"
				+ "'Unit':'个',"
				+ "'ConsumeFixQty':'1',"
				+ "'Sjtype':'非标部件',"
				+ "'Materiale':'虚拟件',"
				+ "'ProduceType':'抽屉回路',"
				+ "'Remarks':null,"
				+ "'GXBH':'3001','ParentId':'A01229/0206G01'},"
				+ "'Components':[{'Material':'1000.000093',"
				+ "'MaterialName':'铜排',"
				+ "'MaterialModel':'10*150*3500 LT01021025ZKM',"
				+ "'Blueprint':null,'Unit':'支',"
				+ "'ConsumeFixQty':'1',"
				+ "'Sjtype':null,"
				+ "'Materiale':'外购件',"
				+ "'ProduceType':null,"
				+ "'Remarks':null,"
				+ "'GXBH':null,"
				+ "'ParentId':'A01229/0206G01T01'},"
				+ "{'Material':'1000.000240',"
				+ "'MaterialName':'铜排',"
				+ "'MaterialModel':'R6*180  7.71kg/支',"
				+ "'Blueprint':null,"
				+ "'Unit':'支',"
				+ "'ConsumeFixQty':'2',"
				+ "'Sjtype':null,"
				+ "'Materiale':'外购件',"
				+ "'ProduceType':null,"
				+ "'Remarks':null,"
				+ "'GXBH':null,"
				+ "'ParentId':'A01229/0206G01T01'},"
				+ "{'Material':'1505.000110',"
				+ "'MaterialName':'不锈钢箱体',"
				+ "'MaterialModel':'IDL082005(宽800*高2000*深500)',"
				+ "'Blueprint':null,'Unit':'个',"
				+ "'ConsumeFixQty':'3',"
				+ "'Sjtype':null,"
				+ "'Materiale':'虚拟件',"
				+ "'ProduceType':null,"
				+ "'Remarks':null,"
				+ "'GXBH':null,'ParentId':'A01229/0206G01T01'},"
				+ "{'Material':'1505.001015',"
				+ "'MaterialName':'ID',"
				+ "'MaterialModel':'IDB-600*1200*300 外购',"
				+ "'Blueprint':null,'Unit':'个',"
				+ "'ConsumeFixQty':'1',"
				+ "'Sjtype':null,'Materiale':'外购件',"
				+ "'ProduceType':null,"
				+ "'Remarks':null,"
				+ "'GXBH':null,"
				+ "'ParentId':'A01229/0206G01T01'}]},"
				+ "{'WBS':'A01229/02.06.02',"
				+ "'MO':'000060000948',"
				+ "'CabinetMaterial':'A01229/0206G01',"
				+ "'SapProduce':'3002',"
				+ "'SN':'000060000948/3002/001',"
				+ "'SapCount':'1.000',"
				+ "'MaterialModel':'抽屉回路2-56KW/24E',"
				+ "'BluePrint':'D0701-02',"
				+ "'Status':'',"
				+ "'CompleteDate':'',"
				+ "'Cabinet':{'Material':'A01229/0206G01',"
				+ "'MaterialName':'抽屉柜',"
				+ "'MaterialModel':'抽屉柜1',"
				+ "'Blueprint':null,"
				+ "'Unit':'个',"
				+ "'ConsumeFixQty':'1',"
				+ "'Sjtype':'产成品',"
				+ "'Materiale':'自制件',"
				+ "'ProduceType':'抽屉柜',"
				+ "'Remarks':null,"
				+ "'GXBH':'4000',"
				+ "'ParentId':'A01229/0206.W120'},"
				+ "'Drawer':{'Material':'A01229/0206G01T02',"
				+ "'MaterialName':'抽屉回路',"
				+ "'MaterialModel':'抽屉回路2-56KW/24E',"
				+ "'Blueprint':'D0701-02',"
				+ "'Unit':'个',"
				+ "'ConsumeFixQty':'1',"
				+ "'Sjtype':'非标部件',"
				+ "'Materiale':'虚拟件',"
				+ "'ProduceType':'抽屉回路',"
				+ "'Remarks':null,"
				+ "'GXBH':'3002',"
				+ "'ParentId':'A01229/0206G01'},"
				+ "'Components':[{'Material':'1000.000093',"
				+ "'MaterialName':'铜排',"
				+ "'MaterialModel':'10*150*3500 LT01021025ZKM',"
				+ "'Blueprint':null,'Unit':'支',"
				+ "'ConsumeFixQty':'1',"
				+ "'Sjtype':null,"
				+ "'Materiale':'外购件',"
				+ "'ProduceType':null,"
				+ "'Remarks':null,'GXBH':null,"
				+ "'ParentId':'A01229/0206G01T02'},"
				+ "{'Material':'1000.000248',"
				+ "'MaterialName':'铜排',"
				+ "'MaterialModel':'R6*70  3.1kg/支',"
				+ "'Blueprint':null,'Unit':'支',"
				+ "'ConsumeFixQty':'5',"
				+ "'Sjtype':null,"
				+ "'Materiale':'外购件',"
				+ "'ProduceType':null,"
				+ "'Remarks':null,'GXBH':null,"
				+ "'ParentId':'A01229/0206G01T02'},"
				+ "{'Material':'1505.000110',"
				+ "'MaterialName':'不锈钢箱体',"
				+ "'MaterialModel':'IDL082005(宽800*高2000*深500)',"
				+ "'Blueprint':null,"
				+ "'Unit':'个',"
				+ "'ConsumeFixQty':'3',"
				+ "'Sjtype':null,"
				+ "'Materiale':'虚拟件',"
				+ "'ProduceType':null,"
				+ "'Remarks':null,"
				+ "'GXBH':null,"
				+ "'ParentId':"
				+ "'A01229/0206G01T02'},"
				+ "{'Material':'1505.000121',"
				+ "'MaterialName':'ID',"
				+ "'MaterialModel':'IDB-800*1000*300 外购',"
				+ "'Blueprint':null,'Unit':'个',"
				+ "'ConsumeFixQty':'1',"
				+ "'Sjtype':null,"
				+ "'Materiale':'外购件',"
				+ "'ProduceType':null,"
				+ "'Remarks':null,"
				+ "'GXBH':null,"
				+ "'ParentId':'A01229/0206G01T02'}]}],"
				+ "'status':'OK','message':''}" ;
				
		   return ws;
	}
	
	
	 
	
	
	
	@RequestMapping(value = "/GetWBSTest.ws", produces="text/html;charset=UTF-8")
	@ResponseBody 
	public String GetWBSTest() {
		StringBuffer bf=new StringBuffer();
		System.out.println("test GetWBSTest.wsstart---" );
		
		try {
			 //File f= new File("/Users/raohanmin/Documents/qc/20190128.txt");
			 //File f= new File("/Users/raohanmin/Documents/quanxiang/mole/deploy/20201205.txt");
			File f= new File("g:/molecad/mes/wbstodo.txt");
			 FileInputStream fin = new FileInputStream(f);
			 //InputStreamReader isr = new InputStreamReader(fin,"GB2312");   
			 InputStreamReader isr = new InputStreamReader(fin,"UTF-8");   
			  BufferedReader br = new BufferedReader(isr);   
			  String line = null;   
			  while ((line = br.readLine()) != null) {   
			      //FileContent += line;   
			      //FileContent += "\r\n"; // 补上换行符   
				  bf.append(line);
			  }  
			  br.close();
			  isr.close();
			  fin.close();
			  
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		String s=bf.toString();
		int i=0,j=-1;
		String dem="{'WBS':";
		String temp="";
		j=s.indexOf(dem,i);
		
		/*
		System.out.println(j);
		int count=0;
		while((i=s.indexOf(dem,j))>0) {
			
			temp=s.substring(j,i);
			
			
			    if(count>0) {
				 temp=s.substring(j,i-1);
				  temp="{'WBS'"+temp;
				  boolean v=testJson(temp);
				  if(v==false) {
					  errcount=errcount+1;
					  
					  //break;
				  
				  }
			    }
			
			 count=count+1;
			j=i+6;
		}
		
		System.out.println("errcount="+errcount);*/
		return bf.toString();
		// return "";
	}
	
	int errcount=0;
	public boolean testJson(String s) {
		try {
		JSONObject msg= JSONObject.parseObject(s);
		}catch(Exception e) {
			
			//e.printStackTrace();
			//System.out.println("ERROR json"+s);
			System.out.println("ERROR json sn="+getSNFromString(s));
			return false;
		}
		return true;
	}
	
	public String getSNFromString(String s) {
		int i= s.indexOf("'SN':");
		String temp= s.substring(i+6, i+27);
		return  temp;
	}
	public String removeEscape(String s) {
		 
		s=s.replaceAll("\\\\", "");
		 logger.debug("after removeEscape s="+s);
		 return s;
	}
	
	@RequestMapping(value = "/getlasercode.ws", produces="text/html;charset=UTF-8")
	@ResponseBody 
	public String getLaserCode(HttpServletRequest request) {
		String laserCode="{lasercode:'',returncode:-1,logo:''}";
		String serialCode= request.getParameter("serialCode");
	    return laserCode;
	}
	
	
	@RequestMapping(value = "/sendProductStart.ws", produces="application/json;charset=UTF-8")
	@ResponseBody 
	public JSONObject sendProductStart(HttpServletRequest request) {
		
		
		try {
			String source=GetRequestJsonUtils.getRequestJsonString(request);
			JSONObject jsonObj = JSONObject.parseObject(source);
			System.out.println("source="+source);
			System.out.println("sn="+jsonObj.getString("sn") );
			//System.out.println("seqflow="+jsonObj.getString("seqflow"));
			
			
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		JSONObject retObj=new JSONObject();
		retObj.put("errorCode", "0");
		
		return retObj;
	}
	
	
	@RequestMapping(value = "/sendProductStep.ws", produces="application/json;charset=UTF-8")
	@ResponseBody 
	public JSONObject sendProductStep(HttpServletRequest request) {
		
		
		try {
			String source=GetRequestJsonUtils.getRequestJsonString(request);
			JSONObject jsonObj = JSONObject.parseObject(source);
			System.out.println("source="+source);
			
			
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		JSONObject retObj=new JSONObject();
		retObj.put("errorCode", "0");
		
		return retObj;
	}
	
	
	@RequestMapping(value = "/sendProductQc.ws", produces="application/json;charset=UTF-8")
	@ResponseBody 
	public JSONObject sendProductQc(HttpServletRequest request) {
		
		
		try {
			String source=GetRequestJsonUtils.getRequestJsonString(request);
			JSONObject jsonObj = JSONObject.parseObject(source);
			System.out.println("source="+source);
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		JSONObject retObj=new JSONObject();
		retObj.put("errorCode", "0");
		
		return retObj;
	}
	
	public static void main(String args[]) {
		ExportWebservice service= new ExportWebservice();
		//String s=service.GetWBSTestold();
		//service.te stJson(s);
		service.GetWBSTest();
	}

}
