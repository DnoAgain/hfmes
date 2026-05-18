package com.proiot.switchgear.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.switchgear.dao.ProductBominstallDao;
import com.proiot.switchgear.domain.ProductBominstall;
import com.proiot.switchgear.service.ProductBominstallService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class ProductBominstallServiceImpl implements ProductBominstallService{
	@Autowired
	private ProductBominstallDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public ProductBominstall  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public ProductBominstall getById(int id){
		return dao.get(id);
	}

		
	public Result updateProductBominstall(ProductBominstall productBominstall){
		dao.update(productBominstall);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addProductBominstall(ProductBominstall productBominstall){
		if(dao.getByPropertyEq("code",productBominstall.getCode())!=null){
			Result result = new Result();
			result.setResultCode("productBominstall.exists");
			return result;
		}
		dao.add(productBominstall);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteProductBominstall(int id){
		ProductBominstall productBominstall = dao.get(id);
		dao.delete(productBominstall);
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
	
	

	
	public Result validateUpdate(ProductBominstall productBominstall) {
		ProductBominstall searchObj=dao.getByPropertyEq("code", productBominstall.getCode());
		if(searchObj!=null && searchObj.getId()!=productBominstall.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
}
