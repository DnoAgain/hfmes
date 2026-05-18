package com.proiot.security.dao;
import java.util.List;

import com.proiot.frame.dao.BaseDao;
import com.proiot.security.domain.Depart;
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
public class DepartsDao  extends BaseDao<Depart> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM Departs "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public Depart getById(int id){
		return get(id);
	}
    public Depart findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateDeparts(Depart departs) {
		super.update(departs);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(Depart.class);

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
		DetachedCriteria criteria = DetachedCriteria.forClass(Depart.class);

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
    
    public List getNodeChildren(String parentCode){
  	  return  super.getResultListByPropertyEq("parentCode", parentCode);
  }
    /*** check the count of users under depart code ***/
	public int getUsersCountByDepart(String departCode) {
		// TODO Auto-generated method stub
		
		String sqlStr = "  select  count(*) FROM UserDepart "
				+ " WHERE departCode =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { departCode })
				.listIterator().next();
		return count.intValue();
		
	}
  
    
}
