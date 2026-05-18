package com.proiot.security.dao;

import java.util.List;

import com.proiot.frame.dao.BaseDao;
import com.proiot.security.domain.EMS;
import com.proiot.security.domain.Organization;
import com.proiot.security.domain.User;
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
public class EmsDao  extends BaseDao<EMS> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM Ems "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public EMS getById(int id){
		return get(id);
	}
    public EMS findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateEMS(EMS ems) {
		super.update(ems);
	}
    public PaginationSupport findLikeCombindToPage(String organizationCode,
			String organizationNameCn, String organizationNameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(EMS.class);

		if (!StringUtils.isBlank(organizationCode)) {
			criteria.add(Restrictions.ilike("code", organizationCode,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(organizationNameCn)) {
			criteria.add(Restrictions.ilike("nameCn", organizationNameCn,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(organizationNameEn)) {
			criteria.add(Restrictions.ilike("nameEn", organizationNameEn,
					MatchMode.START));
		}

		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, pageSize, orderProperty, orderDirect);
		return page;
	}
    
    public List findAllDataList(String organizationCode,
			String organizationNameCn, String organizationNameEn, 
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(EMS.class);

		if (!StringUtils.isBlank(organizationCode)) {
			criteria.add(Restrictions.ilike("code", organizationCode,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(organizationNameCn)) {
			criteria.add(Restrictions.ilike("nameCn", organizationNameCn,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(organizationNameEn)) {
			criteria.add(Restrictions.ilike("nameEn", organizationNameEn,
					MatchMode.START));
		}

		List list = super.findDataListByCriteria(criteria,
				 orderProperty, orderDirect);
		return list;
	}
    
}
