package com.proiot.process.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.process.dao.ProcessRecordDao;
import com.proiot.process.domain.ProcessRecord;
import com.proiot.process.service.ProcessRecordService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class ProcessRecordServiceImpl implements ProcessRecordService{
	@Autowired
	private ProcessRecordDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public ProcessRecord  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public ProcessRecord getById(int id){
		return dao.get(id);
	}
    
		
	public Result updateProcessRecord(ProcessRecord processRecord){
		dao.update(processRecord);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addProcessRecord(ProcessRecord processRecord){
		if(dao.getByPropertyEq("code",processRecord.getCode())!=null){
			Result result = new Result();
			result.setResultCode("processRecord.exists");
			return result;
		}
		dao.add(processRecord);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteProcessRecord(int id){
		ProcessRecord processRecord = dao.get(id);
		dao.delete(processRecord);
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

	public PaginationSupport searchProcessRecordListByDeviceCodeAndParasToPage(String deviceCode, String parameterCode,
			Date fromdate, Date enddate, int startIndex, int rowsPerPage,  String orderProperty, String orderAsc) {
		PaginationSupport page= dao.searchProcessRecordListByDeviceCodeAndParasToPage( deviceCode,  parameterCode, fromdate,enddate,
				 startIndex,  rowsPerPage,   orderProperty,  orderAsc);
		 return page;
	}

	public List getAllProductDataLatest() {
		return dao.getAllProductDataLatest();
	}

	public List getAllStatusDataLatest() {
		// TODO Auto-generated method stub
		return dao.getAllStatusDataLatest();
	}

	public List getAllWarnDataLatest() {
		return dao.getAllWarnDataLatest();
	}

	public List getAllFaultDataLatest() {
		return dao.getAllFaultDataLatest();// TODO Auto-generated method stub
		
	}

	public List getAllOvensLatest() {
		return dao.getAllOvensLatest();
	}
	
	public void clearProcessData(){
		 dao.clearProcessData();
	}
}
