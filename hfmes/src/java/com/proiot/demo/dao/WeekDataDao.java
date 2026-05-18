package com.proiot.demo.dao;
import java.util.ArrayList;
import java.util.List;
import com.proiot.frame.dao.BaseDao;
import com.proiot.demo.domain.DayData;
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
public class WeekDataDao  extends BaseDao<DayData> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM DayData "
				+ " WHERE code =?0  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public DayData getById(int id){
		return get(id);
	}
    public DayData findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateDayData(DayData dayData) {
		super.update(dayData);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(DayData.class);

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
		DetachedCriteria criteria = DetachedCriteria.forClass(DayData.class);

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

	public void updateDayReport() {
		
        String sql="update_report ";
		
		
		ArrayList<String> inputArgmentNames= new ArrayList<String>();
		inputArgmentNames.add("pline");
		ArrayList<Class> intArgClasses = new ArrayList<Class>();
		intArgClasses.add(String.class);
		ArrayList<Object> inputArguments = new ArrayList<Object>();
		inputArguments.add("A");
		ArrayList<String> outnames=new ArrayList<String>();
		outnames.add("result");
		ArrayList<Class> outclasses=new ArrayList<Class>();
		outclasses.add(Integer.class);
		
		/*List<String> list=super.callStoragedFucntion(sql, inputArgmentNames,
				intArgClasses,
				inputArguments, outnames, outclasses);
		*/
		
		List<String> list=super.callStoragedFucntion(sql, null,
				null,
				null, outnames, outclasses);
		
	}
    
}
