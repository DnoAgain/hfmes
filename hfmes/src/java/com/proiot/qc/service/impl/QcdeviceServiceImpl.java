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
import com.proiot.qc.dao.QcdeviceDao;
import com.proiot.qc.domain.Qcdevice;
import com.proiot.qc.service.QcdeviceService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class QcdeviceServiceImpl implements QcdeviceService{
	@Autowired
	private QcdeviceDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public Qcdevice  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public Qcdevice getById(int id){
		return dao.get(id);
	}

		
	public Result updateQcdevice(Qcdevice qcdevice){
		dao.update(qcdevice);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addQcdevice(Qcdevice qcdevice){
		if(dao.getByPropertyEq("code",qcdevice.getCode())!=null){
			Result result = new Result();
			result.setResultCode("qcdevice.exists");
			return result;
		}
		dao.add(qcdevice);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteQcdevice(int id){
		Qcdevice qcdevice = dao.get(id);
		dao.delete(qcdevice);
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
	
	public Result validateUpdate(Qcdevice qcdevice) {
		Qcdevice searchObj=dao.getByPropertyEq("code", qcdevice.getCode());
		if(searchObj!=null && searchObj.getId()!=qcdevice.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public void updateQcdevice(String stationCode, int status, String productId, String faultId) {
		//String sql="select * from update_qcdevice('"+stationCode+"',"+status +",'"+productId+"','"+faultId+"')";
		//dao.executeLocalSQL(sql);
		
		ArrayList<String> inputArgmentNames= new ArrayList<String>();
		inputArgmentNames.add("stationcode");
		inputArgmentNames.add("devicestatus");
		inputArgmentNames.add("productid");
		inputArgmentNames.add("faultid");
		
		ArrayList<Class> intArgClasses = new ArrayList<Class>();
		intArgClasses.add(String.class);
		intArgClasses.add(Integer.class);
		intArgClasses.add(String.class);
		intArgClasses.add(String.class);
		ArrayList<Object> inputArguments = new ArrayList<Object>();
		inputArguments.add(stationCode);
		inputArguments.add(status);
		inputArguments.add(productId);
		inputArguments.add(faultId);
		ArrayList<String> outputArgumentNames = new ArrayList<String>();
		outputArgumentNames.add("result");
		ArrayList<Class> outputArgClasses = new ArrayList<Class>();
		outputArgClasses.add(Integer.class);	
	    dao.callStoragedFucntion("update_qcdevice", inputArgmentNames, intArgClasses, inputArguments, outputArgumentNames, outputArgClasses);
	    
		
	}
}
