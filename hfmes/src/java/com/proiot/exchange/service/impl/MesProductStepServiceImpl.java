package com.proiot.exchange.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.process.dao.ProductTimerecordDao;
import com.proiot.swprocess.dao.ProductSeqflowDao;
import com.proiot.exchange.dao.MesProductStepDao;
import com.proiot.exchange.domain.MesProductStep;
import com.proiot.exchange.service.MesProductStepService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class MesProductStepServiceImpl implements MesProductStepService{
	@Autowired
	private MesProductStepDao dao;
	
	@Autowired
	ProductSeqflowDao timerecordDao;

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public MesProductStep  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public MesProductStep getById(int id){
		return dao.get(id);
	}

		
	public Result updateMesProductStep(MesProductStep mesProductStep){
		dao.update(mesProductStep);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addMesProductStep(MesProductStep mesProductStep){
		
		dao.add(mesProductStep);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteMesProductStep(int id){
		MesProductStep mesProductStep = dao.get(id);
		dao.delete(mesProductStep);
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
	
	public Result validateUpdate(MesProductStep mesProductStep) {
		
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public void addMsg(
			String serialCode,  int workstationId, String workstationCode, 
			 int wkMacaddr) {
		System.out.println("add product step serial_code="+serialCode+",workstationId="+workstationId
				    + ",workstationCode="+workstationCode+",wkMacaddr="+wkMacaddr);
		MesProductStep msg = new MesProductStep();
		msg.setCode(serialCode);
		msg.setWorkStation(workstationCode);
		msg.setEnterDatetime(timerecordDao.getLastestArriveDateForMESUpload(
				serialCode,wkMacaddr,workstationId)
				);
		msg.setExitDatetime(new Date());
		dao.add(msg);
		
		
		
	}

	public List<MesProductStep> getBySN(String serialCode) {
		List<MesProductStep> arr=dao.ExecuteLocalQuery("select * from  mes_product_step where code='"+serialCode+"' order by create_datetime " , MesProductStep.class);
		return arr;
	}
}
