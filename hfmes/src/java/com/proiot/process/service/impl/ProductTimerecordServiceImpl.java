package com.proiot.process.service.impl;

import java.util.Calendar;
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
import com.proiot.process.dao.ProductTimerecordDao;
import com.proiot.process.domain.ProductTimerecord;
import com.proiot.process.service.ProductTimerecordService;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class ProductTimerecordServiceImpl implements ProductTimerecordService{
	@Autowired
	private ProductTimerecordDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public List<ProductTimerecord>  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public ProductTimerecord getById(int id){
		return dao.get(id);
	}

		
	public Result updateProductTimerecord(ProductTimerecord productTimerecord){


		DetachedCriteria dc = DetachedCriteria.forClass(ProductTimerecord.class);
		dc.add(Restrictions.eq("code", productTimerecord.getCode()));
		dc.add(Restrictions.le("exitDatetime", productTimerecord.getArriveDatetime()));
		dc.add(Restrictions.ge("arriveDatetime", productTimerecord.getArriveDatetime()));
		if(dao.findByCriteria(dc).size()>1){
			Result result = new Result();
			result.setResultCode("productTimerecord.timeConflict");
			return result;
		}
		DetachedCriteria dc2 = DetachedCriteria.forClass(ProductTimerecord.class);
		dc2.add(Restrictions.eq("code", productTimerecord.getCode()));
		dc2.add(Restrictions.le("exitDatetime", productTimerecord.getExitDatetime()));
		dc2.add(Restrictions.ge("arriveDatetime", productTimerecord.getExitDatetime()));
		if(dao.findByCriteria(dc2).size()>1){
			Result result = new Result();
			result.setResultCode("productTimerecord.timeConflict");
			return result;
		}
		
		
		DetachedCriteria dc3 = DetachedCriteria.forClass(ProductTimerecord.class);
		dc3.add(Restrictions.eq("code", productTimerecord.getCode()));
		dc3.add(Restrictions.le("arriveDatetime", productTimerecord.getArriveDatetime()));
		dc3.add(Restrictions.ge("exitDatetime", productTimerecord.getExitDatetime()));
		if(dao.findByCriteria(dc3).size()>1){
			Result result = new Result();
			result.setResultCode("productTimerecord.timeConflict");
			return result;
		}
		
		List list=searchUpdateProducttimerecordList(productTimerecord.getId(),productTimerecord.getCode(),
				productTimerecord.getArriveDatetime(),productTimerecord.getExitDatetime());
		System.out.println("updateProductTimerecord list.size()="+list.size());
		if(list.size()>0){
			Result result = new Result();
			result.setResultCode("productTimerecord.timeConflict");
			return result;
		}
		//一个工位有两个产品序列号流过，到达时间或结束时间冲突
		List list2=searchUpdateProducttimerecordList2(productTimerecord.getId(),productTimerecord.getWorkstationCode(),
				productTimerecord.getArriveDatetime(),productTimerecord.getExitDatetime());
		System.out.println("updateProductTimerecord list2.size()="+list2.size());
		if(list2.size()>0){
			Result result = new Result();
			result.setResultCode("productTimerecord.timeConflict2");
			return result;
		}
		
		
		
//		DetachedCriteria dc5 = DetachedCriteria.forClass(ProductTimerecord.class);
//		dc5.add(Restrictions.eq("code", productTimerecord.getCode()));
//		dc5.add(Restrictions.eq("workstationCode", productTimerecord.getWorkstationCode()));
//		System.out.println("updateProductTimerecord dao.findByCriteria(dc5).size()="+dao.findByCriteria(dc5).size());
//		if(dao.findByCriteria(dc5).size()>1){
//			Result result = new Result();
//			result.setResultCode("productTimerecord.workstationConflict");
//			return result;
//		}
		
		//同一产品序列号不能在同一工位出现2次(编辑)
		List list3=searchUpdateProducttimerecordList3(productTimerecord.getId(),
				productTimerecord.getCode(), productTimerecord.getWorkstationCode());
		System.out.println("searchUpdateProducttimerecordList3 list3.size()="+list3.size());
		if(list3.size()>0){
			Result result = new Result();
			result.setResultCode("productTimerecord.workstationConflict");
			return result;
		}
		
		
		ProductTimerecord productTimerecordEdit= this.getById(productTimerecord.getId());
		
		
		
		productTimerecordEdit.setId(productTimerecord.getId());
	          productTimerecordEdit.setCode(productTimerecord.getCode());
	          productTimerecordEdit.setCreateBy(productTimerecord.getCreateBy());
	          productTimerecordEdit.setUpdateBy(productTimerecord.getUpdateBy());
	          productTimerecordEdit.setCreateDatetime(productTimerecord.getCreateDatetime());
	          productTimerecordEdit.setUpdateDatetime(productTimerecord.getUpdateDatetime());
	          productTimerecordEdit.setVersion(productTimerecord.getVersion());
	          productTimerecordEdit.setWorkstationCode(productTimerecord.getWorkstationCode());
	          productTimerecordEdit.setArriveDatetime(productTimerecord.getArriveDatetime());
	          productTimerecordEdit.setExitDatetime(productTimerecord.getExitDatetime());
	          productTimerecordEdit.setRemark(productTimerecord.getRemark());
	          productTimerecordEdit.setFactoryCode(productTimerecord.getFactoryCode());
	          productTimerecordEdit.setProductlineCode(productTimerecord.getProductlineCode());
	          productTimerecordEdit.increaseVersion();
	      	  productTimerecordEdit.setUpdateDatetime(new Date());  
	      	  productTimerecordEdit.setUpdateBy(productTimerecord.getUpdateBy());
	
	    
	    
		dao.update(productTimerecordEdit);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addProductTimerecord(ProductTimerecord productTimerecord){
		
		DetachedCriteria dc = DetachedCriteria.forClass(ProductTimerecord.class);
		dc.add(Restrictions.eq("code", productTimerecord.getCode()));
		dc.add(Restrictions.le("exitDatetime", productTimerecord.getArriveDatetime()));
		dc.add(Restrictions.ge("arriveDatetime", productTimerecord.getArriveDatetime()));
		System.out.println("addProductTimerecord (dc).size()="+dao.findByCriteria(dc).size());
		if(dao.findByCriteria(dc).size()>0){
			Result result = new Result();
			result.setResultCode("productTimerecord.timeConflict");
			return result;
		}
		DetachedCriteria dc2 = DetachedCriteria.forClass(ProductTimerecord.class);
		dc2.add(Restrictions.eq("code", productTimerecord.getCode()));
		dc2.add(Restrictions.le("exitDatetime", productTimerecord.getExitDatetime()));
		dc2.add(Restrictions.ge("arriveDatetime", productTimerecord.getExitDatetime()));
		System.out.println("addProductTimerecord (dc2).size()="+dao.findByCriteria(dc2).size());
		if(dao.findByCriteria(dc2).size()>0){
			Result result = new Result();
			result.setResultCode("productTimerecord.timeConflict");
			return result;
		}
		
		
		DetachedCriteria dc3 = DetachedCriteria.forClass(ProductTimerecord.class);
		dc3.add(Restrictions.eq("code", productTimerecord.getCode()));
		dc3.add(Restrictions.le("arriveDatetime", productTimerecord.getArriveDatetime()));
		dc3.add(Restrictions.ge("exitDatetime", productTimerecord.getExitDatetime()));
		System.out.println("addProductTimerecord (dc3).size()="+dao.findByCriteria(dc3).size());
		if(dao.findByCriteria(dc3).size()>0){
			Result result = new Result();
			result.setResultCode("productTimerecord.timeConflict");
			return result;
		}
		//一个产品序列号时间段冲突 
		List list=searchProducttimerecordList(productTimerecord.getCode(),productTimerecord.getArriveDatetime(),productTimerecord.getExitDatetime());
		System.out.println("searchProducttimerecordList list="+list.size());
		if(list.size()>0){
			Result result = new Result();
			result.setResultCode("productTimerecord.timeConflict");
			return result;
		}
		//一个工位有两个产品序列号流过，到达时间或结束时间冲突
		List list2=searchProducttimerecordList2(productTimerecord.getWorkstationCode(),productTimerecord.getArriveDatetime(),productTimerecord.getExitDatetime());
		System.out.println("searchProducttimerecordList2 list2.size()="+list2.size());
		if(list2.size()>0){
			Result result = new Result();
			result.setResultCode("productTimerecord.timeConflict2");
			return result;
		}
		
		
		//同一产品序列号不能在同一工位出现2次
		DetachedCriteria dc5 = DetachedCriteria.forClass(ProductTimerecord.class);
		dc5.add(Restrictions.eq("code", productTimerecord.getCode()));
		dc5.add(Restrictions.eq("workstationCode", productTimerecord.getWorkstationCode()));
		System.out.println("addProductTimerecord (dc5).size()="+dao.findByCriteria(dc5).size());
		if(dao.findByCriteria(dc5).size()>0){
			Result result = new Result();
			result.setResultCode("productTimerecord.workstationConflict");
			return result;
		}
		
		
		dao.add(productTimerecord);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteProductTimerecord(int id){
		ProductTimerecord productTimerecord = dao.get(id);
		dao.delete(productTimerecord);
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
	
	public List findAllProducttimerecord() {
		 List list= dao.findAllProducttimerecord();
		 return list;
	}
	
	public List searchProducttimerecordList(String code,Date arriveDatetime,Date exitDatetime){
		List list=dao.searchProducttimerecordList(code,arriveDatetime, exitDatetime);
		return list;
	}
	
	public List searchProducttimerecordList2(String workstationcode,Date arriveDatetime,Date exitDatetime){
		List list=dao.searchProducttimerecordList2(workstationcode,arriveDatetime, exitDatetime);
		return list;
	}
	
	public List searchUpdateProducttimerecordList(int id,String code,Date arriveDatetime,Date exitDatetime){
		List list=dao.searchUpdateProducttimerecordList(id,code,arriveDatetime, exitDatetime);
		return list;
	}
	public List searchUpdateProducttimerecordList2(int id,String workstationcode,Date arriveDatetime,Date exitDatetime){
		List list=dao.searchUpdateProducttimerecordList2(id, workstationcode,arriveDatetime, exitDatetime);
		return list;
	}
	public List searchUpdateProducttimerecordList3(int id,String code,String workstationcode){
		List list=dao.searchUpdateProducttimerecordList3(id, code,workstationcode);
		return list;
	}

	public PaginationSupport findLikeCombindToPageForWorkstationStats(
			int startIndex, int rowsPerPage, String workstationCode,
			String startDate, String endDate, String productlineCode) {
		PaginationSupport page= dao.findLikeCombindToPageForWorkstationStats(startIndex,rowsPerPage,workstationCode,
				startDate,endDate,productlineCode);
		 return page;
	}

	public void updateSerialCode(String oldSerialCode, String serialCode) {
		dao.updateSrialCode(oldSerialCode, serialCode);
		
	}
	
}
