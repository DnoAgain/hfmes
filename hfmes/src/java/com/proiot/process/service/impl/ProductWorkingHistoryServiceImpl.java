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
import com.proiot.process.dao.ProductWorkingHistoryDao;
import com.proiot.process.domain.ProductWorkingHistory;
import com.proiot.process.service.ProductWorkingHistoryService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class ProductWorkingHistoryServiceImpl implements ProductWorkingHistoryService{
	@Autowired
	private ProductWorkingHistoryDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public ProductWorkingHistory  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public ProductWorkingHistory getById(int id){
		return dao.get(id);
	}
	
	public ProductWorkingHistory getByPartSerialCode(String partSerialCode){
		return dao.getByPartSerialCode(partSerialCode);
	}
    
	
	public void updateSerialCode(String oldSerialCode, String serialCode){
		dao.updateSerialCode(oldSerialCode,  serialCode);
	}
		
	public Result updateProductWorkingHistory(ProductWorkingHistory productWorkingHistory){
		dao.update(productWorkingHistory);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addProductWorkingHistory(ProductWorkingHistory productWorkingHistory){
		/**同一产品序列号，多条记录***/
		/*if(dao.getByPropertyEq("code",productWorkingHistory.getCode())!=null){
			Result result = new Result();
			result.setResultCode("productWorkingHistory.exists");
			return result;
		}*/
		dao.add(productWorkingHistory);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteProductWorkingHistory(int id){
		ProductWorkingHistory productWorkingHistory = dao.get(id);
		dao.delete(productWorkingHistory);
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
	public List getAssembleWokingHistory(String serialCode, String partCode) {
		 List list= dao.getAssembleWokingHistory(serialCode, partCode);
		 return list;
	}

	public PaginationSupport findLikeCombindToPageForStaffStats(int startIndex,
			int rowsPerPage, String staffId, String startDate, String endDate, String productlineCode) {
		PaginationSupport page= dao.findLikeCombindToPageForStaffStats(startIndex,
				rowsPerPage,staffId,startDate,endDate,productlineCode);
		 return page;
	}

	public PaginationSupport findLikeCombindToPageForPartsStats(int startIndex,
			int rowsPerPage, String workstationCode, String startDate,
			String endDate, String productlineCode) {
		PaginationSupport page= dao.findLikeCombindToPageForPartsStats(startIndex,
				rowsPerPage,workstationCode,startDate,endDate,productlineCode);
		 return page;
	}

	public void deleteBySerialCode(String serialCode) {
	  dao.deleteBySerialCode(serialCode);
		
	}

	public void updatePlanDetailId(int newPlanDetailId, String serialCode) {
		dao.updatePlanDetailId( newPlanDetailId, serialCode);
		
	}

	public void updateSerialCodeWithPlandetailId(int newPlanDetailId, String oldSerialCode, String serialCode) {
		dao.updateSerialCodeWithPlandetailId( newPlanDetailId,  oldSerialCode, serialCode);
		
	}
}
