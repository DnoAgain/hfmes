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
import com.proiot.torque.dao.NiujuTaskrecordDao;
import com.proiot.torque.domain.NiujuTaskrecord;
import com.proiot.torque.service.NiujuTaskrecordService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class NiujuTaskrecordServiceImpl implements NiujuTaskrecordService{
	@Autowired
	private NiujuTaskrecordDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public NiujuTaskrecord  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public NiujuTaskrecord getById(int id){
		return dao.get(id);
	}

		
	public Result updateNiujuTaskrecord(NiujuTaskrecord niujuTaskrecord){
		dao.update(niujuTaskrecord);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addNiujuTaskrecord(NiujuTaskrecord niujuTaskrecord){
		if(dao.getByPropertyEq("code",niujuTaskrecord.getCode())!=null){
			Result result = new Result();
			result.setResultCode("niujuTaskrecord.exists");
			return result;
		}
		dao.add(niujuTaskrecord);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	public NiujuTaskrecord getNiujuTaskrecord(String wbs,String addr) {
		String sql="select * from niuju_taskrecord where wbs = '"+wbs+"'and seqcode = '"+addr+"' order by id desc limit 1";
		List<NiujuTaskrecord> list= dao.ExecuteLocalQuery(sql, NiujuTaskrecord.class);
		if(list.size()>0) {
			return list.get(0);
		}else {
			return null;
		}
	}
	
	
	public Result deleteNiujuTaskrecord(int id){
		NiujuTaskrecord niujuTaskrecord = dao.get(id);
		dao.delete(niujuTaskrecord);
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
	
	public Result validateUpdate(NiujuTaskrecord niujuTaskrecord) {
		NiujuTaskrecord searchObj=dao.getByPropertyEq("code", niujuTaskrecord.getCode());
		if(searchObj!=null && searchObj.getId()!=niujuTaskrecord.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
}
