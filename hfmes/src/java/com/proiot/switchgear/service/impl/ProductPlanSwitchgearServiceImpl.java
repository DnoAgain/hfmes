package com.proiot.switchgear.service.impl;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.switchgear.dao.ProductPlanSwitchgearDao;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.switchgear.service.ProductPlanSwitchgearService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class ProductPlanSwitchgearServiceImpl implements ProductPlanSwitchgearService{
	@Autowired
	private ProductPlanSwitchgearDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public ProductPlanSwitchgear  findByCode(String code) {
		return dao.findByCode(code);
	}
	
	public ProductPlanSwitchgear  findBySN(String sn) {
		return dao.findBySN(sn);
	}

	
	
	public ProductPlanSwitchgear getById(int id){
		return dao.get(id);
	}

		
	public Result updateProductPlanSwitchgear(ProductPlanSwitchgear productPlanSwitchgear){
		dao.update(productPlanSwitchgear);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addProductPlanSwitchgear(ProductPlanSwitchgear productPlanSwitchgear){
		if(dao.getByPropertyEq("code",productPlanSwitchgear.getCode())!=null){
			Result result = new Result();
			result.setResultCode("productPlanSwitchgear.exists");
			return result;
		}
		dao.add(productPlanSwitchgear);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteProductPlanSwitchgear(int id){
		ProductPlanSwitchgear productPlanSwitchgear = dao.get(id);
		dao.delete(productPlanSwitchgear);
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
	
	public Result validateUpdate(ProductPlanSwitchgear productPlanSwitchgear) {
		ProductPlanSwitchgear searchObj=dao.getByPropertyEq("code", productPlanSwitchgear.getCode());
		if(searchObj!=null && searchObj.getId()!=productPlanSwitchgear.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public PaginationSupport findSwitchPage(String code, String wbs, String category,String combineType,String status, String startDate, String endDate, int startIndex, int rowsPerPage,
			String orderProperty, String orderDirect) {
		PaginationSupport page= dao.findSwitchPage(code,wbs, category,combineType,status,startDate,endDate,startIndex, rowsPerPage, orderProperty, orderDirect);
		 return page;
	}

	public PaginationSupport findLikeCombindToPageForLoad(int startIndex, int rowsPerPage) {
		PaginationSupport page= dao.findLikeCombindToPageForLoad(startIndex, rowsPerPage);
		 String combindUnit="";
		 String ratedOperatePower="";
		 List<ProductPlanSwitchgear> items=page.getItems();
		 for(ProductPlanSwitchgear item: items){
			
		 }
		 return page;
	}

	public List<ProductPlanSwitchgear> findByWbs(String planCode) {
		List list= dao.findListByWbs(planCode);
		 return list;
	
	}

	public List<ProductPlanSwitchgear> getWeekProducts() {
		/*String sql="select * from product_plan_switchgear  where actual_start_datetime>= date_trunc('week',now()::date) " + 
				"  and actual_start_datetime< date_trunc('week',now()::date)+  interval '8 days'  order by wbs, actual_start_datetime";
		*/
		String fromdate=getWeekStart();
		String enddate=getWeekEnd();
		System.out.println("from="+fromdate +",end="+enddate);
		
		//String sql="select * from product_plan_switchgear  where actual_start_datetime>'2022-01-17' order by wbs, actual_start_datetime";
		String sql="select * from product_plan_switchgear  where actual_start_datetime>='"+fromdate+"' and actual_start_datetime<='"+enddate + "'  order by actual_start_datetime desc";
		System.out.println("get week sql="+sql);
		List list=dao.ExecuteLocalQuery(sql, ProductPlanSwitchgear.class);
		System.out.println("product list size="+list.size());
		return list;
	}
	
	
	public String getWeekStart() {
		Calendar cal=Calendar.getInstance();
		System.out.println("time="+cal.getTime().toString());
		//cal.set(Calendar.DAY_OF_WEEK,1);
		cal.set(Calendar.DAY_OF_WEEK,Calendar.MONDAY);
		Date time=cal.getTime();
		System.out.println("time="+time.toString());
		System.out.println("get week start="+(new SimpleDateFormat("yyyy-MM-dd").format(time)+" 00:00:00"));
        return new SimpleDateFormat("yyyy-MM-dd").format(time)+" 00:00:00";
	}
	
	public String getWeekEnd() {
		Calendar cal=Calendar.getInstance();
		//cal.set(Calendar.DAY_OF_WEEK,7);
		cal.set(Calendar.DAY_OF_WEEK,Calendar.SUNDAY);
		cal.add(Calendar.DATE, 7);
		Date time=cal.getTime();
        return new SimpleDateFormat("yyyy-MM-dd").format(time)+" 23:59:59";
	}
	

    
   
}
