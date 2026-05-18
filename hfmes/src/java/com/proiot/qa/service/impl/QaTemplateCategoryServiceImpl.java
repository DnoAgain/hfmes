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
import com.proiot.qa.dao.QaTemplateCategoryDao;
import com.proiot.qa.domain.QaTemplateCategory;
import com.proiot.qa.service.QaTemplateCategoryService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class QaTemplateCategoryServiceImpl implements QaTemplateCategoryService{
	@Autowired
	private QaTemplateCategoryDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public QaTemplateCategory  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public QaTemplateCategory getById(int id){
		return dao.get(id);
	}

		
	public Result updateQaTemplateCategory(QaTemplateCategory qaTemplateCategory){
		dao.update(qaTemplateCategory);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addQaTemplateCategory(QaTemplateCategory qaTemplateCategory){
		/*if(dao.getByPropertyEq("code",qaTemplateCategory.getCode())!=null){
			Result result = new Result();
			result.setResultCode("qaTemplateCategory.exists");
			return result;
		}*/
		dao.add(qaTemplateCategory);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteQaTemplateCategory(int id){
		QaTemplateCategory qaTemplateCategory = dao.get(id);
		dao.delete(qaTemplateCategory);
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
	
	public List getListByTemplateCode(String code) {
		 List list= dao.getListByTemplateCode(code);
		 return list;
	}
	
	
	
	public Result validateUpdate(QaTemplateCategory qaTemplateCategory) {
		ArrayList<String> propertyNames=new ArrayList<String>();
		propertyNames.add("code");
		propertyNames.add("seq");
		ArrayList<Object> values=new ArrayList<Object>();
		values.add(qaTemplateCategory.getCode());
		values.add(qaTemplateCategory.getSeq());
		QaTemplateCategory searchObj=dao.getByPropertiesEq(propertyNames, values);
		//QaTemplateCategory searchObj=dao.getByPropertyEq("code", qaTemplateCategory.getCode());
		if(searchObj!=null && searchObj.getId()!=qaTemplateCategory.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
}
