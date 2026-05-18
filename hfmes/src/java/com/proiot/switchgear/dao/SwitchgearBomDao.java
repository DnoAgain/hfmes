package com.proiot.switchgear.dao;
import java.util.List;

import com.proiot.frame.dao.BaseDao;
import com.proiot.switchgear.domain.SwitchgearBom;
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
public class SwitchgearBomDao  extends BaseDao<SwitchgearBom> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM SwitchgearBom "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public SwitchgearBom getById(int id){
		return get(id);
	}
    public SwitchgearBom findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateSwitchgearBom(SwitchgearBom switchgearBom) {
		super.update(switchgearBom);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(SwitchgearBom.class);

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
		DetachedCriteria criteria = DetachedCriteria.forClass(SwitchgearBom.class);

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

	public PaginationSupport findBomCombindToPageForWorker(int switchgearId, int startIndex, int rowsPerPage,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(SwitchgearBom.class);
        criteria.add(Restrictions.eq("productId", switchgearId));
        /*criteria.add(Restrictions.sqlRestriction(" material_coding not like '0%' "));
        criteria.add(Restrictions.sqlRestriction(" material_coding not like '1%' "));
        criteria.add(Restrictions.sqlRestriction(" material_coding not like '2%' "));
        criteria.add(Restrictions.sqlRestriction(" material_coding not like '3%' "));
        criteria.add(Restrictions.sqlRestriction(" material_coding not like '4%' "));
        criteria.add(Restrictions.sqlRestriction(" material_coding not like '9%' "));
*/
		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, rowsPerPage, orderProperty, orderDirect);
		return page;
	}
    
}
