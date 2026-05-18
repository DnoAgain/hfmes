package com.proiot.process.dao;
import java.util.List;

import com.proiot.frame.dao.BaseDao;
import com.proiot.process.domain.ProductWorking;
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
public class ProductWorkingDao  extends BaseDao<ProductWorking> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM ProductWorking "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public ProductWorking getById(int id){
		return get(id);
	}
    public ProductWorking findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateProductWorking(ProductWorking productWorking) {
		super.update(productWorking);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductWorking.class);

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
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductWorking.class);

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
    
    public PaginationSupport findLikeCombindToPageForAccemble( int startIndex, int pageSize) {
        String sqlTotal="select  count(*) from product_working ";
        
        //String sqlList="select  *  from product_plan_detail where  plan_code in (select code from product_plan where status=1 or status=2) ";
        
        
        String sqlList="select  *  from product_working ";
		PaginationSupport page = super.findByLocalSQLToPage(sqlTotal, sqlList, ProductWorking.class,startIndex, pageSize);
        
        	
		return page;
	}

	public void updateSerialCode(String oldSerialCode, String serialCode) {
		super.executeLocalSQL("update product_working set code='"+ serialCode +"' where code='"+oldSerialCode+"'");
		
	}

	public void updateOrderCode(int planDetailId, String orderCode) {
		super.executeLocalSQL("update product_working set order_code='"+ orderCode +"' where plan_detail_id="+planDetailId);
		
	}

	public void updatePlanDetailIdAndOrderNo(int newPlanDetailId, String orderCode, String serialCode) {
		super.executeLocalSQL("update product_working set plan_detail_id="+ newPlanDetailId +"  , order_code='"+orderCode+"' where code='"+serialCode+"'");
		
	}

	public void updateSerialCodeAndOrderCode(int newPlanDetailId, String oldSerialCode, String serialCode,
			String orderCode, String customerNameCn) {
		super.executeLocalSQL("update product_working set plan_detail_id="+ newPlanDetailId 
				+", code='"+serialCode+"'  , order_code='"+orderCode+"' where code='"+oldSerialCode+"'");
		
		
	}
    
}
