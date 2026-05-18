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
import com.proiot.qa.dao.AbnormalItemDao;
import com.proiot.qa.domain.AbnormalItem;
import com.proiot.qa.service.AbnormalItemService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class AbnormalItemServiceImpl implements AbnormalItemService{
	@Autowired
	private AbnormalItemDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public AbnormalItem  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public AbnormalItem getById(int id){
		return dao.get(id);
	}

		
	public Result updateAbnormalItem(AbnormalItem abnormalItem){
		dao.update(abnormalItem);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addAbnormalItem(AbnormalItem abnormalItem){
		if(dao.getByPropertyEq("code",abnormalItem.getCode())!=null){
			Result result = new Result();
			result.setResultCode("abnormalItem.exists");
			return result;
		}
		dao.add(abnormalItem);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteAbnormalItem(int id){
		AbnormalItem abnormalItem = dao.get(id);
		dao.delete(abnormalItem);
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
	
	public Result validateUpdate(AbnormalItem abnormalItem) {
		AbnormalItem searchObj=dao.getByPropertyEq("code", abnormalItem.getCode());
		if(searchObj!=null && searchObj.getId()!=abnormalItem.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public PaginationSupport findLikeCombindToPage(String code, String category, int startIndex, int rowsPerPage,
			String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage(code,category,startIndex, rowsPerPage, orderProperty, orderDirect);
		 return page;
	}
}
