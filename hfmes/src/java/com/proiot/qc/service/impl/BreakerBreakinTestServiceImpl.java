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
import com.proiot.process.domain.WorkstationProduct;
import com.proiot.qc.dao.BreakerBreakinTestDao;
import com.proiot.qc.domain.BreakerBreakinTest;
import com.proiot.qc.service.BreakerBreakinTestService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class BreakerBreakinTestServiceImpl implements BreakerBreakinTestService{
	@Autowired
	private BreakerBreakinTestDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public BreakerBreakinTest  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public BreakerBreakinTest getById(int id){
		return dao.get(id);
	}
	
	
	

		
	public Result updateBreakerBreakinTest(BreakerBreakinTest breakerBreakinTest){
		//测试通过后，不能继续添加新的测试记录。
		List list=searchUpdateBreakerBreakinTest(breakerBreakinTest.getCode(),breakerBreakinTest.getId());
		if(list.size()>0){
			Result result = new Result();
			result.setResultCode("breakerBreakinTest.alreadyTest");
			return result;
		}
		/*//检查是否在product_timerecord 某工位上有相应的时间记录
		List list2=searchAddBreakerBreakinTest(breakerBreakinTest.getCode(),breakerBreakinTest.getWorkstationCode(),
				breakerBreakinTest.getStartTime(),breakerBreakinTest.getEndTime());
		if(list2.size()!=1){
			Result result = new Result();
			result.setResultCode("breakerBreakinTest.ProductTimeRecordNotExits");
			return result;
		}
		//检查一个工位时间段 是否有冲突
		List list3=searchUpdateBreakerBreakinTest2(breakerBreakinTest.getId(),breakerBreakinTest.getWorkstationCode(),
				breakerBreakinTest.getStartTime(),breakerBreakinTest.getEndTime());
		if(list3.size()>0){
			Result result = new Result();
			result.setResultCode("breakerBreakinTest.timeConflict");
			return result;
		}*/
		dao.update(breakerBreakinTest);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}

	private List searchUpdateBreakerBreakinTest2(int id,
			String workstationCode, Date startTime, Date endTime) {
		List list=dao.searchUpdateBreakerBreakinTest2(id,workstationCode,startTime,endTime);
		return list;
	}

	public Result addBreakerBreakinTest(BreakerBreakinTest breakerBreakinTest){
		
		//测试通过后，不能继续添加新的测试记录。
        DetachedCriteria dc = DetachedCriteria.forClass(BreakerBreakinTest.class);
		dc.add(Restrictions.eq("result", 1));
		dc.add(Restrictions.eq("code", breakerBreakinTest.getCode()));
		if(dao.findByCriteria(dc).size()>0){
			Result result = new Result();
			result.setResultCode("breakerBreakinTest.alreadyTest");
			return result;
		}
		//检查是否在product_timerecord 某工位上有相应的时间记录
		/*List list=searchAddBreakerBreakinTest(breakerBreakinTest.getCode(),breakerBreakinTest.getWorkstationCode(),
				breakerBreakinTest.getStartTime(),breakerBreakinTest.getEndTime());
		if(list.size()!=1){
			Result result = new Result();
			result.setResultCode("breakerBreakinTest.ProductTimeRecordNotExits");
			return result;
		}
		//检查一个工位时间段 是否有冲突
		List list2=searchAddBreakerBreakinTest2(breakerBreakinTest.getWorkstationCode(),
				breakerBreakinTest.getStartTime(),breakerBreakinTest.getEndTime());
		if(list2.size()>0){
			Result result = new Result();
			result.setResultCode("breakerBreakinTest.timeConflict");
			return result;
		}*/
		
		dao.add(breakerBreakinTest);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	private List searchAddBreakerBreakinTest2(String workstationCode, Date startTime,
			Date endTime) {
		List list=dao.searchAddBreakerBreakinTest2(workstationCode,startTime,endTime);
		return list;
	}

	private List searchAddBreakerBreakinTest(String code,
			String workstationCode, Date startTime, Date endTime) {
		List list=dao.searchAddBreakerBreakinTest(code,workstationCode,startTime,endTime);
		return list;
	}

	public Result deleteBreakerBreakinTest(int id){
		BreakerBreakinTest breakerBreakinTest = dao.get(id);
		dao.delete(breakerBreakinTest);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public PaginationSupport findLikeCombindToPage(String code, String nameCn, String nameEn, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage(code,nameCn, nameEn,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public PaginationSupport findLikeCombindToPage2(String code, String result, String orderCode, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage2(code,result, orderCode,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public List findAllData(String code, String nameCn, String nameEn, String orderProperty, String orderDirect) {
		 List list= dao.findAllDataList(code,nameCn,nameEn, orderProperty, orderDirect);
		 return list;
	}
	private List searchUpdateBreakerBreakinTest(String code, int id) {
		List list=dao.searchUpdateBreakerBreakinTest( code,  id);
		return list;
	}

	public void deleteBySerialCode(String serialCode) {
		dao.deleteBySerialCode(serialCode);
		
	}

	public void updateSerialCode(String oldSerialCode, String serialCode) {
		dao.updateSerialCode(oldSerialCode, serialCode);
		
	}

	/*public PaginationSupport findLikeCombindToPageForStaffTestStats(
			int startIndex, int rowsPerPage, String staffId, String startDate,
			String endDate) {
		PaginationSupport page= dao.findLikeCombindToPageForStaffTestStats(startIndex,rowsPerPage,staffId,startDate,
				endDate);
		return page;
	}*/
}
