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
import com.proiot.process.dao.ProductWorkingPartsDao;
import com.proiot.process.domain.ProductWorkingParts;
import com.proiot.process.service.ProductWorkingPartsService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class ProductWorkingPartsServiceImpl implements ProductWorkingPartsService{
	@Autowired
	private ProductWorkingPartsDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public ProductWorkingParts  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public ProductWorkingParts getById(int id){
		return dao.get(id);
	}

		
	public Result updateProductWorkingParts(ProductWorkingParts productWorkingParts){
		dao.update(productWorkingParts);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addProductWorkingParts(ProductWorkingParts productWorkingParts){
		
		dao.add(productWorkingParts);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteProductWorkingParts(int id){
		ProductWorkingParts productWorkingParts = dao.get(id);
		dao.delete(productWorkingParts);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	/**根据产品序列号查询 ***/
	public PaginationSupport findPartsCombindToPage(String code, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage(code,null,null,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	
	
	
	public PaginationSupport findLikeCombindToPage(String code, String nameCn, String nameEn, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage(code,nameCn, nameEn,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public List findAllData(String code, String nameCn, String nameEn, String orderProperty, String orderDirect) {
		 List list= dao.findAllDataList(code,nameCn,nameEn, orderProperty, orderDirect);
		 return list;
	}
	
	public PaginationSupport findCombindToPageForAccemble(String serialCode, int startIndex, int pageSize, String orderProperty, String orderDirect){
		return dao.findCombindToPageForAccemble(serialCode, startIndex, pageSize, orderProperty,  orderDirect);
	}
	
	public PaginationSupport findCombindToPageForAccemble(String workstation, String serialCode, int startIndex, int pageSize, String orderProperty, String orderDirect){
		return dao.findCombindToPageForAccemble( workstation, serialCode, startIndex, pageSize, orderProperty,  orderDirect);
	}

	public void deleteByProductSerialCode(String serialCode) {
		dao.deleteByProductSerialCode(serialCode);
		
	}

	public ProductWorkingParts findByPollCode(String partSerialCode) {
		return dao.findByPollCode(partSerialCode);
	}

	public void updateSerialCode(String oldSerialCode, String serialCode) {
		// TODO Auto-generated method stub
		dao.updateSerialCode(oldSerialCode, serialCode);
	}

	public void updateOrderCode(int planDetailId, String orderCode) {
		dao.updateOrderode(planDetailId, orderCode);
		
	}

	public void updatePlanDetailIdAndOrderNo(int newPlanDetailId, String orderCode, String serialCode) {
		dao.updatePlanDetailIdAndOrderNo(  newPlanDetailId, orderCode,serialCode);
		
	}

	public void updateSerialCodeAndOrderCode(int newPlanDetailId, String oldSerialCode, String serialCode,
			String orderCode) {
		dao.updateSerialCodeAndOrderCode( newPlanDetailId,  oldSerialCode, serialCode,
				 orderCode);
		
	}	
}
