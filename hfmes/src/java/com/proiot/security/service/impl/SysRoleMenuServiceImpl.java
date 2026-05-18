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
import com.proiot.security.dao.SysRoleMenuDao;
import com.proiot.security.domain.SysRoleMenu;
import com.proiot.security.service.SysRoleMenuService;
import com.proiot.util.security.EncryptUtil;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class SysRoleMenuServiceImpl implements SysRoleMenuService{
	@Autowired
	private SysRoleMenuDao dao;

	

	

	
	
	public SysRoleMenu getById(int id){
		return dao.get(id);
	}

		
	public Result updateSysRoleMenu(SysRoleMenu sysRoleMenu){
		dao.update(sysRoleMenu);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result updateRoleCode(String roleCodeOld, String roleCode){
		dao.updateRoleCode(roleCodeOld, roleCode);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
  public Result updateMenuCode(String menuCodeOld, String menuCode){
		dao.updateMenuCode(menuCodeOld, menuCode);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
  
  
  public Result updateMenuNamesByCode(String nameCn, String nameEn, String menuCode){
		dao.updateMenuNamesByCode(nameCn,nameEn, menuCode);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addSysRoleMenu(SysRoleMenu sysRoleMenu){
		
		dao.add(sysRoleMenu);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
   public void dropSysRoleMenu(String roleCode){
	   dao.deleteRoleMenusByRole(roleCode);
   }
   
   public void dropSysRoleMenuByMenu(String menuCode){
	   dao.deleteRoleMenusByMenu(menuCode);
   }
	
	
	
	public Result deleteSysRoleMenu(int id){
		SysRoleMenu sysRoleMenu = dao.get(id);
		dao.delete(sysRoleMenu);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	
	
	
}
