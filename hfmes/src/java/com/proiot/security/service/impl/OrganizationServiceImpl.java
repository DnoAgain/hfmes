package com.proiot.security.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.security.dao.OrganizationDao;
import com.proiot.security.domain.Organization;
import com.proiot.security.service.OrganizationService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class OrganizationServiceImpl implements OrganizationService{
	@Autowired
	private OrganizationDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public Organization  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public Organization getById(int id){
		return dao.get(id);
	}

		
	public Result updateOrganization(Organization organization){
		dao.update(organization);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addOrganization(Organization organization){
		if(dao.getByPropertyEq("code",organization.getCode())!=null){
			Result result = new Result();
			result.setResultCode("organization.exists");
			return result;
		}
		dao.add(organization);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteOrganization(int id){
		Organization organization = dao.get(id);
		dao.delete(organization);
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
	
	public Result validateUpdate(Organization organization) {
		Organization searchObj=dao.getByPropertyEq("code", organization.getCode());
		if(searchObj!=null && searchObj.getId()!=organization.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
}
