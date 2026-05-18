package com.proiot.qa.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.qa.dao.AbnormalNoteDao;
import com.proiot.qa.domain.AbnormalNote;
import com.proiot.qa.service.AbnormalNoteService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class AbnormalNoteServiceImpl implements AbnormalNoteService{
	@Autowired
	private AbnormalNoteDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public AbnormalNote  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public AbnormalNote getById(int id){
		return dao.get(id);
	}

		
	public Result updateAbnormalNote(AbnormalNote abnormalNote){
		dao.update(abnormalNote);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addAbnormalNote(AbnormalNote abnormalNote){
		if(dao.getByPropertyEq("code",abnormalNote.getCode())!=null){
			Result result = new Result();
			result.setResultCode("abnormalNote.exists");
			return result;
		}
		dao.add(abnormalNote);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteAbnormalNote(int id){
		AbnormalNote abnormalNote = dao.get(id);
		dao.delete(abnormalNote);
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
	
	public Result validateUpdate(AbnormalNote abnormalNote) {
		AbnormalNote searchObj=dao.getByPropertyEq("code", abnormalNote.getCode());
		if(searchObj!=null && searchObj.getId()!=abnormalNote.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
}
