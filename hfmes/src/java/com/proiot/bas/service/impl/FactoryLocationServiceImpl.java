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
import com.proiot.bas.dao.FactoryLocationDao;
import com.proiot.bas.domain.FactoryLocation;
import com.proiot.bas.service.FactoryLocationService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class FactoryLocationServiceImpl implements FactoryLocationService{
	@Autowired
	private FactoryLocationDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public FactoryLocation  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public FactoryLocation getById(int id){
		return dao.get(id);
	}

		
	public Result updateFactoryLocation(FactoryLocation factoryLocation){
		dao.update(factoryLocation);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addFactoryLocation(FactoryLocation factoryLocation){
		if(dao.getByPropertyEq("code",factoryLocation.getCode())!=null){
			Result result = new Result();
			result.setResultCode("factoryLocation.exists");
			return result;
		}
		dao.add(factoryLocation);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteFactoryLocation(int id){
		FactoryLocation factoryLocation = dao.get(id);
		dao.delete(factoryLocation);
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
