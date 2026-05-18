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
import com.proiot.plc.dao.PlctaskDao;
import com.proiot.plc.domain.Plctask;
import com.proiot.plc.service.PlctaskService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class PlctaskServiceImpl implements PlctaskService{
	@Autowired
	private PlctaskDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public Plctask  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public Plctask getById(int id){
		return dao.get(id);
	}

		
	public Result updatePlctask(Plctask plctask){
		dao.update(plctask);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addPlctask(Plctask plctask){
		/*if(dao.getByPropertyEq("code",plctask.getCode())!=null){
			Result result = new Result();
			result.setResultCode("plctask.exists");
			return result;
		}*/
		dao.add(plctask);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deletePlctask(int id){
		Plctask plctask = dao.get(id);
		dao.delete(plctask);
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
	
	public Result validateUpdate(Plctask plctask) {
		Plctask searchObj=dao.getByPropertyEq("code", plctask.getCode());
		if(searchObj!=null && searchObj.getId()!=plctask.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public PaginationSupport searchCombindToPage(String bytePosStr, int startIndex, int rowsPerPage,
			String orderProperty, String orderAsc) {
		PaginationSupport page= dao.searchCombindToPage(bytePosStr,startIndex, rowsPerPage, orderProperty, orderAsc);
		 return page;
	}
}
