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
import com.proiot.qc.dao.BreakerWithstandvoltageTestDao;
import com.proiot.qc.domain.BreakerBreakinTest;
import com.proiot.qc.domain.BreakerWithstandvoltageTest;
import com.proiot.qc.service.BreakerWithstandvoltageTestService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class BreakerWithstandvoltageTestServiceImpl implements BreakerWithstandvoltageTestService{
	@Autowired
	private BreakerWithstandvoltageTestDao dao;


	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public BreakerWithstandvoltageTest  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public BreakerWithstandvoltageTest getById(int id){
		return dao.get(id);
	}

		
	public Result updateBreakerWithstandvoltageTest(BreakerWithstandvoltageTest breakerWithstandvoltageTest){
		//测试通过后，不能继续添加新的测试记录。
	   List list=searchUpdateBreakerWithstandvoltageTest(breakerWithstandvoltageTest.getCode(),breakerWithstandvoltageTest.getId());
		if(list.size()>0){
		    Result result = new Result();
			result.setResultCode("breakerWithstandvoltageTest.alreadyTest");
			return result;
		}
		//检查是否在某工位上有相应的时间记录
		/*List list2=searchAddBreakerWithstandvoltageTest(breakerWithstandvoltageTest.getCode(),breakerWithstandvoltageTest.getWorkstationCode(),
				breakerWithstandvoltageTest.getStartTime(),breakerWithstandvoltageTest.getEndTime());
		if(list2.size()!=1){
			Result result = new Result();
			result.setResultCode("breakerWithstandvoltageTest.ProductTimeRecordNotExits");
			return result;
		}	
		List list3=searchUpdateBreakerWithstandvoltageTest2(breakerWithstandvoltageTest.getId(),breakerWithstandvoltageTest.getWorkstationCode(),
				breakerWithstandvoltageTest.getStartTime(),breakerWithstandvoltageTest.getEndTime());
		if(list3.size()>0){
			Result result = new Result();
			result.setResultCode("breakerWithstandvoltageTest.timeConflict");
			return result;
		}*/
		dao.update(breakerWithstandvoltageTest);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	private List searchUpdateBreakerWithstandvoltageTest2(int id,
			String workstationCode, Date startTime, Date endTime) {
		List list=dao.searchUpdateBreakerWithstandvoltageTest2(id,workstationCode,startTime,endTime);
		return list;
	}

	private List searchUpdateBreakerWithstandvoltageTest(String code, int id) {
		List list=dao.searchUpdateBreakerWithstandvoltageTest( code,  id);
		return list;
	}

	public Result addBreakerWithstandvoltageTest(BreakerWithstandvoltageTest breakerWithstandvoltageTest){
		//测试通过后，不能继续添加新的测试记录。
        DetachedCriteria dc = DetachedCriteria.forClass(BreakerWithstandvoltageTest.class);
		dc.add(Restrictions.eq("result", 1));
		dc.add(Restrictions.eq("code", breakerWithstandvoltageTest.getCode()));
		if(dao.findByCriteria(dc).size()>0){
			Result result = new Result();
			result.setResultCode("breakerWithstandvoltageTest.alreadyTest");
			return result;
		}
		/*//检查是否在某工位上有相应的时间记录
		List list=searchAddBreakerWithstandvoltageTest(breakerWithstandvoltageTest.getCode(),breakerWithstandvoltageTest.getWorkstationCode(),
				breakerWithstandvoltageTest.getStartTime(),breakerWithstandvoltageTest.getEndTime());
		if(list.size()!=1){
			Result result = new Result();
			result.setResultCode("breakerWithstandvoltageTest.ProductTimeRecordNotExits");
			return result;
		}		
		//检查一个工位时间段 是否有冲突
		List list2=searchAddBreakerWithstandvoltageTest2(breakerWithstandvoltageTest.getWorkstationCode(),
				breakerWithstandvoltageTest.getStartTime(),breakerWithstandvoltageTest.getEndTime());
		if(list2.size()>0){
			Result result = new Result();
			result.setResultCode("breakerWithstandvoltageTest.timeConflict");
			return result;
		}*/
	
		dao.add(breakerWithstandvoltageTest);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	private List searchAddBreakerWithstandvoltageTest2(String workstationCode,
			Date startTime, Date endTime) {
		List list=dao.searchAddBreakerWithstandvoltageTest2(workstationCode,startTime,endTime);
		return list;
	}

	private List searchAddBreakerWithstandvoltageTest(String code,
			String workstationCode, Date startTime, Date endTime) {
		List list=dao.searchAddBreakerWithstandvoltageTest(code,workstationCode,startTime,endTime);
		return list;
	}

	public Result deleteBreakerWithstandvoltageTest(int id){
		BreakerWithstandvoltageTest breakerWithstandvoltageTest = dao.get(id);
		dao.delete(breakerWithstandvoltageTest);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public PaginationSupport findLikeCombindToPage(String code, String nameCn, String nameEn, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage(code,nameCn, nameEn,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public PaginationSupport findLikeCombindToPage2(String code, String result,String orderCode, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage2(code,result,orderCode,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public List findAllData(String code, String nameCn, String nameEn, String orderProperty, String orderDirect) {
		 List list= dao.findAllDataList(code,nameCn,nameEn, orderProperty, orderDirect);
		 return list;
	}

	public void deleteBySerialCode(String serialCode) {
		// TODO Auto-generated method stub
		dao.deleteBySerialCode(serialCode);
	}

	public void updateSerialCode(String oldSerialCode, String serialCode) {
		dao.updateSerialCode( oldSerialCode, serialCode);
		
	}

}
