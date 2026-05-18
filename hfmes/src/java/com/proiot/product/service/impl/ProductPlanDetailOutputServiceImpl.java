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
import com.proiot.product.dao.ProductPlanDetailOutputDao;
import com.proiot.product.domain.ProductPlanDetailOutput;
import com.proiot.product.service.ProductPlanDetailOutputService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class ProductPlanDetailOutputServiceImpl implements ProductPlanDetailOutputService{
	@Autowired
	private ProductPlanDetailOutputDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public ProductPlanDetailOutput  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public ProductPlanDetailOutput getById(int id){
		return dao.get(id);
	}
	
	
	public ProductPlanDetailOutput getBySerialCode(String serialCode){
		return dao.getByPropertyEq("code", serialCode);
	}
	
	public ProductPlanDetailOutput findByCodeAndWorkStation(String serialCode, String workstationCode){
		return dao.findByCodeAndWorkStation(serialCode,workstationCode);
	}

		
	public Result updateProductPlanDetailOutput(ProductPlanDetailOutput productPlanDetailOutput){
		dao.update(productPlanDetailOutput);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addProductPlanDetailOutput(ProductPlanDetailOutput productPlanDetailOutput){
		dao.add(productPlanDetailOutput);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteProductPlanDetailOutput(int id){
		ProductPlanDetailOutput productPlanDetailOutput = dao.get(id);
		dao.delete(productPlanDetailOutput);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public PaginationSupport findLikeCombindToPage(String code, String nameCn, String nameEn, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage(code,nameCn, nameEn,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	
	public PaginationSupport findLikeCombindToPageByLocalSQL(String code, String plancode, String ordercode,String offline, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPageByLocalSQL(code,plancode, ordercode,offline,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	
	public PaginationSupport getDayProductByLocalSQL(String productDate, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.getDayProductByLocalSQL(productDate,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	
	public List getDayProductListByLocalSQL(String productDate, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 List list= dao.getDayProductListByLocalSQL(productDate,startIndex, pageSize, orderProperty, orderDirect);
		 return list;
	}
	
	public PaginationSupport findLikeCombindToPage3(String code, String nameCn, String nameEn,String detailId, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage3(code,nameCn, nameEn,detailId,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public PaginationSupport findLikeCombindToPage4(String code, String nameCn, String nameEn,String detailId, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage4(code,nameCn, nameEn,detailId,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public PaginationSupport findLikeCombindToPage5(String code, String nameCn, String nameEn,String detailId, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage5(code,nameCn, nameEn,detailId,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public List findAllData(String code, String nameCn, String nameEn, String orderProperty, String orderDirect) {
		 List list= dao.findAllDataList(code,nameCn,nameEn, orderProperty, orderDirect);
		 return list;
	}
	
	public List findAllDataByPlandetailid(String plandetailid) {
		 List list= dao.findAllDataByPlandetailid(plandetailid);
		 return list;
	}

	public int getWorkingQty() {
		return dao.getWorkingQty();
	}

	public int getTodayCompletedQty() {
		return dao.getTodayCompletedQty();
	}

	public Result deleteBySerialCode(String serialCode) {
		
		
		ProductPlanDetailOutput productPlanDetailOutput = dao.findByCode(serialCode);
		if(productPlanDetailOutput!=null)
		dao.delete(productPlanDetailOutput);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}

	public void updatePlatformCode(String serialCode, String platformCode) {
		ProductPlanDetailOutput productPlanDetailOutput = dao.findByCode(serialCode);
		if(productPlanDetailOutput!=null){
			productPlanDetailOutput.setPlatformCode(Integer.valueOf(platformCode));
		}
		
	}

	public int getCountByPlanDetaiId(Integer planDetailId) {
		return dao.getCountByPlanDetaiId(planDetailId);
	}
}
