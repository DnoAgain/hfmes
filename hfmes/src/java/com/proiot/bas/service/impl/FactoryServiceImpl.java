package com.proiot.bas.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;



import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.bas.dao.FactoryDao;
import com.proiot.bas.dao.ProductlineDao;
import com.proiot.bas.domain.Factory;
import com.proiot.bas.domain.Productline;
import com.proiot.bas.service.FactoryService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class FactoryServiceImpl implements FactoryService{
	@Autowired
	private FactoryDao dao;
	
	@Autowired
	private ProductlineDao producntlinedao;
	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public Factory  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public Factory getById(int id){
		return dao.get(id);
	}

		
	public Result updateFactory(Factory factory){
		dao.update(factory);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addFactory(Factory factory){
		if(dao.getByPropertyEq("code",factory.getCode())!=null){
			Result result = new Result();
			result.setResultCode("factory.exists");
			return result;
		}
		dao.add(factory);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteFactory(int id){
		Factory factory = dao.get(id);
		if(producntlinedao.getProductlinesByFactory(factory.getCode())>0){
			Result result = new Result();
			result.setResultCode("factoryHaveSubLines");
			return result;
		}
		dao.delete(factory);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public PaginationSupport findLikeCombindToPage(String code, String nameCn, String nameEn, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage(code,nameCn, nameEn,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public List findAllData(String code, String nameCn, String nameEn, String orderProperty, String orderDirect) {
		 List list= dao.findAllDataList(code,nameCn,nameEn, orderProperty, orderDirect);
		 return list;
	}
	public List getAllFactoryList(){
		return dao.getFactoryList();
	}
	public List getAllFactoryListForAddWorkstation(){
		return dao.getAllFactoryListForAddWorkstation();
	}
	public List<Factory> getFactoryListByNamecnPrefix(String nameCnPrefix) {
		List list= dao.getFacListByNamecnPrefix(nameCnPrefix);
		return list;
	}

	public Result validateUpdate(Factory factory) {
		Factory fac=dao.getByPropertyEq("code", factory.getCode());
		if(fac!=null && fac.getId()!=factory.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
}
