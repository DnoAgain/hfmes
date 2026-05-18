package com.proiot.bas.dao;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.proiot.frame.dao.BaseDao;
import com.proiot.bas.domain.Factory;
import com.proiot.bas.domain.Productline;
import com.proiot.security.domain.Menu;
import com.proiot.security.domain.Organization;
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
public class ProductlineDao  extends BaseDao<Productline> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM Productline "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
	
	public int getProductlinesByFactory(String factoryCode) {
		String sqlStr = "  select  count(*) FROM Productline "
				+ " WHERE factoryCode =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { factoryCode })
				.listIterator().next();
		return count.intValue();

	}
    
    public Productline getById(int id){
		return get(id);
	}
    public Productline findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateProductline(Productline productline) {
		super.update(productline);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(Productline.class);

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
    
    
    public PaginationSupport getListCombindToPageByLocalSQL(String code ,
			String nameCn, String nameEn, String factoryCode, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
    	String sql ="  where 1=1 ";
		

		if (!StringUtils.isBlank(code )) {
			sql= sql+"  and a.code='"+code+"'";
		}
		if (!StringUtils.isBlank(nameCn)) {
			sql= sql+"  and a.name_cn='"+nameCn+"'";
		}
		if (!StringUtils.isBlank(nameEn)) {
			sql= sql+"  and a.name_cn='"+nameEn+"'";
		}
		
		if (!StringUtils.isBlank(factoryCode )) {
			sql= sql+"  and a.factory_code='"+factoryCode+"'";
		}
        int totalCount= super.getTotalByLocalSql("select count(*)   from productline a " + sql); 
        
        System.out.println("getProductListCombindToPage totalCount="+totalCount);
        
        
        if (!StringUtils.isBlank(orderProperty)) {
			if (orderDirect.equalsIgnoreCase("ASC"))
				sql= sql +" order by " + orderProperty ;
			else
				sql= sql +" order by " + orderProperty  +" desc ";
		}
        
        /***org.hibernate.loader.custom.NonUniqueDiscoveredSqlAliasException  别名 **/
        List  itemList= super.ExecuteLocalQuery("select a.id, a.code,a.name_cn,a.name_en,a.version,a.update_datetime , b.name_cn  factory_namecn from productline a  left join factory b on a.factory_code= b.code " +sql);
        
        ArrayList<Productline> plist= new ArrayList<Productline>();
        
        for(int i=0;i< itemList.size();i++){
        	Object[] object = (Object[])itemList.get(i);
        	Productline pline = new Productline();
        	int pid = ((Integer)(object[0])).intValue();
        	String pcode= (String)(object[1]);
        	String pnameCn = (String)(object[2]);
        	String pnameEn = (String)(object[3]);
        	int pversion =((Short)(object[4])).intValue();
        	Date pdate= (Date)(object[5]);        	
        	String pfactoryName= (String)(object[6]);
        	pline.setId(pid);
        	pline.setCode(pcode);
        	pline.setNameCn(pnameCn);
        	pline.setNameEn(pnameEn);
        	pline.setVersion(pversion);
        	pline.setUpdateDatetime(pdate);
        	pline.setFactoryNameCn(pfactoryName);
        	plist.add(pline);
        }
        
        System.out.println("getProductListCombindToPage retSize="+itemList.size());
        
        PaginationSupport pg = new PaginationSupport(plist, totalCount,
				pageSize, startIndex);     
        return pg;
		
	}
    
    
    
    
    public List findAllDataList(String code ,
			String nameCn, String nameEn, 
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(Productline.class);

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
    
    public List getproductlineList(){
    	return super.ExecuteLocalQuery("select * from productline order by code",Productline.class);
    }
    
    public List getproductlineList(String factoryCode){
    	return super.ExecuteLocalQuery("select * from productline where factory_code='"+ factoryCode+"'  order by code",Productline.class);
    }

	public List getplListByNamecnPrefix(String nameCnPrefix) {
		DetachedCriteria dc = DetachedCriteria
				.forClass(Productline.class);
		dc.add(Restrictions.ilike("code", nameCnPrefix, MatchMode.START));
		List<Productline> plList =super.findDataListByCriteria(dc, "code","ASC");
		return plList;
	}
    
}
