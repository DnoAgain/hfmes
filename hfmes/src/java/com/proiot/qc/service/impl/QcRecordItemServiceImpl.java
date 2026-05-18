package com.proiot.qc.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.qc.dao.QcRecordItemDao;
import com.proiot.qc.domain.QcRecord;
import com.proiot.qc.domain.QcRecordItem;
import com.proiot.qc.service.QcRecordItemService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class QcRecordItemServiceImpl implements QcRecordItemService{
	@Autowired
	private QcRecordItemDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public QcRecordItem  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public QcRecordItem getById(int id){
		return dao.get(id);
	}

		
	public Result updateQcRecordItem(QcRecordItem qcRecordItem){
		dao.update(qcRecordItem);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addQcRecordItem(QcRecordItem qcRecordItem){
		/*if(dao.getByPropertyEq("code",qcRecordItem.getCode())!=null){
			Result result = new Result();
			result.setResultCode("qcRecordItem.exists");
			return result;
		}*/
		dao.add(qcRecordItem);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteQcRecordItem(int id){
		QcRecordItem qcRecordItem = dao.get(id);
		dao.delete(qcRecordItem);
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
	
	public Result validateUpdate(QcRecordItem qcRecordItem) {
		QcRecordItem searchObj=dao.getByPropertyEq("code", qcRecordItem.getCode());
		if(searchObj!=null && searchObj.getId()!=qcRecordItem.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public QcRecordItem getItemByQcRecordAndCode(int qcRecorrdId, String recordIdPrefix) {
		String sql ="select * from qc_record_item where qc_record_id='" +qcRecorrdId+"' and record_id like '" +recordIdPrefix+"%' order by create_datetime desc limit 1";
	    List list= dao.ExecuteLocalQuery(sql, QcRecordItem.class);
	    if(list.size()>0) {
	    	 return  (QcRecordItem)list.get(0);
	    }else {
	    	 return null;
	    }
	}

	public void deleteQcRecordItemByRecord(int rid) {
		String sql="delete from qc_record_item where qc_record_id="+rid;
		dao.executeLocalSQL(sql);
		
	}

	public List<QcRecordItem> getItemByQcRecordId(int qcRecordId) {
		String sql ="select * from qc_record_item where qc_record_id=" +qcRecordId + "  order by id ";
	    List list= dao.ExecuteLocalQuery(sql, QcRecordItem.class);
	   return  list;
		
	}

	public PaginationSupport findLikeCombindToPage2(String pid, int startIndex,
			int rowsPerPage, String orderProperty, String orderDirect) {
		PaginationSupport page= dao.findLikeCombindToPage2( pid,startIndex, rowsPerPage, orderProperty, orderDirect);
		 return page;
	}

	public List getJixieData(String code, String otherCondictions) {
		if(otherCondictions==null)otherCondictions="1=1";
		String sql="select * from qc_record_item where qc_record_id =(select id from qc_record where station_code in ('ST28') and product_id='"+code+"' order by id desc limit 1) and (" +otherCondictions  + " )  order by record_id ";
		  System.out.println("getJixieData结果:" + sql);
		return  dao.ExecuteLocalQuery(sql, QcRecordItem.class);
	}
	
	public List getMoheData(String code, String otherCondictions) {
		if(otherCondictions==null)otherCondictions="1=1";
		String sql="select * from qc_record_item where qc_record_id =(select id from qc_record where station_code in ('ST4','ST5','ST6') and product_id='"+code+"' order by id desc limit 1) and (" +otherCondictions  + " )  order by record_id ";
		  System.out.println("getMoheData结果:" + sql);
		return  dao.ExecuteLocalQuery(sql, QcRecordItem.class);
	}
	
	public List gethuiluR(String code, String otherCondictions) {
		if(otherCondictions==null)otherCondictions="1=1";
		String sql="select * from qc_record_item where qc_record_id =(select id from qc_record where station_code in ('ST29') and product_id='"+code+"' order by id desc limit 1) and (" +otherCondictions  + " )  order by record_id";
		  System.out.println("gethuiluR结果:" + sql);
		return  dao.ExecuteLocalQuery(sql, QcRecordItem.class);
	}
	
	
	
	public List getJufang(String code, String otherCondictions) {
		if(otherCondictions==null)otherCondictions="1=1";
		String sql="select * from qc_record_item where qc_record_id =(select id from qc_record where station_code in ('ST11') and product_id='"+code+"' order by id desc limit 1) and (" +otherCondictions  + " )  order by record_id";
		  System.out.println("getJufangData结果:" + sql);
		return  dao.ExecuteLocalQuery(sql, QcRecordItem.class);
	}
	
	
}
