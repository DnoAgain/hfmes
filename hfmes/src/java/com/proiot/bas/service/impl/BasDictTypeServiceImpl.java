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
import com.proiot.bas.dao.BasDictTypeDao;
import com.proiot.bas.domain.BasDictType;
import com.proiot.bas.service.BasDictTypeService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class BasDictTypeServiceImpl implements BasDictTypeService{
	@Autowired
	private BasDictTypeDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public BasDictType  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public BasDictType getById(int id){
		return dao.get(id);
	}

		
	public Result updateBasDictType(BasDictType basDictType){
		dao.update(basDictType);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addBasDictType(BasDictType basDictType){
		if(dao.getByPropertyEq("code",basDictType.getCode())!=null){
			Result result = new Result();
			result.setResultCode("basDictType.exists");
			return result;
		}
		dao.add(basDictType);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteBasDictType(int id){
		BasDictType basDictType = dao.get(id);
		dao.deleteDataByTypeId(id);
		dao.delete(basDictType);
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
	
	public Result validateUpdate(BasDictType basDictType) {
		BasDictType searchObj=dao.getByPropertyEq("code", basDictType.getCode());
		if(searchObj!=null && searchObj.getId()!=basDictType.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
}
