package com.proiot.switchgear.dao;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import com.proiot.frame.dao.BaseDao;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.utils.spring.PaginationSupport;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowCallbackHandler;
import org.springframework.stereotype.Repository;
@Repository
public class ProductPlanSwitchgearDao  extends BaseDao<ProductPlanSwitchgear> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM ProductPlanSwitchgear "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public ProductPlanSwitchgear getById(int id){
		return get(id);
	}
    public ProductPlanSwitchgear findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateProductPlanSwitchgear(ProductPlanSwitchgear productPlanSwitchgear) {
		super.update(productPlanSwitchgear);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductPlanSwitchgear.class);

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

		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, pageSize, orderProperty, orderDirect);
		return page;
	}
    
    public List findAllDataList(String code ,
			String nameCn, String nameEn, 
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductPlanSwitchgear.class);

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

	public PaginationSupport findSwitchPage(String code, String wbs, String category,String combineType,String status, String startDate, String endDate, int startIndex, int rowsPerPage,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductPlanSwitchgear.class);

		/*if (!StringUtils.isBlank(code )) {
			criteria.add(Restrictions.ilike("code", code ,
					MatchMode.START));
		}*/
		if (!StringUtils.isBlank(code )) {
			criteria.add(Restrictions.ilike("code", code ,
					MatchMode.ANYWHERE));
		}
		if (!StringUtils.isBlank(wbs)) {
			criteria.add(Restrictions.ilike("wbs", wbs,
					MatchMode.ANYWHERE));
		}
		if(StringUtils.isNotBlank(category) && !category.equalsIgnoreCase("-1")) {
			
			criteria.add(Restrictions.eq("category", category));
					
			
		}
		if(StringUtils.isNotBlank(combineType)) {
			criteria.add(Restrictions.ilike("combineType", combineType,MatchMode.START
					));
		}
		if (!StringUtils.isBlank(status)) {
			if(!status.equalsIgnoreCase("-1")) {
			criteria.add(Restrictions.eq("status", Integer.valueOf(status)
					));
			}
		}
	     java.util.Date date1=null;
	     java.util.Date date2=null;
	     SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");	
	     if(StringUtils.isNotBlank(startDate)) {
	    	    startDate=startDate.replaceAll("/", "-");
	    	    
	    	    try {
				    date1 = format.parse(startDate);
				    Calendar cld=Calendar.getInstance();
				    cld.setTime(date1);
				    cld.add(Calendar.DATE, 1);
				    java.util.Date  date1To=cld.getTime();
				    //System.out.println("dao search sw fromdate ="+date1 + ","+date1To);
				    criteria.add(Restrictions.ge("actualStartDatetime", date1));
				    criteria.add(Restrictions.lt("actualStartDatetime", date1To));
					
				   } catch (Exception e) {
				    e.printStackTrace();
			  }
	     }
	     
	     if(StringUtils.isNotBlank(endDate)) {
	    	 endDate=endDate.replaceAll("/", "-");
	    	    
	    	    try {
				    date2 = format.parse(endDate);
				    Calendar cld=Calendar.getInstance();
				    cld.setTime(date2);
				    cld.add(Calendar.DATE, 1);
				    java.util.Date  date2To=cld.getTime();
				    //System.out.println("dao search sw enddate ="+date2 + ","+date2To);
				    criteria.add(Restrictions.ge("actualEndDatetime", date2));
				    criteria.add(Restrictions.lt("actualEndDatetime", date2To));
				   } catch (Exception e) {
				    e.printStackTrace();
			  }
	     }

		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, rowsPerPage, orderProperty, orderDirect);
		return page;
	}

	public PaginationSupport findLikeCombindToPageForLoad(int startIndex, int rowsPerPage) {
		/*String sqlTotal="select  count(*) from product_plan_switchgear where  wbs in (select code from product_plan where status=1 or status=2)  and (qty-complete_qty-working_qty)>0 ";
        
       String sqlList="select  *  from product_plan_switchgear where  wbs in (select code from product_plan where status=1 or status=2) and (qty-complete_qty-working_qty)>0 order by plan_end_datetime ,sort_no ";
       
       */
		String sqlTotal="select  count(*) from product_plan_switchgear where  (wbs in (select code from product_plan where status=1 or status=2)  and (qty-complete_qty-working_qty)>0) or (code in (select sn from productline_workstation where mac_addr=0  and enter_datetime is not null and exit_datetime is null )) ";
        
	    String sqlList="select  *  from product_plan_switchgear where ( wbs in (select code from product_plan where status=1 or status=2) and (qty-complete_qty-working_qty)>0 ) or (code in (select sn from productline_workstation where mac_addr=0  and  enter_datetime is not null and exit_datetime is null ))order by status desc, plan_end_datetime ,sort_no ";
	      
		PaginationSupport page = super.findByLocalSQLToPage(sqlTotal, sqlList, ProductPlanSwitchgear.class,startIndex, rowsPerPage);
        
            
       return page;
	}

	public List findListByWbs(String planCode) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductPlanSwitchgear.class);
		if (!StringUtils.isBlank(planCode )) {
			criteria.add(Restrictions.eq("wbs", planCode ));
		}
		List list = super.findDataListByCriteria(criteria,
				 "seq", "asc");
		return list;
	}

	public ProductPlanSwitchgear findBySN(String sn) {
		return super.getByPropertyEq("serialCode",sn);
	}
    
}
