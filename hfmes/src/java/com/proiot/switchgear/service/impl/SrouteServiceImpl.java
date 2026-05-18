package com.proiot.switchgear.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.proiot.bas.domain.ProductlineSequence;
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.switchgear.dao.SrouteDao;
import com.proiot.switchgear.domain.Sroute;
import com.proiot.switchgear.service.SrouteService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class SrouteServiceImpl implements SrouteService{
	@Autowired
	private SrouteDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public Sroute  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public Sroute getById(int id){
		return dao.get(id);
	}

		
	public Result updateSroute(Sroute sroute){
		dao.update(sroute);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addSroute(Sroute sroute){
		if(dao.getByPropertyEq("code",sroute.getCode())!=null){
			Result result = new Result();
			result.setResultCode("sroute.exists");
			return result;
		}
		dao.add(sroute);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteSroute(int id){
		Sroute sroute = dao.get(id);
		dao.delete(sroute);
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
	
	public Result validateUpdate(Sroute sroute) {
		Sroute searchObj=dao.getByPropertyEq("code", sroute.getCode());
		if(searchObj!=null && searchObj.getId()!=sroute.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public Sroute getBySerialTypeId(int serialType) {
		return dao.findBySerialTypeId(serialType);
	}

	public int getNextSequence(Sroute sroute, ProductlineWorkstation currentwk,ProductlineSequence currentSeq) {
		int nextMac=0;
		int macAddr=currentSeq.getMacAddr();
		if(sroute.getWkip1()==macAddr) {
			nextMac=sroute.getWkip2();
			return nextMac;
		}
		if(sroute.getWkip2()==macAddr) {
			nextMac=sroute.getWkip3();
			return nextMac;
		}
		if(sroute.getWkip3()==macAddr) {
			nextMac=sroute.getWkip4();
			return nextMac;
		}
		if(sroute.getWkip4()==macAddr) {
			nextMac=sroute.getWkip5();
			return nextMac;
		}
		if(sroute.getWkip5()==macAddr) {
			nextMac=sroute.getWkip6();
			return nextMac;
		}
		if(sroute.getWkip6()==macAddr) {
			nextMac=sroute.getWkip7();
			return nextMac;
		}
		if(sroute.getWkip7()==macAddr) {
			nextMac=sroute.getWkip8();
			return nextMac;
		}
		if(sroute.getWkip8()==macAddr) {
			nextMac=sroute.getWkip9();
			return nextMac;
		}
		if(sroute.getWkip9()==macAddr) {
			nextMac=sroute.getWkip10();
			return nextMac;
		}
		if(sroute.getWkip10()==macAddr) {
			nextMac=sroute.getWkip11();
			return nextMac;
		}
		if(sroute.getWkip11()==macAddr) {
			nextMac=sroute.getWkip12();
			return nextMac;
		}
		if(sroute.getWkip12()==macAddr) {
			nextMac=sroute.getWkip13();
			return nextMac;
		}
		if(sroute.getWkip13()==macAddr) {
			nextMac=sroute.getWkip14();
			return nextMac;
		}
		if(sroute.getWkip14()==macAddr) {
			nextMac=sroute.getWkip15();
			return nextMac;
		}
		if(sroute.getWkip15()==macAddr) {
			nextMac=sroute.getWkip16();
			return nextMac;
		}
		return nextMac;
		
	}

	public Sroute getByCategory(String category, float ratedVoltage) {
		return  dao.getByCategory(category,ratedVoltage);
	}

	public Sroute getByCategory(String category) {
		return  dao.getByCategory(category);
	}
}
