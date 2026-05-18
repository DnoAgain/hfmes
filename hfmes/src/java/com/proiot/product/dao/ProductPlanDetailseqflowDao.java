package com.proiot.product.dao;
import java.util.ArrayList;
import java.util.List;

import com.proiot.frame.dao.BaseDao;
import com.proiot.product.domain.ProductPlanDetailseqflow;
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
public class ProductPlanDetailseqflowDao  extends BaseDao<ProductPlanDetailseqflow> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM ProductPlanDetailseqflow "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public ProductPlanDetailseqflow getById(int id){
		return get(id);
	}
    public ProductPlanDetailseqflow findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateProductPlanDetailseqflow(ProductPlanDetailseqflow productPlanDetailseqflow) {
		super.update(productPlanDetailseqflow);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductPlanDetailseqflow.class);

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
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductPlanDetailseqflow.class);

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
    public List getWorkFlowNodes(int planDetailId) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductPlanDetailseqflow.class);
		criteria.add(Restrictions.eq("plandetailId", planDetailId ));
		List list = super.findDataListByCriteria(criteria,
				 null, null);
		return list;
	}
    
    public void deleteWorkFlowByBreaker(int planDetailId){
        String sqlStr = "delete from product_plan_detailseqflow where plandetail_id="+planDetailId;
        executeLocalSQL(sqlStr);
    }

	public List findAllListByPlandetailid(int id) {
		
	return super.ExecuteLocalQuery("select * from product_plan_detailseqflow where plandetail_id="+id+" order by id",ProductPlanDetailseqflow.class);
	}
   /***从计划单明细中查找产品配置的加工流程 ***/
	public String getWorkFlowNodesStringForLoad(int planDetailId, String productCode) {
      String sql= "select array_agg(source.mac_addr) workstations from (select mac_addr from productline_workstation  where is_active=true and code in (select workstation_code  from product_plan_detailseqflow where product_code='"+productCode +"'  and node_type=3  and plandetail_id="+planDetailId+") order by mac_addr) as source ";
		
		String workStationsSql= "?";
		ArrayList<String> fields= new ArrayList<String>();
		fields.add("workstations");
		ArrayList<org.hibernate.type.Type> types= new ArrayList<org.hibernate.type.Type>();
		types.add(StandardBasicTypes.STRING);
		//List arr=ExecuteLocalQueryTest(sql);
		List arr=super.ExecuteLocalQueryWithMaping(sql, fields, types);
		if(arr.size()==0){
		   return "";	
		}else{
			workStationsSql= (String)(arr.get(0));
			}
		
		
		System.out.println("workStationsSql="+workStationsSql);
		if(workStationsSql==null)workStationsSql="";
		if(workStationsSql.length()>2) workStationsSql= workStationsSql.substring(1,workStationsSql.length()-1);
		System.out.println("workStationsSql substring="+workStationsSql);
		return  workStationsSql;
	}
    
}
