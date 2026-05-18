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
import com.proiot.frame.service.impl.BaseServiceImpl;
import com.proiot.security.dao.EmsDao;
import com.proiot.security.dao.LoginLogDao;
import com.proiot.security.dao.OrganizationDao;
import com.proiot.security.dao.UserDao;
import com.proiot.security.domain.EMS;
import com.proiot.security.domain.LoginLog;
import com.proiot.security.domain.Organization;
import com.proiot.security.domain.User;
import com.proiot.security.service.EmsService;
import com.proiot.security.service.OrganizationService;
import com.proiot.security.service.UserService;
import com.proiot.util.security.EncryptUtil;
import com.proiot.utils.spring.PaginationSupport;


import com.proiot.frame.service.impl.BaseServiceImpl;
@Service

public class EmsServiceImpl implements EmsService{
	@Autowired
	private EmsDao dao;

	@Autowired
	private LoginLogDao loginLogDao;
	
	/*@Autowired
	public void setDao(@Qualifier("userDao")  BaseDao dao){
		this.dao= dao;
	}*/

	public boolean hasMatchEms(String organizationCode) {
		
		int matchCount = dao.getMatchCount(organizationCode);
		return matchCount > 0;
	}

	public EMS findByCode(String organizationCode) {
		return dao.findByCode(organizationCode);
	}

	public EMS findUserByEmail(String email) {
		return dao.getByPropertyEq("email", email);
	}
	
	public EMS getById(int id){
		return dao.get(id);
	}

	

	/*public BaseError registerUser(User user)  {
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
	}*/
	public void updateEms(EMS ems){
		dao.update(ems);
		
	}
	public void addEms(EMS ems){
		dao.add(ems);
		
	}
	
	public void deleteEms(int id){
		EMS ems = dao.get(id);
		dao.delete(ems);
	}
	
	public PaginationSupport findLikeCombindToPage(String organizationCode, String organizationNameCn, String organizationNameEn, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage(organizationCode,organizationNameCn, organizationNameEn,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public List findAllData(String organizationCode, String organizationNameCn, String organizationNameEn, String orderProperty, String orderDirect) {
		 List list= dao.findAllDataList(organizationCode,organizationNameCn, organizationNameEn, orderProperty, orderDirect);
		 return list;
	}
}
