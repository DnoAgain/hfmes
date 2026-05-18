package com.proiot.qc.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.qc.dao.QcCategoryDao;
import com.proiot.qc.domain.QcCategory;
import com.proiot.qc.service.QcCategoryService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class QcCategoryServiceImpl implements QcCategoryService{
	@Autowired
	private QcCategoryDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public QcCategory  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public QcCategory getById(int id){
		return dao.get(id);
	}

		
	public Result updateQcCategory(QcCategory qcCategory){
		dao.update(qcCategory);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addQcCategory(QcCategory qcCategory){
		if(dao.getByPropertyEq("code",qcCategory.getCode())!=null){
			Result result = new Result();
			result.setResultCode("qcCategory.exists");
			return result;
		}
		dao.add(qcCategory);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteQcCategory(int id){
		QcCategory qcCategory = dao.get(id);
		dao.delete(qcCategory);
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
	
	public Result validateUpdate(QcCategory qcCategory) {
		QcCategory searchObj=dao.getByPropertyEq("code", qcCategory.getCode());
		if(searchObj!=null && searchObj.getId()!=qcCategory.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public List getList() {
		return dao.getList();
		
	}

	public PaginationSupport findLikeCombindToPage(String code, String product, int startIndex, int rowsPerPage,
			String orderProperty, String orderDirect) {
		PaginationSupport page= dao.findLikeCombindToPage(code,product,startIndex, rowsPerPage, orderProperty, orderDirect);
		 return page;
	}
}
