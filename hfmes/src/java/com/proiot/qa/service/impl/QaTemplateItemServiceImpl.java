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
import com.proiot.qa.dao.QaTemplateItemDao;
import com.proiot.qa.domain.QaTemplateItem;
import com.proiot.qa.service.QaTemplateItemService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class QaTemplateItemServiceImpl implements QaTemplateItemService{
	@Autowired
	private QaTemplateItemDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public QaTemplateItem  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public QaTemplateItem getById(int id){
		return dao.get(id);
	}

		
	public Result updateQaTemplateItem(QaTemplateItem qaTemplateItem){
		dao.update(qaTemplateItem);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addQaTemplateItem(QaTemplateItem qaTemplateItem){
		
		dao.add(qaTemplateItem);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteQaTemplateItem(int id){
		QaTemplateItem qaTemplateItem = dao.get(id);
		dao.delete(qaTemplateItem);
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
	
	public Result validateUpdate(QaTemplateItem qaTemplateItem) {
		ArrayList<String> props=new ArrayList<String>();
		props.add("categoryId");
		props.add("seq");
		ArrayList<Object> values=new ArrayList<Object>();
		values.add(qaTemplateItem.getCategoryId());
		values.add(qaTemplateItem.getSeq());
		QaTemplateItem searchObj=dao.getByPropertiesEq(props, values);
		if(searchObj!=null && searchObj.getId()!=qaTemplateItem.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public List getAllActiveList(String productCode) {
		String sql="select * from qa_template_item where product_code='"+productCode+"' order by category_code,seq";
		return dao.ExecuteLocalQuery(sql, QaTemplateItem.class);
	}

	public PaginationSupport findLikeCombindToPageUnder(int categoryId, int startIndex, int rowsPerPage,
			String orderProperty, String orderDirect) {
		return  dao.findLikeCombindToPageUnder(categoryId, startIndex, rowsPerPage,
				orderProperty,  orderDirect);
	}

	public List<QaTemplateItem> getListByCategory(int categoryId) {
		String sql="select * from qa_template_item where category_id="+categoryId+" order by seq";
		return dao.ExecuteLocalQuery(sql, QaTemplateItem.class);
	}
}
