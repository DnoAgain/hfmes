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
import com.proiot.security.dao.DepartsDao;
import com.proiot.security.domain.Depart;
import com.proiot.security.domain.User;
import com.proiot.security.service.DepartsService;
import com.proiot.util.constants.Exceptions;
import com.proiot.utils.session.SessionUtil;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class DepartsServiceImpl implements DepartsService{
	@Autowired
	private DepartsDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public Depart  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public Depart getById(int id){
		return dao.get(id);
	}

	/***
	 *  重要提示：
	 *  hibernate查找到相同的对象，原来的departs变成NULL，所以需要经过转存
	 *  clark 2015-8-30 16:21
	 *  需要查找是否有相同的CODE记录，如果是不同的ID，那么就不可以更新。
	 * ***/
	
	public Result updateDeparts(Depart departs){
		String nameCn= departs.getNameCn();
		String nameEn= departs.getNameEn();
		String updateBy= departs.getUpdateBy();
		String code= departs.getCode();
		System.out.println("service update departs code="+code);
		Depart depart1=dao.findByCode(departs.getCode());
		if(depart1!=null && depart1.getId()!=departs.getId()){
			return new Result(Exceptions.CodeExists);
		}
		if(depart1==null){
			dao.update(departs);
		}else{
		   depart1.setNameCn(nameCn);
		   depart1.setNameEn(nameEn);
		   depart1.setCode(code);
		   depart1.setUpdateBy(updateBy);
		   dao.update(depart1);
		}
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addDeparts(Depart departs){
		if(dao.getByPropertyEq("code",departs.getCode())!=null){
			Result result = new Result(Exceptions.CodeExists);
			//result.setResultCode(Exceptions.CodeExists);
			
			return result;
		}
		dao.add(departs);
		Depart parentNode= findByCode(departs.getParentCode());
		parentNode.setHaschild(true);
		dao.update(parentNode);
		
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteDeparts(int id){
		Depart depart = dao.get(id);
		String parentCode= depart.getParentCode();
		List nodeList= getNodeChildren(depart.getCode());
        if(nodeList.size()>0){
			return new Result(Exceptions.HaveChild);
		}
        if(dao.getUsersCountByDepart(depart.getCode())>0){
        	return new Result("HaveUsersUnderDepart");
        }
		dao.delete(depart);
		
		nodeList= getNodeChildren(parentCode);
		Depart parentNode= findByCode(parentCode);
		if(nodeList.size()==0){
			parentNode.setHaschild(false);
			parentNode.setUpdateDatetime(new Date());
			dao.update(parentNode);
		}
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
	public List getNodeChildren(String parentCode){
		List list=dao.getNodeChildren(parentCode);
		return list;
	}
}
