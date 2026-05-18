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
import com.proiot.bas.dao.AlarmCodeDao;
import com.proiot.bas.domain.AlarmCode;
import com.proiot.bas.service.AlarmCodeService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class AlarmCodeServiceImpl implements AlarmCodeService{
	@Autowired
	private AlarmCodeDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public AlarmCode  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public AlarmCode getById(int id){
		return dao.get(id);
	}

		
	public Result updateAlarmCode(AlarmCode alarmCode){
		dao.update(alarmCode);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addAlarmCode(AlarmCode alarmCode){
		if(dao.getByPropertyEq("code",alarmCode.getCode())!=null){
			Result result = new Result();
			result.setResultCode("alarmCode.exists");
			return result;
		}
		dao.add(alarmCode);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteAlarmCode(int id){
		AlarmCode alarmCode = dao.get(id);
		dao.delete(alarmCode);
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
	
	public Result validateUpdate(AlarmCode alarmCode) {
		AlarmCode searchObj=dao.getByPropertyEq("code", alarmCode.getCode());
		if(searchObj!=null && searchObj.getId()!=alarmCode.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
}
