package com.proiot.work.dao;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import com.proiot.frame.dao.BaseDao;
import com.proiot.work.domain.MesIssue;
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
public class MesIssueDao  extends BaseDao<MesIssue> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM MesIssue "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public MesIssue getById(int id){
		return get(id);
	}
    public MesIssue findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateMesIssue(MesIssue mesIssue) {
		super.update(mesIssue);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String wbs,  int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(MesIssue.class);

		if (!StringUtils.isBlank(code )) {
			criteria.add(Restrictions.ilike("code", code ,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(wbs)) {
			criteria.add(Restrictions.ilike("wbs", wbs,
					MatchMode.START));
		}
		ArrayList<String> orderProperties =new ArrayList<String>();
		orderProperties.add("wbs");
		orderProperties.add("code");
		ArrayList<String> orderDirecties= new ArrayList<String>();
		orderDirecties.add("ASC");
		orderDirecties.add("ASC");
		
		
		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, pageSize, orderProperties,  orderDirecties);
		
		/*PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, pageSize, orderProperty, orderDirect);*/
		return page;
	}
    
    public List findAllDataList(String code ,
			String nameCn, String nameEn, 
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(MesIssue.class);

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
