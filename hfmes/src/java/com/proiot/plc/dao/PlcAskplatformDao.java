package com.proiot.plc.dao;
import java.util.List;
import com.proiot.frame.dao.BaseDao;
import com.proiot.plc.domain.PlcAskplatform;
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
public class PlcAskplatformDao  extends BaseDao<PlcAskplatform> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM PlcAskplatform "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public PlcAskplatform getById(int id){
		return get(id);
	}
    public PlcAskplatform findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updatePlcAskplatform(PlcAskplatform plcAskplatform) {
		super.update(plcAskplatform);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(PlcAskplatform.class);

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
		DetachedCriteria criteria = DetachedCriteria.forClass(PlcAskplatform.class);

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

	public PlcAskplatform getPlcAskplatformByMac(int askMacaddr) {
		String sql="select * from plc_askplatform where status<2  and ask_macaddr="+askMacaddr + " order by create_datetime desc limit 1 ";
		List<PlcAskplatform> list=super.ExecuteLocalQuery(sql, PlcAskplatform.class);
		if(list.size()>0) {
			 return  list.get(0);
		}else {
			return null;
		}
		
		
	}

	public PaginationSupport findLikeCombindToPage2(String askMacaddr, String platformType, String status,
			int startIndex, int rowsPerPage, String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(PlcAskplatform.class);

		if (!StringUtils.isBlank(askMacaddr )) {
			criteria.add(Restrictions.eq("askMacaddr", Integer.valueOf(askMacaddr)));
		}
		if (!StringUtils.isBlank(platformType)) {
			int stype=Integer.valueOf(platformType);
			if(stype==1 || stype==2)
			criteria.add(Restrictions.eq("platformType", stype));
		}
		if (!StringUtils.isBlank(status)) {
			int s= Integer.valueOf(status);
			if(s>=0 && s<=2)
			criteria.add(Restrictions.eq("status", s));
		}
		if(StringUtils.isBlank(orderProperty)) {
			orderProperty="createDatetime";
			orderDirect="DESC";
		}

		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, rowsPerPage, orderProperty, orderDirect);
		return page;
	}
    
}
