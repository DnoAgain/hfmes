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
import com.proiot.process.dao.ProductWorkingDao;
import com.proiot.process.domain.ProductWorking;
import com.proiot.process.service.ProductWorkingService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class ProductWorkingServiceImpl implements ProductWorkingService{
	@Autowired
	private ProductWorkingDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public ProductWorking  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public ProductWorking getById(int id){
		return dao.get(id);
	}

		
	public Result updateProductWorking(ProductWorking productWorking){
		dao.update(productWorking);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addProductWorking(ProductWorking productWorking){
		if(dao.getByPropertyEq("code",productWorking.getCode())!=null){
			Result result = new Result();
			result.setResultCode("productWorking.exists");
			return result;
		}
		dao.add(productWorking);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	public String checkcode(String code){
		System.out.println("ajaxCheckWorkstationProductcode code="+code);
		if(dao.getByPropertyEq("code",code)!=null){
			//code已存在
			System.out.println("ajaxCheckWorkstationProductcode return=1");
			return "1";
		}else{
			//code不存在
			System.out.println("ajaxCheckWorkstationProductcode return=0");
            return "0";
        }
	}
	
	
	
	
	public Result deleteProductWorking(int id){
		ProductWorking productWorking = dao.get(id);
		dao.delete(productWorking);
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
	
	/***得到明细 ，为组装**/
	public PaginationSupport findLikeCombindToPageForAccemble(int startIndex, int pageSize) {
		 PaginationSupport page= dao.findLikeCombindToPageForAccemble(startIndex, pageSize);
		 return page;
	}

	public Result deleteBySerialCode(String serialCode) {
		ProductWorking productWorking = dao.findByCode(serialCode);
		if(productWorking!=null)
		dao.delete(productWorking);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}

	public void updateSerialCode(String oldSerialCode, String serialCode) {
		dao.updateSerialCode( oldSerialCode, serialCode) ;
		
	}

	public void updateOrderCode(int planDetailId, String orderCode) {
		dao.updateOrderCode(planDetailId,orderCode);
		
	}

	public void updatePlanDetailIdAndOrderNo(int newPlanDetailId, String orderCode, String serialCode) {
		dao.updatePlanDetailIdAndOrderNo( newPlanDetailId, orderCode, serialCode);
		
	}

	public void updateSerialCodeAndOrderCode(int newPlanDetailId,String oldSerialCode, String serialCode, String orderCode,
			String customerNameCn) {
		dao.updateSerialCodeAndOrderCode( newPlanDetailId,oldSerialCode,  serialCode, orderCode,
				 customerNameCn);
		
	}
}
