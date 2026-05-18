package com.proiot.qc.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.type.StandardBasicTypes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.qc.dao.QcDefectCodeDao;
import com.proiot.qc.domain.QcDefectCode;
import com.proiot.qc.service.QcDefectCodeService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class QcDefectCodeServiceImpl implements QcDefectCodeService{
	@Autowired
	private QcDefectCodeDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public QcDefectCode  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public QcDefectCode getById(int id){
		return dao.get(id);
	}

		
	public Result updateQcDefectCode(QcDefectCode qcDefectCode){
		dao.update(qcDefectCode);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addQcDefectCode(QcDefectCode qcDefectCode){
		if(dao.getByPropertyEq("code",qcDefectCode.getCode())!=null){
			Result result = new Result();
			result.setResultCode("qcDefectCode.exists");
			return result;
		}
		dao.add(qcDefectCode);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteQcDefectCode(int id){
		QcDefectCode qcDefectCode = dao.get(id);
		dao.delete(qcDefectCode);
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
	
	public Result validateUpdate(QcDefectCode qcDefectCode) {
		QcDefectCode searchObj=dao.getByPropertyEq("code", qcDefectCode.getCode());
		if(searchObj!=null && searchObj.getId()!=qcDefectCode.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public void deleteAll() {
		String sql="delete from qc_defect_code";
		dao.executeLocalSQL(sql);
		
	}

	public List getAllData() {
		String sql="select * from qc_defect_code   where enablemask=1 and deletemask=0 order by class_code, subclass_code,code";
		return dao.ExecuteLocalQuery(sql, QcDefectCode.class);
		
	}

	public List getFisrtClass() {
		
		String sql="select  distinct class_code itemcode,class_name  itemname from qc_defect_code";
		 ArrayList<String> fields= new ArrayList<String>();
         fields.add("itemcode");
         fields.add("itemname");
         
         ArrayList<org.hibernate.type.Type> types= new ArrayList<org.hibernate.type.Type>();
         types.add(StandardBasicTypes.STRING);
         types.add(StandardBasicTypes.STRING);
         List<CodeName> list =dao.ExecuteLocalQueryWithMappingResult(sql, fields, types, CodeName.class);
         for(CodeName item:list) {
        	   System.out.println(item.toString());
         }
         
		return list;
	}

	public List<CodeName> getSecondClass(String classCode) {
		String sql="select  distinct subclass_code itemcode,subclass_name  itemname from qc_defect_code where class_code='"+classCode+"'";
		 ArrayList<String> fields= new ArrayList<String>();
        fields.add("itemcode");
        fields.add("itemname");
        
        ArrayList<org.hibernate.type.Type> types= new ArrayList<org.hibernate.type.Type>();
        types.add(StandardBasicTypes.STRING);
        types.add(StandardBasicTypes.STRING);
        List<CodeName> list =dao.ExecuteLocalQueryWithMappingResult(sql, fields, types, CodeName.class);
        for(CodeName item:list) {
       	   System.out.println(item.toString());
        }
        
		return list;
	}

	public List getDefects(String classCode, String subclassCode) {
		String sql="select  * from qc_defect_code where enablemask=1 and deletemask=0  and class_code='"+classCode+"' and subclass_code='"+subclassCode+"' order by code";
		return  dao.ExecuteLocalQuery(sql,QcDefectCode.class);
	}
}
