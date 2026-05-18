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
import com.proiot.product.dao.ProductPlanRouterDao;
import com.proiot.product.domain.ProductPlanRouter;
import com.proiot.product.service.ProductPlanRouterService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class ProductPlanRouterServiceImpl implements ProductPlanRouterService{
	@Autowired
	private ProductPlanRouterDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public ProductPlanRouter  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public ProductPlanRouter getById(int id){
		return dao.get(id);
	}

		
	public Result updateProductPlanRouter(ProductPlanRouter productPlanRouter){
		dao.update(productPlanRouter);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addProductPlanRouter(ProductPlanRouter productPlanRouter){
		if(dao.getByPropertyEq("code",productPlanRouter.getCode())!=null){
			Result result = new Result();
			result.setResultCode("productPlanRouter.exists");
			return result;
		}
		dao.add(productPlanRouter);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteProductPlanRouter(int id){
		ProductPlanRouter productPlanRouter = dao.get(id);
		dao.delete(productPlanRouter);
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
	
	public Result validateUpdate(ProductPlanRouter productPlanRouter) {
		ProductPlanRouter searchObj=dao.getByPropertyEq("code", productPlanRouter.getCode());
		if(searchObj!=null && searchObj.getId()!=productPlanRouter.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
}
