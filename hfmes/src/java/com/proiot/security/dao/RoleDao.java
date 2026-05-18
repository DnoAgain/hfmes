package com.proiot.security.dao;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;

import com.proiot.frame.dao.BaseDao;
import com.proiot.security.domain.Menu;
import com.proiot.security.domain.Organization;
import com.proiot.security.domain.Role;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;
@Repository
public class RoleDao  extends BaseDao<Role>{


	public int getMatchCount(String roleCode) {
		String sqlStr = "  select  count(*) FROM Role "
				+ " WHERE roleCode =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { roleCode })
				.listIterator().next();
		return count.intValue();

	}
    public Role findByRoleCode(String roleCode){
    	//return getByCode(roleCode);
    	return getByPropertyEq("roleCode",roleCode);
    }
    public Role getById(int id){
		return get(id);
	}
    public void updateRole(Role role) {
		super.update(role);
	}
    public PaginationSupport findLikeCombindToPage(String roleCode,
			String roleNameCn, String roleNameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
    	/** table or view **/
		DetachedCriteria criteria = DetachedCriteria.forClass(Role.class);

		if (!StringUtils.isBlank(roleCode)) {
			criteria.add(Restrictions.ilike("roleCode", roleCode,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(roleNameCn)) {
			criteria.add(Restrictions.ilike("roleNameCn", roleNameCn,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(roleNameEn)) {
			criteria.add(Restrictions.ilike("roleNameEn", roleNameEn,
					MatchMode.START));
		}

		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, pageSize, orderProperty, orderDirect);
		return page;
	}
    
    public List findAllDataList(String roleCode,
			String roleNameCn, String roleNameEn, 
			String orderProperty, String orderDirect) {
    	/***修改table  view **/
		DetachedCriteria criteria = DetachedCriteria.forClass(Role.class);

		if (!StringUtils.isBlank(roleCode)) {
			criteria.add(Restrictions.ilike("roleCode", roleCode,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(roleNameCn)) {
			criteria.add(Restrictions.ilike("roleNameCn", roleNameCn,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(roleNameEn)) {
			criteria.add(Restrictions.ilike("roleNameEn", roleNameEn,
					MatchMode.START));
		}

		List list = super.findDataListByCriteria(criteria,
				 orderProperty, orderDirect);
		return list;
	}
    
    public List getRoleListForEdit(String userCode){
    	String queryStr= "select t1.role_code, t1.role_name_cn, t2.user_code  from sys_role  t1 left join (select * from sys_user_role where user_code='"+userCode+"' ) t2 on t1.role_code = t2.role_code order by t1.role_code" ;
        List list= super.ExecuteLocalQuery(queryStr);
        //System.out.println("local query list:"+list.size());
        ArrayList<Role> mlist = new ArrayList<Role>();
        for(int i=0;i< list.size();i++){
        	Object[] object = (Object[])list.get(i);
        	Role role = new Role();
        	String code= (String)(object[0]);
        	String nameCn = (String)(object[1]);
        	String userCode1= (String)(object[2]);
        	
        	//System.out.println("code="+code+",nameCn="+nameCn+",haschild="+haschild.booleanValue()+",role=");
        	role.setRoleCode(code);
        	role.setRoleNameCn(nameCn);
        	if(userCode1!=null)role.setChecked(true);
            mlist.add(role);
        }
         return mlist;
    	
   	
  } 
    
}
