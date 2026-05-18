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
import com.proiot.process.dao.ProductPeriodStandardDao;
import com.proiot.process.domain.ProductPeriodStandard;
import com.proiot.process.service.ProductPeriodStandardService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class ProductPeriodStandardServiceImpl implements ProductPeriodStandardService{
	@Autowired
	private ProductPeriodStandardDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public ProductPeriodStandard  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public ProductPeriodStandard getById(int id){
		return dao.get(id);
	}

		
	public Result updateProductPeriodStandard(ProductPeriodStandard productPeriodStandard){
		dao.update(productPeriodStandard);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addProductPeriodStandard(ProductPeriodStandard productPeriodStandard){
		if(dao.getByPropertyEq("code",productPeriodStandard.getCode())!=null){
			Result result = new Result();
			result.setResultCode("productPeriodStandard.exists");
			return result;
		}
		dao.add(productPeriodStandard);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteProductPeriodStandard(int id){
		ProductPeriodStandard productPeriodStandard = dao.get(id);
		dao.delete(productPeriodStandard);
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
	
	public Result validateUpdate(ProductPeriodStandard productPeriodStandard) {
		ProductPeriodStandard searchObj=dao.getByPropertyEq("code", productPeriodStandard.getCode());
		if(searchObj!=null && searchObj.getId()!=productPeriodStandard.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public List<ProductPeriodStandard> findbyproductcode(String wbs) {
		String sql="select * from product_period_standard where product_code = '"+wbs+"' order by code";
		return dao.ExecuteLocalQuery(sql, ProductPeriodStandard.class);
	}
	
}
