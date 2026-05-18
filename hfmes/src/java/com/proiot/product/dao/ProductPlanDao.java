package com.proiot.product.dao;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import com.proiot.frame.dao.BaseDao;
import com.proiot.product.domain.ProductPlan;
import com.proiot.stats.viewobject.PlanStatsView;
import com.proiot.stats.viewobject.ProductStatsView;
import com.proiot.stats.viewobject.ProductStatsView2;
import com.proiot.stats.viewobject.TodayPlan;
import com.proiot.utils.spring.PaginationSupport;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Restrictions;
import org.hibernate.type.StandardBasicTypes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowCallbackHandler;
import org.springframework.stereotype.Repository;
@Repository
public class ProductPlanDao  extends BaseDao<ProductPlan> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM ProductPlan "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public ProductPlan getById(int id){
		return get(id);
	}
    public ProductPlan findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateProductPlan(ProductPlan productPlan) {
		super.update(productPlan);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductPlan.class);

		if (!StringUtils.isBlank(code )) {
			System.out.println("plan dao code="+code);
			criteria.add(Restrictions.ilike("code", code ,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(nameCn)) {
			criteria.add(Restrictions.ilike("nameCn", nameCn,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(nameEn)) {
			criteria.add(Restrictions.ilike("nameEn", nameEn,
					MatchMode.START));
		}

		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, pageSize, orderProperty, orderDirect);
		return page;
	}
    
    public PaginationSupport findLikeCombindToPage2(String code, String plandate1, String plandate2,
    		String actualdate1,String actualdate2,String statusSearch,int startIndex, int pageSize,
    		String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductPlan.class);
         
		 Date date1= null,date2= null,date3= null,date4 = null;
		   
		if (!StringUtils.isBlank(code )) {
			criteria.add(Restrictions.ilike("code", code ,
					MatchMode.START));
		}
		
		if (!StringUtils.isBlank(plandate1)&&!StringUtils.isBlank(plandate2)) {
			System.out.println("findLikeCombindToPage2 plandate1="+plandate1+",plandate2="+plandate2);
			plandate1=plandate1.replaceAll("/", "-");
			plandate2=plandate2.replaceAll("/", "-");
			System.out.println("findLikeCombindToPage2 date1="+plandate1+",date2="+plandate2);
			SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");			  
			   try {
			    date1 = format.parse(plandate1);
			    date2 = format.parse(plandate2);
			    
//			    Calendar cld=Calendar.getInstance();
//				cld.setTime(date1);
//				cld.add(Calendar.DATE, -1);
//				
//				Calendar cld2=Calendar.getInstance();
//				cld2.setTime(date2);
//				cld2.add(Calendar.DATE, 1);
			    
			    Calendar cld=Calendar.getInstance();
				cld.setTime(date2);
				cld.add(Calendar.DATE, 1);
				
				criteria.add(Restrictions.ge("planStartTime", date1));
				criteria.add(Restrictions.le("planStartTime", cld.getTime()));
			   } catch (ParseException e) {
			    e.printStackTrace();
			   }
		}
		if (!StringUtils.isBlank(actualdate1)&&!StringUtils.isBlank(actualdate2)) {
			System.out.println("findLikeCombindToPage2 actualdate1="+actualdate1+",actualdate2="+actualdate2);
			actualdate1=actualdate1.replaceAll("/", "-");
			actualdate2=actualdate2.replaceAll("/", "-");
			System.out.println("findLikeCombindToPage2 actualdate1="+actualdate1+",actualdate2="+actualdate2);
			SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");			  
			   try {
			    date3 = format.parse(actualdate1);
			    date4 = format.parse(actualdate2);
			    
			    Calendar cld=Calendar.getInstance();
				cld.setTime(date4);
				cld.add(Calendar.DATE, 1);
			    
			    criteria.add(Restrictions.ge("actualStartTime", date3));
				criteria.add(Restrictions.le("actualStartTime", cld.getTime()));
			   } catch (ParseException e) {
			    e.printStackTrace();
			   }
		}
		if (!StringUtils.isBlank(statusSearch)) {
			criteria.add(Restrictions.eq("status", Integer.parseInt(statusSearch)));
		}

		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, pageSize, orderProperty, orderDirect);
		return page;
	}
    
    public List findAllDataList(String code ,
			String nameCn, String nameEn, 
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductPlan.class);

		if (!StringUtils.isBlank(code )) {
			criteria.add(Restrictions.ilike("code", code ,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(nameCn)) {
			criteria.add(Restrictions.ilike("nameCn", nameCn,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(nameEn)) {
			criteria.add(Restrictions.ilike("nameEn", nameEn,
					MatchMode.START));
		}

		List list = super.findDataListByCriteria(criteria,
				 orderProperty, orderDirect);
		return list;
	}
    
    public void deleteProductplan(ProductPlan productPlan){
    	 String sqlStr="delete from product_seqflow where product_id in (select id from product_plan_switchgear where  wbs='"+productPlan.getCode()+"')";
    	 executeLocalSQL(sqlStr);
    	 sqlStr = "delete from product_plan_switchgear where  wbs='"+productPlan.getCode()+"'";
         executeLocalSQL(sqlStr);
         sqlStr = "delete from product_plan where   code='"+productPlan.getCode()+"'";
         executeLocalSQL(sqlStr);
    }

	public PaginationSupport findLikeCombindToPageForplanStats(int startIndex,
			int rowsPerPage, String productlineCode, String startDate, String endDate) {
		 String sqlList="";    
		 String sqlTotal="";
         Date date1 = null,date2=null;    	 
         
         startDate=startDate.replaceAll("/", "-");
         endDate=endDate.replaceAll("/", "-");
		 SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");			  
		 try {
			    date1 = format.parse(startDate);
			    date2 = format.parse(endDate);
			    
			    //date2加一天
			    Calendar cld=Calendar.getInstance();
				cld.setTime(date2);
				cld.add(Calendar.DATE, 1);
				date2=cld.getTime();
				
			   } catch (Exception e) {
			    e.printStackTrace();
		  }
		    sqlList="select COALESCE(plan_qty,0) planQty,COALESCE(complete_qty,0) completeQty from (select sum(plan_qty) plan_qty,sum(complete_qty) complete_qty from product_plan where factory_code='SDTK'  "
					 +" and productline_code='"+productlineCode
			 		+ "' and (plan_start_time between '"+date1+"' and '"+date2+"')) a";
		    sqlTotal="select count(*) from(select COALESCE(plan_qty,0) planQty,COALESCE(complete_qty,0) completeQty from (select sum(plan_qty) plan_qty,sum(complete_qty) complete_qty from product_plan where factory_code='SDTK'  "
					 +" and productline_code='"+productlineCode
			 		+ "' and (plan_start_time between '"+date1+"' and '"+date2+"')) a) b";
		 
		    ArrayList<String> fields= new ArrayList<String>();
	 		fields.add("planQty");
	 		fields.add("completeQty");
	 		ArrayList<org.hibernate.type.Type> types= new ArrayList<org.hibernate.type.Type>();
	 		types.add(StandardBasicTypes.INTEGER);
	 		types.add(StandardBasicTypes.INTEGER);
	 		PaginationSupport page = getCustomeredPageByLocalSql(sqlList,sqlTotal, startIndex, rowsPerPage,fields,types,PlanStatsView.class);
		return page;
	}

	public void changePlanCode(String oldPlanCode, String newPlanCode) {
		super.executeLocalSQL("update product_plan_detail set plan_code='"+newPlanCode+"' where plan_code='"+oldPlanCode+"'");
		
		super.executeLocalSQL("update   product_plan_detail_output set plan_code='"+newPlanCode+"' where plan_code='"+oldPlanCode+"'");
		
		super.executeLocalSQL("update   product_working  set plan_code='"+newPlanCode+"' where plan_code='"+oldPlanCode+"'");
		
		super.executeLocalSQL("update   product_working_parts  set plan_code='"+newPlanCode+"' where plan_code='"+oldPlanCode+"'");
		
	}

	public PaginationSupport getTodayPlanInProcess1() {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductPlan.class);
		criteria.add(Restrictions.eq("status", 2));
		

		PaginationSupport page = super.findByCriteriaToPage(criteria,
				0, 30, "code", "ASC");
		return page;
		
		
		
		
	}
	
	
	public PaginationSupport getTodayPlanInProcess(){
		             
      int rowsPerPage=30;
      int startIndex=0;
    
      String  sqlTotal="select count(*)  from product_plan where status= 2"; 
             
       String sqlList="select  code ,status,actual_start_time actualStartTime ,  actual_end_time actualEndTime, plan_start_time planStartTime,plan_end_time planEndTime, plan_qty planQty ,complete_qty completeQty , working_qty workingQty from product_plan where status=2 order by code"; 
        ArrayList<String> fields= new ArrayList<String>();
           fields.add("code");
           fields.add("status");
           fields.add("actualStartTime");
           fields.add("actualEndTime");
           fields.add("planStartTime");
           fields.add("planEndTime");
           fields.add("planQty");
           fields.add("completeQty");
           fields.add("workingQty");
           
           ArrayList<org.hibernate.type.Type> types= new ArrayList<org.hibernate.type.Type>();
           types.add(StandardBasicTypes.STRING);
           types.add(StandardBasicTypes.INTEGER);
           types.add(StandardBasicTypes.DATE);
           types.add(StandardBasicTypes.DATE);
           types.add(StandardBasicTypes.DATE);
           types.add(StandardBasicTypes.DATE);
           types.add(StandardBasicTypes.INTEGER);
           types.add(StandardBasicTypes.INTEGER);
           types.add(StandardBasicTypes.INTEGER);
           PaginationSupport page = getCustomeredPageByLocalSql(sqlList,sqlTotal, startIndex, rowsPerPage,fields,types,TodayPlan.class);
           List<TodayPlan> planList= page.getItems();
           String queryCustomer="select   customer_name_cn customerNameCn from Product_Plan_Detail where plan_Code='";
           
           ArrayList<String> queryFields= new ArrayList<String>();
           queryFields.add("customerNameCn");
           ArrayList<org.hibernate.type.Type> resultTypes= new ArrayList<org.hibernate.type.Type>();
           resultTypes.add(StandardBasicTypes.STRING);
   		   
           for(TodayPlan plan:planList){
        	   if(plan.getCode().indexOf("预投")<0){
        	   String nameCn = (String) super
       				.ExecuteLocalQueryWithMaping(queryCustomer+plan.getCode()+"'", queryFields, resultTypes).get(0);
        	   plan.setCustomerCn(nameCn);
        	   }
        	   
        	   

           }
           
            return page;
	}

	public PaginationSupport getPlanListByCodes(ArrayList<String> planCodeList, int startIndex, int rowsPerPage,
			String orderProperty, String orderAsc) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductPlan.class);
        if(planCodeList==null || (planCodeList!=null && planCodeList.size()<1) ) {
        	   
        	   List itemList= new ArrayList();
        	   PaginationSupport page = new PaginationSupport(itemList, 0,
        			   rowsPerPage, startIndex);
          	return page;
        }
        	
		
		criteria.add(Restrictions.in("code", planCodeList));

		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		return page;
	}
	
    
   
    
}
