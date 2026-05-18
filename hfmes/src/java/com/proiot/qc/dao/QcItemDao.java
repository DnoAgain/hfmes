package com.proiot.qc.dao;
import java.util.ArrayList;
import java.util.List;
import com.proiot.frame.dao.BaseDao;
import com.proiot.qc.domain.QcItem;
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
public class QcItemDao  extends BaseDao<QcItem> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM QcItem "
				+ " WHERE code =?0  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public QcItem getById(int id){
		return get(id);
	}
    public QcItem findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateQcItem(QcItem qcItem) {
		super.update(qcItem);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String categoryId, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(QcItem.class);

		if (!StringUtils.isBlank(code )) {
			criteria.add(Restrictions.ilike("code", code ,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(nameCn)) {
			criteria.add(Restrictions.ilike("nameCn", nameCn,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(categoryId) && !categoryId.equalsIgnoreCase("-1")) {
			criteria.add(Restrictions.eq("categoryId", Integer.valueOf(categoryId))
					);
		}
		
		orderProperty="seqIndex";
		orderDirect="ASC";

		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, pageSize, orderProperty, orderDirect);
		return page;
	}
    
    public List findAllDataList(String code ,
			String nameCn, String nameEn, 
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(QcItem.class);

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

	public List<QcItem> getListByCodeLike(String prefix) {
		DetachedCriteria criteria = DetachedCriteria.forClass(QcItem.class);

		if (!StringUtils.isBlank(prefix )) {
			criteria.add(Restrictions.ilike("code", prefix ,
					MatchMode.START));
		}else {
			return (new ArrayList());
		}
		

		List list = super.findDataListByCriteria(criteria,
				 "code", "ASC");
		return list;
	}

	public PaginationSupport findLikeCombindToPage(String categoryId, int startIndex, int rowsPerPage,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(QcItem.class);

		if (!StringUtils.isBlank(categoryId )) {
			criteria.add(Restrictions.eq("categoryId", Integer.valueOf(categoryId)));
			orderProperty="seqIndex";
			orderDirect="ASC";
		}
		
		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, rowsPerPage, orderProperty, orderDirect);
		return page;
	}

	public List findAllDataList(int categoryId, String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(QcItem.class);

		
		criteria.add(Restrictions.eq("categoryId", categoryId));
		
		

		List list = super.findDataListByCriteria(criteria,
				 "code", "ASC");
		return list;
	}
    
}
