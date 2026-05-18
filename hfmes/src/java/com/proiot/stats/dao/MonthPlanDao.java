package com.proiot.stats.dao;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import com.proiot.bas.service.impl.BasDictTypeServiceImpl;
import com.proiot.frame.dao.BaseDao;
import com.proiot.stats.domain.MonthPlan;
import com.proiot.stats.viewobject.TodayPlan;
import com.proiot.utils.spring.PaginationSupport;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Restrictions;
import org.hibernate.type.StandardBasicTypes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowCallbackHandler;
import org.springframework.stereotype.Repository;
@Repository
public class MonthPlanDao  extends BaseDao<MonthPlan> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM MonthPlan "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public MonthPlan getById(int id){
		return get(id);
	}
    public MonthPlan findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateMonthPlan(MonthPlan monthPlan) {
		super.update(monthPlan);
	}
    public PaginationSupport findLikeCombindToPage(String fromYear ,
			String fromMonth, String toYear, String toMonth, int startIndex, int pageSize,
			String orderProperty, String orderDirect, int accountDate) {
    	System.out.println("dao fromMonth="+fromMonth+",toMonth="+toMonth+",fromYear="+fromYear+",toYear="+toYear);
		DetachedCriteria criteria = DetachedCriteria.forClass(MonthPlan.class);
     
		if (!StringUtils.isBlank(fromYear)) {
			criteria.add(Restrictions.ge("year", Integer.valueOf(fromYear)));
		}
		
		if (!StringUtils.isBlank(toYear)) {
			criteria.add(Restrictions.le("year", Integer.valueOf(toYear)));
		}
		
		
		if(fromYear.equalsIgnoreCase(toYear)){
			if (!StringUtils.isBlank(fromMonth)) {
				criteria.add(Restrictions.ge("month", Integer.valueOf(fromMonth)));
			}
			
			if (!StringUtils.isBlank(toMonth)) {
				criteria.add(Restrictions.le("month", Integer.valueOf(toMonth)));
			}
		}
		
		if(!fromYear.equalsIgnoreCase(toYear)){
			int month1= Integer.valueOf(fromMonth).intValue();
			int month2= Integer.valueOf(toMonth).intValue();
			ArrayList<Integer> months= new ArrayList<Integer>();
			StringBuffer  sql=  new StringBuffer(" ( year= " + fromYear + "  and month in  (0" );
			for(int i=month1;i<=12;i++){
				sql.append( ","+i);
			}
			sql.append("))");
			
			
			int year1= Integer.valueOf(fromYear).intValue();
			int year2= Integer.valueOf(toYear).intValue();
			if(year1+1<year2){
				sql.append(" or (year >"+ fromYear + " and year<"+toYear +")");
			}
			sql.append(" or (year="+toYear + "  and month in (0  ");
			
			for(int i=month2 ;i>0;i--){
				sql.append( ","+i);
			}
			sql.append("))");
			
			criteria.add(Restrictions.sqlRestriction(sql.toString()));
			
		}
		orderProperty="year";
		orderDirect="asc";
		

		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, pageSize, orderProperty, orderDirect);
		List<MonthPlan> monthPlans =page.getItems();
		
		if(monthPlans!=null && monthPlans.size()>0){
			for(MonthPlan mp: monthPlans){
				int mcount=getCurrentMonthActualQty(mp,accountDate);
				//System.out.println(mp.getYear()+"-"+mp.getMonth()+":mcount="+mcount);
				mp.setActualQty(mcount);
			}
		}
		return page;
	}
    
    private int getCurrentMonthActualQty(MonthPlan mp, int accountDate){
    	int year= mp.getYear();
    	int month=mp.getMonth();
    	
    	
    	String sql="";
    	if(month>1){
    	  //sql= "select count(*) outcount from product_plan_detail_output where  complete_datetime >'"+year+"-"+(month-1)+"-26' and  complete_datetime <'" +year+"-"+month+"-26'";
    		sql= "select count(*) outcount from product_plan_detail_output where  complete_datetime >'"+year+"-"+(month-1)+"-"+accountDate+"' and  complete_datetime <'" +year+"-"+month+"-"+accountDate+"'";
        	
    	}else{
    	  //sql= "select count(*) outcount from product_plan_detail_output where  complete_datetime >'"+(year-1)+"-12-26' and  complete_datetime <'" +year+"-"+month+"-26'";
    	  sql= "select count(*) outcount from product_plan_detail_output where  complete_datetime >'"+(year-1)+"-12-"+accountDate+"' and  complete_datetime <'" +year+"-"+month+"-"+accountDate+"'";
          
    	}
    	ArrayList<String> queryFields= new ArrayList<String>();
        queryFields.add("outcount");
        ArrayList<org.hibernate.type.Type> resultTypes= new ArrayList<org.hibernate.type.Type>();
        resultTypes.add(StandardBasicTypes.INTEGER);
		   
        
     	Integer outcount = (Integer) super.ExecuteLocalQueryWithMaping(sql, queryFields, resultTypes).get(0);
     	
     	System.out.println("get current month actual qty="+outcount);
     	return  outcount.intValue();
     	
        
    }
    
    public List findAllDataList( String fromYear ,
			String fromMonth, String toYear, String toMonth, 
			String orderProperty, String orderDirect, int accountDate) {
		DetachedCriteria criteria = DetachedCriteria.forClass(MonthPlan.class);

		if (!StringUtils.isBlank(fromYear)) {
			criteria.add(Restrictions.ge("year", fromYear));
		}
		
		if (!StringUtils.isBlank(toYear)) {
			criteria.add(Restrictions.le("year", toYear));
		}
		
		
		if (!StringUtils.isBlank(fromMonth)) {
			criteria.add(Restrictions.le("month", fromMonth));
		}
		
		if (!StringUtils.isBlank(toMonth)) {
			criteria.add(Restrictions.le("month", toMonth));
		}

		List<MonthPlan> list = super.findDataListByCriteria(criteria,
				 orderProperty, orderDirect);
		if(list!=null && list.size()>0){
			for(MonthPlan mp: list){
				int mcount=getCurrentMonthActualQty(mp,accountDate);
				
				mp.setActualQty(mcount);
			}
		}
		return list;
	}

	public MonthPlan getCurrentMonthPlan(int accountDate) {
		MonthPlan mp = new MonthPlan();
		Calendar c=Calendar.getInstance();
	    int year=c.get(Calendar.YEAR);
	    int month=c.get(Calendar.MONTH);
	    int day =c.get(Calendar.DAY_OF_MONTH);
	    //if(day>26)month=month+1;
	    if(day>=accountDate && month<12)month=month+1;
	    if(month==12 ){
	    	year= year+1;
	    	month=0;
	    }
	    System.out.println("monthplan dao get CurrentMonth year="+year+", month="+month+",date_of_month="+day);
	    DetachedCriteria criteria = DetachedCriteria.forClass(MonthPlan.class);
	    criteria.add(Restrictions.eq("year", year));
	    criteria.add(Restrictions.eq("month", month+1));
	    List<MonthPlan> list = super.findDataListByCriteria(criteria,
				 "year", "asc");
	    if(list!=null && list.size()>0){
	    	//System.out.println("ddddddd----1111:"+mp.getPlanQty());
	    	mp= list.get(0);
	    	mp.setActualQty(getCurrentMonthActualQty(mp,accountDate));
	    }else{
	    	//System.out.println("ddddddd:-222"+mp.getPlanQty());
	    	mp.setYear(year);
	    	mp.setMonth(month);
	    	mp.setPlanQty(0);
	    	mp.setActualQty(0);
	    }
	    
	    return mp;
	}
    
}
