package com.proiot.rgv.dao;
import java.util.ArrayList;
import java.util.List;
import com.proiot.frame.dao.BaseDao;
import com.proiot.rgv.domain.Movetask;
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
public class MovetaskDao  extends BaseDao<Movetask> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM Movetask "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public Movetask getById(int id){
		return get(id);
	}
    public Movetask findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateMovetask(Movetask movetask) {
		super.update(movetask);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(Movetask.class);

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
		DetachedCriteria criteria = DetachedCriteria.forClass(Movetask.class);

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

	public PaginationSupport searchMoveTaskToPage(String fromCell, String toCell, String sn, String status,
			int startIndex, int rowsPerPage, String orderProperty, String orderDirect) {
		
		System.out.println("searchMoveTaskToPage from="+fromCell +","+toCell);
		DetachedCriteria criteria = DetachedCriteria.forClass(Movetask.class);

		if (!StringUtils.isBlank(fromCell )) {
			criteria.add(Restrictions.eq("fromCell", Integer.valueOf(fromCell)));
		}
		if (!StringUtils.isBlank(toCell )) {
			criteria.add(Restrictions.eq("toCell", Integer.valueOf(toCell)));
		}
		if (!StringUtils.isBlank(status )) {
			
			if(!status.equalsIgnoreCase("-1")) {
			criteria.add(Restrictions.eq("status", Integer.valueOf(status)));
			}
		}
		if (!StringUtils.isBlank(sn)) {
			
			  criteria.add(Restrictions.ilike("sn", sn,
					MatchMode.START));
			
		}

		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, rowsPerPage, orderProperty, orderDirect);
		return page;
	}

	public Movetask findMovetaskNewSource(int stationAddr) {
		// TODO Auto-generated method stub
		DetachedCriteria criteria = DetachedCriteria.forClass(Movetask.class);

		
			criteria.add(Restrictions.eq("fromCell", stationAddr ));
			criteria.add(Restrictions.eq("status", 0 ));
		
		
		List<Movetask> list = super.findDataListByCriteria(criteria,
				 "createDatetime", "ASC");
		if(list.size()>0) {return list.get(0);}
		else {return null;}
	}

	
    
}
