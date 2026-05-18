package com.proiot.qa.service.impl;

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
import com.proiot.qa.dao.QaRecordItemDao;
import com.proiot.qa.domain.QaRecordItem;
import com.proiot.qa.service.QaRecordItemService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class QaRecordItemServiceImpl implements QaRecordItemService{
	@Autowired
	private QaRecordItemDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public QaRecordItem  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public QaRecordItem getById(int id){
		return dao.get(id);
	}

		
	public Result updateQaRecordItem(QaRecordItem qaRecordItem){
		dao.update(qaRecordItem);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addQaRecordItem(QaRecordItem qaRecordItem){
		ArrayList<String> props=new ArrayList<String>();
		props.add("code");
		props.add("qaCategoryId");
		props.add("seq");
		ArrayList<Object> values=new ArrayList<Object>();
		values.add(qaRecordItem.getCode());
		values.add(qaRecordItem.getQaCategoryId());
		values.add(qaRecordItem.getSeq());
		if(dao.getByPropertiesEq(props, values)!=null){
			Result result = new Result();
			result.setResultCode("qaRecordItem.exists");
			return result;
		}
		dao.add(qaRecordItem);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteQaRecordItem(int id){
		QaRecordItem qaRecordItem = dao.get(id);
		dao.delete(qaRecordItem);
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
	
	public Result validateUpdate(QaRecordItem qaRecordItem) {
		QaRecordItem searchObj=dao.getByPropertyEq("code", qaRecordItem.getCode());
		if(searchObj!=null && searchObj.getId()!=qaRecordItem.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public List<QaRecordItem> getItemsByCategoryId(int categoryId) {
		String sql="select * from qa_record_item where qa_category_id="+categoryId+ " order by seq";
		return dao.ExecuteLocalQuery(sql, QaRecordItem.class);
	}
}
