package com.proiot.switchgear.service.impl;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.switchgear.dao.SwitchgearBomDao;
import com.proiot.switchgear.domain.ProductBom;
import com.proiot.switchgear.domain.SwitchgearBom;
import com.proiot.switchgear.service.SwitchgearBomService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class SwitchgearBomServiceImpl implements SwitchgearBomService{
	@Autowired
	private SwitchgearBomDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public SwitchgearBom  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public SwitchgearBom getById(int id){
		return dao.get(id);
	}

		
	public Result updateSwitchgearBom(SwitchgearBom switchgearBom){
		dao.update(switchgearBom);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addSwitchgearBom(SwitchgearBom switchgearBom){
		
		dao.add(switchgearBom);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteSwitchgearBom(int id){
		SwitchgearBom switchgearBom = dao.get(id);
		dao.delete(switchgearBom);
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
	
	public Result validateUpdate(SwitchgearBom switchgearBom) {
		SwitchgearBom searchObj=dao.getByPropertyEq("code", switchgearBom.getCode());
		if(searchObj!=null && searchObj.getId()!=switchgearBom.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public PaginationSupport findBomCombindToPageForWorker(int switchgearId, int startIndex, int rowsPerPage,
			String orderProperty, String orderDirect) {
		PaginationSupport page= dao.findBomCombindToPageForWorker(switchgearId,startIndex, rowsPerPage, orderProperty, orderDirect);
		 return page;
	}
	public List<SwitchgearBom> getBomListBySn(String sn, String flow) {
		/*if(StringUtils.isBlank(flow)) {
			String queryString="select * from switchgear_bom where code_sn='"+sn+"' order by process_code ";
			return dao.ExecuteLocalQuery(queryString, ProductBom.class);
		}else {
			String queryString="select * from switchgear_bom where code_sn='"+sn+"' and process_code='"+flow +"' order by process_code ";
			return dao.ExecuteLocalQuery(queryString, ProductBom.class);
		
		}
		*/
		String queryString="select * from switchgear_bom where code='"+sn+"' order by seq_index ";
		return dao.ExecuteLocalQuery(queryString, SwitchgearBom.class);
		
		
	}
}
