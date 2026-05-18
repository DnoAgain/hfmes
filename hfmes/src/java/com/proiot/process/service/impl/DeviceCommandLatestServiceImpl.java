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
import com.proiot.process.dao.DeviceCommandLatestDao;
import com.proiot.process.domain.DeviceCommandLatest;
import com.proiot.process.service.DeviceCommandLatestService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class DeviceCommandLatestServiceImpl implements DeviceCommandLatestService{
	@Autowired
	private DeviceCommandLatestDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public DeviceCommandLatest  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public DeviceCommandLatest getById(int id){
		return dao.get(id);
	}

		
	public Result updateDeviceCommandLatest(DeviceCommandLatest deviceCommandLatest){
		dao.update(deviceCommandLatest);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addDeviceCommandLatest(DeviceCommandLatest deviceCommandLatest){
		if(dao.getByPropertyEq("code",deviceCommandLatest.getCode())!=null){
			Result result = new Result();
			result.setResultCode("deviceCommandLatest.exists");
			return result;
		}
		dao.add(deviceCommandLatest);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteDeviceCommandLatest(int id){
		DeviceCommandLatest deviceCommandLatest = dao.get(id);
		dao.delete(deviceCommandLatest);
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
