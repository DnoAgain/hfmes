package com.proiot.plc.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;
import com.proiot.frame.dao.BaseDao;
import com.proiot.plc.domain.PlcStatus;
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
public class PlcStatusDao extends BaseDao<PlcStatus> {

	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM PlcStatus " + " WHERE code =?0  ";
		Long count = (Long) super.find(sqlStr, new String[] { code }).listIterator().next();
		return count.intValue();

	}

	public PlcStatus getById(int id) {
		return get(id);
	}

	public PlcStatus findByCode(String code) {
		return super.getByPropertyEq("code", code);
	}

	public void updatePlcStatus(PlcStatus plcStatus) {
		super.update(plcStatus);
	}

	public PaginationSupport findLikeCombindToPage(String code, String nameCn, String nameEn, int startIndex,
			int pageSize, String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(PlcStatus.class);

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
		DetachedCriteria criteria = DetachedCriteria.forClass(PlcStatus.class);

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

	public PlcStatus getByMacAddr(int macAddr) {
		
		DetachedCriteria criteria = DetachedCriteria.forClass(PlcStatus.class);

		criteria.add(Restrictions.eq("macAddr", macAddr));
		List list = super.findDataListByCriteria(criteria, "id", "ASC");
		if (list.size() > 0)
			return (PlcStatus) list.get(0);
		else
			return null;
	}

	public PlcStatus getByPlatformCode(int platformCode) {
		if(platformCode<1000 || platformCode>3000) return  null;
		DetachedCriteria criteria = DetachedCriteria.forClass(PlcStatus.class);

		criteria.add(Restrictions.eq("platformCode", platformCode));
		List list = super.findDataListByCriteria(criteria, "id", "ASC");
		if (list.size() > 0)
			return (PlcStatus) list.get(0);
		else
			return null;
	}
	
    public Connection getConnection() throws SQLException {
        // 配置数据库连接
        return DriverManager.getConnection(
            "jdbc:postgresql://127.0.0.1:5432/xmhf", // 替换为您的数据库信息
            "proiotsmart", 
            "smartproiot"
        );
    }

}
