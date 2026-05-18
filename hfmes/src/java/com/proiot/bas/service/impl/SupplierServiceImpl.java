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
import com.proiot.bas.dao.SupplierDao;
import com.proiot.bas.domain.Supplier;
import com.proiot.bas.service.SupplierService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class SupplierServiceImpl implements SupplierService{
	@Autowired
	private SupplierDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public Supplier  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public Supplier getById(int id){
		return dao.get(id);
	}

		
	public Result updateSupplier(Supplier supplier){
		dao.update(supplier);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addSupplier(Supplier supplier){
		if(dao.getByPropertyEq("code",supplier.getCode())!=null){
			Result result = new Result();
			result.setResultCode("supplier.exists");
			return result;
		}
		dao.add(supplier);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteSupplier(int id){
		Supplier supplier = dao.get(id);
		dao.delete(supplier);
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
	
	public List getPollerSupplier() {
		 List list= dao.findAllDataList(null,null,null,"code","ASC");
		 return list;
	}
	
	public Result validateUpdate(Supplier supplier) {
		Supplier searchObj=dao.getByPropertyEq("code", supplier.getCode());
		if(searchObj!=null && searchObj.getId()!=supplier.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
}
