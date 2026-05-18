package com.proiot.product.dao;
import java.util.List;

import com.proiot.frame.dao.BaseDao;
import com.proiot.product.domain.ProductPlanDetailOutput;
import com.proiot.utils.spring.PaginationSupport;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Property;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowCallbackHandler;
import org.springframework.stereotype.Repository;
@Repository
public class ProductPlanDetailOutputDao  extends BaseDao<ProductPlanDetailOutput> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM ProductPlanDetailOutput "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public ProductPlanDetailOutput getById(int id){
		return get(id);
	}
    public ProductPlanDetailOutput findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    
    public ProductPlanDetailOutput findByCodeAndWorkStation(String serialCode, String workstationCode){
    	String sql="select * from product_plan_detail_output where serial_no='"+ serialCode +"' and serial_no in (select code from workstation_product where workstation_code='"+workstationCode+"')";
    	System.out.println("findByCodeAndWorkStation="+sql);
    	List<ProductPlanDetailOutput> list= super.ExecuteLocalQuery("select * from product_plan_detail_output where serial_no='"+ serialCode +"' and serial_no in (select code from workstation_product where workstation_code='"+workstationCode+"')",  ProductPlanDetailOutput.class);
    	if(list.size()<1)return null;
    	return list.get(0);
    	
    }
    public void updateProductPlanDetailOutput(ProductPlanDetailOutput productPlanDetailOutput) {
		super.update(productPlanDetailOutput);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductPlanDetailOutput.class);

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
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductPlanDetailOutput.class);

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

	
	
	
	public PaginationSupport findLikeCombindToPageByLocalSQL(String code,
			String plancode, String ordercode,String offline, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		
		String sqlTotal = "select count(*) from product_plan_detail_output where 1=1 ";
		String sqlList= "select * from product_plan_detail_output where 1=1 ";
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductPlanDetailOutput.class);

		if (!StringUtils.isBlank(code )) {
			sqlTotal = sqlTotal + " and  serial_no like '"+code +"%'";
			sqlList = sqlList+ " and  serial_no like '"+code +"%'";
		}
		if (!StringUtils.isBlank(plancode)) {
			sqlTotal = sqlTotal + " and  plan_code like '"+plancode +"%'";
			sqlList = sqlList+ " and  plan_code like '"+plancode +"%'";
		}
		
		if (!StringUtils.isBlank(offline)) {
				sqlTotal = sqlTotal + " and completed="+Integer.valueOf(offline).intValue();
				sqlList  = sqlList + " and completed="+Integer.valueOf(offline).intValue();
		}
		
		if (!StringUtils.isBlank(ordercode)) {
			sqlTotal = sqlTotal + " and plan_detail_id in ( select  id from product_plan_detail where order_no like '"+ordercode + "%')";
			sqlList  = sqlList + " and plan_detail_id in ( select  id from product_plan_detail where order_no like '"+ordercode + "%')";
		}
		if (!StringUtils.isBlank(orderProperty)){
			String pstr=" serial_no ";
			if(orderProperty.equals("code")){
				pstr= "serial_no";
			}
			
			if(orderProperty.equals("productCode")){
				pstr= "product_code";
			}
			
			if(orderProperty.equals("planCode")){
				pstr= "plan_code";
			}
			if(orderProperty.equals("createDatetime")){
				pstr="create_Datetime";
			}
			if(orderProperty.equals("completeDatetime")){
				pstr="complete_Datetime";
			}
			
			sqlList = sqlList +" order by " + pstr + " " + orderDirect;
		}

		PaginationSupport page = super.findByLocalSQLToPage(sqlTotal, sqlList, ProductPlanDetailOutput.class, startIndex, pageSize);
		return page;
	}
	
	
	
	public PaginationSupport getDayProductByLocalSQL(String productDate, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		
		String sqlTotal = "select count(*) from product_plan_detail_output where 1=1 ";
		String sqlList= "select * from product_plan_detail_output where 1=1 ";
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductPlanDetailOutput.class);

		
		
		if (!StringUtils.isBlank(productDate)) {
			productDate=productDate.replaceAll("/", "-");
			
			sqlTotal = sqlTotal + " and  date(complete_datetime)= '"+productDate + "'";
			sqlList  = sqlList + " and  date(complete_datetime)= '"+productDate + "'";
		}
		
		
		if (!StringUtils.isBlank(orderProperty)){
			String pstr=" serial_no ";
			if(orderProperty.equals("code")){
				pstr= "serial_no";
			}
			
			if(orderProperty.equals("productCode")){
				pstr= "product_code";
			}
			
			if(orderProperty.equals("planCode")){
				pstr= "plan_code";
			}
			if(orderProperty.equals("createDatetime")){
				pstr="create_Datetime";
			}
			if(orderProperty.equals("completeDatetime")){
				pstr="complete_Datetime";
			}
			
			sqlList = sqlList +" order by " + pstr + " " + orderDirect;
		}else{
			sqlList = sqlList +" order by  plan_code asc " ;
		}

		PaginationSupport page = super.findByLocalSQLToPage(sqlTotal, sqlList, ProductPlanDetailOutput.class, startIndex, pageSize);
		return page;
	}
	
	
	public List getDayProductListByLocalSQL(String productDate, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		
		
		String sqlList= "select * from product_plan_detail_output where 1=1 ";
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductPlanDetailOutput.class);

		
		
		if (!StringUtils.isBlank(productDate)) {
			productDate=productDate.replaceAll("/", "-");
			
			sqlList  = sqlList + " and  date(complete_datetime)= '"+productDate + "'";
		}
		
		
		if (!StringUtils.isBlank(orderProperty)){
			String pstr=" serial_no ";
			if(orderProperty.equals("code")){
				pstr= "serial_no";
			}
			
			if(orderProperty.equals("productCode")){
				pstr= "product_code";
			}
			
			if(orderProperty.equals("planCode")){
				pstr= "plan_code";
			}
			if(orderProperty.equals("createDatetime")){
				pstr="create_Datetime";
			}
			if(orderProperty.equals("completeDatetime")){
				pstr="complete_Datetime";
			}
			
			sqlList = sqlList +" order by " + pstr + " " + orderDirect;
		}else{
			sqlList = sqlList +" order by  plan_code asc " ;
		}
		
		List list = super.findByLocalSQLToList( sqlList, ProductPlanDetailOutput.class);
        
		return  list;
	}
	

	public List findAllDataByPlandetailid(String plandetailid) {
		int id=Integer.parseInt(plandetailid);
		return super.ExecuteLocalQuery("select * from product_plan_detail_output where plan_detail_id="+id+" order by code", ProductPlanDetailOutput.class);
	}

	public PaginationSupport findLikeCombindToPage3(String code, String nameCn,
			String nameEn, String detailId, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {

		DetachedCriteria criteria = DetachedCriteria.forClass(ProductPlanDetailOutput.class);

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
		
		if (!StringUtils.isBlank(detailId )) {			
			criteria.add(Restrictions.eq("planDetail.id", Integer.parseInt(detailId)));
		}

		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, pageSize, orderProperty, orderDirect);
		return page;
	}
	public PaginationSupport findLikeCombindToPage4(String code, String nameCn,
			String nameEn, String detailId, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {

		DetachedCriteria criteria = DetachedCriteria.forClass(ProductPlanDetailOutput.class);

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
		
		if (!StringUtils.isBlank(detailId )) {			
			criteria.add(Restrictions.eq("planDetail.id", Integer.parseInt(detailId)));
		}
		criteria.add(Restrictions.or(Restrictions.ne("completeDatetime", null), Property.forName("completeDatetime").isNotNull())); 
		//completeDatetime
		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, pageSize, orderProperty, orderDirect);
		return page;
	}
	public PaginationSupport findLikeCombindToPage5(String code, String nameCn,
			String nameEn, String detailId, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {

		DetachedCriteria criteria = DetachedCriteria.forClass(ProductPlanDetailOutput.class);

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
		
		if (!StringUtils.isBlank(detailId )) {			
			criteria.add(Restrictions.eq("planDetail.id", Integer.parseInt(detailId)));
		}
		criteria.add(Restrictions.or(Restrictions.ne("completeDatetime", null), Property.forName("completeDatetime").isNull())); 
		//completeDatetime
		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, pageSize, orderProperty, orderDirect);
		return page;
	}

	public int getWorkingQty() {
		String sqlStr = "  select  count(*) FROM ProductPlanDetailOutput "
				+ " WHERE completed =0  ";
		Long count = (Long) super
				.find(sqlStr, null)
				.listIterator().next();
		return count.intValue();
	}

	public int getTodayCompletedQty() {
		String sqlStr = "  select  count(*) FROM ProductPlanDetailOutput "
				+ " WHERE complete_datetime >current_date  ";
		Long count = (Long) super
				.find(sqlStr, null)
				.listIterator().next();
		return count.intValue();
	}

	public int getCountByPlanDetaiId(Integer planDetailId) {
		String sqlStr = "  select  count(*) FROM ProductPlanDetailOutput "
				+ " WHERE plan_detail_id="+planDetailId;
		Long count = (Long) super
				.find(sqlStr, null)
				.listIterator().next();
		return count.intValue();
	}

	
    
}
