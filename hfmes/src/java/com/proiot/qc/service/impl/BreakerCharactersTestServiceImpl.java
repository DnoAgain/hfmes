package com.proiot.qc.service.impl;

import java.io.File;
import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.proiot.bas.domain.BasDictType;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.qc.dao.BreakerCharactersTestDao;
import com.proiot.qc.domain.BreakerBreakinTest;
import com.proiot.qc.domain.BreakerCharactersTest;
import com.proiot.qc.service.BreakerCharactersTestService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class BreakerCharactersTestServiceImpl implements BreakerCharactersTestService{
	@Autowired
	private BreakerCharactersTestDao dao;

	@Autowired
	private ProductTestHeadServiceImpl testHeaderService;

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public BreakerCharactersTest  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public BreakerCharactersTest getById(int id){
		//return dao.get(id);
		return dao.getById(id);
	}

		
	public Result updateBreakerCharactersTest(BreakerCharactersTest breakerCharactersTest){
		//测试通过后，不能继续添加新的测试记录。
		List list=searchUpdateBreakerCharactersTest(breakerCharactersTest.getCode(),breakerCharactersTest.getId());
		if(list.size()>0){
			Result result = new Result();
			result.setResultCode("breakerCharactersTest.alreadyTest");
			return result;
		}
		/*//检查是否在product_timerecord 某工位上有相应的时间记录
		List list2=searchAddBreakerCharactersTest(breakerCharactersTest.getCode(),breakerCharactersTest.getWorkstationCode(),
			breakerCharactersTest.getStartTime(),breakerCharactersTest.getEndTime());
		if(list2.size()!=1){
			Result result = new Result();
			result.setResultCode("breakerCharactersTest.ProductTimeRecordNotExits");
			return result;
		}
		//检查一个工位时间段 是否有冲突
		List list3=searchUpdateBreakerCharactersTest2(breakerCharactersTest.getId(),breakerCharactersTest.getWorkstationCode(),
				breakerCharactersTest.getStartTime(),breakerCharactersTest.getEndTime());
		if(list3.size()>0){
			Result result = new Result();
			result.setResultCode("breakerCharactersTest.timeConflict");
			return result;
		}*/
		dao.update(breakerCharactersTest);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	private List searchUpdateBreakerCharactersTest2(int id,
			String workstationCode, Date startTime, Date endTime) {
		List list=dao.searchUpdateBreakerCharactersTest2(id,workstationCode,startTime,endTime);
		return list;
	}

	private List searchUpdateBreakerCharactersTest(String code, int id) {
		List list=dao.searchUpdateBreakerCharactersTest( code,  id);
		return list;
	}

	public Result addBreakerCharactersTest(BreakerCharactersTest breakerCharactersTest){
		//测试通过后，不能继续添加新的测试记录。
        DetachedCriteria dc = DetachedCriteria.forClass(BreakerCharactersTest.class);
		dc.add(Restrictions.eq("result", 1));
		dc.add(Restrictions.eq("code", breakerCharactersTest.getCode()));
		if(dao.findByCriteria(dc).size()>0){
			Result result = new Result();
			result.setResultCode("breakerCharactersTest.alreadyTest");
			return result;
		}
		
		
		dao.add(breakerCharactersTest);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	public Result addBreakerCharactersTestWithValidate(BreakerCharactersTest breakerCharactersTest){
		//测试通过后，不能继续添加新的测试记录。
        DetachedCriteria dc = DetachedCriteria.forClass(BreakerCharactersTest.class);
		dc.add(Restrictions.eq("result", 1));
		dc.add(Restrictions.eq("code", breakerCharactersTest.getCode()));
		if(dao.findByCriteria(dc).size()>0){
			Result result = new Result();
			result.setResultCode("breakerCharactersTest.alreadyTest");
			return result;
		}
		/*//检查是否在product_timerecord 某工位上有相应的时间记录
		List list=searchAddBreakerCharactersTest(breakerCharactersTest.getCode(),breakerCharactersTest.getWorkstationCode(),
				breakerCharactersTest.getStartTime(),breakerCharactersTest.getEndTime());
		if(list.size()!=1){
			Result result = new Result();
			result.setResultCode("breakerCharactersTest.ProductTimeRecordNotExits");
			return result;
		}
		//检查一个工位时间段 是否有冲突
		List list2=searchAddBreakerCharactersTest2(breakerCharactersTest.getWorkstationCode(),
				breakerCharactersTest.getStartTime(),breakerCharactersTest.getEndTime());
		if(list2.size()>0){
			Result result = new Result();
			result.setResultCode("breakerCharactersTest.timeConflict");
			return result;
		}*/
		
		dao.add(breakerCharactersTest);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	private List searchAddBreakerCharactersTest2(String workstationCode,
			Date startTime, Date endTime) {
		List list=dao.searchAddBreakerCharactersTest2(workstationCode,startTime,endTime);
		return list;
	}

	private List searchAddBreakerCharactersTest(String code,
			String workstationCode, Date startTime, Date endTime) {
		List list=dao.searchAddBreakerCharactersTest(code,workstationCode,startTime,endTime);
		return list;
	}

	public Result deleteBreakerCharactersTest(int id){
		BreakerCharactersTest breakerCharactersTest = dao.get(id);
		dao.delete(breakerCharactersTest);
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
		PaginationSupport page= dao.findLikeCombindToPage2(code,result,orderCode,startIndex, rowsPerPage, orderProperty,orderAsc);
		 return page;
	}

	public void deleteBySerialCode(String serialCode) {
		dao.deleteBySerialCode(serialCode);
		
	}

	public void updateSerialCode(String oldSerialCode, String serialCode,String folder) {
		dao.updateSerialCode(oldSerialCode,  serialCode);
		File sourceOnJPG= new File(folder+oldSerialCode+"_on.jpg");
		File sourceOffJPG=new File(folder+oldSerialCode+"_off.jpg");
		if(sourceOnJPG.exists()){
			sourceOnJPG.renameTo(new File(folder+serialCode+"_on.jpg"));
		}
		if(sourceOffJPG.exists()){
			sourceOffJPG.renameTo(new File(folder+serialCode+"_off.jpg"));
		}
				
	}
}
