package com.proiot.utils.others;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.zip.GZIPInputStream;

public class Weather {

	public static String getWeather(String url) throws UnsupportedEncodingException {

		URL realUrl = null;
		ByteArrayOutputStream out = null;

		try {
			// 真实地址
			realUrl = new URL(url);

			// 打开连接
			HttpURLConnection connection = (HttpURLConnection) realUrl.openConnection();

			// 设置连接属性
			connection.setRequestProperty("accept",
					"application/xhtml+xml,application/json,application/xml;charset=utf-8, text/javascript, */*");
			connection.setRequestProperty("connection", "Keep-Alive");
			connection.setRequestProperty("contentType", "utf-8");
			connection.setRequestMethod("GET");
			connection.setRequestProperty("user-agent",
					"Mozilla/5.0 (Windows NT 6.1; WOW64; Trident/7.0; rv:11.0) like Gecko");

			// FileOutputStream out = new FileOutputStream("e:/text.txt");
			// 这里获取的数据时压缩格式的数据所以用gzip进行解压缩
			GZIPInputStream gip = new GZIPInputStream(connection.getInputStream());
			out = new ByteArrayOutputStream();
			// 缓冲
			byte[] buffer = new byte[1024];
			int len;
			while ((len = gip.read(buffer)) != -1) {
				out.write(buffer, 0, len);
			}
			System.out.println(out.toString());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();

		} finally {
			// 关闭流
			try {
				if (out != null) {
					out.close();
				}
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}
		// 把字节数据转化为字符串返回回去
		return (new String(out.toByteArray(), "utf-8"));
	}
	public static void main(String args[]) {
		Weather instance= new Weather();
		try {
			/***101270106，101 国家 27 省份，01 城市 06 区县 **/
			instance.getWeather("http://wthrcdn.etouch.cn/WeatherApi?citykey=101270106");
			//instance.getWeather("http://wthrcdn.etouch.cn/WeatherApi?citykey=101270106");
			//instance.getWeather("http://wthrcdn.etouch.cn/weather_mini?citykey=101270106");
			//instance.getProvinces(); 
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	public Connection dbConn=null;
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
	public void getProvinces() throws Exception {
		
		dbConn=getDBConnection("jdbc:postgresql://10.212.100.22:5432/chuankai", "proiotsmart", "smartproiot");
		
		Statement st=st=dbConn.createStatement();
		st.execute("delete from wprovince");
		st.execute("delete from wcity");
		st.execute("delete from wzone");
		String sr="01|北京,02|上海,03|天津,04|重庆,05|黑龙江,06|吉林,07|辽宁,08|内蒙古,09|河北,10|山西,11|陕西,12|山东,13|新疆,14|西藏,15|青海,16|甘肃,17|宁夏,18|河南,19|江苏,20|湖北,21|浙江,22|安徽,23|福建,24|江西,25|湖南,26|贵州,27|四川,28|广东,29|云南,30|广西,31|海南,32|香港,33|澳门,34|台湾";
		String[] sarr=sr.split(",");
		String code="";
		String name="";
		String sql="insert into wprovince(code,name_cn) values (";
		for(int i=0;i<sarr.length;i++) {
			code=sarr[i].substring(0,2);
			name=sarr[i].substring(3);
			st.execute(sql+"'"+code+"','"+name+"')");
			System.out.println("province code="+code+",name="+name);
			getCities(code,name);
		}
	}
	public void getCities(String provinceCode,String provinceName) {
		URL realUrl = null;
		ByteArrayOutputStream out = null;
        String url="http://www.weather.com.cn/data/list3/city"+provinceCode+".xml?level=2";
		try {
			// 真实地址
			realUrl = new URL(url);

			// 打开连接
			HttpURLConnection connection = (HttpURLConnection) realUrl.openConnection();

			// 设置连接属性
			connection.setRequestProperty("accept",
					"application/xhtml+xml,application/json,application/xml;charset=utf-8, text/javascript, */*");
			connection.setRequestProperty("connection", "Keep-Alive");
			connection.setRequestProperty("contentType", "utf-8");
			connection.setRequestMethod("GET");
			connection.setRequestProperty("user-agent",
					"Mozilla/5.0 (Windows NT 6.1; WOW64; Trident/7.0; rv:11.0) like Gecko");

			// FileOutputStream out = new FileOutputStream("e:/text.txt");
			// 这里获取的数据时压缩格式的数据所以用gzip进行解压缩
			InputStream ins=connection.getInputStream();
			out = new ByteArrayOutputStream();
			// 缓冲
			byte[] buffer = new byte[1024];
			int len;
			while ((len = ins.read(buffer)) != -1) {
				out.write(buffer, 0, len);
			}
			//System.out.println(out.toString());
			String sr=new String(out.toByteArray(), "utf-8");
			String[] sarr=sr.split(",");
			String code="";
			String name="";
			Statement st=dbConn.createStatement();
			String sql= "insert into wcity(province_code,province_name,code,name_cn) values( ";
			for(int i=0;i<sarr.length;i++) {
				code=sarr[i].substring(0,4);
				name=sarr[i].substring(5);
				st.execute(sql+"'"+provinceCode+"','"+provinceName +"','"+code+"','"+name+"')");
				System.out.println("city code="+code+",name="+name);
				getZones(code,name,provinceCode,provinceName);
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();

		} finally {
			// 关闭流
			try {
				if (out != null) {
					out.close();
				}
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}
		// 把字节数据转化为字符串返回回去
		
	}
	public void getZones(String cityCode,String cityName, String provinceCode,String provinceName) {
		URL realUrl = null;
		ByteArrayOutputStream out = null;
        String url="http://www.weather.com.cn/data/list3/city"+cityCode+".xml?level=3";
		try {
			// 真实地址
			realUrl = new URL(url);

			// 打开连接
			HttpURLConnection connection = (HttpURLConnection) realUrl.openConnection();

			// 设置连接属性
			connection.setRequestProperty("accept",
					"application/xhtml+xml,application/json,application/xml;charset=utf-8, text/javascript, */*");
			connection.setRequestProperty("connection", "Keep-Alive");
			connection.setRequestProperty("contentType", "utf-8");
			connection.setRequestMethod("GET");
			connection.setRequestProperty("user-agent",
					"Mozilla/5.0 (Windows NT 6.1; WOW64; Trident/7.0; rv:11.0) like Gecko");

			// FileOutputStream out = new FileOutputStream("e:/text.txt");
			// 这里获取的数据时压缩格式的数据所以用gzip进行解压缩
			InputStream ins=connection.getInputStream();
			out = new ByteArrayOutputStream();
			// 缓冲
			byte[] buffer = new byte[1024];
			int len;
			while ((len = ins.read(buffer)) != -1) {
				out.write(buffer, 0, len);
			}
			//System.out.println(out.toString());
			String sr=new String(out.toByteArray(), "utf-8");
			String[] sarr=sr.split(",");
			String code="";
			String name="";
			Statement st=dbConn.createStatement();
			String sql="insert into wzone(province_code,province_name,city_code,city_name,code,name_cn) values(";
			for(int i=0;i<sarr.length;i++) {
				code=sarr[i].substring(0,6);
				name=sarr[i].substring(7);
				st.execute(sql+"'"+provinceCode+"','"+provinceName+"','"+cityCode+"','"+cityName+"','"+code+"','"+name+"')");
				System.out.println("zone code="+code+",name="+name);
				
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();

		} finally {
			// 关闭流
			try {
				if (out != null) {
					out.close();
				}
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}
	}
}
