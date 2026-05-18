package com.proiot.bas.dao;
import java.util.List;
import com.proiot.frame.dao.BaseDao;
import com.proiot.bas.domain.BasDictData;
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
public class BasDictDataDao  extends BaseDao<BasDictData> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM BasDictData "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public BasDictData getById(int id){
		return get(id);
	}
    public BasDictData findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public BasDictData findByNameCn(String nameCn){
    	return super.getByPropertyEq("nameCn",nameCn);
    }
    
    public BasDictData findByValue(String value){
    	return super.getByPropertyEq("value",value);
    }
    
    public void updateBasDictData(BasDictData basDictData) {
		super.update(basDictData);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BasDictData.class);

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
		DetachedCriteria criteria = DetachedCriteria.forClass(BasDictData.class);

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

	public PaginationSupport findLikeCombindToPage(int typeId, int startIndex, int rowsPerPage, String orderProperty,
			String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BasDictData.class);

		
		
		criteria.add(Restrictions.eq("typeId", Integer.valueOf(typeId)));

		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, rowsPerPage, orderProperty, orderDirect);
		return page;
	}

	public List getDataListByTypeCode(String typeCode) {
		return super.ExecuteLocalQuery("select * from bas_dict_data where type_id =(select id from  bas_dict_type where code='"+typeCode+"') order by value", BasDictData.class);
	}
	public List getDataListByTypeCode(String typeCode, String subvalue) {
		return super.ExecuteLocalQuery("select * from bas_dict_data where value='"+ subvalue+ "' and type_id =(select id from  bas_dict_type where code='"+typeCode+"') order by value", BasDictData.class);
	}
	public List getDataListLikeTypeCode(String typeCode) {
		return super.ExecuteLocalQuery("select * from bas_dict_data where type_id  in (select id from  bas_dict_type where code like '"+typeCode+"%')", BasDictData.class);
	}
    
}
