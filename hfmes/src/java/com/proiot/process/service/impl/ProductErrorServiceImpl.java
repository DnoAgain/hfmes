package com.proiot.process.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.process.dao.ProductErrorDao;
import com.proiot.process.domain.ProductError;
import com.proiot.process.service.ProductErrorService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class ProductErrorServiceImpl implements ProductErrorService{
	@Autowired
	private ProductErrorDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public ProductError  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public ProductError getById(int id){
		return dao.get(id);
	}

		
	public Result updateProductError(ProductError productError){
		dao.update(productError);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addProductError(ProductError productError){
		if(dao.getByPropertyEq("code",productError.getCode())!=null){
			Result result = new Result();
			result.setResultCode("productError.exists");
			return result;
		}
		dao.add(productError);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteProductError(int id){
		ProductError productError = dao.get(id);
		dao.delete(productError);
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
	
	public Result validateUpdate(ProductError productError) {
		ProductError searchObj=dao.getByPropertyEq("code", productError.getCode());
		if(searchObj!=null && searchObj.getId()!=productError.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
}
