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
import com.proiot.qc.dao.ProductTestHeadDao;
import com.proiot.qc.domain.ProductTestHead;
import com.proiot.qc.service.ProductTestHeadService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class ProductTestHeadServiceImpl implements ProductTestHeadService{
	@Autowired
	private ProductTestHeadDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public ProductTestHead  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public ProductTestHead getByRecordId(int recordId, int testType){
		return dao.getByRecordId(recordId,testType);
	}
	
	
	public ProductTestHead getById(int id){
		return dao.get(id);
	}

		
	public Result updateProductTestHead(ProductTestHead productTestHead){
		dao.update(productTestHead);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addProductTestHead(ProductTestHead productTestHead){
		
		dao.add(productTestHead);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteProductTestHead(int id){
		ProductTestHead productTestHead = dao.get(id);
		dao.delete(productTestHead);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	public Result deleteProductTestHead(ProductTestHead productTestHead){
		dao.delete(productTestHead);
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

	public PaginationSupport findLikeCombindToPageForStaffTestStats(
			int startIndex, int rowsPerPage, String staffId, String startDate,
			String endDate, String productlineCode) {
		PaginationSupport page= dao.findLikeCombindToPageForStaffTestStats(startIndex,rowsPerPage,staffId,startDate,
				endDate,productlineCode);
		 return page;
	}

	public PaginationSupport findLikeCombindToPageForStaffPassStats(
			int startIndex, int rowsPerPage, String startDate, String endDate, String productlineCode) {
		PaginationSupport page= dao.findLikeCombindToPageForStaffPassStats(startIndex,
				rowsPerPage,startDate,endDate,productlineCode);
		 return page;
	}

	public void deleteBySerialCode(String serialCode) {
		dao.deleteBySrialCode(serialCode);
		
	}

	public void updateSerialCode(String oldSerialCode, String serialCode) {
		dao.updateSerialCode(oldSerialCode,serialCode);
		
	}

	
}
