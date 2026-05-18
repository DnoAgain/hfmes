package com.proiot.security.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proiot.bas.domain.Factory;
import com.proiot.frame.domain.Result;
import com.proiot.frame.service.impl.BaseServiceImpl;
import com.proiot.security.dao.LoginLogDao;
import com.proiot.security.dao.OrganizationDao;
import com.proiot.security.dao.RoleDao;
import com.proiot.security.domain.Organization;
import com.proiot.security.domain.Role;
import com.proiot.security.service.OrganizationService;
import com.proiot.security.service.RoleService;
import com.proiot.utils.spring.PaginationSupport;
@Service
public class RoleServiceImpl  extends BaseServiceImpl implements RoleService{
	@Autowired
	private RoleDao dao;

	@Autowired
	private LoginLogDao loginLogDao;
	
	@Autowired
	private SysRoleMenuServiceImpl sysRoleMenuService;
	
	
	
	/*@Autowired
	public void setDao(@Qualifier("userDao")  BaseDao dao){
		this.dao= dao;
	}*/

	public boolean hasMatchOrganization(String roleCode) {
		
		int matchCount = dao.getMatchCount(roleCode);
		return matchCount > 0;
	}

	public Role findByCode(String roleCode) {
		return dao.findByRoleCode(roleCode);
	}

	/*public Role findUserByEmail(String email) {
		return dao.getByPropertyEq("email", email);
	}*/
	
	public Role getRoleById(int id){
		return dao.getById(id);
	}

	

	
	public void updateRole(Role role){
		
		dao.update(role);
		
	}
	public void addRole(Role role){
		dao.add(role);
		
	}
	
	public void deleteRole(int roleId){
		Role role = dao.getById(roleId);
		sysRoleMenuService.dropSysRoleMenu(role.getRoleCode());
		dao.delete(role);
	}
	
	public PaginationSupport findLikeCombindToPage(String roleCode, String roleNameCn, String roleNameEn, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage(roleCode,roleNameCn, roleNameEn,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public List findAllData(String roleCode, String roleNameCn, String roleNameEn, String orderProperty, String orderDirect) {
		 List list= dao.findAllDataList(roleCode,roleNameCn, roleNameEn, orderProperty, orderDirect);
		 return list;
	}
	/***根据用户，获取角色列表，如果checked，表示该用户选中角色***/
	public List getRoleListForEdit(String userCode){
		return dao.getRoleListForEdit(userCode);
		
	}

	public Result validateUpdate(String roleIdStr, String roleCode, String roleNameCn) {
		if(roleIdStr!=null)System.out.println("roleIdStr="+roleIdStr+",len="+roleIdStr.length());
		if(roleIdStr==null){
			Role role=dao.getByPropertyEq("roleCode", roleCode);
			if(role!=null){
				Result result = new Result();
				result.setResultCode("CodeAlreadyExists");
				return result;
			}
		}
		
		if(roleIdStr!=null){
			Role role=dao.getByPropertyEq("roleCode", roleCode);
			int roleId = Integer.valueOf(roleIdStr).intValue();
			if(role!=null && role.getRoleId()!=roleId){
				Result result = new Result();
				result.setResultCode("CodeAlreadyExists");
				return result;
			}
		}
		
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	
}
