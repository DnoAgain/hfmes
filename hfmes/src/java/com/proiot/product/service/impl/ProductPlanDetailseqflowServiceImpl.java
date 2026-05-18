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
import com.proiot.product.dao.ProductPlanDetailseqflowDao;
import com.proiot.product.domain.ProductPlanDetailseqflow;
import com.proiot.product.service.ProductPlanDetailseqflowService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class ProductPlanDetailseqflowServiceImpl implements ProductPlanDetailseqflowService{
	@Autowired
	private ProductPlanDetailseqflowDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public ProductPlanDetailseqflow  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public ProductPlanDetailseqflow getById(int id){
		return dao.get(id);
	}

		
	public Result updateProductPlanDetailseqflow(ProductPlanDetailseqflow productPlanDetailseqflow){
		dao.update(productPlanDetailseqflow);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addProductPlanDetailseqflow(ProductPlanDetailseqflow productPlanDetailseqflow){
		/***每个计划单可以多个同型号的断路器，但配置不同***/
		/*if(dao.getByPropertyEq("code",productPlanDetailseqflow.getBreakerCode())!=null){
			Result result = new Result();
			result.setResultCode("productPlanDetailseqflow.exists");
			return result;
		}*/
		dao.add(productPlanDetailseqflow);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteProductPlanDetailseqflow(int id){
		ProductPlanDetailseqflow productPlanDetailseqflow = dao.get(id);
		dao.delete(productPlanDetailseqflow);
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
	
    public List getWorkFlowNodes(int planDetailId){
		
		return dao.getWorkFlowNodes(planDetailId);
	}
    public void dropWorkFlows(int planDetailId){
		dao.deleteWorkFlowByBreaker(planDetailId);
		
		
	}
    
    public List findAllListByPlandetailid(int id) {
		 List list= dao.findAllListByPlandetailid(id);
		 return list;
	}
    public List deleteProductPlanDetailseqflowByplandetailid(int id){
         List<ProductPlanDetailseqflow> productPlanDetailseqflowList=dao.findAllListByPlandetailid(id);
         for(ProductPlanDetailseqflow ppds:productPlanDetailseqflowList){
        	 dao.delete(ppds);
         }
		return null;
	}
    public String getWorkFlowNodesStringForLoad(int  planDetailId, String breakerCode){
       	return dao.getWorkFlowNodesStringForLoad(planDetailId,breakerCode);
       }
}
