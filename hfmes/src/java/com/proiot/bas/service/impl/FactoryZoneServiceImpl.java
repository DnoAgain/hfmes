package com.proiot.bas.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.bas.dao.FactoryZoneDao;
import com.proiot.bas.domain.FactoryZone;
import com.proiot.bas.service.FactoryZoneService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class FactoryZoneServiceImpl implements FactoryZoneService{
	@Autowired
	private FactoryZoneDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public FactoryZone  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public FactoryZone getById(int id){
		return dao.get(id);
	}

		
	public Result updateFactoryZone(FactoryZone factoryZone){
		dao.update(factoryZone);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addFactoryZone(FactoryZone factoryZone){
		if(dao.getByPropertyEq("code",factoryZone.getCode())!=null){
			Result result = new Result();
			result.setResultCode("factoryZone.exists");
			return result;
		}
		dao.add(factoryZone);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteFactoryZone(int id){
		FactoryZone factoryZone = dao.get(id);
		dao.delete(factoryZone);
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
