package com.proiot.bas.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.bas.dao.PlatformDao;
import com.proiot.bas.domain.Platform;
import com.proiot.bas.service.PlatformService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class PlatformServiceImpl implements PlatformService{
	@Autowired
	private PlatformDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public Platform  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public Platform getById(int id){
		return dao.get(id);
	}

		
	public Result updatePlatform(Platform platform){
		dao.update(platform);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addPlatform(Platform platform){
		if(dao.getByPropertyEq("code",platform.getCode())!=null){
			Result result = new Result();
			result.setResultCode("platform.exists");
			return result;
		}
		dao.add(platform);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deletePlatform(int id){
		Platform platform = dao.get(id);
		dao.delete(platform);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public PaginationSupport findLikeCombindToPage(String code, String platformType, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage(code,platformType,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public List findAllData(String code, String nameCn, String nameEn, String orderProperty, String orderDirect) {
		 List list= dao.findAllDataList(code,nameCn,nameEn, orderProperty, orderDirect);
		 return list;
	}
	
	public Result validateUpdate(Platform platform) {
		Platform searchObj=dao.getByPropertyEq("code", platform.getCode());
		if(searchObj!=null && searchObj.getId()!=platform.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public List<Platform> getPlatformsForRFIDSetting(int platformType) {
		String sql =" select * from platform where platform_type="+platformType + " order by code";
		return dao.ExecuteLocalQuery(sql, Platform.class);
	}
}
