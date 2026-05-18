package com.proiot.process.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.process.dao.VstationDao;
import com.proiot.process.domain.Vstation;
import com.proiot.process.service.VstationService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class VstationServiceImpl implements VstationService{
	@Autowired
	private VstationDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public Vstation  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public Vstation getById(int id){
		return dao.get(id);
	}

		
	public Result updateVstation(Vstation vstation){
		dao.update(vstation);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addVstation(Vstation vstation){
		if(dao.getByPropertyEq("code",vstation.getCode())!=null){
			Result result = new Result();
			result.setResultCode("vstation.exists");
			return result;
		}
		dao.add(vstation);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteVstation(int id){
		Vstation vstation = dao.get(id);
		dao.delete(vstation);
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
	
	public Result validateUpdate(Vstation vstation) {
		Vstation searchObj=dao.getByPropertyEq("code", vstation.getCode());
		if(searchObj!=null && searchObj.getId()!=vstation.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public void updateStationsStatus() {
		// TODO Auto-generated method stub
		dao.updateStationsStatus();
	}

	public List<Vstation> getStationsToDisplay() {
		String sql="select * from vstation order by seqmac_addr, mac_addr";
		return  dao.ExecuteLocalQuery(sql,Vstation.class);
	}
}
