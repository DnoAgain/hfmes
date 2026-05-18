package com.proiot.demo.service.impl;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.qc.domain.MonthQcdata;
import com.proiot.demo.controller.QcMonth;
import com.proiot.demo.dao.MonthDataDao;
import com.proiot.demo.domain.MonthData;
import com.proiot.demo.service.MonthDataService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class MonthDataServiceImpl implements MonthDataService{
	@Autowired
	private MonthDataDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public MonthData  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public MonthData getById(int id){
		return dao.get(id);
	}

		
	public Result updateMonthData(MonthData monthData){
		dao.update(monthData);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addMonthData(MonthData monthData){
		if(dao.getByPropertyEq("code",monthData.getCode())!=null){
			Result result = new Result();
			result.setResultCode("monthData.exists");
			return result;
		}
		dao.add(monthData);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteMonthData(int id){
		MonthData monthData = dao.get(id);
		dao.delete(monthData);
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
	
	public Result validateUpdate(MonthData monthData) {
		MonthData searchObj=dao.getByPropertyEq("code", monthData.getCode());
		if(searchObj!=null && searchObj.getId()!=monthData.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public List<MonthData> getMonthCurrentYear() {
		Calendar cal=Calendar.getInstance();
		int yyyy=cal.get(Calendar.YEAR);
		
		int m=cal.get(Calendar.MONTH);
		m=m+1;
		
		ArrayList<MonthData> list=new ArrayList<MonthData>();
		for(int i=1;i<=12;i++) {
			String s=yyyy+"-";
			
			if(i<10) {
				s=s+"0"+i;
			}else {
				s=s+i;
			}
			System.out.println("to get month data ="+s);
			MonthData data= dao.findByCode(s);
			if(data==null) {
				data=new MonthData();
				data.setCode(s);
				data.setPlanQty(0);
				data.setCompleteQty(0);
			}
			
			list.add(data);
		}
		
		return  list;
		
		
	}

	

	
}
