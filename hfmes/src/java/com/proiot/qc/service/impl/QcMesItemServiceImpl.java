package com.proiot.qc.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.qc.dao.QcMesItemDao;
import com.proiot.qc.domain.QcMesItem;
import com.proiot.qc.service.QcMesItemService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class QcMesItemServiceImpl implements QcMesItemService{
	@Autowired
	private QcMesItemDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public QcMesItem  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public QcMesItem getById(int id){
		return dao.get(id);
	}

		
	public Result updateQcMesItem(QcMesItem qcMesItem){
		dao.update(qcMesItem);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addQcMesItem(QcMesItem qcMesItem){
		ArrayList<String> propertyNames=new ArrayList<String>();
		ArrayList<Object> values=new ArrayList<Object>();
		propertyNames.add("code");
		values.add(qcMesItem.getCode());
		
		propertyNames.add("sn");
		values.add(qcMesItem.getSn());
		dao.getByPropertiesEq(propertyNames, values);
		if(dao.getByPropertiesEq(propertyNames, values)!=null){
			Result result = new Result();
			result.setResultCode("qcMesItem.exists");
			return result;
		}
		dao.add(qcMesItem);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteQcMesItem(int id){
		QcMesItem qcMesItem = dao.get(id);
		dao.delete(qcMesItem);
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
	
	public Result validateUpdate(QcMesItem qcMesItem) {
		QcMesItem searchObj=dao.getByPropertyEq("code", qcMesItem.getCode());
		if(searchObj!=null && searchObj.getId()!=qcMesItem.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public PaginationSupport getQcMesItemPage(String sn, String processCode, int startIndex, int rowsPerPage,
			String orderProperty, String orderAsc) {
		return  dao.getQcMesItemPage(
				sn,processCode,
				startIndex, rowsPerPage, orderProperty, orderAsc);
	}

	public List getQcMesItemList(String sn, String processCode,  String orderProperty,
			String orderAsc) {
		return dao.getQcMesItemList(
				sn,processCode,
				orderProperty, orderAsc);
	}

	
}
