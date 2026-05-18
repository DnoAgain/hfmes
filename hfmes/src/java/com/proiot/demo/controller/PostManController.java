package com.proiot.demo.controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;

import javax.servlet.http.HttpServletRequest;

import org.codehaus.jettison.json.JSONObject;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.util.Base64Utils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestTemplate;

import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.Result;
import com.proiot.stats.domain.MonthPlan;
import com.proiot.webservice.WBSResponse;

@Controller
@RequestMapping(value = "/demo")
public class PostManController extends BaseController {
	private RestTemplate springRestTemplate;

	@RequestMapping(value = "/getHttpMan1.tv")
	@ResponseBody
	public String getHttpData1(HttpServletRequest request) {
		String urlstr = request.getParameter("url");
		URL url;
		BufferedReader in = null;
		OutputStreamWriter out = null;
		StringBuilder sBuilder = new StringBuilder();
		try {
			url = new URL(urlstr);
			HttpURLConnection conn = (HttpURLConnection) url.openConnection();
			// 设置允许输出
			conn.setDoOutput(true);
			conn.setDoInput(true);
			// 设置不用缓存
			conn.setUseCaches(false);
			// 设置传递方式
			conn.setDoOutput(true);
			conn.setDoInput(true);
			conn.setUseCaches(false);
			conn.setInstanceFollowRedirects(true);
			conn.setRequestMethod("GET"); // 设置请求方式
			conn.setRequestProperty("Accept", "application/json"); // 设置接收数据的格式
			// conn.setRequestProperty("Content-Type", "application/json"); // 设置发送数据的
			conn.setRequestProperty("user-agent", "Mozilla/4.0 (compatible; MSIE 6.0; Windows NT 5.1;SV1)");// 设置消息头，解决508错误
			conn.setConnectTimeout(15000);// 建立连接的超时时间
			conn.setReadTimeout(15000);// 传递数据的超时时间
			// header内的的参数在这里set connection.setRequestProperty("健, "值");

			conn.connect(); // 开始连接
			out = new OutputStreamWriter(conn.getOutputStream(), "UTF-8");

			// InputStreamReader ins=new InputStreamReader(conn.getInputStream(),"UTF-8");
			in = new BufferedReader(new InputStreamReader(conn.getInputStream(), "utf-8"));
			String line;
			while ((line = in.readLine()) != null) {
				sBuilder.append(line);
			}

			Result result = new Result(Result.Success);
			result.setMessage(sBuilder.toString());
			return com.alibaba.fastjson.JSON.toJSONString(result);

		} catch (java.net.SocketTimeoutException e) {
			Result result = new Result(Result.Failed);
			result.setMessage("TimeOut");
			return com.alibaba.fastjson.JSON.toJSONString(result);
		} catch (Exception e) {
			Result result = new Result(Result.Failed);
			result.setMessage(e.toString());
			e.printStackTrace();
			return com.alibaba.fastjson.JSON.toJSONString(result);

		} finally {
			try {
				if (out != null) {
					out.close();
				}
				if (in != null) {
					in.close();
				}

			} catch (IOException ex) {
				ex.printStackTrace();
			}
		}
	}
	
	
	@RequestMapping(value = "/getHttpMan2.tv")
	@ResponseBody
	public String getHttpData2(HttpServletRequest request) {
		String urlstr = request.getParameter("url");
		URL url;
		BufferedReader in = null;
		OutputStreamWriter out = null;
		StringBuilder sBuilder = new StringBuilder();
		try {
			url = new URL(urlstr);
			HttpURLConnection conn = (HttpURLConnection) url.openConnection();
			// 设置允许输出
			conn.setDoOutput(true);
			conn.setDoInput(true);
			// 设置不用缓存
			conn.setUseCaches(false);
			// 设置传递方式
			conn.setDoOutput(true);
			conn.setDoInput(true);
			conn.setUseCaches(false);
			conn.setInstanceFollowRedirects(true);
			conn.setRequestMethod("GET"); // 设置请求方式
			conn.setRequestProperty("Accept", "application/json"); // 设置接收数据的格式
			// conn.setRequestProperty("Content-Type", "application/json"); // 设置发送数据的
			conn.setRequestProperty("user-agent", "Mozilla/4.0 (compatible; MSIE 6.0; Windows NT 5.1;SV1)");// 设置消息头，解决508错误
			conn.setConnectTimeout(15000);// 建立连接的超时时间
			conn.setReadTimeout(15000);// 传递数据的超时时间
			// header内的的参数在这里set connection.setRequestProperty("健, "值");

			conn.connect(); // 开始连接
			out = new OutputStreamWriter(conn.getOutputStream(), "UTF-8");

			
			in = new BufferedReader(new InputStreamReader(conn.getInputStream(), "utf-8"));
			String line;
			while ((line = in.readLine()) != null) {
				sBuilder.append(line);
			}

			Result result = new Result(Result.Success);
			result.setMessage(sBuilder.toString());
			return com.alibaba.fastjson.JSON.toJSONString(result);

		} catch (java.net.SocketTimeoutException e) {
			Result result = new Result(Result.Failed);
			result.setMessage("TimeOut");
			return com.alibaba.fastjson.JSON.toJSONString(result);
		} catch (Exception e) {
			Result result = new Result(Result.Failed);
			result.setMessage(e.toString());
			e.printStackTrace();
			return com.alibaba.fastjson.JSON.toJSONString(result);

		} finally {
			try {
				if (out != null) {
					out.close();
				}
				if (in != null) {
					in.close();
				}

			} catch (IOException ex) {
				ex.printStackTrace();
			}
		}
	}

	@RequestMapping(value = "/getHttpMan.tv")
	@ResponseBody
	public String getHttpData(HttpServletRequest request) {
		String urlstr = request.getParameter("url");
		URL url;
		BufferedReader in = null;
		OutputStreamWriter out = null;
		StringBuilder sBuilder = new StringBuilder();
		try {
			springRestTemplate=new RestTemplate();
			
			ResponseEntity<String> rep=springRestTemplate.getForEntity(urlstr , String.class);

			Result result = new Result(Result.Success);
			result.setMessage(rep.getBody().toString());
			return com.alibaba.fastjson.JSON.toJSONString(result);

		} catch (Exception e) {
			Result result = new Result(Result.Failed);
			result.setMessage(e.toString());
			e.printStackTrace();
			return com.alibaba.fastjson.JSON.toJSONString(result);

		} 
	}

	
	
	
	
	
	
	@RequestMapping(value = "/postJsonHttpMan.tv")
	@ResponseBody
	public String postJsonHttpMan(HttpServletRequest request) {
		String urlstr = request.getParameter("url");
		URL url;
		String jsonStr=request.getParameter("jsondata");
		System.out.println("post url :"+urlstr);
		System.out.println("post json :"+jsonStr);
		BufferedReader in = null;
		OutputStreamWriter out = null;
		StringBuilder sBuilder = new StringBuilder();
		try {
			url = new URL(urlstr);
			HttpURLConnection conn = (HttpURLConnection) url.openConnection();
			// 设置允许输出
			conn.setDoOutput(true);
			conn.setDoInput(true);
			// 设置不用缓存
			conn.setUseCaches(false);
			// 设置传递方式
			conn.setDoOutput(true);
			conn.setDoInput(true);
			conn.setUseCaches(false);
			conn.setInstanceFollowRedirects(true);
			conn.setRequestMethod("POST"); // 设置请求方式
			 conn.setRequestProperty("Accept", "application/json"); // 设置接收数据的格式
			conn.setRequestProperty("Content-Type", "application/json"); // 设置发送数据的
			conn.setRequestProperty("user-agent", "Mozilla/4.0 (compatible; MSIE 6.0; Windows NT 5.1;SV1)");// 设置消息头，解决508错误
			conn.setConnectTimeout(15000);// 建立连接的超时时间
			conn.setReadTimeout(15000);// 传递数据的超时时间
			// header内的的参数在这里set connection.setRequestProperty("健, "值");

			conn.connect(); // 开始连接
			out = new OutputStreamWriter(conn.getOutputStream(), "UTF-8");
			out.write(jsonStr);
			out.flush();
			out.close();
			
			in = new BufferedReader(new InputStreamReader(conn.getInputStream(), "utf-8"));
			String line;
			while ((line = in.readLine()) != null) {
				sBuilder.append(line);
			}

			Result result = new Result(Result.Success);
			result.setMessage(sBuilder.toString());
			return com.alibaba.fastjson.JSON.toJSONString(result);

		} catch (java.net.SocketTimeoutException e) {
			Result result = new Result(Result.Failed);
			result.setMessage("TimeOut");
			return com.alibaba.fastjson.JSON.toJSONString(result);
		} catch (Exception e) {
			Result result = new Result(Result.Failed);
			result.setMessage("");
			return com.alibaba.fastjson.JSON.toJSONString(result);

		} finally {
			try {
				if (out != null) {
					out.close();
				}
				if (in != null) {
					in.close();
				}

			} catch (IOException ex) {
				ex.printStackTrace();
			}
		}
	}

}
