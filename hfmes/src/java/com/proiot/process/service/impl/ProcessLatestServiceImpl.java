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
import com.proiot.process.dao.ProcessLatestDao;
import com.proiot.process.domain.ProcessLatest;
import com.proiot.process.service.ProcessLatestService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class ProcessLatestServiceImpl implements ProcessLatestService{
	@Autowired
	private ProcessLatestDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public ProcessLatest  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public ProcessLatest getById(int id){
		return dao.get(id);
	}
	
	public ProcessLatest getByDeviceCodeAndParameterCode(String deviceCode, String parameterCode){
		return dao.getByDeviceCodeAndParameterCode(deviceCode,parameterCode);
	}

		
	public Result updateProcessLatest(ProcessLatest processLatest){
		dao.update(processLatest);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addProcessLatest(ProcessLatest processLatest){
		if(dao.getByPropertyEq("code",processLatest.getCode())!=null){
			Result result = new Result();
			result.setResultCode("processLatest.exists");
			return result;
		}
		dao.add(processLatest);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteProcessLatest(int id){
		ProcessLatest processLatest = dao.get(id);
		dao.delete(processLatest);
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

	public Result addOperationCommand(ProcessLatest processLatest) {
		// TODO Auto-generated method stub
		return addProcessLatest(processLatest);
	}
}
