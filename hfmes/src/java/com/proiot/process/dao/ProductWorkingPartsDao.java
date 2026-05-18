package com.proiot.process.dao;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import com.proiot.frame.dao.BaseDao;
import com.proiot.process.domain.ProductWorkingHistory;
import com.proiot.process.domain.ProductWorkingParts;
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
public class ProductWorkingPartsDao  extends BaseDao<ProductWorkingParts> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM ProductWorkingParts "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public ProductWorkingParts getById(int id){
		return get(id);
	}
    public ProductWorkingParts findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateProductWorkingParts(ProductWorkingParts productWorkingParts) {
		super.update(productWorkingParts);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductWorkingParts.class);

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
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductWorkingParts.class);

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
    
    public PaginationSupport  findCombindToPageForAccemble(String serialCode, int startIndex, int pageSize, String orderProperty, String orderDirect){
		
		 String sqlTotal="select count(*) from product_working_parts where  code ='"+serialCode+"'";
	        
	     String sqlList="select * from product_working_parts where  code ='"+serialCode+"'";
		 PaginationSupport page = super.findByLocalSQLToPage(sqlTotal, sqlList, ProductWorkingParts.class,startIndex, pageSize);
	        
	        	
		return page;
	}
    
    public PaginationSupport  findCombindToPageForAccemble(String workstationCode, String serialCode, int startIndex, int pageSize, String orderProperty, String orderDirect){
		
		 String sqlTotal="select count(*) from product_working_parts where  code ='"+serialCode+"' and position('"+workstationCode+"'  in load_location_code)>0";
	        
	     String sqlList="select * from product_working_parts where  code ='"+serialCode+"'  and position('"+workstationCode+"'  in load_location_code)>0";
		 PaginationSupport page = super.findByLocalSQLToPage(sqlTotal, sqlList, ProductWorkingParts.class,startIndex, pageSize);
	        
	        	
		return page;
	}

	public void deleteByProductSerialCode(String serialCode) {
		// TODO Auto-generated method stub
		
		super.executeLocalSQL("delete from  product_working_parts where code='"+serialCode+"'");
		
	}

	public ProductWorkingParts findByPollCode(String partSerialCode) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductWorkingParts.class);
       	criteria.add(Restrictions.ilike("partSerialCodes", partSerialCode,
				MatchMode.ANYWHERE));
       	List list= super.findByCriteria(criteria);
       	if(list.size()<1) return null;
       	else return (ProductWorkingParts)list.get(0);
	}

	public void updateSerialCode(String oldSerialCode, String serialCode) {
		super.executeLocalSQL("update product_working_parts set code='"+serialCode+"' where code='"+oldSerialCode+"'");
		
		
	}

	public void updateOrderode(int planDetailId, String orderCode) {
		super.executeLocalSQL("update product_working_parts  set order_code='"+ orderCode +"' where plan_detail_id="+planDetailId);
		
	}

	public void updatePlanDetailIdAndOrderNo( int newPlanDetailId, String orderCode, String serialCode) {
		super.executeLocalSQL("update product_working_parts set plan_detail_id="+ newPlanDetailId +"  , order_code='"+orderCode+"' where code='"+serialCode+"'");
		
		
	}

	public void updateSerialCodeAndOrderCode(int newPlanDetailId, String oldSerialCode, String serialCode,
			String orderCode) {
		super.executeLocalSQL("update product_working_parts set plan_detail_id="+ newPlanDetailId +"  , order_code='"+orderCode+"', code='"+ serialCode
				+ "' where code='"+oldSerialCode+"'");
		
		
	}

    
}
