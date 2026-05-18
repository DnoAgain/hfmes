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
import com.proiot.product.dao.ProductSerialcodeDao;
import com.proiot.product.domain.ProductSerialcode;
import com.proiot.product.service.ProductSerialcodeService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class ProductSerialcodeServiceImpl implements ProductSerialcodeService{
	@Autowired
	private ProductSerialcodeDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public ProductSerialcode  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public ProductSerialcode getById(int id){
		return dao.get(id);
	}

		
	public Result updateProductSerialcode(ProductSerialcode productSerialcode){
		dao.update(productSerialcode);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addProductSerialcode(ProductSerialcode productSerialcode){
		if(dao.getByPropertyEq("serialCode",productSerialcode.getSerialCode())!=null){
			Result result = new Result();
			result.setResultCode("productSerialcode.exists");
			return result;
		}
		dao.add(productSerialcode);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteProductSerialcode(int id){
		ProductSerialcode productSerialcode = dao.get(id);
		dao.delete(productSerialcode);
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
	
	public Result validateUpdate(ProductSerialcode productSerialcode) {
		ProductSerialcode searchObj=dao.getByPropertyEq("serialCode", productSerialcode.getSerialCode());
		
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	public ProductSerialcode getLatestProductSerialCode() {
		return dao.getLatestProductSerialCode();
		
	}
	
	public void setSerialCodeInUsed(String serialCode, boolean inUsed){
		dao.setSerialCodeInUsed(serialCode, inUsed);
	}

	public Result batchAddProductSerialcode(String prefix, Integer minValue, Integer maxValue) {
		int ret=dao.batchAddProductSerialcode(prefix, minValue, maxValue);
		Result result= new Result();
		if(ret==0){
		   result.setResultCode(Result.Success);
		}
		if(ret==1){
			result.setResultCode("productCodeAleady");
		}
		return result;
	}

	public void updateToNotUsed(String serialCode) {
		
		ProductSerialcode ps= dao.findByCode(serialCode);
		if(ps!=null){
			ps.setInUsed(false);
			dao.update(ps);
		}
	}
    /***转变产品编码，原来的空出来，新的占用*****/
	public void transferCode(String oldSerialCode, String serialCode) {
		dao.transferCode(oldSerialCode, serialCode);
		
	}
}
