package com.proiot.process.dao;
import java.util.List;


import com.proiot.frame.dao.BaseDao;
import com.proiot.process.domain.AlarmHistory;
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
public class AlarmHistoryDao  extends BaseDao<AlarmHistory> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM AlarmHistory "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public AlarmHistory getById(int id){
		return get(id);
	}
    public AlarmHistory findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateAlarmHistory(AlarmHistory alarmHistory) {
		super.update(alarmHistory);
	}
    
    
    public PaginationSupport findLikeCombindToPage(String code ,
    		String factoryCode, String productlineCode,String workstationCode, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(AlarmHistory.class);

		if (!StringUtils.isBlank(code )) {
			criteria.add(Restrictions.ilike("code", code ,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(factoryCode)) {
			criteria.add(Restrictions.ilike("factoryCode", factoryCode,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(productlineCode)) {
			criteria.add(Restrictions.ilike("productlineCode", productlineCode,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(workstationCode)) {
			criteria.add(Restrictions.ilike("workstationCode", workstationCode,
					MatchMode.START));
		}

		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, pageSize, orderProperty, orderDirect);
		return page;
	}
    
    
    
    
    public List findAllDataList(String code ,
			String nameCn, String nameEn, 
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(AlarmHistory.class);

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
    
}
