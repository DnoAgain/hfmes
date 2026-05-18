package com.proiot.plc.service.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.plc.dao.PlcStatusDao;
import com.proiot.plc.domain.PlcStatus;
import com.proiot.plc.service.PlcStatusService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class PlcStatusServiceImpl implements PlcStatusService{
	@Autowired
	private PlcStatusDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public PlcStatus  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public PlcStatus getById(int id){
		return dao.get(id);
	}

		
	public Result updatePlcStatus(PlcStatus plcStatus){
		dao.update(plcStatus);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addPlcStatus(PlcStatus plcStatus){
		if(dao.getByPropertyEq("code",plcStatus.getCode())!=null){
			Result result = new Result();
			result.setResultCode("plcStatus.exists");
			return result;
		}
		dao.add(plcStatus);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deletePlcStatus(int id){
		PlcStatus plcStatus = dao.get(id);
		dao.delete(plcStatus);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public PaginationSupport findLikeCombindToPage(String code, String nameCn, String nameEn, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage(code,nameCn, nameEn,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public List findAllData(String code, String nameCn, String nameEn, String orderProperty, String orderDirect) {
		 List list= dao.findAllDataList(code,nameCn,nameEn, orderProperty, orderDirect);
		 return list;
	}
	
	public Result validateUpdate(PlcStatus plcStatus) {
		PlcStatus searchObj=dao.getByPropertyEq("code", plcStatus.getCode());
		if(searchObj!=null && searchObj.getId()!=plcStatus.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public PlcStatus getByMacAddr(int macAddr) {
		return dao.getByMacAddr(macAddr);
	}

	public PlcStatus getByPlatformCode(int platformCode) {
		return dao.getByPlatformCode( platformCode) ;
	}
	
	public List<PlcStatus> getDeviceErrors() {
		String sql="select * from plc_status  where  error_codes >0  order by mac_addr asc";
		
		System.out.println("get deviceError sql="+sql);
		List list=dao.ExecuteLocalQuery(sql, PlcStatus.class);
		System.out.println("error list size="+list.size());
		return list;
	}
	
	public int getDeviceTotalQty() {
	    String sql = "SELECT COUNT(*) AS total FROM plc_status";

	    System.out.println("get DeviceTotalQty sql=" + sql);

	    try (Connection conn = dao.getConnection(); // 从 DAO 获取数据库连接
	         PreparedStatement stmt = conn.prepareStatement(sql);
	         ResultSet rs = stmt.executeQuery()) {

	        if (rs.next()) {
	            int totalQty = rs.getInt("total");
	            System.out.println("Total device count: " + totalQty);
	            return totalQty;
	        } else {
	            System.out.println("No data found.");
	            return 0; // 返回 0 表示无数据
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	        return 0;
	    }
	}
	
	public int getDeviceWorkingQty() {
		String sql = "SELECT COUNT(*) AS working FROM plc_status where full_indication = 'true' and error_codes = 0"; // 查询工作设备总数

		System.out.println("get DeviceWorkingQty sql=" + sql);

	    try (Connection conn = dao.getConnection(); // 从 DAO 获取数据库连接
	         PreparedStatement stmt = conn.prepareStatement(sql);
	         ResultSet rs = stmt.executeQuery()) {

	        if (rs.next()) {
	            int workingQty = rs.getInt("working");
	            System.out.println("Total device count: " + workingQty);
	            return workingQty;
	        } else {
	            System.out.println("No data found.");
	            return 0; // 返回 0 表示无数据
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	        return 0;
	    }
	}
	
	public int getDeviceIdleQty() {
String sql = "SELECT COUNT(*) AS idle FROM plc_status where full_indication = 'false' and error_codes = 0"; // 查询空闲设备总数
	    
	    System.out.println("get DeviceIdleQty sql=" + sql);

	    try (Connection conn = dao.getConnection(); // 从 DAO 获取数据库连接
	         PreparedStatement stmt = conn.prepareStatement(sql);
	         ResultSet rs = stmt.executeQuery()) {

	        if (rs.next()) {
	            int idleQty = rs.getInt("idle");
	            System.out.println("Total device count: " + idleQty);
	            return idleQty;
	        } else {
	            System.out.println("No data found.");
	            return 0; // 返回 0 表示无数据
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	        return 0;
	    }
	}
	
	public int getDeviceFaultQty() {
	    String sql = "SELECT COUNT(*) AS fault FROM plc_status where error_codes > 0"; // 查询故障设备总数
	    
	    System.out.println("get DeviceFaultQty sql=" + sql);

	    try (Connection conn = dao.getConnection(); // 从 DAO 获取数据库连接
	         PreparedStatement stmt = conn.prepareStatement(sql);
	         ResultSet rs = stmt.executeQuery()) {

	        if (rs.next()) {
	            int faultQty = rs.getInt("fault");
	            System.out.println("Total device count: " + faultQty);
	            return faultQty;
	        } else {
	            System.out.println("No data found.");
	            return 0; // 返回 0 表示无数据
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	        return 0;
	    }
	}

	public PlcStatus getLocationBySn(String sn) {
		String sql="select * from plc_status where platform_code = ("
				+ "select platform_code from load_product  where serial_code='" +sn+"' order by id desc limit 1)";
		List<PlcStatus>  list=dao.ExecuteLocalQuery(sql, PlcStatus.class);
		if(list.size()>0) {
			return list.get(0);
		}else {
			return null;
		}
	}
}
