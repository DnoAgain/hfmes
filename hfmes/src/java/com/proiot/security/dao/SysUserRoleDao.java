package com.proiot.security.dao;
import java.util.List;

import com.proiot.frame.dao.BaseDao;
import com.proiot.security.domain.SysUserRole;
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
public class SysUserRoleDao  extends BaseDao<SysUserRole> {
	
	
    
    public SysUserRole getById(int id){
		return get(id);
	}
   
    
    public List findByUserCode(String userCode){
    	return super.getResultListByPropertyEq("userCode", userCode);
    }
    public void updateSysUserRole(SysUserRole sysUserRole) {
		super.update(sysUserRole);
	}
   
    
    public void deleteUserRolesByUser(String userCode){
    	String sqlStr = "delete from sys_user_role where user_code='"+userCode+"'";
        executeLocalSQL(sqlStr);
    }


	public boolean checkUserIsROOT(String userCode) {
		
		DetachedCriteria criteria = DetachedCriteria.forClass(SysUserRole.class);
		criteria.add(Restrictions.eq("roleCode", "ADMIN"));
		criteria.add(Restrictions.eq("userCode", userCode));
		List list= super.findByCriteria(criteria);
		if(list!=null && list.size()>0){
			return true;
		}else{
			return false;
		}
		
	}


	public boolean checkUserIsWorker(String userCode) {
		DetachedCriteria criteria = DetachedCriteria.forClass(SysUserRole.class);
		criteria.add(Restrictions.eq("roleCode", "P0002"));
		criteria.add(Restrictions.eq("userCode", userCode));
		List list= super.findByCriteria(criteria);
		System.out.println("checkUserIsWorker userCode="+userCode);
		if(list==null) {
			System.out.println("checkUserIsWorker list is null");
		}else {
			System.out.println("checkUserIsWorker list is not null and size="+list.size());
		}
		if(list!=null && list.size()>0){
			//System.out.println("user is worker role ");
			return true;
		}else{
			//System.out.println("user is NOT worker role ");
			return false;
		}
	}
    
}
