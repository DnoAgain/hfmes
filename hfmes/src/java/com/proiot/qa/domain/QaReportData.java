package com.proiot.qa.domain;

import java.util.List;

import org.apache.commons.lang3.StringUtils;


import java.util.Hashtable;

import com.proiot.product.domain.ProductPlanBreaker;
import com.proiot.qc.domain.QcRecordItem;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;

public class QaReportData {
    private String code="";
    private String wbs="";
    private String customerName="";
    private String breakersn="";
    private String customerOrder="";
    private String solution="";
    private String productCode="";
    private Hashtable<String ,QaResultItem>  checklist=null;
    private List <ProductPlanBreaker> breakerList=null;
    private Hashtable<String,String> jixieList=null;
    
    //20240917 pan excelhongfa
    private Hashtable<String,String> moheList=null;
    private Hashtable<String,String> huiluList=null;
    private Hashtable<String,String> jufangList=null;

    
    private Hashtable<String,String> resistanceList=null;
    private HeJianData hejian;
    private NaiyaData naiyadata;
    private JixieCheck jixieCheck;
    private SangongweiCheck sangongweiCheck=null;
    private YidunMap yidunMap=null;
	public QaReportData(ProductPlanSwitchgear item) {
		code=item.getCode();
		wbs=item.getWbs();
		customerName=item.getCustomerNameCn();
		breakersn=getFromCombine(code,item.getCombineType());
		checklist =new Hashtable<String ,QaResultItem>();
		productCode=item.getProductCode();
	}
	private String getFromCombine(String sn,String combineType) {
		combineType=combineType.toUpperCase();
		String s="";
		int m=0;
		sn=sn.substring(0,14);/**DQC**/
		int vacummCount=getVacummCount(combineType);
	
		for(int i=0;i<vacummCount;i++) {
	    	        m=m+1;
	    	        s=s+"  " +  sn+ "V0"+m;
		}
		System.out.println("combineType="+combineType+","+s);
		return  s;
	}
	
	

	private int getVacummCount(String combineType) {
		if(StringUtils.isBlank(combineType))return 0;
		String s=combineType.toUpperCase().trim();
		int numCount=0;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)==86) numCount++;
		}
		return numCount;
	}
	
	
	
	public Hashtable<String, String> getJufangList() {
		return jufangList;
	}
	public void setJufangList(Hashtable<String, String> jufangList) {
		this.jufangList = jufangList;
	}
	public Hashtable<String, String> getHuiluList() {
		return huiluList;
	}
	public void setHuiluList(Hashtable<String, String> huiluList) {
		this.huiluList = huiluList;
	}
	public Hashtable<String, String> getResistanceList() {
		return resistanceList;
	}
	public void setResistanceList(Hashtable<String, String> resistanceList) {
		this.resistanceList = resistanceList;
	}
	
	
	
	public Hashtable<String, String> getMoheList() {
		return moheList;
	}
	public void setMoheList(Hashtable<String, String> moheList) {
		this.moheList = moheList;
	}
	private void getCheckList() {
		
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public String getWbs() {
		return wbs;
	}
	public void setWbs(String wbs) {
		this.wbs = wbs;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getBreakersn() {
		return breakersn;
	}
	public void setBreakersn(String breakersn) {
		this.breakersn = breakersn;
	}
	public Hashtable<String, QaResultItem> getChecklist() {
		return checklist;
	}
	public void setChecklist(Hashtable<String, QaResultItem> checklist) {
		this.checklist = checklist;
	}
	public List<ProductPlanBreaker> getBreakerList() {
		return breakerList;
	}
	public void setBreakerList(List<ProductPlanBreaker> breakerList) {
		this.breakerList = breakerList;
	}
	public Hashtable<String,String> getJixieList() {
		return jixieList;
	}
	public void setJixieList(Hashtable<String,String> htable) {
		this.jixieList = htable;
	}
	public HeJianData getHejian() {
		return hejian;
	}
	public void setHejian(HeJianData hejian) {
		this.hejian = hejian;
	}
	public void setNaiyadata(NaiyaData naiya) {
		naiyadata=naiya;
		
	}
	public NaiyaData getNaiyadata() {
		return naiyadata;
	}
	public JixieCheck getJixieCheck() {
		return jixieCheck;
	}
	public void setJixieCheck(JixieCheck jixieCheck) {
		this.jixieCheck = jixieCheck;
	}
	public SangongweiCheck getSangongweiCheck() {
		return sangongweiCheck;
	}
	public String getCustomerOrder() {
		return customerOrder;
	}
	public void setCustomerOrder(String customerOrder) {
		this.customerOrder = customerOrder;
	}
	public String getSolution() {
		return solution;
	}
	public void setSolution(String solution) {
		this.solution = solution;
	}
	public YidunMap getYidunMap() {
		return yidunMap;
	}
	public void setYidunMap(YidunMap yidunMap) {
		this.yidunMap = yidunMap;
	}
	public String getProductCode() {
		return productCode;
	}
	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}
	public void setSangongweiCheck(SangongweiCheck sangongweiCheck) {
		this.sangongweiCheck = sangongweiCheck;
	}

}
