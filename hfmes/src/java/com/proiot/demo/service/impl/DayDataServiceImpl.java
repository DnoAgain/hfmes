package com.proiot.demo.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.demo.dao.DayDataDao;
import com.proiot.demo.domain.DayData;
import com.proiot.demo.service.DayDataService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class DayDataServiceImpl implements DayDataService{
	@Autowired
	private DayDataDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public DayData  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public DayData getById(int id){
		return dao.get(id);
	}

		
	public Result updateDayData(DayData dayData){
		dao.update(dayData);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addDayData(DayData dayData){
		if(dao.getByPropertyEq("code",dayData.getCode())!=null){
			Result result = new Result();
			result.setResultCode("dayData.exists");
			return result;
		}
		dao.add(dayData);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteDayData(int id){
		DayData dayData = dao.get(id);
		dao.delete(dayData);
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
	
	public Result validateUpdate(DayData dayData) {
		DayData searchObj=dao.getByPropertyEq("code", dayData.getCode());
		if(searchObj!=null && searchObj.getId()!=dayData.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	public void updateDayReport() {
		 //dao.executeLocalSQL("select update_report()");
		 dao.updateDayReport();
	}
}
