package com.proiot.qa.dao;
import java.util.List;
import com.proiot.frame.dao.BaseDao;
import com.proiot.qa.domain.QaTemplateCategory;
import com.proiot.utils.spring.PaginationSupport;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowCallbackHandler;
import org.springframework.stereotype.Repository;
@Repository
public class QaTemplateCategoryDao  extends BaseDao<QaTemplateCategory> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM QaTemplateCategory "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public QaTemplateCategory getById(int id){
		return get(id);
	}
    public QaTemplateCategory findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateQaTemplateCategory(QaTemplateCategory qaTemplateCategory) {
		super.update(qaTemplateCategory);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		
		
		/*PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, pageSize, null, null);*/
		String sqltotal="select count(*) from qa_template_category";
		String sql="select * from qa_template_category";
		if(StringUtils.isNotBlank(code)) {
			sqltotal =sqltotal+" where code like '"+code+"%' ";
			sql=sql+ " where code like '"+code+"%'";
		}
		sql= sql + " order by code ,seq";
		PaginationSupport page  =super.findByLocalSQLToPage(sqltotal, sql,QaTemplateCategory.class,0,100);
		return page;
	}
    
    public List findAllDataList(String code ,
			String nameCn, String nameEn, 
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(QaTemplateCategory.class);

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
    
    public List getListByTemplateCode(String code ) {
		DetachedCriteria criteria = DetachedCriteria.forClass(QaTemplateCategory.class);

		if (!StringUtils.isBlank(code )) {
			criteria.add(Restrictions.eq("code", code));
		}
		String orderProperty="seq";
		String orderDirect="ASC";

		List list = super.findDataListByCriteria(criteria,
				 orderProperty, orderDirect);
		return list;
	}
    
}
