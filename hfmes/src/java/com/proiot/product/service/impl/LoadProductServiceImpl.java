package com.proiot.product.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;


import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.product.dao.LoadProductDao;
import com.proiot.product.domain.LoadProduct;
import com.proiot.product.service.LoadProductService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class LoadProductServiceImpl implements LoadProductService{
	@Autowired
	private LoadProductDao dao;

	public boolean haveUncomplete(){
		int matchCount = dao.haveUncomplete();
		System.out.println("haveUncomplete matchCount="+matchCount);
		return matchCount > 0;
	}

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	

	
	
	public LoadProduct getById(int id){
		return dao.get(id);
	}

		
	public Result updateLoadProduct(LoadProduct loadProduct){
		dao.update(loadProduct);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addLoadProduct(LoadProduct loadProduct){
		/*if(dao.getByPropertyEq("productType",loadProduct.getProductType())!=null){
			Result result = new Result();
			result.setResultCode("loadProduct.exists");
			return result;
		}*/
		dao.add(loadProduct);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteLoadProduct(int id){
		LoadProduct loadProduct = dao.get(id);
		dao.delete(loadProduct);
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

	public void deleteByProductSerialCode(String serialCode) {
		dao.deleteByProductSerialCode( serialCode);
		
	}

	public void updatePlatformCode(String serialCode, String platformCode) {
		LoadProduct lp= dao.findBySerialCode(serialCode);
		System.out.println("get lp ="+lp.getSerialCode() + ","+lp.getPlatformCode());
		lp.setPlatformCode(Integer.valueOf(platformCode));
		dao.update(lp);
		
	}

	public PaginationSupport getLoadProductRecordForDebugToPage(String platformCode, String serialCode,
			String readOrNot, int startIndex, int rowsPerPage, String orderProperty, String orderAsc) {
		PaginationSupport page= dao.getLoadProductRecordForDebugToPage(platformCode,serialCode,readOrNot,startIndex, rowsPerPage, orderProperty, orderAsc);
		 return page;
	}

	public void updateSerialCode(String oldSerialCode, String serialCode) {
		dao.updateSerialCode(oldSerialCode, serialCode);
		
	}

	public boolean haveUncomplete(int onlineMacaddr) {
		int matchCount = dao.haveUncomplete(onlineMacaddr);
		System.out.println("haveUncomplete matchCount="+matchCount);
		return matchCount > 0;
	}

	public void deletePlatforms(int platformCode) {
		String sql="delete from load_product where platform_code="+platformCode;
		dao.executeLocalSQL(sql);
	}

	public LoadProduct getByOnlineMacaddr(int onlineMacaddr) {
		return dao.ByOnlineMacaddr(onlineMacaddr);
	}

	public LoadProduct getByPlatform(int platformCode) {
		return dao.getByPlatform(platformCode);
	}
	public List<LoadProduct> getListByPlatform(int platformCode) {
		return dao.getListByPlatform(platformCode);
	}

	public LoadProduct getByPlatformAndSn(int platformCode, String sn) {
		return dao.getByPlatformAndSn(platformCode,sn);
	}

	public LoadProduct getOneLoadProductByMac(int onlineMacaddr) {
		String sql="select * from load_product where read=false and online_macaddr="+onlineMacaddr +" limit 1";
		List<LoadProduct> list= dao.ExecuteLocalQuery(sql, LoadProduct.class);
		if(list.size()>0)return  list.get(0);
		return null;
	}
	
	public LoadProduct getLoadProductByMac(int onlineMacaddr) {
		String sql="select * from load_product where  online_macaddr="+onlineMacaddr +" limit 1";
		List<LoadProduct> list= dao.ExecuteLocalQuery(sql, LoadProduct.class);
		if(list.size()>0)return  list.get(0);
		return null;
	}

	public void updateLoadProductReaded(int platformCode ,int onlineMacaddr) {
		String sql="update load_product set read=true where platform_code="+platformCode 
				+ " and online_macaddr="+onlineMacaddr;
		dao.executeLocalSQL(sql);
		
	}

	
	

}
