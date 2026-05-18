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
import com.proiot.product.dao.ProductPlanBreakerDao;
import com.proiot.product.domain.ProductPlanBreaker;
import com.proiot.product.service.ProductPlanBreakerService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class ProductPlanBreakerServiceImpl implements ProductPlanBreakerService{
	@Autowired
	private ProductPlanBreakerDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public ProductPlanBreaker  findByCode(String code) {
		return dao.findByCode(code);
	}
	
	public List<ProductPlanBreaker>  findListBySwitchgearCode(String code) {
		return dao.findListBySwichgearCode(code);
	}
	
	public List<ProductPlanBreaker>  findListByWbs(String wbs) {
		return dao.findListByWbs(wbs);
	}

	
	
	public ProductPlanBreaker getById(int id){
		return dao.get(id);
	}

		
	public Result updateProductPlanBreaker(ProductPlanBreaker productPlanBreaker){
		dao.update(productPlanBreaker);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addProductPlanBreaker(ProductPlanBreaker productPlanBreaker){
		if(dao.getByPropertyEq("code",productPlanBreaker.getCode())!=null){
			Result result = new Result();
			result.setResultCode("productPlanBreaker.exists");
			return result;
		}
		dao.add(productPlanBreaker);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteProductPlanBreaker(int id){
		ProductPlanBreaker productPlanBreaker = dao.get(id);
		dao.delete(productPlanBreaker);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public PaginationSupport findLikeCombindToPage(String code,String nameCn, String nameEn, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage(code, nameCn, nameEn,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public List findAllData(String code, String nameCn, String nameEn, String orderProperty, String orderDirect) {
		 List list= dao.findAllDataList(code,nameCn,nameEn, orderProperty, orderDirect);
		 return list;
	}
	
	public Result validateUpdate(ProductPlanBreaker productPlanBreaker) {
		ProductPlanBreaker searchObj=dao.getByPropertyEq("code", productPlanBreaker.getCode());
		if(searchObj!=null && searchObj.getId()!=productPlanBreaker.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public List<ProductPlanBreaker> getByparentCode(String switchNo) {
		String sql="select * from product_plan_breaker where code like '"+switchNo+"V%'";
		return dao.ExecuteLocalQuery(sql, ProductPlanBreaker.class);
	}

	public ProductPlanBreaker findBySN(String sfc) {
		return dao.getBySN(sfc);
	}
	
	public PaginationSupport findBreakerPage(String code, String serialCode,String wbs, String status, String startDate, String endDate, int startIndex, int rowsPerPage,
			String orderProperty, String orderDirect) {
		PaginationSupport page= dao.findBreakerPage(code,serialCode,wbs, status,startDate,endDate,startIndex, rowsPerPage, orderProperty, orderDirect);
		 return page;
	}
}
