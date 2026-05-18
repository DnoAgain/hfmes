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
import com.proiot.torque.dao.NiujuCompleterecordDao;
import com.proiot.torque.domain.NiujuCompleterecord;
import com.proiot.torque.service.NiujuCompleterecordService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class NiujuCompleterecordServiceImpl implements NiujuCompleterecordService{
	@Autowired
	private NiujuCompleterecordDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public NiujuCompleterecord  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public NiujuCompleterecord getById(int id){
		return dao.get(id);
	}

		
	public Result updateNiujuCompleterecord(NiujuCompleterecord niujuCompleterecord){
		dao.update(niujuCompleterecord);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addNiujuCompleterecord(NiujuCompleterecord niujuCompleterecord){
		if(dao.getByPropertyEq("code",niujuCompleterecord.getCode())!=null){
			Result result = new Result();
			result.setResultCode("niujuCompleterecord.exists");
			return result;
		}
		dao.add(niujuCompleterecord);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteNiujuCompleterecord(int id){
		NiujuCompleterecord niujuCompleterecord = dao.get(id);
		dao.delete(niujuCompleterecord);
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
	
	public Result validateUpdate(NiujuCompleterecord niujuCompleterecord) {
		NiujuCompleterecord searchObj=dao.getByPropertyEq("code", niujuCompleterecord.getCode());
		if(searchObj!=null && searchObj.getId()!=niujuCompleterecord.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	public NiujuCompleterecord getniujutaskcomplete(String sn,String seqcode,String niujutask) {
		String sqlString="select * from niuju_completerecord where sn= '"+sn+"'and seqcode = '"+seqcode+"' and niujutask= '"+niujutask+"' and task_complete= 1 order by id desc limit 1 ";
		List<NiujuCompleterecord> list= dao.ExecuteLocalQuery(sqlString, NiujuCompleterecord.class);
		if(list.size()>0) {
			return list.get(0);
		}else {
			return null;
		}
	}
}
