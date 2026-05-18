package com.proiot.switchgear.dao;
import java.util.List;
import com.proiot.frame.dao.BaseDao;
import com.proiot.switchgear.domain.ProductBom;
import com.proiot.switchgear.domain.SwitchgearBom;
import com.proiot.utils.spring.PaginationSupport;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowCallbackHandler;
import org.springframework.stereotype.Repository;
@Repository
public class ProductBomDao  extends BaseDao<ProductBom> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM ProductBom "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public ProductBom getById(int id){
		return get(id);
	}
    public ProductBom findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateProductBom(ProductBom productBom) {
		super.update(productBom);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String seq, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductBom.class);

		if (!StringUtils.isBlank(code )) {
			criteria.add(Restrictions.ilike("code", code ,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(nameCn)) {
			criteria.add(Restrictions.ilike("nameCn", nameCn,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(seq)) {
			criteria.add(Restrictions.ilike("processCode", seq,
					MatchMode.START));
		}

		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, pageSize, orderProperty, orderDirect);
		return page;
	}
    
    public List findAllDataList(String code ,
			String nameCn, String nameEn, 
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductBom.class);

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

	public PaginationSupport findBomCombindToPageForWorker(String serialCode, String seqCode,int startIndex, int rowsPerPage,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductBom.class);
        criteria.add(Restrictions.eq("productSn", serialCode));
        if(StringUtils.isNotBlank(seqCode)) {
            criteria.add(Restrictions.eq("processCode", seqCode));
        }
        
        
        
       
       
		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, rowsPerPage, orderProperty, orderDirect);
		return page;
	}
    
}
