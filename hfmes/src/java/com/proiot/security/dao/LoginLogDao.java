package com.proiot.security.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.proiot.frame.dao.BaseDao;
import com.proiot.security.domain.LoginLog;

import org.springframework.orm.hibernate5.HibernateTemplate;
@Repository
public class LoginLogDao extends BaseDao<LoginLog>{
	
   /* @Autowired
   private JdbcTemplate jdbcTemplate; */
    
  /*  @Autowired
    private HibernateTemplate hibernateTemplate;*/

    public void insertLoginLog(LoginLog loginLog) {
    	
    	super.add(loginLog);
    }
   
    
    public void delete(LoginLog loginLog){
    	super.delete(loginLog);
    }
    
    
    
}