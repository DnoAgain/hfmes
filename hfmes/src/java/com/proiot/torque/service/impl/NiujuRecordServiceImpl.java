package com.proiot.torque.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.torque.dao.NiujuRecordDao;
import com.proiot.torque.domain.NiujuRecord;
import com.proiot.torque.service.NiujuRecordService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class NiujuRecordServiceImpl implements NiujuRecordService{
	@Autowired
	private NiujuRecordDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public NiujuRecord  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public NiujuRecord getById(int id){
		return dao.get(id);
	}

		
	public Result updateNiujuRecord(NiujuRecord niujuRecord){
		dao.update(niujuRecord);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addNiujuRecord(NiujuRecord niujuRecord){
		if(dao.getByPropertyEq("code",niujuRecord.getCode())!=null){
			Result result = new Result();
			result.setResultCode("niujuRecord.exists");
			return result;
		}
		dao.add(niujuRecord);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteNiujuRecord(int id){
		NiujuRecord niujuRecord = dao.get(id);
		dao.delete(niujuRecord);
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
	
	public Result validateUpdate(NiujuRecord niujuRecord) {
		NiujuRecord searchObj=dao.getByPropertyEq("code", niujuRecord.getCode());
		if(searchObj!=null && searchObj.getId()!=niujuRecord.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
}
