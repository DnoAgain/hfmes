package com.proiot.security.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.security.dao.SysUserRoleDao;
import com.proiot.security.domain.SysUserRole;
import com.proiot.security.service.SysUserRoleService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class SysUserRoleServiceImpl implements SysUserRoleService{
	@Autowired
	private SysUserRoleDao dao;

	

	

	
	
	public SysUserRole getById(int id){
		return dao.get(id);
	}

		
	public Result updateSysUserRole(SysUserRole sysUserRole){
		dao.update(sysUserRole);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addSysUserRole(SysUserRole sysUserRole){
		/*if(dao.getByPropertyEq("code",sysUserRole.getCode())!=null){
			Result result = new Result();
			result.setResultCode("sysUserRole.exists");
			return result;
		}*/
		dao.add(sysUserRole);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteSysUserRole(int id){
		SysUserRole sysUserRole = dao.get(id);
		dao.delete(sysUserRole);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	
	
	
	public List findByUserCode(String userCode) {
		 List list= dao.findByUserCode(userCode);
		 return list;
	}
	
	public void deleteUserRolesByUser(String userCode){
		 dao.deleteUserRolesByUser(userCode);
		
	}


	public boolean checkUserIsROOTUser(String userCode) {
		return dao.checkUserIsROOT(userCode);
		
	}


	public boolean checkUserIsWorker(String userCode) {
		return dao.checkUserIsWorker(userCode);
	}
	
	
}
