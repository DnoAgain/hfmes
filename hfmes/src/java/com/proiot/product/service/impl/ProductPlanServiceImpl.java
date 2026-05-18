package com.proiot.product.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.proiot.bas.dao.BasDictDataDao;
import com.proiot.bas.domain.BasDictData;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.product.dao.ProductPlanDao;
import com.proiot.product.domain.ProductPlan;
import com.proiot.product.service.ProductPlanService;
import com.proiot.util.constants.AppConstanst;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class ProductPlanServiceImpl implements ProductPlanService{
	@Autowired
	private ProductPlanDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public ProductPlan  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public ProductPlan getById(int id){
		return dao.get(id);
	}

		
	public Result updateProductPlan(ProductPlan productPlan){
		dao.update(productPlan);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addProductPlan(ProductPlan productPlan){
		if(dao.getByPropertyEq("code",productPlan.getCode())!=null){
			Result result = new Result();
			result.setResultCode("productPlan.exists");
			return result;
		}
		dao.add(productPlan);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteProductPlan(int id){
		ProductPlan productPlan = dao.get(id);
		
		dao.deleteProductplan(productPlan);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public PaginationSupport findLikeCombindToPage(String code, String nameCn, String nameEn, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage(code,nameCn, nameEn,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public PaginationSupport findLikeCombindToPage2(String code, String plandate1, String plandate2,String actualdate1,String actualdate2,String statusSearch,int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage2(code,plandate1, plandate2,actualdate1,actualdate2,statusSearch,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	
	
	public PaginationSupport getTodayPlanInProcess() {
		 PaginationSupport page= dao.getTodayPlanInProcess();
		 return page;
	}
	
	public List findAllData(String code, String nameCn, String nameEn, String orderProperty, String orderDirect) {
		 List list= dao.findAllDataList(code,nameCn,nameEn, orderProperty, orderDirect);
		 return list;
	}

	public PaginationSupport findLikeCombindToPageForplanStats(int startIndex,
			int rowsPerPage, String productlineCode, String startDate, String endDate) {
		 PaginationSupport page= dao.findLikeCombindToPageForplanStats(startIndex, rowsPerPage,
				 productlineCode,startDate,endDate);
		 return page;
	}

	public void changePlanCode(String oldPlanCode, String newPlanCode) {
		dao.changePlanCode(oldPlanCode, newPlanCode);
		
	}

	public void updateWorkingQty(String wbs) {
		if(wbs==null)return;
		wbs=wbs.trim();
		String sql="update product_plan a set working_qty=(select  count(*) from product_plan_switchgear b where b.wbs='"+wbs+"'  and b.working_qty=1) "
				  + "where a.code='"+wbs+"'";
		dao.executeLocalSQL(sql);
				 
		
	}

	public void updatePlanQty(String wbs) {
		String sql="update product_plan set plan_qty=(select count(*) from product_plan_switchgear where wbs='"+wbs+"') where code='"+wbs+"'";
		//System.out.println("update plan qty="+sql);
		dao.executeLocalSQL(sql);
		
	}

	public void updateCompleteQty(String wbs) {
		String sql="update product_plan set complete_qty=(select sum(complete_qty) from product_plan_switchgear where wbs='"+wbs+"') where code='"+wbs+"'";
		dao.executeLocalSQL(sql);
		
		sql="update product_plan set status="+AppConstanst.PLAN_STATUS_COMPLTED + " where complete_qty=plan_qty and code='"+wbs+"'";
		
		dao.executeLocalSQL(sql);
	}
    @Autowired
    BasDictDataDao basDictDataDao;
	public String getCategory( String categoryKey) {
		Hashtable<String,String> categoryList=new Hashtable();
		List<BasDictData> list=basDictDataDao.getDataListByTypeCode("AIR_CATEGORY",  categoryKey);
		if(list.size()==0)return "";
		return  list.get(0).getNameCn();
		
	}

	public int getGasboxNum(String nameCn) {
		if(nameCn.indexOf("一")>=0)return 1;
		if(nameCn.indexOf("二")>=0)return 2;
		if(nameCn.indexOf("三")>=0)return 3;
		if(nameCn.indexOf("四")>=0)return 4;
		if(nameCn.indexOf("五")>=0)return 5;
		if(nameCn.indexOf("六")>=0)return 6;
		if(nameCn.indexOf("七")>=0)return 7;
		return  1;
	}

	public void deleteProductPlan(String wbs) {
		String sql="delete from product_plan where code='"+wbs+"'";
		dao.executeLocalSQL(sql);
		sql="delete from product_plan_switchgear where wbs='"+wbs+"'";
		dao.executeLocalSQL(sql);
		sql="delete from product_bom where code like  '"+wbs+"%'";
		dao.executeLocalSQL(sql);
		sql="delete from product_plan_breaker where code like  '"+wbs+"%'";
		dao.executeLocalSQL(sql);
	}

	public PaginationSupport getPlanListByCodes(ArrayList<String> planCodeList, int startIndex, int rowsPerPage,
		
					String orderProperty, String orderAsc) {
				PaginationSupport page= dao.getPlanListByCodes(planCodeList, startIndex, rowsPerPage, orderProperty, orderAsc);
				 return page;
			
	}

	public void updatePlanBreakerQty(String wbs) {
		String sql="update product_plan set breaker_qty=(select count(*) from product_plan_breaker where wbs='"+wbs+"') where code='"+wbs+"'";
		System.out.println("update plan breaker qty="+sql);
		dao.executeLocalSQL(sql);
		
	}

	
	
}
