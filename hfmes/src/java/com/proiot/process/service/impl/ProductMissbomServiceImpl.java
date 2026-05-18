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
import com.proiot.process.dao.ProductMissbomDao;
import com.proiot.process.domain.ProductMissbom;
import com.proiot.process.service.ProductMissbomService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class ProductMissbomServiceImpl implements ProductMissbomService{
	@Autowired
	private ProductMissbomDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public ProductMissbom  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public ProductMissbom getById(int id){
		return dao.get(id);
	}

		
	public Result updateProductMissbom(ProductMissbom productMissbom){
		dao.update(productMissbom);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addProductMissbom(ProductMissbom productMissbom){
		if(dao.getByPropertyEq("code",productMissbom.getCode())!=null){
			Result result = new Result();
			result.setResultCode("productMissbom.exists");
			return result;
		}
		dao.add(productMissbom);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteProductMissbom(int id){
		ProductMissbom productMissbom = dao.get(id);
		dao.delete(productMissbom);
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
	
	public Result validateUpdate(ProductMissbom productMissbom) {
		ProductMissbom searchObj=dao.getByPropertyEq("code", productMissbom.getCode());
		if(searchObj!=null && searchObj.getId()!=productMissbom.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
}
