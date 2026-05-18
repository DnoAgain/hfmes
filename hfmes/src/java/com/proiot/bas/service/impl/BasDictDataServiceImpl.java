package com.proiot.bas.service.impl;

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
import com.proiot.bas.dao.BasDictDataDao;
import com.proiot.bas.domain.BasDictData;
import com.proiot.bas.service.BasDictDataService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class BasDictDataServiceImpl implements BasDictDataService{
	@Autowired
	private BasDictDataDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public BasDictData  findByCode(String code) {
		return dao.findByCode(code);
	}
	
	public BasDictData  findByNameCn(String nameCn) {
		return dao.findByNameCn(nameCn);
	}

	public BasDictData  findByValue(String value) {
		return dao.findByValue(value);
	}
	
	public BasDictData getById(int id){
		return dao.get(id);
	}

		
	public Result updateBasDictData(BasDictData basDictData){
		dao.update(basDictData);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addBasDictData(BasDictData basDictData){
		
		dao.add(basDictData);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteBasDictData(int id){
		BasDictData basDictData = dao.get(id);
		dao.delete(basDictData);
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
	
	public List getDataListByTypeCode(String typeCode ) {
		 List list= dao.getDataListByTypeCode(typeCode);
		 return list;
	}
	/**according data type and sub datavalue **/
	public List getDataListByTypeCode(String typeCode, String subvalue ) {
		 List list= dao.getDataListByTypeCode(typeCode,subvalue);
		 return list;
	}
	public List getDataListLikeTypeCode(String typeCode ) {
		 List list= dao.getDataListLikeTypeCode(typeCode);
		 return list;
	}
	public Result validateUpdate(BasDictData basDictData) {
		ArrayList<String> propertyNames= new ArrayList<String>();
		propertyNames.add("typeId");
		propertyNames.add("value");
		
		ArrayList values = new ArrayList();
		values.add(basDictData.getTypeId());
		values.add(basDictData.getValue());
		BasDictData searchObj=dao.getByPropertiesEq(propertyNames, values);
		System.out.println("validate update bas dict data type id ,value:"+basDictData.getTypeId() +","+basDictData.getValue());
		//BasDictData searchObj=dao.getByPropertyEq("value", basDictData.getValue());
		if(searchObj!=null && searchObj.getId()!=basDictData.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public PaginationSupport findLikeCombindToPage(int typeId, int startIndex, int rowsPerPage, String orderProperty,
			String orderDirect) {
		PaginationSupport page= dao.findLikeCombindToPage(typeId,startIndex, rowsPerPage, orderProperty, orderDirect);
		 return page;
	}
}
