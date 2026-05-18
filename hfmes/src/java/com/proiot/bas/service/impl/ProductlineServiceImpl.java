package com.proiot.bas.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;




import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.bas.dao.ProductlineDao;
import com.proiot.bas.dao.ProductlineSequenceDao;
import com.proiot.bas.domain.Factory;
import com.proiot.bas.domain.Productline;
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.bas.service.ProductlineService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class ProductlineServiceImpl implements ProductlineService{
	@Autowired
	private ProductlineDao dao;
	@Autowired
	ProductlineSequenceDao productlineSequenceDao;

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public Productline  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public Productline getById(int id){
		return dao.get(id);
	}

		
	public Result updateProductline(Productline productline){
		dao.update(productline);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addProductline(Productline productline){
		if(dao.getByPropertyEq("code",productline.getCode())!=null){
			Result result = new Result();
			result.setResultCode("productline.exists");
			return result;
		}
		dao.add(productline);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteProductline(int id){
		Productline productline = dao.get(id);
		
		if(productlineSequenceDao.getProductlineSequenceCountByProductline(productline.getCode())>0){
			Result result = new Result();
			result.setResultCode("productlineHaveSubSequences");			
			return result;
		}
		dao.delete(productline);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public PaginationSupport findLikeCombindToPage(String code, String nameCn, String nameEn, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage(code,nameCn, nameEn,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	/***add join factory ****/
	public PaginationSupport getListCombindToPageByLocalSQL(String code, String nameCn, String nameEn, String factoryCode,int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.getListCombindToPageByLocalSQL(code,nameCn, nameEn, factoryCode,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	
	
	public List findAllData(String code, String nameCn, String nameEn, String orderProperty, String orderDirect) {
		 List list= dao.findAllDataList(code,nameCn,nameEn, orderProperty, orderDirect);
		 return list;
	}
	
	public List getProductlines(){
		 
		    return dao.getproductlineList();
		
	}
	
	public List getProductlinesByFactory(String factoryCode){
		 
	    return dao.getproductlineList(factoryCode);
	
}

	public List<Productline> getplListByNamecnPrefix(String nameCnPrefix) {
		List list= dao.getplListByNamecnPrefix(nameCnPrefix);
		 return list;
	}
    /***修改和新增生产线的验证***/
	public Result validateUpdate(Productline productline) {
		
		
		Productline line1=dao.getByPropertyEq("code", productline.getCode());
		if(line1!=null && line1.getId()!=productline.getId()){
			Result result = new Result();
			result.setResultCode("ProductlineCodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
}
