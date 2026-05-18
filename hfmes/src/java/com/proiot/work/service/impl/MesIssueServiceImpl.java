package com.proiot.work.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.work.dao.MesIssueDao;
import com.proiot.work.domain.MesIssue;
import com.proiot.work.service.MesIssueService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class MesIssueServiceImpl implements MesIssueService{
	@Autowired
	private MesIssueDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public MesIssue  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public MesIssue getById(int id){
		return dao.get(id);
	}

		
	public Result updateMesIssue(MesIssue mesIssue){
		dao.update(mesIssue);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addMesIssue(MesIssue mesIssue){
		MesIssue oldIssue=dao.getByPropertyEq("code",mesIssue.getCode());
		/*if(oldIssue!=null && oldIssue.getIssueCode()==mesIssue.getIssueCode()){
			
			Result result = new Result();
			result.setResultCode("mesIssue.exists");
			return result;
		}*/
		dao.add(mesIssue);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteMesIssue(int id){
		MesIssue mesIssue = dao.get(id);
		dao.delete(mesIssue);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public PaginationSupport findLikeCombindToPage(String code, String wbs, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage(code,wbs,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public List findAllData(String code, String nameCn, String nameEn, String orderProperty, String orderDirect) {
		 List list= dao.findAllDataList(code,nameCn,nameEn, orderProperty, orderDirect);
		 return list;
	}
	
	public Result validateUpdate(MesIssue mesIssue) {
		MesIssue searchObj=dao.getByPropertyEq("code", mesIssue.getCode());
		if(searchObj!=null && searchObj.getId()!=mesIssue.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	public void deleteMesIssuesBomMissed(String planCode) {
		String sql= "delete from mes_issue where issue_code=1 and sn in (select code from product_plan_switchgear where wbs='"+planCode+"')";
		dao.executeLocalSQL(sql);
	}
	public void deleteMesIssuesReportFailed(String sn) {
		String sql= "delete from mes_issue where category=1 and sn ='"+sn+"')";
		dao.executeLocalSQL(sql);
	}
}
