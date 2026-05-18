package com.proiot.qa.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.qa.dao.YidunMapDao;
import com.proiot.qa.domain.YidunMap;
import com.proiot.qa.service.YidunMapService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class YidunMapServiceImpl implements YidunMapService{
	@Autowired
	private YidunMapDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public YidunMap  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public YidunMap getById(int id){
		return dao.get(id);
	}

		
	public Result updateYidunMap(YidunMap yidunMap){
		dao.update(yidunMap);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addYidunMap(YidunMap yidunMap){
		if(dao.getByPropertyEq("code",yidunMap.getCode())!=null){
			Result result = new Result();
			result.setResultCode("yidunMap.exists");
			return result;
		}
		dao.add(yidunMap);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteYidunMap(int id){
		YidunMap yidunMap = dao.get(id);
		dao.delete(yidunMap);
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
	
	public Result validateUpdate(YidunMap yidunMap) {
		YidunMap searchObj=dao.getByPropertyEq("code", yidunMap.getCode());
		if(searchObj!=null && searchObj.getId()!=yidunMap.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
}
