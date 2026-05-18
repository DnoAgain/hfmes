package com.proiot.process.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.process.dao.AlarmHistoryDao;
import com.proiot.process.domain.AlarmHistory;
import com.proiot.process.service.AlarmHistoryService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class AlarmHistoryServiceImpl implements AlarmHistoryService{
	@Autowired
	private AlarmHistoryDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public AlarmHistory  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public AlarmHistory getById(int id){
		return dao.get(id);
	}

		
	public Result updateAlarmHistory(AlarmHistory alarmHistory){
		dao.update(alarmHistory);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addAlarmHistory(AlarmHistory alarmHistory){
		if(dao.getByPropertyEq("code",alarmHistory.getCode())!=null){
			Result result = new Result();
			result.setResultCode("alarmHistory.exists");
			return result;
		}
		dao.add(alarmHistory);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteAlarmHistory(int id){
		AlarmHistory alarmHistory = dao.get(id);
		dao.delete(alarmHistory);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public PaginationSupport findLikeCombindToPage(String code, String factoryCode, String productlineCode,String workstationCode, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage(code,factoryCode, productlineCode,workstationCode,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public List findAllData(String code, String nameCn, String nameEn, String orderProperty, String orderDirect) {
		 List list= dao.findAllDataList(code,nameCn,nameEn, orderProperty, orderDirect);
		 return list;
	}
}
