package com.proiot.bas.service.impl;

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
import com.proiot.bas.dao.ProductlineWorkstationDao;
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.bas.service.ProductlineWorkstationService;
import com.proiot.process.domain.StationStatus;
import com.proiot.process.domain.WorkstationProduct;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class ProductlineWorkstationServiceImpl implements ProductlineWorkstationService{
	@Autowired
	private ProductlineWorkstationDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public ProductlineWorkstation  findByCode(String code) {
		return dao.findByCode(code);
	}
	
	public ProductlineWorkstation  findByCodeInYihe(String code) {
		return dao.findByCodeInYihe(code);
	}

	
	
	public ProductlineWorkstation getById(int id){
		return dao.get(id);
	}

		
	public Result updateProductlineWorkstation(ProductlineWorkstation productlineWorkstation){
		dao.update(productlineWorkstation);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addProductlineWorkstation(ProductlineWorkstation productlineWorkstation){
		if(dao.getByPropertyEq("code",productlineWorkstation.getCode())!=null){
			Result result = new Result();
			result.setResultCode("productlineWorkstation.exists");
			return result;
		}

		dao.add(productlineWorkstation);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteProductlineWorkstation(int id){
		ProductlineWorkstation productlineWorkstation = dao.get(id);
		dao.delete(productlineWorkstation);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public PaginationSupport findLikeCombindToPage(String code, String nameCn, String nameEn, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage(code,nameCn, nameEn,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	
	
	public PaginationSupport findLikeCombindToPage(String productlineCode,
			String productlineSeqCode, String code, String nameCn, String nameEn, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage(productlineCode,
					 productlineSeqCode,code,nameCn, nameEn,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	
	
	public List findAllData(String code, String nameCn, String nameEn, String orderProperty, String orderDirect) {
		 List list= dao.findAllDataList(code,nameCn,nameEn, orderProperty, orderDirect);
		 return list;
	}
	/*****根据工序和生产线编码获得工作站列表****/
	public List getWorkstationsBySeqCode(String seqCode,String productlineCode){
		return dao.getWorkstationsBySeqCode(seqCode,productlineCode);
	}

	public List<ProductlineWorkstation> getProductLineWorkstationListByNamecnPrefix(
			String nameCnPrefix) {
		List list= dao.getProductLineWorkstationListByNamecnPrefix(nameCnPrefix);
		 return list;
	}
	public List<ProductlineWorkstation> getAllProductLineWorkstation(){
		List list= dao.getAllProductLineWorkstation();
		return list;
	}
	public List<ProductlineWorkstation> getAllAssembleStations(){
		//String sql="select * from productline_workstation where productlineseq_code not in ('S001','BUFFER','S306','S308','S309','S311','S312','S313','S314') order by mac_addr";
		String sql="select * from productline_workstation where productlineseq_code not in ('S101','S206') order by mac_addr";
		 List<ProductlineWorkstation> list=  dao.ExecuteLocalQuery(sql, ProductlineWorkstation.class);
		 return list;
	}
	

	public List<ProductlineWorkstation> getplwListByNamecnPrefix(
			String nameCnPrefix) {
		 List list= dao.getplwListByNamecnPrefix(nameCnPrefix);
		 return list;
	}
	/***根据产品序列号获取流程上的工作站***/
	public List<ProductlineWorkstation> getWorkstationByProductSerial(String productSerioCode){
		List list= dao.getWorkstationByProductSerial(productSerioCode);
		return list;
	}
	/***获取可以组装的工作站***/
	public List<ProductlineWorkstation> getWorkstationsForAssemble(){
		List list= dao.getWorkstationsForAssemble();
		return list;
	}
	
	/***获取可以下线的工作站***/
	public List<ProductlineWorkstation> getWorkstationsForOffline(){
		List list= dao.getWorkstationsForOffline();
		return list;
	}
	/****环网柜下线***/
	public List<ProductlineWorkstation> getWorkstationsForRingOffline(){
		List list= dao.getWorkstationsForRingOffline();
		return list;
	}
	public List<ProductlineWorkstation> getWorkstationsForSwitchOffline(){
		List list= dao.getWorkstationsForSwitchOffline();
		return list;
	}
	public List<ProductlineWorkstation> getWorkstationsForMohe(){
		List list= dao.getWorkstationsForMohe();
		return list;
	}

	public List<ProductlineWorkstation> getWorkstationsForWithstandVoltage() {
		List list= dao.getWorkstationsForWithstandVoltage();
		return list;
	}

	public List<ProductlineWorkstation> getWorkstationsForCharacterTest() {
		List list= dao.getWorkstationsForCharacterTest();
		return list;
	}

	public List<ProductlineWorkstation> getWorkstationsForFinalTest() {
		List list= dao.getWorkstationsForFinalTest();
		return list;
	}
	
	public List getWorkstationsListByFactoryAndLine(String factoryCode, String productlineCode){
		return dao.getWorkstationsListByFactoryAndLine(factoryCode, productlineCode);
	}
    /***修改新增前验证***/
	public Result validateUpdate(ProductlineWorkstation productlineWorkstation) {
		ProductlineWorkstation wk=dao.getByPropertyEq("macAddr", productlineWorkstation.getMacAddr());
		//if(!wk.getCode().equalsIgnoreCase(productlineWorkstation.getCode())){
		if(wk!=null && wk.getId()!=productlineWorkstation.getId() 
				&& wk.getProductlineCode().equalsIgnoreCase(productlineWorkstation.getProductlineCode())
				&& wk.getFactoryCode().equalsIgnoreCase(productlineWorkstation.getFactoryCode())
				){
			Result result = new Result();
			result.setResultCode("MacaddressAlreadyExists");
			return result;
		}
		
		ProductlineWorkstation wk1=dao.getByPropertyEq("code", productlineWorkstation.getCode());
		if(wk1!=null && wk1.getId()!=productlineWorkstation.getId()
				&& wk.getProductlineCode().equalsIgnoreCase(productlineWorkstation.getProductlineCode())
				&& wk.getFactoryCode().equalsIgnoreCase(productlineWorkstation.getFactoryCode())){
			Result result = new Result();
			result.setResultCode("WorkstaionCodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public List<ProductlineWorkstation> getWorkstationsForDisplay() {
		return dao.getWorkstationsForDisplay();
	}

	public void activeWorkstations(String[] actives) {
		if(actives==null) return;
		if(actives!=null && actives.length<1)return;
		int macAddr=-1;
		for(int i=0;i< actives.length;i++){
			macAddr= Integer.valueOf(actives[i]).intValue();
			dao.executeLocalSQL("update productline_workstation set is_active=true where factory_code='WZMJ'  and productline_code='Y001' and mac_addr="+macAddr);
		}
		
	}

	public void inactiveWorkstations(String[] inactives) {
		if(inactives==null) return;
		if(inactives!=null && inactives.length<1)return;
		int macAddr=-1;
		for(int i=0;i< inactives.length;i++){
			macAddr= Integer.valueOf(inactives[i]).intValue();
			dao.executeLocalSQL("update productline_workstation set is_active=false where factory_code='WZMJ' and productline_code='Y001' and mac_addr="+macAddr);
		}
		
	}

	public ProductlineWorkstation getWorkstationByComputerIP(String clientIP) {
		return dao.findByComputerIP(clientIP);
	
	}

	public ProductlineWorkstation getbyMacAddr(int macAddr) {
		return dao.getbyMacAddr(macAddr);
	}

	public List<ProductlineWorkstation> getBySequenceMacAddr(int nextSeqMacAddr) {
		String sql="select * from productline_workstation where productlineseq_code=(select code from productline_sequence where mac_addr="+nextSeqMacAddr+")";
		return  dao.ExecuteLocalQuery(sql, ProductlineWorkstation.class);
	}

	public List<ProductlineWorkstation> getAllProductLineWorkstationOnline() {
		String sql="select * from productline_workstation where factory_code='WZMJ' and loadon_enable=1  ";
		return  dao.ExecuteLocalQuery(sql, ProductlineWorkstation.class);
	}

	public ProductlineWorkstation getbyIPAddress(String remoteIP) {
		String sql="select * from productline_workstation where ip_addr='"+remoteIP+"'";
		List<ProductlineWorkstation> list=  dao.ExecuteLocalQuery(sql, ProductlineWorkstation.class);
		if(list!=null && list.size()>0 ) {
			return list.get(0);
		}else {
			return null;
		}
	}

	public List<ProductlineWorkstation> getProductLineWorkstationsForOnline() {
		String sql="select * from productline_workstation where productlineseq_code in ('S101') order by mac_addr";
		 List<ProductlineWorkstation> list=  dao.ExecuteLocalQuery(sql, ProductlineWorkstation.class);
		 return list;
	}

	

	public void updateStationCompleteOK(int onlineMacaddr, String nextSeqcode, int nextSeqmac,String nextWks) {
		ProductlineWorkstation wk= getbyMacAddr(onlineMacaddr);
		if(wk!=null) {
			/***1 - working , 2 -complete ok ,3 -test or complete NG ,4 -trouble */
			wk.setPcComplete(StationStatus.CompleteOK);
			wk.setNextSeqcode(nextSeqcode);
			wk.setNextSeqmac(nextSeqmac);
			wk.setNextWks(nextWks);
			wk.setAskleaveDatetime(new Date());
			dao.updateProductlineWorkstation(wk);
		}
	}
	public void updateStationIdle(int onlineMacaddr) {
		ProductlineWorkstation wk= getbyMacAddr(onlineMacaddr);
		if(wk!=null) {
			/***1 - working , 2 -complete ok ,3 -test or complete NG ,4 -trouble */
			wk.setPcComplete(StationStatus.Idle);
			wk.setAskleaveDatetime(null);
			dao.updateProductlineWorkstation(wk);
		}
	}
	
	public void updateStationCompleteNG(int onlineMacaddr) {
		ProductlineWorkstation wk= getbyMacAddr(onlineMacaddr);
		//System.out.println("updateStationCompleteNG="+onlineMacaddr);
		if(wk!=null) {
			/***1 - working , 2 -complete ok ,3 -test or complete NG ,4 -trouble */
			//System.out.println("updateStationCompleteNG case 1="+onlineMacaddr);
			wk.setPcComplete(StationStatus.CompleteNG);
			wk.setAskleaveDatetime(new Date());
			dao.updateProductlineWorkstation(wk);
		}else {
			//System.out.println("updateStationCompleteNG case 2="+onlineMacaddr);
		}
	}

	public boolean checkAtferStation(int wkaddr) {
		
		int afterstatons[]= {55,56,57,58,59,60,65,66,77,78,79,80,81,82,83,84,85};
		for(int i:afterstatons) {
			if(wkaddr==i)return true;
		}
		return  false;
	}

	public List<ProductlineWorkstation> getPreAssembles() {
		String sql="select * from productline_workstation where productline_seqmac=-100  order by mac_addr";
		 List<ProductlineWorkstation> list=  dao.ExecuteLocalQuery(sql, ProductlineWorkstation.class);
		 return list;
	}


}
