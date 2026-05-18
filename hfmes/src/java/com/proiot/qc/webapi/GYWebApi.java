package com.proiot.qc.webapi;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;

import org.apache.commons.lang3.StringUtils;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

public class GYWebApi {
	public static String dbUrl = "jdbc:postgresql://10.212.100.22:5432/chuankai";
	// public static String dbUrl="jdbc:postgresql://localhost:5432/chuankai";
	public static String dbUser = "proiotsmart";
	public static String dbPwd = "smartproiot";
	public String qcDeviceUrlBase = "http://127.0.0.1:8080/ckpcs/qc/";
	public static String GYStationNaiya = "1";
	public static String GYStationGongneng = "2";

	public GYWebApi() {
		init();
	}

	public String webapiPostWithJSON(String token, String urlPrefix, String actionUrl, String jsonPara) {
		System.out.println("post url=" + (urlPrefix + actionUrl));
		HttpPost httpPost = new HttpPost(urlPrefix + actionUrl);
		CloseableHttpClient client = HttpClients.createDefault();
		if (StringUtils.isNotBlank(token)) {
			httpPost.addHeader("Authorization", "token " + token);
		}
		String respContent = null;

		StringEntity entity = new StringEntity(jsonPara, "utf-8");

		entity.setContentEncoding("UTF-8");
		entity.setContentType("application/json");
		httpPost.setEntity(entity);

		try {
			HttpResponse resp = client.execute(httpPost);
			System.out.println("webapi post retrun status=" + resp.getStatusLine().getStatusCode());
			if (resp.getStatusLine().getStatusCode() == 200) {
				HttpEntity he = (HttpEntity) resp.getEntity();
				respContent = EntityUtils.toString(he, "UTF-8");
			} else {
				respContent = "{'Code':" + resp.getStatusLine().getStatusCode() + "}";
			}
			/*
			 * if(resp.getStatusLine().getStatusCode() == 600) { HttpEntity he =
			 * (HttpEntity) resp.getEntity(); respContent = EntityUtils.toString(
			 * he,"UTF-8"); }
			 */

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return respContent;

	}

	/*
	 * WoRecords/GetWosByPlannedStartDate?plannedStartDate=2020-04-13
	 */
	public String webapiGet(String token, String urlBase, String url) {
		url = urlBase + url;
		HttpGet httpGet = new HttpGet(url);
		if (StringUtils.isNotBlank(token)) {
			httpGet.addHeader("Authorization", "token " + token);
		}
		CloseableHttpClient client = HttpClients.createDefault();

		String respContent = null;
		try {
			HttpResponse resp = client.execute(httpGet);
			System.out.println(url + "，response code=" + resp.getStatusLine().getStatusCode());
			if (resp.getStatusLine().getStatusCode() == 200) {
				// System.out.println(resp.toString());
				HttpEntity he = (HttpEntity) resp.getEntity();

				respContent = EntityUtils.toString(he, "UTF-8");

				System.out.println(respContent);
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return respContent;

	}

	public Connection dbConn = null;

	public Connection getDBConnection(String databaseUrl, String user, String password) throws Exception {
		if (dbConn == null) {
			Class.forName("org.postgresql.Driver");
			dbConn = DriverManager.getConnection(databaseUrl, user, password);
		}
		if (dbConn.isClosed()) {
			Class.forName("org.postgresql.Driver");
			dbConn = DriverManager.getConnection(databaseUrl, user, password);
		}

		return dbConn;
	}

	public void closeConn() {
		try {
			dbConn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void init() {
		try {
			dbConn = this.getDBConnection(GYWebApi.dbUrl, GYWebApi.dbUser, GYWebApi.dbPwd);
			qcDeviceUrlBase = this.getQCdeviceHost();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public String getQCdeviceHost() {
		String qchost = "";
		try {
			Statement st = dbConn.createStatement();
			ResultSet rs = st.executeQuery("select single_value from bas_dict_type where code = 'QCDEVICEWEBHOST'");
			if (rs.next()) {
				qchost = rs.getString(1);
			}
			rs.close();
			st.close();
		} catch (Exception e) {

		}
		return qchost;

	}

	public GYRet sendProductTestInfo(String stationCode, String sn, String productType, ProductPara[] paras) {
		JSONObject para = new JSONObject();
		para.put("station_code", stationCode);
		para.put("product_id", sn);
		para.put("product_type", productType);

		JSONArray items = new JSONArray();
		if (paras != null) {
			for (ProductPara itempara : paras) {
				JSONObject item = new JSONObject();
				item.put("para_id", itempara.getParaId());
				item.put("para_name", itempara.getParaName());
				item.put("para_value", itempara.getParaValue());
				items.add(item);
			}
		}
		para.put("product_infos", items);
		System.out.println("prepare send info to gy server =" + para.toString());
		String s = webapiPostWithJSON(null, qcDeviceUrlBase, "/ProductNeedTest.aspx", para.toJSONString());

		JSONObject json = JSONObject.parseObject(s);
		System.out.println(json.toJSONString());

		GYRet ret = new GYRet();
		ret.setResult(json.getIntValue("result"));
		ret.setMessage(json.getString("message"));
		return ret;
	}

	public GYRet getProductTestResult(String stationCode, String sn) {
		String url = "/GetTestRecord.aspx?ProductID=" + sn + "&StationCode=" + stationCode;

		String s = webapiGet(null, qcDeviceUrlBase, url);

		JSONObject json = JSONObject.parseObject(s);
		System.out.println(json.toJSONString());

		GYRet ret = new GYRet();
		int presult = json.getIntValue("result");
		ret.setResult(json.getIntValue("result"));
		ret.setMessage(json.getString("message"));
		/**presult=1 ,no data found **/
		if (presult == 0) {

			ret.setStationCode(json.getString("station_code"));
			ret.setProductId(json.getString("product_id"));
			ret.setProductType(json.getString("product_type"));
			ret.setBeginTime(toDateFromGy(json.getString("begin_time")));
			ret.setEndTime(toDateFromGy(json.getString("end_time")));
			ret.setTestResult(json.getIntValue("test_result"));
			System.out.println(ret.getProductId() + "," + ret.getStationCode() + "," + ret.getBeginTime());
			JSONArray recordList = json.getJSONArray("record_details");
			if (recordList == null || recordList.size() == 0) {
				ret.setRecordDetails(null);
				return ret;
			}
			
			ArrayList<RecordDetail> array=new ArrayList<RecordDetail>();
			for (int i = 0; i < recordList.size(); i++) {
				JSONObject item = recordList.getJSONObject(i);
				String recordId = item.getString("record_id");
				if(!inNeedSaveRecordIds(recordId))continue;
				String recordName = item.getString("record_name");
				String recordValue = item.getString("record_value");
				String jpgbase64 = item.getString("record_array");

				// saveAsJpg(productId,recordName,jpgbase64);
				System.out.println("getTestResult receive record=" + recordId + "," + recordName + "," + recordValue);
				RecordDetail qcitem = new RecordDetail();
				qcitem.setRecordId(recordId);
				qcitem.setRecordName(recordName);
				qcitem.setRecordValue(recordValue);
				array.add(qcitem);
			}
			RecordDetail[] rslist = new RecordDetail[array.size()];
			for(int i=0;i<array.size();i++) {
				rslist[i]=array.get(i);
			}
			
			ret.setRecordDetails(rslist);
		}
		return ret;
	}
	 /**
	    *  050_001_00 相间耐压 (GY反馈，文字信息 ABC高压，外壳接地_耐电压_输出值），051_001_00 对地耐压 ，052_001_00断口耐压，002_001_00 回路电阻测试情况
	    *  002_002_01 回路电阻A相，002_003_01 回路电阻B相，002_004_01 回路电阻C相
	    * 
	    * @param recordId
	    * @return
	    */
	private boolean inNeedSaveRecordIds(String recordId) {
		String recordIds[]= {
				"050_002_01","051_002_01","052_002_01",
				"050_001_00","051_001_00","052_001_00","002_001_00","002_002_01","002_003_01","002_004_01"
		};
		for(String item:recordIds) {
			if(item.equalsIgnoreCase(recordId))return true;
		}
		return false;
	}

	private java.util.Date toDateFromGy(String src) {
		// 2021-04-11T11:46:33
		src = src.replace("T", " ");
		java.text.SimpleDateFormat df = new java.text.SimpleDateFormat("YYYY-MM-dd hh:mm:ss");
		Date date1 = null;
		try {
			date1 = df.parse(src);
		} catch (Exception e) {

		}

		return date1;
	}

	public static void main(String args[]) {
		/*
		 * GYWebApi agent= new GYWebApi(); ProductPara[] paras=new ProductPara[2];
		 * ProductPara para=new ProductPara(); para.setParaId("33");
		 * para.setParaName("相间耐电压"); para.setParaValue("42"); paras[0]=para;
		 * ProductPara para1=new ProductPara(); para1.setParaId("34");
		 * para1.setParaName("断口耐电压"); para1.setParaValue("48");
		 * 
		 * paras[1]=para1; GYRet ret=agent.sendProductTestInfo("1", "K652021000274320",
		 * "A", paras); System.out.println(ret.getResult() +","+ret.getMessage());
		 * agent.closeConn();
		 */

		/*
		 * GYWebApi agent= new GYWebApi();
		 * 
		 * ProductPara[] paras=new ProductPara[1]; ProductPara para=new ProductPara();
		 * para.setParaId("32"); para.setParaName("	控制、遥信、遥测及辅助回路测试");
		 * para.setParaValue("XXX"); paras[0]=para;
		 * 
		 * GYRet ret=agent.sendProductTestInfo("2", "K652021000274320", "A", paras);
		 * System.out.println(ret.getResult() +","+ret.getMessage()); agent.closeConn();
		 */
		GYWebApi agent = new GYWebApi();

		agent.getProductTestResult("1", "K652021000281380");

		agent.closeConn();
	}
}
