package com.proiot.security.dao;
import java.util.ArrayList;
import java.util.List;

import com.proiot.frame.dao.BaseDao;
import com.proiot.security.domain.Menu;
import com.proiot.security.domain.SysRoleMenu;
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
public class MenuDao  extends BaseDao<Menu> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM Menu "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public Menu getById(int id){
		return get(id);
	}
    public Menu findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateMenu(Menu menu) {
		super.update(menu);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(Menu.class);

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
		DetachedCriteria criteria = DetachedCriteria.forClass(Menu.class);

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
    
    
    public List getNodeChildren(String parentCode){
  
    	
    	 return  super.getResultListByPropertyEq("parentCode", parentCode,"seqindex","ASC");
   }
    /****增加菜单排序***/
    public List getNodeChildren(String parentCode,String roleCode){
        //String queryStr= "select t1.*, case when t2.role_code is null then false else true end as checked  from (select * from sys_menu where parent_code='"+parentCode+"' )  t1 left join (select * from sys_role_menu where role_code='"+roleCode+"' ) t2 on t1.code = t2.menu_code order by t1.code" ;
    	
    	//String queryStr= "select t1.code, t1.name_cn,t1.haschild,t2.role_code  from (select * from sys_menu where parent_code='"+parentCode+"' )  t1 left join (select * from sys_role_menu where role_code='"+roleCode+"' ) t2 on t1.code = t2.menu_code order by t1.code" ;
    	String queryStr= "select t1.code, t1.name_cn,t1.haschild,t2.role_code  from (select * from sys_menu where parent_code='"+parentCode+"' )  t1 left join (select * from sys_role_menu where role_code='"+roleCode+"' ) t2 on t1.code = t2.menu_code order by t1.seqindex,t1.code" ;
        List list= super.ExecuteLocalQuery(queryStr);
        System.out.println("local query list:"+list.size());
        ArrayList<Menu> mlist = new ArrayList<Menu>();
        for(int i=0;i< list.size();i++){
        	Object[] object = (Object[])list.get(i);
        	Menu m = new Menu();
        	String code= (String)(object[0]);
        	String nameCn = (String)(object[1]);
        	Boolean haschild = (Boolean)(object[2]);
        	String roleCode1= (String)(object[3]);
        	
        	//System.out.println("code="+code+",nameCn="+nameCn+",haschild="+haschild.booleanValue()+",role=");
        	m.setCode(code);
        	m.setNameCn(nameCn);
        	if(haschild)m.setHaschild(true);
        	if(roleCode1!=null)m.setChecked(true);
           mlist.add(m);
        	
        	
        }
         return mlist;
    	
   	
  } 
    
 /*   public List getNodeChildren(String parentCode,String roleCode){
        //String queryStr= "select t1.*, case when t2.role_code is null then false else true end as checked  from (select * from sys_menu where parent_code='"+parentCode+"' )  t1 left join (select * from sys_role_menu where role_code='"+roleCode+"' ) t2 on t1.code = t2.menu_code order by t1.code" ;
    	
    	String queryStr= "select t1.*, t2.*  from (select * from sys_menu where parent_code='"+parentCode+"' )  t1 left join (select * from sys_role_menu where role_code='"+roleCode+"' ) t2 on t1.code = t2.menu_code order by t1.code" ;
        List list= super.ExecuteLocalQuery(queryStr,Menu.class, SysRoleMenu.class);
        System.out.println("local query list:"+list.size());
        ArrayList<Menu> mlist = new ArrayList<Menu>();
        for(int i=0;i< list.size();i++){
        	Object[] object = (Object[])list.get(i);
        	
        	Menu m= (Menu)(object[0]);
        	
        	if(object[1]!=null ){
        		SysRoleMenu rm = (SysRoleMenu) object[1];
        		if(rm.getRoleCode()!=null) m.setChecked(true);
        		
        	}
           mlist.add(m);
        	
        	
        }
         return mlist;
    	
   	
  }*/
    
  /*  public List getNodeChildren(String parentCode,String roleCode){
        //String queryStr= "select t1.*, case when t2.role_code is null then false else true end as checked  from (select * from sys_menu where parent_code='"+parentCode+"' )  t1 left join (select * from sys_role_menu where role_code='"+roleCode+"' ) t2 on t1.code = t2.menu_code order by t1.code" ;
    	
    	String queryStr= "select t1.*,case when t2.role_code is null then false else true end as checked  from (select * from sys_menu where parent_code='"+parentCode+"' )  t1 left join (select * from sys_role_menu where role_code='"+roleCode+"' ) t2 on t1.code = t2.menu_code order by t1.code" ;
        List list= super.ExecuteLocalQuery(queryStr,Menu.class);
        System.out.println("local query list:"+list.size());
        for(int i=0;i< list.size();i++){
        	System.out.println(list.get(i).toString());
        }
         return list;
    	
   	
  }*/
    
    public int getMatchCount(String menuCode, String roleCode) {
		String sqlStr = "  select  count(*) FROM SysRoleMenu "
				+ " WHERE menuCode =? and roleCode=?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { menuCode, roleCode })
				.listIterator().next();
		return count.intValue();

	}
    
    
}
