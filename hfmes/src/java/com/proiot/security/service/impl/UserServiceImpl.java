package com.proiot.security.service.impl;
import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.dao.BaseDao;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.service.impl.BaseServiceImpl;
import com.proiot.security.dao.LoginLogDao;
import com.proiot.security.dao.UserDao;
import com.proiot.security.domain.LoginLog;
import com.proiot.security.domain.User;
import com.proiot.security.service.UserService;
import com.proiot.util.constants.Exceptions;
import com.proiot.util.security.EncryptUtil;
import com.proiot.utils.spring.PaginationSupport;


import com.proiot.frame.service.impl.BaseServiceImpl;
@Service
public class UserServiceImpl extends BaseServiceImpl implements UserService{
	@Autowired
	private UserDao userDao;

	@Autowired
	private LoginLogDao loginLogDao;
	
	/*@Autowired
	public void setDao(@Qualifier("userDao")  BaseDao dao){
		this.dao= dao;
	}*/

	public boolean hasMatchUser(String userCode, String password) {
		password= EncryptUtil.encryptPassword(password);
		int matchCount = userDao.getMatchCount(userCode, password);
		return matchCount > 0;
	}

	public User findUserByUserCode(String userCode) {
		return userDao.findUserByUserCode(userCode);
	}

	public User findUserByEmail(String email) {
		return userDao.getByPropertyEq("email", email);
	}
	
	public User getUserById(int id){
		return userDao.get(id);
	}

	public void loginSuccess(User user) {
		LoginLog loginLog = new LoginLog();
		loginLog.setUserId(user.getUserId());
		loginLog.setIp(user.getLastIp());
		loginLog.setLoginDate(user.getLastVisit());
		loginLogDao.insertLoginLog(loginLog);
	}
	
	public Result addUser(User user)  {
		
			if (userDao.findUserByUserCode(user.getUserCode()) != null) {
				Result result = new Result(Exceptions.CodeExists);
				return result;
			}
			
			
			user.setLastVisit(new Date());
			user.setVersion(0);
			user.setCreateDatetime(new Date());
			user.setUpdateDatetime(new Date());
			userDao.add(user);
			userDao.udpatePassword(user.getPassword(), user.getUserCode());
			Result result = new Result(Result.Success);
			result.setRetObject(user);
			return result;
	}

	public BaseError registerUser(User user)  {
		BaseError err = new BaseError();
		
			if (userDao.findUserByUserCode(user.getUserCode()) != null) {
				err.setCodeName("userCode.exists");
				err.setFieldName("userCode");
				err.setCode(1);
				return err;
			}
			if (userDao.getByPropertyEq("email", user.getEmail()) != null) {
				err.setCodeName("email.registered");
				err.setFieldName("email");
				err.setCode(1);
				return err;
			}
			
			user.setLastVisit(new Date());
			user.setVersion(0);
			user.setCreateDatetime(new Date());
			user.setUpdateDatetime(new Date());			
			userDao.add(user);
			userDao.udpatePassword(user.getPassword(), user.getUserCode());
			err.setCode(0);
			return err;
	}
	public Result updateUser(User user){
		
		if (userDao.checkUserCodeDuplicated(user.getUserCode(), user.getUserId()) ) {
			Result result = new Result(Exceptions.CodeExists);
			return result;
		}
		userDao.update(user);
		Result result = new Result(Result.Success);
		result.setRetObject(user);
		return result;
		
	}
	
	public void deleteUser(int userId){
		User user = userDao.getById(userId);
		userDao.delete(user);
	}
	
	public PaginationSupport findLikeCombindToPage(String userCode, String userNameCn, String userNameEn, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= ((UserDao)userDao).findLikeCombindToPage(userCode,userNameCn, userNameEn,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}

	public List findAllData(String userCode, String userNameCn,
			String userNameEn, String orderProperty, String  orderDirect) {
		 List list= userDao.findAllDataList(userCode,userNameCn, userNameEn, orderProperty, orderDirect);
		 return list;
		
	}
	
	public List findUserFunctions(String userCode) {
		 List list= userDao.findUserFunctions(userCode);
		 return list;
		
	}

	public void updatePassword(User loginUser) {
		String password= loginUser.getPassword();
		loginUser=userDao.getByCode(loginUser.getUserCode());
		password=EncryptUtil.encryptPassword(password);
		loginUser.setPassword(password);
		userDao.update(loginUser);
		
		
	}

	public List findUserBottomFuns(String userCode) {
		return userDao.findUserBottomFunctions(userCode);
	}
	
}
