package com.proiot.process.dao;
import java.util.ArrayList;
import java.util.List;

import com.proiot.frame.dao.BaseDao;
import com.proiot.process.domain.WarnRecordMonitor;
import com.proiot.process.domain.WorkstationMonitor;
import com.proiot.process.domain.WorkstationProduct;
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
public class WorkstationProductDao  extends BaseDao<WorkstationProduct> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM WorkstationProduct "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public WorkstationProduct getById(int id){
		return get(id);
	}
    public WorkstationProduct findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public WorkstationProduct findByWorkstationcode(String workstationCode){
    	//return super.getByPropertyEq("workstationCode",workstationCode);
    	return super.getByPropertyEq("workstation.code",workstationCode);
    }
    public void updateWorkstationProduct(WorkstationProduct workstationProduct) {
		super.update(workstationProduct);
	}
    public PaginationSupport findLikeCombindToPage(String code ,String nameCn,String nameEn,
			String factoryCode, String productlineCode, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(WorkstationProduct.class);

		if (!StringUtils.isBlank(code )) {
			criteria.add(Restrictions.ilike("code", code ,
					MatchMode.START));
		}
		System.out.println("workstationsearch factoryCode="+factoryCode+",productlineCode="+productlineCode);
		if (!StringUtils.isBlank(nameCn)) {
			criteria.add(Restrictions.ilike("nameCn", nameCn,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(nameEn)) {
			criteria.add(Restrictions.ilike("nameEn", nameEn,
					MatchMode.START));
		}
//		if (!StringUtils.isBlank(factoryCode)) {
//			criteria.add(Restrictions.eq("factoryCode", factoryCode));
//		}
		if (!StringUtils.isBlank(productlineCode)) {
			criteria.add(Restrictions.eq("productlineCode", productlineCode));
		}

		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, pageSize, orderProperty, orderDirect);
		return page;
	}
    
    public PaginationSupport findLikeCombindToPage(String code ,String nameCn,String nameEn,
			 int startIndex, int pageSize,String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(WorkstationProduct.class);

		if (!StringUtils.isBlank(code )) {
			criteria.add(Restrictions.ilike("code", code ,
					MatchMode.START));
		}

		if (!StringUtils.isBlank(nameCn)) {
			criteria.add(Restrictions.eq("nameCn", nameCn));
		}
		if (!StringUtils.isBlank(nameEn)) {
			criteria.add(Restrictions.eq("nameEn", nameEn));
		}


		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, pageSize, orderProperty, orderDirect);
		return page;
	}
    
    public List findAllDataList(String code ,
			String nameCn, String nameEn, 
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(WorkstationProduct.class);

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

	public List findAllProducttimerecord() {
		return super.ExecuteLocalQuery("select * from workstation_product order by workstation_code", WorkstationProduct.class);
	}

	public List searchWorkstationProduct(String code, String workstationcode) {
		return super.ExecuteLocalQuery("select * from workstation_product where code='"+code
				+"' and workstation_code='"+workstationcode+"'", WorkstationProduct.class);
	}

	public List getWorkstationMonitor() {
		String queryString= "select workstation_code wkcode, code from workstation_product  order by code";
		ArrayList<String> fields= new ArrayList<String>();
		ArrayList<org.hibernate.type.Type> types= new ArrayList<org.hibernate.type.Type>();
		List<WarnRecordMonitor> retList=super.ExecuteLocalQueryWithMappingResult(queryString, fields, types, WorkstationMonitor.class);
		return retList;
	}

	public void clearProduct(String serialCode) {
		super.executeLocalSQL("update workstation_product set code='' where code='"+serialCode +"'");
		
	}
    
}
