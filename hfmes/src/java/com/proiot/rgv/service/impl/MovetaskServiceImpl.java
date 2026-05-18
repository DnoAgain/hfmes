package com.proiot.rgv.service.impl;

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
import com.proiot.rgv.dao.MovetaskDao;
import com.proiot.rgv.domain.Movetask;
import com.proiot.rgv.service.MovetaskService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class MovetaskServiceImpl implements MovetaskService{
	@Autowired
	private MovetaskDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public Movetask  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public Movetask getById(int id){
		return dao.get(id);
	}

		
	public Result updateMovetask(Movetask movetask){
		dao.update(movetask);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addMovetask(Movetask movetask){
		if(dao.getByPropertyEq("code",movetask.getCode())!=null){
			Result result = new Result();
			result.setResultCode("movetask.exists");
			return result;
		}
		dao.add(movetask);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteMovetask(int id){
		Movetask movetask = dao.get(id);
		dao.delete(movetask);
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
	
	public Result validateUpdate(Movetask movetask) {
		Movetask searchObj=dao.getByPropertyEq("code", movetask.getCode());
		if(searchObj!=null && searchObj.getId()!=movetask.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public PaginationSupport searchMoveTaskToPage(String fromCell, String toCell, String sn, String status,
			int startIndex, int rowsPerPage, String orderProperty, String orderDirect) {
		PaginationSupport page= dao.searchMoveTaskToPage(fromCell,toCell, sn, status,startIndex, rowsPerPage, orderProperty, orderDirect);
		 return page;
	}

	public Movetask findMovetaskLastest(int fromMacAddr, int toMacAddr) {
		ArrayList<String> ps= new ArrayList<String>();
		ArrayList<Object> vs=new ArrayList<Object>();
		ps.add("fromCell");
		vs.add(Integer.valueOf(fromMacAddr));
		ps.add("toCell");
		vs.add(Integer.valueOf(toMacAddr));
		ps.add("status");
		vs.add(Integer.valueOf(Movetask.Status_NEW));
		Movetask task=dao.getByPropertiesEq(ps,vs);
		if(task!=null)return task;
		
		ps= new ArrayList<String>();
		vs=new ArrayList<Object>();
		ps.add("fromCell");
		vs.add(Integer.valueOf(fromMacAddr));
		ps.add("toCell");
		vs.add(Integer.valueOf(toMacAddr));
		ps.add("status");
		vs.add(Integer.valueOf(Movetask.Status_Onging));
		task=dao.getByPropertiesEq(ps,vs);
		
		return task;
	}

	public Movetask findMovetaskSameTargetlastest(int toMacAddr) {
		ArrayList<String> ps= new ArrayList<String>();
		ArrayList<Object> vs=new ArrayList<Object>();
		ps.add("toCell");
		vs.add(Integer.valueOf(toMacAddr));
		ps.add("status");
		vs.add(Integer.valueOf(Movetask.Status_NEW));
		Movetask task=dao.getByPropertiesEq(ps,vs);
		if(task!=null)return task;
		
		ps= new ArrayList<String>();
		vs=new ArrayList<Object>();
		ps.add("toCell");
		vs.add(Integer.valueOf(toMacAddr));
		ps.add("status");
		vs.add(Integer.valueOf(Movetask.Status_Onging));
		task=dao.getByPropertiesEq(ps,vs);
		return task;
	}
	
	public Movetask findMovetaskSameSourcelastest(int fromMacAddr) {
		ArrayList<String> ps= new ArrayList<String>();
		ArrayList<Object> vs=new ArrayList<Object>();
		ps.add("fromCell");
		vs.add(Integer.valueOf(fromMacAddr));
		ps.add("status");
		vs.add(Integer.valueOf(Movetask.Status_NEW));
		Movetask task=dao.getByPropertiesEq(ps,vs);
		if(task!=null)return task;
		
		ps= new ArrayList<String>();
		vs=new ArrayList<Object>();
		ps.add("fromCell");
		vs.add(Integer.valueOf(fromMacAddr));
		ps.add("status");
		vs.add(Integer.valueOf(Movetask.Status_Onging));
		task=dao.getByPropertiesEq(ps,vs);
		return task;
	}

	public Movetask findMovetaskNewSource(int stationAddr) {
		return dao.findMovetaskNewSource(stationAddr);
		
	}

	public Movetask findSourcelastest(int fromCelId) {
		ArrayList<String> ps= new ArrayList<String>();
		ArrayList<Object> vs=new ArrayList<Object>();
		ps.add("fromCell");
		vs.add(Integer.valueOf(fromCelId));
		ps.add("status");
		vs.add(Integer.valueOf(Movetask.Status_NEW));
		Movetask task=dao.getByPropertiesEq(ps,vs);
		if(task!=null)return task;
		
		ps= new ArrayList<String>();
		vs=new ArrayList<Object>();
		ps.add("fromCell");
		vs.add(Integer.valueOf(fromCelId));
		ps.add("status");
		vs.add(Integer.valueOf(Movetask.Status_Onging));
		task=dao.getByPropertiesEq(ps,vs);
		return task;
	}

	public Movetask findByFromToLatest(int fromaddr, int toaddr) {
		ArrayList<String> ps= new ArrayList<String>();
		ArrayList<Object> vs=new ArrayList<Object>();
		ps.add("fromCell");
		vs.add(Integer.valueOf(fromaddr));
		ps.add("toCell");
		vs.add(Integer.valueOf(toaddr));
		ps.add("status");
		vs.add(Integer.valueOf(Movetask.Status_NEW));
		Movetask task=dao.getByPropertiesEq(ps,vs);
		if(task!=null)return task;
		return task;
	}
	
	public int getRgvNum_NEW(int movefrom, int moveto) {
 	   
 	   ArrayList<String> inputArgmentNames= new ArrayList<String>();
 		ArrayList<Class> intArgClasses = new ArrayList<Class>();
 		ArrayList<Object> inputArguments = new ArrayList<Object>();
 		
		inputArgmentNames.add("movefrom");
		intArgClasses.add(Integer.class);
		inputArguments.add(movefrom);
		
		
		inputArgmentNames.add("moveto");
		intArgClasses.add(Integer.class);
		inputArguments.add(moveto);
 	
		ArrayList<String> outputArgumentNames = new ArrayList<String>();
		outputArgumentNames.add("result");
		ArrayList<Class> outputArgClasses = new ArrayList<Class>();
		outputArgClasses.add(Integer.class);
 	   
 	   
 	   
 	   
 	   List retList=dao.callStoragedFucntion("get_rgv_num_new",
 			   inputArgmentNames,
				intArgClasses,
				inputArguments,
				outputArgumentNames,
				outputArgClasses);
		if(retList!=null){
			Integer result= (Integer)retList.get(0);
			
			System.out.println("return result="+result.intValue());
			return result;	
		}
		return -1;
	}
}
