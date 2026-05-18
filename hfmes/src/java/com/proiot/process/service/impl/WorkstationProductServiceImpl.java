package com.proiot.process.service.impl;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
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
import com.proiot.process.dao.WorkstationProductDao;
import com.proiot.process.domain.WorkstationMonitor;
import com.proiot.process.domain.WorkstationProduct;
import com.proiot.process.service.WorkstationProductService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class WorkstationProductServiceImpl implements WorkstationProductService{
	@Autowired
	private WorkstationProductDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public WorkstationProduct  findByCode(String code) {
		return dao.findByCode(code);
	}
	public WorkstationProduct  findByWorkstaioncode(String workstationCode) {
		return dao.findByWorkstationcode(workstationCode);
	}

	
	
	public WorkstationProduct getById(int id){
		return dao.get(id);
	}

		
	public Result updateWorkstationProduct(WorkstationProduct workstationProduct){
		dao.update(workstationProduct);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addWorkstationProduct(WorkstationProduct workstationProduct){
		/****每个工作站，只有一个产品，一条记录。总记录数为工作站总数****/
		System.out.println("workstationProduct.getCode()="+workstationProduct.getCode());
	    /***该序列号产品已经存在workstation——product表，一个产品同时对应多工位，错误*****/
		 if(dao.getByPropertyEq("code",workstationProduct.getCode())!=null){
	           Result result = new Result();
	           result.setResultCode("serioCode.sameTimeExists");
	           return result;
	       }
		 /*****一个工作站，只有一条记录，不可能多条记录*****/
		 if(dao.getByPropertyEq("workstation.code",workstationProduct.getWorkstationCode())!=null){
	           Result result = new Result();
	           result.setResultCode("serioCode.sameTimeExists");
	           return result;
	       }
		
		DetachedCriteria dc = DetachedCriteria.forClass(WorkstationProduct.class);
		
		dc.add(Restrictions.eq("factoryCode", workstationProduct.getFactoryCode()));
		
		dc.add(Restrictions.eq("productlineCode", workstationProduct.getProductlineCode()));
		
		dc.add(Restrictions.eq("workstation.code", workstationProduct.getWorkstationCode()));
		
		if(dao.findByCriteria(dc).size()>0){
			Result result = new Result();
			result.setResultCode("workstationProduct.exists");
			return result;
		}

		dao.add(workstationProduct);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteWorkstationProduct(int id){
		WorkstationProduct workstationProduct = dao.get(id);
		dao.delete(workstationProduct);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public PaginationSupport findLikeCombindToPage(String code, String nameCn, String nameEn,String factoryCode, String productlineCode, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage(code,nameCn, nameEn,factoryCode,productlineCode,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public PaginationSupport findLikeCombindToPage(String code, String nameCn, String nameEn, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage(code,nameCn, nameEn,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public List findAllData(String code, String nameCn, String nameEn, String orderProperty, String orderDirect) {
		 List list= dao.findAllDataList(code,nameCn,nameEn, orderProperty, orderDirect);
		 return list;
	}

	public List<WorkstationProduct> findAllProducttimerecord() {
		List list=dao.findAllProducttimerecord();
		return list;
	}
	public List<WorkstationMonitor> getWorkstationMonitor(){
		List list= dao.getWorkstationMonitor();
		return list;
	}
	public List searchWorkstationProduct(String code,String workstationcode){
		List list=dao.searchWorkstationProduct(code,workstationcode);
		return list;
	}

	public void clearProduct(String serialCode) {
		dao.clearProduct(serialCode);
		
	}
}
