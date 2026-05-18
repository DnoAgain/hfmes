package com.proiot.exchange.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.exchange.dao.MesProductStartDao;
import com.proiot.exchange.domain.MesProductStart;
import com.proiot.exchange.service.MesProductStartService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class MesProductStartServiceImpl implements MesProductStartService{
	@Autowired
	private MesProductStartDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public MesProductStart  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public MesProductStart getById(int id){
		return dao.get(id);
	}

		
	public Result updateMesProductStart(MesProductStart mesProductStart){
		dao.update(mesProductStart);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addMesProductStart(MesProductStart mesProductStart){
		if(dao.getByPropertyEq("code",mesProductStart.getCode())!=null){
			Result result = new Result();
			result.setResultCode("mesProductStart.exists");
			return result;
		}
		dao.add(mesProductStart);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteMesProductStart(int id){
		MesProductStart mesProductStart = dao.get(id);
		dao.delete(mesProductStart);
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
	
	public Result validateUpdate(MesProductStart mesProductStart) {
		MesProductStart searchObj=dao.getByPropertyEq("code", mesProductStart.getCode());
		if(searchObj!=null && searchObj.getId()!=mesProductStart.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
}
