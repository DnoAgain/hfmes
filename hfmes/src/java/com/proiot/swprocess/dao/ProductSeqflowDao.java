package com.proiot.swprocess.dao;
import java.util.Date;
import java.util.List;
import com.proiot.frame.dao.BaseDao;
import com.proiot.process.domain.ProductTimerecord;
import com.proiot.swprocess.domain.ProductSeqflow;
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
public class ProductSeqflowDao  extends BaseDao<ProductSeqflow> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM ProductSeqflow "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public ProductSeqflow getById(int id){
		return get(id);
	}
    public ProductSeqflow findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateProductSeqflow(ProductSeqflow productSeqflow) {
		super.update(productSeqflow);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductSeqflow.class);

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

		/*PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, pageSize, orderProperty, orderDirect);*/
		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, pageSize, "flowIndex", "ASC");
		return page;
	}
    
    public List findAllDataList(String code ,
			String nameCn, String nameEn, 
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductSeqflow.class);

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

	public ProductSeqflow getProductSeqflow(String code, int flowIndex) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductSeqflow.class);

		if (!StringUtils.isBlank(code )) {
			criteria.add(Restrictions.eq("code", code ));
		}
		
			criteria.add(Restrictions.eq("flowIndex", flowIndex));
		

		List list = super.findDataListByCriteria(criteria,
				 "code", "ASC");
		if(list.size()>0) {
			return (ProductSeqflow)list.get(0);
		}else {
			return null;
		}
	}

	public PaginationSupport getTraceToPage(String sn, int startIndex, int rowsPerPage, String orderProperty,
			String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductSeqflow.class);

		if (!StringUtils.isBlank(sn )) {
			criteria.add(Restrictions.ilike("code", sn ,
					MatchMode.START));
		}
		

		
		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, rowsPerPage, "flowIndex", "ASC");
		return page;
	}

	public List getHistoryList(String wbs, String code, String status, String startDate, String endDate) {
		StringBuffer bf=new StringBuffer(" select * from product_seqflow where  code in (select code from product_plan_switchgear where 1=1 ");
		if(StringUtils.isNotBlank(wbs)) {
			bf.append("  and wbs like '"+wbs +"%'  ");
		}
		if(StringUtils.isNotBlank(code)) {
			bf.append("  and code like '"+code +"%'  ");
		}
		if(StringUtils.isNotBlank(status)) {
			bf.append("  and status="+status);
		}
		if(StringUtils.isNotBlank(startDate)) {
			bf.append("  and actual_start_datetime>=  '"+startDate +"'  ");
		}
		if(StringUtils.isNotBlank(startDate)) {
			bf.append("  and actual_start_datetime<=  '"+endDate +"'  ");
			
		}
		bf.append(")  order by code ,flow_index "  );
		
		System.out.println(bf.toString());
		
		return  super.ExecuteLocalQuery(bf.toString(), ProductSeqflow.class);
		
		
	}

	public ProductSeqflow getWkMacaddrLatest(int workingMacaddr, int productId) {
		String sql= "seect * from product_seqflow where product_id="+productId + "  and  wk_mac_addr="+ workingMacaddr + " order by create_datetime desc limit 1" ;
		List<ProductSeqflow> list=super.ExecuteLocalQuery(sql, ProductSeqflow.class);
		if(list.size()>0) {
			return  list.get(0);
		}else {
			return null;
		}
	}

	public Date getLastestArriveDateForMESUpload(String sn, int wkMacaddr, int workstationId) {
		
			List <ProductSeqflow> list=super.ExecuteLocalQuery("select *  from product_seqflow  where mac_addr="+wkMacaddr+ " and code='"+sn+"' and exit_datetime is null order by arrive_datetime desc limit 1 ", ProductSeqflow.class);
			 if(list!=null && list.size()>0) {
				  return list.get(0).getEnterTime();
			 }else {
				 return null;
			 }
		
	}
    
}
