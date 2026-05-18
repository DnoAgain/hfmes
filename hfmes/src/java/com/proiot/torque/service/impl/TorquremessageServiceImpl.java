package com.proiot.torque.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.torque.dao.TorquremessageDao;
import com.proiot.torque.domain.Torquremessage;
import com.proiot.torque.service.TorquremessageService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class TorquremessageServiceImpl implements TorquremessageService{
	@Autowired
	private TorquremessageDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public Torquremessage  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public Torquremessage getById(int id){
		return dao.get(id);
	}

		
	public Result updateTorquremessage(Torquremessage torquremessage){
		dao.update(torquremessage);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addTorquremessage(Torquremessage torquremessage){
		if(dao.getByPropertyEq("code",torquremessage.getCode())!=null){
			Result result = new Result();
			result.setResultCode("torquremessage.exists");
			return result;
		}
		dao.add(torquremessage);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteTorquremessage(int id){
		Torquremessage torquremessage = dao.get(id);
		dao.delete(torquremessage);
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
	
	public Result validateUpdate(Torquremessage torquremessage) {
		Torquremessage searchObj=dao.getByPropertyEq("code", torquremessage.getCode());
		if(searchObj!=null && searchObj.getId()!=torquremessage.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
}
