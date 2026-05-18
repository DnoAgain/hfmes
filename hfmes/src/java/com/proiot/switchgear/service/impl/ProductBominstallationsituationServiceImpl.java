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
import com.proiot.switchgear.dao.ProductBominstallationsituationDao;
import com.proiot.switchgear.domain.ProductBominstallationsituation;
import com.proiot.switchgear.service.ProductBominstallationsituationService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class ProductBominstallationsituationServiceImpl implements ProductBominstallationsituationService{
	@Autowired
	private ProductBominstallationsituationDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public ProductBominstallationsituation  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public ProductBominstallationsituation getById(int id){
		return dao.get(id);
	}

		
	public Result updateProductBominstallationsituation(ProductBominstallationsituation productBominstallationsituation){
		dao.update(productBominstallationsituation);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addProductBominstallationsituation(ProductBominstallationsituation productBominstallationsituation){
		if(dao.getByPropertyEq("code",productBominstallationsituation.getCode())!=null){
			Result result = new Result();
			result.setResultCode("productBominstallationsituation.exists");
			return result;
		}
		dao.add(productBominstallationsituation);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteProductBominstallationsituation(int id){
		ProductBominstallationsituation productBominstallationsituation = dao.get(id);
		dao.delete(productBominstallationsituation);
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
	
	public Result validateUpdate(ProductBominstallationsituation productBominstallationsituation) {
		ProductBominstallationsituation searchObj=dao.getByPropertyEq("code", productBominstallationsituation.getCode());
		if(searchObj!=null && searchObj.getId()!=productBominstallationsituation.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
}
