package com.proiot.qc.service.impl;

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
import com.proiot.qc.dao.MonthQcdataDao;
import com.proiot.qc.domain.MonthQcdata;
import com.proiot.qc.service.MonthQcdataService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class MonthQcdataServiceImpl implements MonthQcdataService{
	@Autowired
	private MonthQcdataDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public MonthQcdata  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public MonthQcdata getById(int id){
		return dao.get(id);
	}

		
	public Result updateMonthQcdata(MonthQcdata monthQcdata){
		dao.update(monthQcdata);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addMonthQcdata(MonthQcdata monthQcdata){
		if(dao.getByPropertyEq("code",monthQcdata.getCode())!=null){
			Result result = new Result();
			result.setResultCode("monthQcdata.exists");
			return result;
		}
		dao.add(monthQcdata);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteMonthQcdata(int id){
		MonthQcdata monthQcdata = dao.get(id);
		dao.delete(monthQcdata);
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
	
	public Result validateUpdate(MonthQcdata monthQcdata) {
		MonthQcdata searchObj=dao.getByPropertyEq("code", monthQcdata.getCode());
		if(searchObj!=null && searchObj.getId()!=monthQcdata.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public List<MonthQcdata> getQcCurrentYear() {
		
		Calendar cal=Calendar.getInstance();
		int yyyy=cal.get(Calendar.YEAR);
		
		int m=cal.get(Calendar.MONTH);
		m=m+1;
		
		ArrayList<MonthQcdata> list=new ArrayList<MonthQcdata>();
		for(int i=1;i<=12;i++) {
			String s=yyyy+"-";
			
			if(i<10) {
				s=s+"0"+i;
			}else {
				s=s+i;
			}
			System.out.println("to get month qc data ="+s);
			MonthQcdata data= dao.findByCode(s);
			if(data==null) {
				data=new MonthQcdata();
				data.setCode(s);
			}
			
			list.add(data);
		}
		
		return  list;
	}
}
