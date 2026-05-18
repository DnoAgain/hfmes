package com.proiot.qa.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.qa.dao.QaCategoryDao;
import com.proiot.qa.domain.QaCategory;
import com.proiot.qa.service.QaCategoryService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class QaCategoryServiceImpl implements QaCategoryService{
	@Autowired
	private QaCategoryDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public QaCategory  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public QaCategory getById(int id){
		return dao.get(id);
	}

		
	public Result updateQaCategory(QaCategory qaCategory){
		dao.update(qaCategory);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addQaCategory(QaCategory qaCategory){
		ArrayList<String> props=new ArrayList<String>();
		props.add("code");
		props.add("seq");
		ArrayList<Object> values=new ArrayList<Object>();
		values.add(qaCategory.getCode());
		values.add(qaCategory.getSeq());
		if(dao.getByPropertiesEq(props, values)!=null){
			System.out.println("add addQaCategory exists="+qaCategory.getCode()+","+qaCategory.getSeq());
			Result result = new Result();
			result.setResultCode("qaCategory.exists");
			return result;
		}
		dao.add(qaCategory);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteQaCategory(int id){
		QaCategory qaCategory = dao.get(id);
		dao.delete(qaCategory);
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
	
	public Result validateUpdate(QaCategory qaCategory) {
		QaCategory searchObj=dao.getByPropertyEq("code", qaCategory.getCode());
		if(searchObj!=null && searchObj.getId()!=qaCategory.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	
}
