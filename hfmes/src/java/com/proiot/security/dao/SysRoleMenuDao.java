package com.proiot.security.dao;
import java.util.List;

import com.proiot.frame.dao.BaseDao;
import com.proiot.security.domain.SysRoleMenu;
import com.proiot.util.security.EncryptUtil;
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
public class SysRoleMenuDao  extends BaseDao<SysRoleMenu> {
	
	
    
    public SysRoleMenu getById(int id){
		return get(id);
	}
    public SysRoleMenu findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateSysRoleMenu(SysRoleMenu sysRoleMenu) {
		super.update(sysRoleMenu);
	}
    
    
    
    public void deleteRoleMenusByRole(String roleCode){
        String sqlStr = "delete from sys_role_menu where role_code='"+roleCode+"'";
        executeLocalSQL(sqlStr);
    }
    
    public void deleteRoleMenusByMenu(String menuCode){
        String sqlStr = "delete from sys_role_menu where menu_code='"+menuCode+"'";
        executeLocalSQL(sqlStr);
    }
    
    public void updateRoleCode(String roleCodeOld, String roleCode){
        String sqlStr = "update  sys_role_menu set role_code='"+roleCode +"' where role_code='"+roleCodeOld+"'";
        executeLocalSQL(sqlStr);
    }
    
    public void updateMenuNamesByCode(String nameCn, String nameEn, String menuCode){
    	 String sqlStr = "update  sys_role_menu set menu_namecn='"+nameCn +"', menu_nameen='"+nameEn+"'  where menu_code='"+menuCode+"'";
         executeLocalSQL(sqlStr);
    }
    
    public void updateMenuCode(String menuCodeOld, String menuCode){
        String sqlStr = "update  sys_role_menu set menu_code='"+menuCode +"' where menu_code='"+menuCodeOld+"'";
        executeLocalSQL(sqlStr);
    }
   
}

    

