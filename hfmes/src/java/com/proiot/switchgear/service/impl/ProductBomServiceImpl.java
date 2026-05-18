package com.proiot.switchgear.service.impl;

import java.util.ArrayList;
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
import com.proiot.switchgear.dao.ProductBomDao;
import com.proiot.switchgear.domain.ProductBom;
import com.proiot.switchgear.service.ProductBomService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class ProductBomServiceImpl implements ProductBomService{
	@Autowired
	private ProductBomDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public ProductBom  findByCode(String code) {
		return dao.findByCode(code);
	}

	public ProductBom getByCodeAndMaterial(String code, String material) {
		ArrayList<String> propertyNames=new ArrayList<String>();
		ArrayList<String> values=new ArrayList<String>();
		propertyNames.add("productSn");
		values.add(code);
		propertyNames.add("materialNo");
		values.add(material);
		return dao.getByPropertiesEq(propertyNames, values);
	}
	
	
	public ProductBom getById(int id){
		return dao.get(id);
	}

		
	public Result updateProductBom(ProductBom productBom){
		dao.update(productBom);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addProductBom(ProductBom productBom){
		
		dao.add(productBom);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteProductBom(int id){
		ProductBom productBom = dao.get(id);
		dao.delete(productBom);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	
	
	
	public PaginationSupport findLikeCombindToPage(String code, String nameCn, String seq, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage(code,nameCn, seq,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public List findAllData(String code, String nameCn, String nameEn, String orderProperty, String orderDirect) {
		 List list= dao.findAllDataList(code,nameCn,nameEn, orderProperty, orderDirect);
		 return list;
	}
	
	public Result validateUpdate(ProductBom productBom) {
		ProductBom searchObj=dao.getByPropertyEq("code", productBom.getCode());
		if(searchObj!=null && searchObj.getId()!=productBom.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public List<ProductBom> getBomListBySn(String sn, String flow) {
		if(StringUtils.isBlank(flow)) {
			String queryString="select * from product_bom where product_sn='"+sn+"' order by process_code ";
			return dao.ExecuteLocalQuery(queryString, ProductBom.class);
		}else {
			String queryString="select * from product_bom where product_sn='"+sn+"' and process_code='"+flow +"' order by process_code ";
			return dao.ExecuteLocalQuery(queryString, ProductBom.class);
		
		}
		
		
	}
	
	
	public ProductBom getBomListBymaterial(String materialno,String wbs) {
	
			String queryString="select * from product_bom where material_no = '"+materialno+"' and code = '"+wbs+"' order by process_code ";
			System.out.println(queryString);
			List<ProductBom> list=dao.ExecuteLocalQuery(queryString, ProductBom.class);
			if(list.size()==1) {
				return list.get(0);
			}else {
				return  null;
			}
	}

	public PaginationSupport findBomCombindToPageForWorker(String serialCode, String seqCode,int startIndex, int rowsPerPage,
			String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findBomCombindToPageForWorker(serialCode,seqCode,startIndex, rowsPerPage, orderProperty, orderDirect);
		 return page;
			
		
	}

	public ProductBom getBySnAndBar(String productSn, String barcode) {
		ArrayList<String> propertyNames=new ArrayList<String>();
		ArrayList<String> values=new ArrayList<String>();
		propertyNames.add("productSn");
		values.add(productSn);
		propertyNames.add("materialNo");
		values.add(barcode);
		return dao.getByPropertiesEq(propertyNames, values);
	}

	public void cancelCheckin(String productSn, int pickMacaddr) {
		String sql="update product_bom set pick_macaddr=0, checkin_qty=0, serial_sns='',update_datetime=now(),version=version+1 where product_sn='"+productSn+"' and pick_macaddr="+pickMacaddr;
		dao.executeLocalSQL(sql);
			
	}
	
	public synchronized String  updatebomnum(String wbs) {
		String sql="update_bomnum ";
		System.out.println("update_bomnum ="+ wbs );
		
		ArrayList<String> inputArgmentNames= new ArrayList<String>();
		inputArgmentNames.add("wbs");
		
		
		ArrayList<Class> intArgClasses = new ArrayList<Class>();
		intArgClasses.add(String.class);
		ArrayList<Object> inputArguments = new ArrayList<Object>();
		inputArguments.add(wbs);
	
		ArrayList<String> outnames=new ArrayList<String>();
		outnames.add("result");
		ArrayList<Class> outclasses=new ArrayList<Class>();
		outclasses.add(String.class);
		
		
		
		List<String> list=dao.callStoragedFucntion(sql, inputArgmentNames,
				intArgClasses,
				inputArguments, outnames, outclasses);
		return  ((String)list.get(0));
		
	}

	
	
}
