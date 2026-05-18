package com.proiot.plc.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.plc.dao.PlcAskplatformDao;
import com.proiot.plc.domain.PlcAskplatform;
import com.proiot.plc.service.PlcAskplatformService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class PlcAskplatformServiceImpl implements PlcAskplatformService{
	@Autowired
	private PlcAskplatformDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public PlcAskplatform  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public PlcAskplatform getById(int id){
		return dao.get(id);
	}

		
	public Result updatePlcAskplatform(PlcAskplatform plcAskplatform){
		dao.update(plcAskplatform);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addPlcAskplatform(PlcAskplatform plcAskplatform){
		
		dao.add(plcAskplatform);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deletePlcAskplatform(int id){
		PlcAskplatform plcAskplatform = dao.get(id);
		dao.delete(plcAskplatform);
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
	
	public Result validateUpdate(PlcAskplatform plcAskplatform) {
		
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public PlcAskplatform getPlcAskplatformByMac(int askMacaddr) {
		return dao.getPlcAskplatformByMac(askMacaddr);
	}

	public PaginationSupport findLikeCombindToPage2(String askMacaddr, String platformType, String status,
			int startIndex, int rowsPerPage, String orderProperty, String orderAsc) {
		 PaginationSupport page= dao.findLikeCombindToPage2(askMacaddr,platformType, status,startIndex, rowsPerPage, orderProperty, orderAsc);
		 return page;
	}
}
