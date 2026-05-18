package com.proiot.product.dao;
import java.util.ArrayList;
import java.util.List;
import com.proiot.frame.dao.BaseDao;
import com.proiot.product.domain.ProductParameters;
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
public class ProductParametersDao  extends BaseDao<ProductParameters> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM ProductParameters "
				+ " WHERE code =?0  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public ProductParameters getById(int id){
		return get(id);
	}
    public ProductParameters findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateProductParameters(ProductParameters productParameters) {
		super.update(productParameters);
	}
    public PaginationSupport findLikeCombindToPage(String planCode,String code ,
			String nameCn,  int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductParameters.class);

		if (!StringUtils.isBlank(code )) {
			criteria.add(Restrictions.ilike("code", code ,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(nameCn)) {
			criteria.add(Restrictions.ilike("nameCn", nameCn,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(planCode)) {
			criteria.add(Restrictions.ilike("planCode", planCode,
					MatchMode.START));
		}

		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, pageSize, orderProperty, orderDirect);
		return page;
	}
    
    public List findAllDataList(String code ,
			String nameCn, String nameEn, 
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductParameters.class);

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

	public List findAllDataByProductCode(String productCode, String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductParameters.class);

		if (!StringUtils.isBlank(productCode )) {
			criteria.add(Restrictions.ilike("productCode", productCode ,
					MatchMode.START));
		}
		

		List list = super.findDataListByCriteria(criteria,
				 orderProperty, orderDirect);
		return list;
	}

	public ProductParameters getByPlanCodeAndFeatureCode(String planCode, String featureCode) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductParameters.class);

		if (!StringUtils.isBlank(planCode )) {
			criteria.add(Restrictions.eq("planCode", planCode ));
		}
		if (!StringUtils.isBlank(featureCode )) {
			criteria.add(Restrictions.eq("code", featureCode ));
		}

		List list = super.findDataListByCriteria(criteria,
				 "code", "ASC");
		if(list.size()==0) {
			return new ProductParameters();
		}else {
			return (ProductParameters)list.get(0);
		}
	}

	
    
}
