package com.proiot.qc.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.proiot.bas.domain.BasDictData;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.qc.dao.QcItemDao;
import com.proiot.qc.domain.QcItem;
import com.proiot.qc.service.QcItemService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class QcItemServiceImpl implements QcItemService{
	@Autowired
	private QcItemDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public QcItem  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public QcItem getById(int id){
		return dao.get(id);
	}

		
	public Result updateQcItem(QcItem qcItem){
		dao.update(qcItem);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addQcItem(QcItem qcItem){
		
		ArrayList<String> propertyNames= new ArrayList<String>();
		propertyNames.add("code");
		propertyNames.add("categoryId");
		
		ArrayList values = new ArrayList();
		values.add(qcItem.getCode());
		values.add(qcItem.getCategoryId());
		QcItem qcItemOLD=dao.getByPropertiesEq(propertyNames, values);
		if(qcItemOLD!=null){
			Result result = new Result();
			result.setResultCode("qcItem.exists");
			return result;
		}
		dao.add(qcItem);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteQcItem(int id){
		QcItem qcItem = dao.get(id);
		dao.delete(qcItem);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public PaginationSupport findLikeCombindToPage(String code, String nameCn, String categoryId, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage(code,nameCn, categoryId,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public List findAllData(String code, String nameCn, String nameEn, String orderProperty, String orderDirect) {
		 List list= dao.findAllDataList(code,nameCn,nameEn, orderProperty, orderDirect);
		 return list;
	}
	
	public List findAllData(int categoryId, String orderProperty, String orderDirect) {
		 List list= dao.findAllDataList(categoryId, orderProperty, orderDirect);
		 return list;
	}
	
	public Result validateUpdate(QcItem qcItem) {
		QcItem searchObj=dao.getByPropertyEq("code", qcItem.getCode());
		if(searchObj!=null && searchObj.getId()!=qcItem.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public List<QcItem> getListByCodeLike(String prefix) {
		return dao.getListByCodeLike(prefix);
	}

	public List getAllActiveList() {
		String sql="select * from qc_item where active=true order by code";
		return  dao.ExecuteLocalQuery(sql, QcItem.class);
	}

	public PaginationSupport findLikeCombindToPage(String categoryId, int startIndex, int rowsPerPage,
			String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage( categoryId,startIndex, rowsPerPage, orderProperty, orderDirect);
		 return page;
	}
}
