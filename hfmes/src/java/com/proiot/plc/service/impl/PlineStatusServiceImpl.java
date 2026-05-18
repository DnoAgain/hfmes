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
import com.proiot.plc.dao.PlineStatusDao;
import com.proiot.plc.domain.PlineStatus;
import com.proiot.plc.service.PlineStatusService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class PlineStatusServiceImpl implements PlineStatusService{
	@Autowired
	private PlineStatusDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public PlineStatus  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public PlineStatus getById(int id){
		return dao.get(id);
	}

		
	public Result updatePlineStatus(PlineStatus plineStatus){
		dao.update(plineStatus);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addPlineStatus(PlineStatus plineStatus){
		if(dao.getByPropertyEq("code",plineStatus.getCode())!=null){
			Result result = new Result();
			result.setResultCode("plineStatus.exists");
			return result;
		}
		dao.add(plineStatus);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deletePlineStatus(int id){
		PlineStatus plineStatus = dao.get(id);
		dao.delete(plineStatus);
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
	
	public Result validateUpdate(PlineStatus plineStatus) {
		PlineStatus searchObj=dao.getByPropertyEq("code", plineStatus.getCode());
		if(searchObj!=null && searchObj.getId()!=plineStatus.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
}
