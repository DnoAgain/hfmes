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
import com.proiot.bas.dao.ProductlineSequenceDao;
import com.proiot.bas.dao.ProductlineWorkstationDao;
import com.proiot.bas.domain.Factory;
import com.proiot.bas.domain.ProductlineSequence;
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.bas.service.ProductlineSequenceService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class ProductlineSequenceServiceImpl implements ProductlineSequenceService{
	@Autowired
	private ProductlineSequenceDao dao;
	@Autowired
	ProductlineWorkstationDao productlineWorkstationDao;

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public ProductlineSequence  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public ProductlineSequence getById(int id){
		return dao.get(id);
	}

		
	public Result updateProductlineSequence(ProductlineSequence productlineSequence){
		dao.update(productlineSequence);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addProductlineSequence(ProductlineSequence productlineSequence){
		if(dao.getByPropertyEq("code",productlineSequence.getCode())!=null){
			Result result = new Result();
			result.setResultCode("productlineSequence.exists");
			return result;
		}
		dao.add(productlineSequence);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteProductlineSequence(int id){
		ProductlineSequence productlineSequence = dao.get(id);
		if(productlineWorkstationDao.getProductlineworkstationCountByProductlineSequence(productlineSequence.getCode())>0){
			Result result = new Result();
			result.setResultCode("productSequenceHaveSubWorkstations");
			//result.setMessage("该生产工序下还有工位，不允许删除");
			return result;
		}
		dao.delete(productlineSequence);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public PaginationSupport findLikeCombindToPage(String productlineCode,String code, String nameCn, String nameEn, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage(productlineCode,code,nameCn, nameEn,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public List findAllData(String code, String nameCn, String nameEn, String orderProperty, String orderDirect) {
		 List list= dao.findAllDataList(code,nameCn,nameEn, orderProperty, orderDirect);
		 return list;
	}
	public List getAllProductlinesequenceList(){
		return dao.getProductlinesequenceList();
	}
	public List getAllProductlinesequenceListByLineCode(String productlineCode, short level){
		return dao.getProductlinesequenceListByLineCode(productlineCode,level);
	}

	public Result validateUpdate(ProductlineSequence productlineSequence) {
		ProductlineSequence ps=dao.getByPropertyEq("code", productlineSequence.getCode());
		if(ps!=null && ps.getId()!=productlineSequence.getId()){
			Result result = new Result();
			result.setResultCode("productlineSequence.exists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public ProductlineSequence getByMacAddr(int seqMacAddr) {
		String sql="select * from productline_sequence where mac_addr="+seqMacAddr;
		List<ProductlineSequence> list=dao.ExecuteLocalQuery(sql, ProductlineSequence.class);
		if(list.size()>0) {
			return list.get(0);
		}else {
			return null;
		}
	}

	public ProductlineSequence getByWorkstationMacaddr(int wkMacAddr) {
		String sql="select * from  productline_sequence where code = ("
				+ " select productlineseq_code from  productline_workstation where mac_addr="+wkMacAddr+")";
		List<ProductlineSequence> list=dao.ExecuteLocalQuery(sql, ProductlineSequence.class);
		if(list.size()>0) {
			return list.get(0);
		}else {
			return null;
		}
	}

	public List<ProductlineSequence> getAllProductSequences() {
		String sql ="select * from productline_sequence where"
				+ "  mac_add>1 and mac_addr<500 order by mac_addr";
		return  dao.ExecuteLocalQuery(sql, ProductlineSequence.class);
	}

	public List<ProductlineSequence> getAllProductSequences(String productCategory) {
		
		String sql ="select * from productline_sequence where"
				+ "  mac_addr>1 and mac_addr<500 ";
		if( productCategory.equalsIgnoreCase("DQS")) {
			sql=sql +" and (mac_addr<200 or mac_addr>300) ";
		}
		if( productCategory.equalsIgnoreCase("DQC")) {
			sql=sql +" and (mac_addr>200 or mac_addr>300) ";
		}
		sql=sql + " and mac_addr<>314 order by mac_addr";
		return  dao.ExecuteLocalQuery(sql, ProductlineSequence.class);
	}


}
