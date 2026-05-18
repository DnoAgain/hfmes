package com.proiot.qc.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;









import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.qc.dao.BreakerBreakinTestDao;
import com.proiot.qc.dao.BreakerFinalTestDao;
import com.proiot.qc.domain.BreakerBreakinTest;
import com.proiot.qc.domain.BreakerFinalTest;
import com.proiot.qc.service.BreakerFinalTestService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class BreakerFinalTestServiceImpl implements BreakerFinalTestService{
	@Autowired
	private BreakerFinalTestDao dao;
	
	
	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public BreakerFinalTest  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public BreakerFinalTest getById(int id){
		return dao.get(id);
	}

		
	public Result updateBreakerFinalTest(BreakerFinalTest breakerFinalTest){
		//测试通过后，不能继续添加新的测试记录。
		List list=searchUpdateBreakerFinalTest(breakerFinalTest.getCode(),breakerFinalTest.getId());
		if(list.size()>0){
			Result result = new Result();
			result.setResultCode("breakerFinalTest.alreadyTest");
			return result;
		}
		/*//检查是否在product_timerecord 某工位上有相应的时间记录
		List list2=searchAddBreakerFinalTest(breakerFinalTest.getCode(),breakerFinalTest.getWorkstationCode(),
			breakerFinalTest.getStartTime(),breakerFinalTest.getEndTime());
		if(list2.size()!=1){
			Result result = new Result();
			result.setResultCode("breakerFinalTest.ProductTimeRecordNotExits");
			return result;
		}
		//检查一个工位时间段 是否有冲突
		List list3=searchUpdateBreakerFinalTest2(breakerFinalTest.getId(),breakerFinalTest.getWorkstationCode(),
				breakerFinalTest.getStartTime(),breakerFinalTest.getEndTime());
		if(list3.size()>0){
			Result result = new Result();
			result.setResultCode("breakerFinalTest.timeConflict");
			return result;
		}*/
		dao.update(breakerFinalTest);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	private List searchUpdateBreakerFinalTest2(int id, String workstationCode,
			Date startTime, Date endTime) {
		List list=dao.searchUpdateBreakerFinalTest2(id,workstationCode,startTime,endTime);
		return list;
	}

	private List searchUpdateBreakerFinalTest(String code, int id) {
		List list=dao.searchUpdateBreakerFinalTest( code,  id);
		return list;
	}

	public Result addBreakerFinalTest(BreakerFinalTest breakerFinalTest){
		//测试通过后，不能继续添加新的测试记录。
        DetachedCriteria dc = DetachedCriteria.forClass(BreakerFinalTest.class);
        dc.add(Restrictions.eq("withstandVoltageResult", 1));
		dc.add(Restrictions.eq("resistanceResult", 1));
		dc.add(Restrictions.eq("switchonoffResult", 1));
		dc.add(Restrictions.eq("lineResult", 1));
		dc.add(Restrictions.eq("code", breakerFinalTest.getCode()));
		if(dao.findByCriteria(dc).size()>0){
			Result result = new Result();
			result.setResultCode("breakerFinalTest.alreadyTest");
			return result;
		}
		/*//检查是否在product_timerecord 某工位上有相应的时间记录
		List list=searchAddBreakerFinalTest(breakerFinalTest.getCode(),breakerFinalTest.getWorkstationCode(),
				breakerFinalTest.getStartTime(),breakerFinalTest.getEndTime());
		if(list.size()!=1){
			Result result = new Result();
			result.setResultCode("breakerFinalTest.ProductTimeRecordNotExits");
			return result;
		}
		//检查一个工位时间段 是否有冲突
		List list2=searchAddBreakerFinalTest2(breakerFinalTest.getWorkstationCode(),
				breakerFinalTest.getStartTime(),breakerFinalTest.getEndTime());
		if(list2.size()>0){
			Result result = new Result();
			result.setResultCode("breakerFinalTest.timeConflict");
			return result;
		}*/
		
		dao.add(breakerFinalTest);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	private List searchAddBreakerFinalTest2(String workstationCode,
			Date startTime, Date endTime) {
		List list=dao.searchAddBreakerFinalTest2(workstationCode,startTime,endTime);
		return list;
	}

	private List searchAddBreakerFinalTest(String code, String workstationCode,
			Date startTime, Date endTime) {
		List list=dao.searchAddBreakerFinalTest(code,workstationCode,startTime,endTime);
		return list;
	}

	public Result deleteBreakerFinalTest(int id){
		BreakerFinalTest breakerFinalTest = dao.get(id);
		dao.delete(breakerFinalTest);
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

	public PaginationSupport findLikeCombindToPage2(String code, String result,String orderCode,
			int startIndex, int rowsPerPage, String orderProperty,
			String orderAsc) {
		 PaginationSupport page= dao.findLikeCombindToPage2(code,result,orderCode,startIndex, rowsPerPage, orderProperty, orderAsc);
		 return page;
	}

	public void deleteBySerialCode(String serialCode) {
		// TODO Auto-generated method stub
		dao.deleteBySerialCode(serialCode);
	}

	public void updateSerialCode(String oldSerialCode, String serialCode) {
		dao.updateSerialCode(oldSerialCode,  serialCode);
		
	}

	
}
