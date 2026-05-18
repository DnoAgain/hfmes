package com.proiot.bas.dao;
import java.util.List;

import com.proiot.frame.dao.BaseDao;
import com.proiot.bas.domain.Breaker;
import com.proiot.bas.domain.ProductlineSequence;
import com.proiot.bas.domain.ProductlineWorkstation;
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
public class ProductlineSequenceDao  extends BaseDao<ProductlineSequence> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM ProductlineSequence "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
	
	public int getProductlineSequenceCountByProductline(String productlineCode) {
		String sqlStr = "  select  count(*) FROM ProductlineSequence "
				+ " WHERE productlineCode =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { productlineCode })
				.listIterator().next();
		return count.intValue();

	}
    
    public ProductlineSequence getById(int id){
		return get(id);
	}
    public ProductlineSequence findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateProductlineSequence(ProductlineSequence productlineSequence) {
		super.update(productlineSequence);
	}
    public PaginationSupport findLikeCombindToPage(String productlineCode,String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductlineSequence.class);
		if (!StringUtils.isBlank(productlineCode )) {
			criteria.add(Restrictions.eq("productlineCode", productlineCode));
		}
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
		System.out.println("ProductlineSequenceDao findLikeCombindToPage orderProperty="+orderProperty);
		if (StringUtils.isBlank(orderProperty)) {
			
			orderProperty="macAddr";
			orderDirect="ASC";
			System.out.println("ProductlineSequenceDao findLikeCombindToPage orderProperty11="+orderProperty);
		}
		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, pageSize, orderProperty, orderDirect);
		return page;
	}
    
    public List findAllDataList(String code ,
			String nameCn, String nameEn, 
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductlineSequence.class);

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
    public List getProductlinesequenceList(){
    	return super.ExecuteLocalQuery("select * from productline_sequence order by code",ProductlineSequence.class);
    }
    
    public List getProductlinesequenceListByLineCode(String productlineCode,short level){
    	return super.ExecuteLocalQuery("select * from productline_sequence  where  level<="+level +"  and productline_code='"+productlineCode+"'  order by mac_addr",ProductlineSequence.class);
    }
    
    
}
