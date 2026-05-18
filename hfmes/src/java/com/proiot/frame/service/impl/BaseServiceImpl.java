package com.proiot.frame.service.impl;
import org.springframework.beans.factory.annotation.Autowired;

import com.proiot.frame.dao.BaseDao;
import com.proiot.frame.domain.BaseObject;
import com.proiot.frame.service.BaseService;
import com.proiot.product.dao.ProductPlanDao;
public class BaseServiceImpl  implements BaseService{
	@Autowired
	private ProductPlanDao dao;
	 public Object getByProperty(Class classname,String property, String properyValue) {
		 return dao.getByPropertyEq(classname,property, properyValue);
	 }
}
