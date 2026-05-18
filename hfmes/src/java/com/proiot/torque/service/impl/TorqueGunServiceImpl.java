package com.proiot.torque.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.torque.dao.TorqueGunDao;
import com.proiot.torque.domain.NiujuCompleterecord;
import com.proiot.torque.domain.TorqueGun;
import com.proiot.torque.service.TorqueGunService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class TorqueGunServiceImpl implements TorqueGunService{
	@Autowired
	private TorqueGunDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public TorqueGun  findByCode(String code) {
		return dao.findByCode(code);
	}
	
	public TorqueGun getniuju(String niujutask) {
		String sqlString="select * from torque_gun where gun_pset like '%"+niujutask+"%'order by id desc limit 1 ";
		List<TorqueGun> list= dao.ExecuteLocalQuery(sqlString, TorqueGun.class);
		if(list.size()>0) {
			return list.get(0);
		}else {
			return null;
		}
	}

	
	public TorqueGun getById(int id){
		return dao.get(id);
	}

		
	public Result updateTorqueGun(TorqueGun torqueGun){
		dao.update(torqueGun);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addTorqueGun(TorqueGun torqueGun){
		if(dao.getByPropertyEq("code",torqueGun.getCode())!=null){
			Result result = new Result();
			result.setResultCode("torqueGun.exists");
			return result;
		}
		dao.add(torqueGun);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteTorqueGun(int id){
		TorqueGun torqueGun = dao.get(id);
		dao.delete(torqueGun);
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
	
	public List findAllGunData() {
		 List list= dao.getAllGunData();
		 return list;
	}
	
	public Result validateUpdate(TorqueGun torqueGun) {
		TorqueGun searchObj=dao.getByPropertyEq("code", torqueGun.getCode());
		if(searchObj!=null && searchObj.getId()!=torqueGun.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
}
