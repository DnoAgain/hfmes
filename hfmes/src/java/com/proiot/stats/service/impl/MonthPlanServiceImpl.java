package com.proiot.stats.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.process.domain.ProductWorkingParts;
import com.proiot.stats.dao.MonthPlanDao;
import com.proiot.stats.domain.MonthPlan;
import com.proiot.stats.service.MonthPlanService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class MonthPlanServiceImpl implements MonthPlanService{
	@Autowired
	private MonthPlanDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public MonthPlan  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public MonthPlan getById(int id){
		return dao.get(id);
	}

		
	public Result updateMonthPlan(MonthPlan monthPlan){
		dao.update(monthPlan);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addMonthPlan(MonthPlan monthPlan){
		if(monthPlan.getId()>0){
			Result result = new Result();
			result.setResultCode("monthPlan.exists");
			return result;
		}
		dao.add(monthPlan);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteMonthPlan(int id){
		MonthPlan monthPlan = dao.get(id);
		dao.delete(monthPlan);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public PaginationSupport findLikeCombindToPage(String fromYear, String fromMonth, String toYear, String toMonth, int startIndex, int pageSize,String orderProperty, String orderDirect,int accountDate) {
		 PaginationSupport page= dao.findLikeCombindToPage(fromYear,fromMonth, toYear,toMonth,startIndex, pageSize, orderProperty, orderDirect,accountDate);
		 return page;
	}
	public List findAllData(String fromYear, String fromMonth, String toYear,  String toMonth,String orderProperty, String orderDirect, int accountDate) {
		 List list= dao.findAllDataList(fromYear,fromMonth,toYear,  toMonth, orderProperty, orderDirect,accountDate);
		 return list;
	}
	
	public MonthPlan getCurrentMonthPlan(int accountDate){
		return dao.getCurrentMonthPlan(accountDate);
	}
	
	public Result validateUpdate(MonthPlan monthPlan) {
		
		DetachedCriteria criteria = DetachedCriteria.forClass(MonthPlan.class);
       	criteria.add(Restrictions.eq("year", monthPlan.getYear()));
       	criteria.add(Restrictions.eq("month", monthPlan.getMonth()));
       	List list= dao.findByCriteria(criteria);
       	
       	
       	MonthPlan searchObj=null;
       	if(list!=null && list.size()>0){
       		searchObj= (MonthPlan)(list.get(0));
       	}
		
		if(searchObj!=null && searchObj.getId()!=monthPlan.getId()){
			Result result = new Result();
			result.setResultCode("MonthPlanAlreadyAdd");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
}
