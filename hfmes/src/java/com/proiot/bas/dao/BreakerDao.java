package com.proiot.bas.dao;
import java.util.List;

import com.proiot.frame.dao.BaseDao;
import com.proiot.bas.domain.Breaker;
import com.proiot.bas.domain.Factory;
import com.proiot.security.domain.Organization;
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
public class BreakerDao  extends BaseDao<Breaker> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM Breaker "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public Breaker getById(int id){
		return get(id);
	}
    public Breaker findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateBreaker(Breaker breaker) {
		super.update(breaker);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(Breaker.class);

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
		DetachedCriteria criteria = DetachedCriteria.forClass(Breaker.class);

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
    public List getBreakerList(){
    	return super.ExecuteLocalQuery("select * from breaker order by code",Breaker.class);
    }

	public List getBreakerListByNamecnPrefix(String nameCnPrefix) {
		DetachedCriteria dc = DetachedCriteria
				.forClass(Breaker.class);
		dc.add(Restrictions.ilike("code", nameCnPrefix, MatchMode.START));
		List<Breaker> breakerList =super.findDataListByCriteria(dc, "code","ASC");
		return breakerList;
	}
	
	public void deleteBreakerBySQL(int breakerId){
		super.executeLocalSQL("delete  from breaker_partsconfig where code = (select code from breaker where id="+breakerId+")");
		super.executeLocalSQL("delete  from breaker_seqflow where breaker_code = (select code from breaker where id="+breakerId+")");
		super.executeLocalSQL("delete  from breaker where id="+breakerId);
	}
    
}
