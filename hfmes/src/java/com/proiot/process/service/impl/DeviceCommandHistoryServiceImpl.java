package com.proiot.process.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.process.dao.DeviceCommandHistoryDao;
import com.proiot.process.domain.DeviceCommandHistory;
import com.proiot.process.service.DeviceCommandHistoryService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class DeviceCommandHistoryServiceImpl implements DeviceCommandHistoryService{
	@Autowired
	private DeviceCommandHistoryDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public DeviceCommandHistory  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public DeviceCommandHistory getById(int id){
		return dao.get(id);
	}

		
	public Result updateDeviceCommandHistory(DeviceCommandHistory deviceCommandHistory){
		dao.update(deviceCommandHistory);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addDeviceCommandHistory(DeviceCommandHistory deviceCommandHistory){
		if(dao.getByPropertyEq("code",deviceCommandHistory.getCode())!=null){
			Result result = new Result();
			result.setResultCode("deviceCommandHistory.exists");
			return result;
		}
		dao.add(deviceCommandHistory);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteDeviceCommandHistory(int id){
		DeviceCommandHistory deviceCommandHistory = dao.get(id);
		dao.delete(deviceCommandHistory);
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
}
