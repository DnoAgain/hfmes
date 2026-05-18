package com.proiot.switchgear.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.switchgear.dao.TemhumdateDao;
import com.proiot.switchgear.domain.ProductBominstall;
import com.proiot.switchgear.domain.Temhumdate;
import com.proiot.switchgear.service.TemhumdateService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class TemhumdateServiceImpl implements TemhumdateService{
	@Autowired
	private TemhumdateDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public Temhumdate  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public Temhumdate getById(int id){
		return dao.get(id);
	}

		
	public Result updateTemhumdate(Temhumdate temhumdate){
		dao.update(temhumdate);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addTemhumdate(Temhumdate temhumdate){
		if(dao.getByPropertyEq("code",temhumdate.getCode())!=null){
			Result result = new Result();
			result.setResultCode("temhumdate.exists");
			return result;
		}
		dao.add(temhumdate);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteTemhumdate(int id){
		Temhumdate temhumdate = dao.get(id);
		dao.delete(temhumdate);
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
	
	public Temhumdate getlastesthtdata() {
		String sqlString="select * from temhumdate order by id desc limit 1 ";
		List<Temhumdate> list= dao.ExecuteLocalQuery(sqlString, Temhumdate.class);
		if(list.size()>0) {
			return list.get(0);
		}else {
			return null;
		}
	}
	
	public Result validateUpdate(Temhumdate temhumdate) {
		Temhumdate searchObj=dao.getByPropertyEq("code", temhumdate.getCode());
		if(searchObj!=null && searchObj.getId()!=temhumdate.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
}
