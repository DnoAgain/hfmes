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
import com.proiot.qc.dao.ProductQcRemarkDao;
import com.proiot.qc.domain.ProductQcRemark;
import com.proiot.qc.service.ProductQcRemarkService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class ProductQcRemarkServiceImpl implements ProductQcRemarkService{
	@Autowired
	private ProductQcRemarkDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public ProductQcRemark  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public ProductQcRemark getById(int id){
		return dao.get(id);
	}

		
	public Result updateProductQcRemark(ProductQcRemark productQcRemark){
		dao.update(productQcRemark);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addProductQcRemark(ProductQcRemark productQcRemark){
		if(dao.getByPropertyEq("code",productQcRemark.getCode())!=null){
			Result result = new Result();
			result.setResultCode("productQcRemark.exists");
			return result;
		}
		dao.add(productQcRemark);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteProductQcRemark(int id){
		ProductQcRemark productQcRemark = dao.get(id);
		dao.delete(productQcRemark);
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
	
	public Result validateUpdate(ProductQcRemark productQcRemark) {
		ProductQcRemark searchObj=dao.getByPropertyEq("code", productQcRemark.getCode());
		if(searchObj!=null && searchObj.getId()!=productQcRemark.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public ProductQcRemark getByProductPlanCabinetId(int productPlanCabinetId) {
		return dao.getByProductPlanCabinetId(productPlanCabinetId);
	}

	public void deleteByProductPlanCabinetId(int productId) {
		String  sql="delete from product_qc_remark where product_plan_cabinet_id="+productId;
		dao.executeLocalSQL(sql);
		
	}
}
