package com.proiot.qc.dao;
import java.util.List;
import com.proiot.frame.dao.BaseDao;
import com.proiot.qc.domain.QcMesItem;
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
public class QcMesItemDao  extends BaseDao<QcMesItem> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM QcMesItem "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public QcMesItem getById(int id){
		return get(id);
	}
    public QcMesItem findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateQcMesItem(QcMesItem qcMesItem) {
		super.update(qcMesItem);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(QcMesItem.class);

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
		DetachedCriteria criteria = DetachedCriteria.forClass(QcMesItem.class);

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

	public PaginationSupport getQcMesItemPage(String sn, String processCode, int startIndex, int rowsPerPage,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(QcMesItem.class);
        
		if (!StringUtils.isBlank(sn )) {
			criteria.add(Restrictions.ilike("sn", sn ,
					MatchMode.START));
		}else {
			criteria.add(Restrictions.ilike("sn", "-1" ,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(processCode)) {
			criteria.add(Restrictions.ilike("processCode", processCode,
					MatchMode.START));
		}
		

		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, rowsPerPage, orderProperty, orderDirect);
		return page;
	}

	public List getQcMesItemList(String sn, String processCode,  String orderProperty,
			String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(QcMesItem.class);

		if (!StringUtils.isBlank(processCode )) {
			criteria.add(Restrictions.ilike("processCode", processCode ,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(sn)) {
			criteria.add(Restrictions.ilike("sn", sn,
					MatchMode.START));
		}else {
			criteria.add(Restrictions.ilike("sn", "-1",
					MatchMode.START));
		}
		
		System.out.println("getQcMesItemList order propery="+orderProperty +","+orderDirect);
		List list = super.findDataListByCriteria(criteria,
				 orderProperty, orderDirect);
		return list;
	}
    
}
