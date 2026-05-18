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
import com.proiot.security.dao.UserDao;
import com.proiot.security.dao.UserDepartDao;
import com.proiot.security.domain.User;
import com.proiot.security.domain.UserDepart;
import com.proiot.security.service.UserDepartService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class UserDepartServiceImpl implements UserDepartService{
	@Autowired
	private UserDepartDao dao;
	
	@Autowired
	private UserDao userDao;
	
	
	@Autowired
	private SysUserRoleDao userRoleDao;
	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public UserDepart  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public UserDepart getById(int id){
		return dao.get(id);
	}

		
	public Result updateUserDepart(UserDepart userDepart){
		dao.update(userDepart);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addUserDepart(User user, String departCode){
		
        UserDepart ud= new UserDepart();
    	
    	
    	ud.setUserCode(user.getUserCode());
    	ud.setDepartCode(departCode);
    	ud.setNameCn(user.getUserNameCN());
    	ud.setNameEn(user.getUserNameEN());
    	ud.setVersion(0);
    	ud.setCreateDatetime(new Date());
    	ud.setUpdateDatetime(new Date());
    	ud.setCreateBy("SYS");
    	ud.setUpdateBy("SYS");
		
		dao.add(ud);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	public Result addUserDepart(UserDepart userDepart){
		
		dao.add(userDepart);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteUserDepart(int id){
		UserDepart userDepart = dao.get(id);
		User user = userDao.getByCode(userDepart.getUserCode());
		userRoleDao.deleteUserRolesByUser(userDepart.getUserCode());
		dao.delete(userDepart);
		userDao.delete(user);
		
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public PaginationSupport findLikeCombindToPage(String code, String nameCn, String nameEn, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage(code,nameCn, nameEn,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	
	public PaginationSupport findUserByDepartToPage(String departCode, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findUserByDepartToPage(departCode,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public List findAllData(String code, String nameCn, String nameEn, String orderProperty, String orderDirect) {
		 List list= dao.findAllDataList(code,nameCn,nameEn, orderProperty, orderDirect);
		 return list;
	}
}
