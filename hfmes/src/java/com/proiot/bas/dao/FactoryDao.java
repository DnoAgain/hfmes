package com.proiot.bas.dao;
import java.util.List;

import com.proiot.frame.dao.BaseDao;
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
public class FactoryDao  extends BaseDao<Factory> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM Factory "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public Factory getById(int id){
		return get(id);
	}
    public Factory findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateFactory(Factory factory) {
		super.update(factory);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(Factory.class);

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
		DetachedCriteria criteria = DetachedCriteria.forClass(Factory.class);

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
    /***return all factory list ***/
    public List getFactoryList(){
    	return super.ExecuteLocalQuery("select * from factory where enable=1 order by code",Factory.class);
    }

	public List getFacListByNamecnPrefix(String nameCnPrefix) {
		DetachedCriteria dc = DetachedCriteria
				.forClass(Factory.class);
		dc.add(Restrictions.ilike("code", nameCnPrefix, MatchMode.START));
		List<Factory> facList =super.findDataListByCriteria(dc, "code","ASC");
		return facList;
	}

	public List getAllFactoryListForAddWorkstation() {
		return super.ExecuteLocalQuery("select * from factory where code in (select factory_code  from productline where code in (select productline_code from productline_sequence) ) order by code",Factory.class);
	}
    
}
