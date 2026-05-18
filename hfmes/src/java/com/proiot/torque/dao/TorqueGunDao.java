package com.proiot.torque.dao;

import java.util.List;

import com.proiot.bas.domain.ProductlineSequence;
import com.proiot.frame.dao.BaseDao;
import com.proiot.torque.domain.TorqueGun;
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
public class TorqueGunDao extends BaseDao<TorqueGun> {

	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM TorqueGun " + " WHERE code =?  ";
		Long count = (Long) super.find(sqlStr, new String[] { code }).listIterator().next();
		return count.intValue();

	}

	public TorqueGun getById(int id) {
		return get(id);
	}

	public TorqueGun findByCode(String code) {
		return super.getByPropertyEq("code", code);
	}
	
	public TorqueGun findByTask(String task) {
		return super.getByPropertyEq("gunPset", task);
	}

	public void updateTorqueGun(TorqueGun torqueGun) {
		super.update(torqueGun);
	}

	public PaginationSupport findLikeCombindToPage(String code, String nameCn, String nameEn, int startIndex,
			int pageSize, String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(TorqueGun.class);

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
		DetachedCriteria criteria = DetachedCriteria.forClass(TorqueGun.class);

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

	public List getAllGunData() {
		return super.ExecuteLocalQuery("select * from torque_gun order by code desc ", TorqueGun.class);
	}

}
