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
import com.proiot.exchange.dao.MesProductQcDao;
import com.proiot.exchange.domain.MesProductQc;
import com.proiot.exchange.service.MesProductQcService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class MesProductQcServiceImpl implements MesProductQcService{
	@Autowired
	private MesProductQcDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public MesProductQc  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public MesProductQc getById(int id){
		return dao.get(id);
	}

		
	public Result updateMesProductQc(MesProductQc mesProductQc){
		dao.update(mesProductQc);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addMesProductQc(MesProductQc mesProductQc){
		if(dao.getByPropertyEq("code",mesProductQc.getCode())!=null){
			Result result = new Result();
			result.setResultCode("mesProductQc.exists");
			return result;
		}
		dao.add(mesProductQc);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteMesProductQc(int id){
		MesProductQc mesProductQc = dao.get(id);
		dao.delete(mesProductQc);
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
	
	public Result validateUpdate(MesProductQc mesProductQc) {
		MesProductQc searchObj=dao.getByPropertyEq("code", mesProductQc.getCode());
		if(searchObj!=null && searchObj.getId()!=mesProductQc.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
}
