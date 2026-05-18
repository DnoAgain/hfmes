package com.proiot.security.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.security.dao.LubricationStepsDao;
import com.proiot.security.domain.LubricationSteps;
import com.proiot.security.service.LubricationStepsService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class LubricationStepsServiceImpl implements LubricationStepsService{
	@Autowired
	private LubricationStepsDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public LubricationSteps  findByCode(String code) {
		return dao.findByCode(code);
	}
	
	
	public LubricationSteps getById(int id){
		return dao.get(id);
	}

		
	public Result updateLubricationSteps(LubricationSteps lubricationSteps){
		dao.update(lubricationSteps);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addLubricationSteps(LubricationSteps lubricationSteps){
		if(dao.getByPropertyEq("code",lubricationSteps.getCode())!=null){
			Result result = new Result();
			result.setResultCode("lubricationSteps.exists");
			return result;
		}
		dao.add(lubricationSteps);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteLubricationSteps(int id){
		LubricationSteps lubricationSteps = dao.get(id);
		dao.delete(lubricationSteps);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public PaginationSupport findLikeCombindToPage(String code, String nameCn, String nameEn, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage(code,nameCn, nameEn,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public PaginationSupport findLikeCombindToPage2(String code,String specCode, String nameCn, String nameEn, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage2(code,specCode,nameCn, nameEn,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public List findAllData(String code, String nameCn, String nameEn, String orderProperty, String orderDirect) {
		 List list= dao.findAllDataList(code,nameCn,nameEn, orderProperty, orderDirect);
		 return list;
	}
	public List findAllData2(String code, String orderProperty, String orderDirect) {
		 List list= dao.findAllDataList2(code,orderProperty, orderDirect);
		 return list;
	}
}
