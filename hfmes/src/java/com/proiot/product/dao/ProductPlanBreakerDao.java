package com.proiot.product.dao;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;

import com.itextpdf.text.pdf.PdfStructTreeController.returnType;
import com.proiot.frame.dao.BaseDao;
import com.proiot.product.domain.ProductPlanBreaker;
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
public class ProductPlanBreakerDao  extends BaseDao<ProductPlanBreaker> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM ProductPlanBreaker "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public ProductPlanBreaker getById(int id){
		return get(id);
	}
    public ProductPlanBreaker findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateProductPlanBreaker(ProductPlanBreaker productPlanBreaker) {
		super.update(productPlanBreaker);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductPlanBreaker.class);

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
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductPlanBreaker.class);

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

	public ProductPlanBreaker getBySN(String sfc) {
		return super.getByPropertyEq("serialCode",sfc);
	}
	
	public PaginationSupport findBreakerPage(String code, String sn,String wbs, String status, String startDate, String endDate, int startIndex, int rowsPerPage,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductPlanBreaker.class);

		if (!StringUtils.isBlank(code )) {
			criteria.add(Restrictions.ilike("code", code ,
					MatchMode.START));
		}
		
		if (!StringUtils.isBlank(sn)) {
			criteria.add(Restrictions.ilike("serialCode", sn,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(wbs)) {
			criteria.add(Restrictions.ilike("wbs", wbs,
					MatchMode.START));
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

	public List<ProductPlanBreaker> findListBySwichgearCode(String code) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductPlanBreaker.class);

		if (!StringUtils.isBlank(code )) {
			criteria.add(Restrictions.ilike("code", code ,
			MatchMode.START));
		}
		
	    return  super.findDataListByCriteria(criteria,"serialCode", "ASC");
		
	}
	
	public List<ProductPlanBreaker> findListByWbs(String wbs) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductPlanBreaker.class);

		if (!StringUtils.isBlank(wbs )) {
			criteria.add(Restrictions.ilike("wbs", wbs ,
			MatchMode.START));
		}
		
	    return  super.findDataListByCriteria(criteria,"serialCode", "ASC");
		
	}
    
}
