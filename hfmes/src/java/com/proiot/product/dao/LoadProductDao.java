package com.proiot.product.dao;

import java.util.List;
import com.proiot.frame.dao.BaseDao;
import com.proiot.product.domain.LoadProduct;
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
public class LoadProductDao extends BaseDao<LoadProduct> {

	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM LoadProduct " + " WHERE code =?  ";
		Long count = (Long) super.find(sqlStr, new String[] { code }).listIterator().next();
		return count.intValue();

	}

	public int haveUncomplete() {
		String sqlStr = "  select  count(*) FROM LoadProduct " + " WHERE read =false  ";
		Long count = (Long) super.find(sqlStr).listIterator().next();
		return count.intValue();

	}

	public LoadProduct getById(int id) {
		return get(id);
	}

	public LoadProduct findBySerialCode(String serialCode) {
		return super.getByPropertyEq("serialCode", serialCode);
	}

	public void updateLoadProduct(LoadProduct loadProduct) {
		super.update(loadProduct);
	}

	public PaginationSupport findLikeCombindToPage(String code, String nameCn, String nameEn, int startIndex,
			int pageSize, String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(LoadProduct.class);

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
		DetachedCriteria criteria = DetachedCriteria.forClass(LoadProduct.class);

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

	public void deleteByProductSerialCode(String serialCode) {
		// TODO Auto-generated method stub
		super.executeLocalSQL("delete from  load_product where serial_code='" + serialCode + "'");

	}

	public PaginationSupport getLoadProductRecordForDebugToPage(String platformCode, String serialCode,
			String readOrNot, int startIndex, int rowsPerPage, String orderProperty, String orderAsc) {
		DetachedCriteria criteria = DetachedCriteria.forClass(LoadProduct.class);
		System.out.println(
				"getLoadProductRecordForDebugToPage in dao" + platformCode + "," + serialCode + "," + readOrNot);
		if (!StringUtils.isBlank(platformCode)) {
			criteria.add(Restrictions.eq("platformCode", Integer.valueOf(platformCode).intValue()));
		}
		if (!StringUtils.isBlank(serialCode)) {
			criteria.add(Restrictions.ilike("serialCode", serialCode, MatchMode.START));
		}
		if (!StringUtils.isBlank(readOrNot)) {
			if (readOrNot.equalsIgnoreCase("1")) {
				criteria.add(Restrictions.eq("read", Boolean.TRUE));
			} else {
				criteria.add(Restrictions.eq("read", Boolean.FALSE));
			}

		}

		PaginationSupport page = super.findByCriteriaToPage(criteria, startIndex, rowsPerPage, orderProperty, orderAsc);
		return page;
	}

	public void updateSerialCode(String oldSerialCode, String serialCode) {
		// TODO Auto-generated method stub
		super.executeLocalSQL("update load_product set serial_code='"+serialCode+"' where serial_code='"+oldSerialCode+"'");
	}

	public int haveUncomplete(int onlineMacaddr) {
		String sqlStr = "  select  count(*) FROM LoadProduct " + " WHERE read =false  and online_macaddr= "+onlineMacaddr;
		Long count = (Long) super.find(sqlStr).listIterator().next();
		return count.intValue();
	}

	public LoadProduct ByOnlineMacaddr(int onlineMacaddr) {
		DetachedCriteria criteria = DetachedCriteria.forClass(LoadProduct.class);
        if(onlineMacaddr>0) {
        	criteria.add(Restrictions.eq("onlineMacaddr", onlineMacaddr));
        }
		

		List<LoadProduct > list = super.findDataListByCriteria(criteria, "id", "ASC");
		if(list.size()>0) {
			return list.get(0);
		}
		else {
			return null;
		}
	}

	public LoadProduct getByPlatform(int platformCode) {
		DetachedCriteria criteria = DetachedCriteria.forClass(LoadProduct.class);
        if(platformCode>0) {
        	criteria.add(Restrictions.eq("platformCode", platformCode));
        }
		

		List<LoadProduct > list = super.findDataListByCriteria(criteria, "id", "ASC");
		if(list.size()>0) {
			return list.get(0);
		}
		else {
			return null;
		}
	}

	public List<LoadProduct> getListByPlatform(int platformCode) {
		DetachedCriteria criteria = DetachedCriteria.forClass(LoadProduct.class);
        if(platformCode>0) {
        	criteria.add(Restrictions.eq("platformCode", platformCode));
        }
		List<LoadProduct > list = super.findDataListByCriteria(criteria, "id", "ASC");
		
		return  list;
	}

	public LoadProduct getByPlatformAndSn(int platformCode, String sn) {
		DetachedCriteria criteria = DetachedCriteria.forClass(LoadProduct.class);
       
        	criteria.add(Restrictions.eq("platformCode",platformCode));
        	criteria.add(Restrictions.eq("serialCode",sn));
        	criteria.add(Restrictions.ne("serialCode",""));
        
		

		List<LoadProduct > list = super.findDataListByCriteria(criteria, "id", "ASC");
		if(list.size()>0) {
			return list.get(0);
		}
		else {
			return null;
		}
	}

}
