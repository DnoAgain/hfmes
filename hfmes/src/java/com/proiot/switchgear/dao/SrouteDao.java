package com.proiot.switchgear.dao;

import java.util.List;
import com.proiot.frame.dao.BaseDao;
import com.proiot.switchgear.domain.Sroute;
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
public class SrouteDao extends BaseDao<Sroute> {

	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM Sroute " + " WHERE code =?  ";
		Long count = (Long) super.find(sqlStr, new String[] { code }).listIterator().next();
		return count.intValue();

	}

	public Sroute getById(int id) {
		return get(id);
	}

	public Sroute findByCode(String code) {
		return super.getByPropertyEq("code", code);
	}

	public void updateSroute(Sroute sroute) {
		super.update(sroute);
	}

	public PaginationSupport findLikeCombindToPage(String code, String nameCn, String nameEn, int startIndex,
			int pageSize, String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(Sroute.class);

		if (!StringUtils.isBlank(code)) {
			criteria.add(Restrictions.ilike("code", code, MatchMode.START));
		}
		if (!StringUtils.isBlank(nameCn)) {
			criteria.add(Restrictions.ilike("nameCn", nameCn, MatchMode.START));
		}
		if (!StringUtils.isBlank(nameEn)) {
			criteria.add(Restrictions.ilike("nameEn", nameEn, MatchMode.START));
		}

		PaginationSupport page = super.findByCriteriaToPage(criteria, startIndex, pageSize, orderProperty, orderDirect);
		return page;
	}

	public List findAllDataList(String code, String nameCn, String nameEn, String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(Sroute.class);

		if (!StringUtils.isBlank(code)) {
			criteria.add(Restrictions.ilike("code", code, MatchMode.START));
		}
		if (!StringUtils.isBlank(nameCn)) {
			criteria.add(Restrictions.ilike("nameCn", nameCn, MatchMode.START));
		}
		if (!StringUtils.isBlank(nameEn)) {
			criteria.add(Restrictions.ilike("nameEn", nameEn, MatchMode.START));
		}

		List list = super.findDataListByCriteria(criteria, orderProperty, orderDirect);
		return list;
	}

	public Sroute findBySerialTypeId(int serialType) {
		DetachedCriteria criteria = DetachedCriteria.forClass(Sroute.class);

		criteria.add(Restrictions.eq("serialType", serialType));

		List<Sroute> list = super.findDataListByCriteria(criteria, "id", "ASC");
		if (list.size() > 0) {
			return list.get(0);
		} else {
			return null;
		}

	}

	public Sroute getByCategory(String category, float ratedVoltage) {
		DetachedCriteria criteria = DetachedCriteria.forClass(Sroute.class);

		criteria.add(Restrictions.eq("category", category));
		criteria.add(Restrictions.eq("ratedVoltage", ratedVoltage));
		List<Sroute> list = super.findDataListByCriteria(criteria, "id", "ASC");
		if (list.size() > 0) {
			return list.get(0);
		} else {
			return null;
		}
	}

	public Sroute getByCategory(String category) {
		DetachedCriteria criteria = DetachedCriteria.forClass(Sroute.class);

		criteria.add(Restrictions.eq("category", category));
		
		List<Sroute> list = super.findDataListByCriteria(criteria, "id", "ASC");
		if (list.size() > 0) {
			return list.get(0);
		} else {
			return null;
		}
	}

}
