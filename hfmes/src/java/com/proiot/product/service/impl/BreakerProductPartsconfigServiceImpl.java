package com.proiot.product.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.product.dao.BreakerProductPartsconfigDao;
import com.proiot.product.domain.BreakerProductPartsconfig;
import com.proiot.product.service.BreakerProductPartsconfigService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class BreakerProductPartsconfigServiceImpl implements BreakerProductPartsconfigService{
	@Autowired
	private BreakerProductPartsconfigDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public BreakerProductPartsconfig  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public BreakerProductPartsconfig getById(int id){
		return dao.get(id);
	}

		
	public Result updateBreakerProductPartsconfig(BreakerProductPartsconfig breakerProductPartsconfig){
		dao.update(breakerProductPartsconfig);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addBreakerProductPartsconfig(BreakerProductPartsconfig breakerProductPartsconfig){
		if(dao.getByPropertyEq("code",breakerProductPartsconfig.getCode())!=null){
			Result result = new Result();
			result.setResultCode("breakerProductPartsconfig.exists");
			return result;
		}
		dao.add(breakerProductPartsconfig);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteBreakerProductPartsconfig(int id){
		BreakerProductPartsconfig breakerProductPartsconfig = dao.get(id);
		dao.delete(breakerProductPartsconfig);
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
}
