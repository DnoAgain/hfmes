package com.proiot.swprocess.service.impl;

import java.util.Date;
import java.util.List;

import javax.annotation.PostConstruct;

import org.hibernate.HibernateException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.proiot.bas.domain.ProductlineSequence;
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.swprocess.dao.ProductSeqflowDao;
import com.proiot.swprocess.domain.ProductSeqflow;
import com.proiot.swprocess.service.ProductSeqflowService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class ProductSeqflowServiceImpl implements ProductSeqflowService{
	@Autowired
	private ProductSeqflowDao dao;
	protected Logger logger ;
	@PostConstruct
	public void setLogger(){
		 logger = LoggerFactory.getLogger("controllerLogger");		 
		 logger.info("BasController is created:");

	}
	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public ProductSeqflow  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public ProductSeqflow getById(int id){
		return dao.get(id);
	}

		
	public Result updateProductSeqflow(ProductSeqflow productSeqflow){
		dao.update(productSeqflow);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addProductSeqflow(ProductSeqflow productSeqflow){
		ProductSeqflow olditem=dao.getProductSeqflow(productSeqflow.getCode(),productSeqflow.getFlowIndex());
		System.out.println("check add product seq flow="+productSeqflow.getCode()+","+productSeqflow.getFlowIndex());
		if(olditem!=null){
			
			Result result = new Result();
			result.setResultCode("productSeqflow.exists");
			return result;
		}
		dao.add(productSeqflow);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteProductSeqflow(int id){
		ProductSeqflow productSeqflow = dao.get(id);
		dao.delete(productSeqflow);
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
	
	public Result validateUpdate(ProductSeqflow productSeqflow) {
		ProductSeqflow searchObj=dao.getByPropertyEq("code", productSeqflow.getCode());
		if(searchObj!=null && searchObj.getId()!=productSeqflow.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public List<ProductSeqflow> getBySN(String SN) {
		String queryString="select * from product_seqflow where code='"+SN+"' order by flow_index";
		List<ProductSeqflow> list=dao.ExecuteLocalQuery(queryString, ProductSeqflow.class);
		
		return  list;
	}

	public void updateOperator(int userId, String userNameCN, int wkMacaddr ,String sn) {
		/*String sql="update product_seqflow set apply_exit_time=now(),operator_id="+ userId +
				" ,operator_name='"+userNameCN
				+"' where  code='" +sn + "'" 
				+ " and seq_code= "
				+ " (select productlineseq_code from productline_workstation where mac_addr="+wkMacaddr + ")";
		*/
		String sql="update product_seqflow set apply_exit_time=now(),operator_id="+ userId +
				" ,operator_name='"+userNameCN
				+"', wk_mac_addr=" + wkMacaddr
				+ ",wk_namecn= (select name_cn from productline_workstation where mac_addr="+wkMacaddr +") "
				+" where  code='" +sn + "'" 
				+ " and seq_code= "
				+ " (select productlineseq_code from productline_workstation where mac_addr="+wkMacaddr + ")";
		
		dao.executeLocalSQL(sql);
	}
	
	
	public void updateOfflineOperator(int userId, String userNameCN, int wkMacaddr ,String sn) {
		/*String sql="update product_seqflow set apply_exit_time=now(),operator_id="+ userId +
				" ,operator_name='"+userNameCN
				+"' where  code='" +sn + "'" 
				+ " and seq_code= "
				+ " (select productlineseq_code from productline_workstation where mac_addr="+wkMacaddr + ")";
		*/
		String sql="update product_seqflow set apply_exit_time=now(), exit_time=now(),operator_id="+ userId +
				" ,operator_name='"+userNameCN
				+"', wk_mac_addr=" + wkMacaddr
				+ ",wk_namecn= (select name_cn from productline_workstation where mac_addr="+wkMacaddr +") "
				+" where  code='" +sn + "'" 
				+ " and seq_code= "
				+ " (select productlineseq_code from productline_workstation where mac_addr="+wkMacaddr + ")";
		 //System.out.println("update sql offline="+sql);
		 dao.executeLocalSQL(sql);
	}

	public PaginationSupport getTraceToPage(String sn, int startIndex, int rowsPerPage, String orderProperty,
			String orderDirect) {
		PaginationSupport page= dao.getTraceToPage(sn,startIndex, rowsPerPage, orderProperty, orderDirect);
		 return page;
	}

	

	public List<ProductSeqflow> getTraceBySN(String sn) {
		//String queryString="select * from product_seqflow where code='"+sn+"' order by flow_index";
		String queryString="select * from product_seqflow where code='"+sn+"' order by create_datetime asc ";
	    return dao.ExecuteLocalQuery(queryString, ProductSeqflow.class);
	}

	public int getNextSequence(int productId) {
		String queryString="select * from product_seqflow where bypass=0 and seq_code<>'BUFFER'    and product_id="+ productId + " and enter_time is null order by flow_index limit 1 ";
		List<ProductSeqflow> list=dao.ExecuteLocalQuery(queryString, ProductSeqflow.class);
		if(list.size()==0) return  -1;
		return list.get(0).getSeqMacAddr();
	}
	
	public ProductSeqflow  getST1FLowPoint(int productId , ProductlineWorkstation wk) {
		String queryString=" select * from product_seqflow where product_id="+productId + "  and wk_mac_addr= " + wk.getMacAddr() 
	     + " and exit_time is null and enter_time is not null " 
		 + " 	  order by flow_index limit 1  ";
	List<ProductSeqflow> list=dao.ExecuteLocalQuery(queryString, ProductSeqflow.class);
	if(list.size()==0) return  null;
	return list.get(0);
		
	}

	public ProductSeqflow getCurrentPoint(int productId, ProductlineWorkstation wk) {
		String queryString=" select * from product_seqflow where product_id="+productId + "  and wk_mac_addr= " + wk.getMacAddr() 
		     + " and exit_time is null and enter_time is not null " 
			 + " 	  order by flow_index limit 1  ";
		List<ProductSeqflow> list=dao.ExecuteLocalQuery(queryString, ProductSeqflow.class);
		if(list.size()==0) return  null;
		return list.get(0);
	}
	
	public ProductSeqflow getCurrentPointBySn(String  sn, int wkmacAddr) {
		String queryString=" select * from product_seqflow where code='"+sn + "'  and wk_mac_addr= " + wkmacAddr 
		     + " and exit_time is null and enter_time is not null " 
			 + " 	  order by flow_index limit 1  ";
		List<ProductSeqflow> list=dao.ExecuteLocalQuery(queryString, ProductSeqflow.class);
		if(list.size()==0) return  null;
		return list.get(0);
	}

	public void deleteProductSeqflowByProductId(int productId) {
		String sql="delete from product_seqflow where product_id="+productId;
		dao.executeLocalSQL(sql);
		
		
	}

	public List<ProductSeqflow> getByProductId(int productId) {
		String queryString="select *  from product_seqflow where bypass=0 and product_id="+productId + " order by flow_index ";
		List<ProductSeqflow> list= dao.ExecuteLocalQuery(queryString, ProductSeqflow.class);
		return list;
		
		
	}

	public void updateCanceledNotDot(int planDetailId) {
		String sql="update product_seqflow set locked=1 ,canceled=1 where product_id="+planDetailId + "  and (enter_time is null or exit_time is null )";
		dao.executeLocalSQL(sql);
		
	}

	public int getCountByProductId(int productId) {
		String sql="select count(*) from product_seqflow where bypass=1 and product_id="+productId;
		return dao.getTotalByLocalSql(sql);
	}

	public void updateBypassAll(String sn) {
		String sql="update product_seqflow set bypass=1 where code='"+sn + "'";
		dao.executeLocalSQL(sql);
		
	}

	public void deleteNotBypassSeqflows(int productId) {
		String sql="delete from  product_seqflow where  bypass=0 and product_id="+productId ;
		dao.executeLocalSQL(sql);
	}

	public List<ProductSeqflow> getProductFlowForAppendEdit(String sn) {
		String sql="select count(*) from product_seqflow where bypass=0 and code='"+sn+"' ";
		int t=dao.getTotalByLocalSql(sql);
		if(t>0) {
			/*get new end point to edit **/
			String queryString="select * from product_seqflow where bypass=0 and code='"+sn+"' order by flow_index";
			return dao.ExecuteLocalQuery(queryString, ProductSeqflow.class);
		}else {
			/*get locked enpoints **/
			String queryString="select * from product_seqflow where bypass=1 and code='"+sn+"' order by flow_index";
			return dao.ExecuteLocalQuery(queryString, ProductSeqflow.class);
		}
	}

	public int getNextSequenceInProductFlow(int switchgearId, ProductlineWorkstation currentwk) {
		int nextMac=0;
		
		String sql="select * from product_seqflow where product_id="+switchgearId+ " and flow_index > "
		+" (select  flow_index from product_seqflow where product_id="+ switchgearId+ " and bypass=0  "
		+ " and seq_code=( "
		+"  select productlineseq_code from productline_workstation where mac_addr="+currentwk.getMacAddr()+ " ) "
		+" ) order by flow_index limit 1  ";
		System.out.println("getNextSequenceInProductFlow="+sql);
		List<ProductSeqflow> list= dao.ExecuteLocalQuery(sql, ProductSeqflow.class);
		if(list.size()==0) {
			return nextMac;
		}
		ProductSeqflow nextpoint=list.get(0)	;
		nextMac=nextpoint.getSeqMacAddr();
		
		return nextMac;
	}
	
	public ProductSeqflow getFlowBySnAndSeq(String sn, String productlineseqCode) {
		String queryString=" select * from product_seqflow where code='"+sn + "'  and seq_code= '" + productlineseqCode 
			     + "'  " 
				 + " 	  order by flow_index limit 1  ";
		
		System.out.println("get sql="+queryString);
			List<ProductSeqflow> list=dao.ExecuteLocalQuery(queryString, ProductSeqflow.class);
			if(list.size()==0) return  null;
			return list.get(0);
	}
	

	public ProductSeqflow getFlowBySnAndSeqForEnter(String sn, String productlineseqCode) {
		String queryString=" select * from product_seqflow where code='"+sn + "'  and seq_code= '" + productlineseqCode 
			     + "' and enter_time is not null and enter_time is  null " 
				 + " 	  order by flow_index limit 1  ";
		
		System.out.println("get sql="+queryString);
			List<ProductSeqflow> list=dao.ExecuteLocalQuery(queryString, ProductSeqflow.class);
			if(list.size()==0) return  null;
			return list.get(0);
	}

    /**get next seqflow as plan **/
	public ProductSeqflow getNextPointBySn(String sn, int currentFlowIndex) {
		String queryString=" select * from product_seqflow where code='"+sn + "'  and flow_index >" + currentFlowIndex 
				 + " 	 and enter_time is null  order by flow_index limit 1  ";
		
		System.out.println("get getNextPointBySn sql="+queryString);
			List<ProductSeqflow> list=dao.ExecuteLocalQuery(queryString, ProductSeqflow.class);
			if(list.size()==0) return  null;
			return list.get(0);
	}


	public void updateFlowBypassEarlly(String code, int currentFlowIndex) {
		String sql="update product_seqflow set bypass=1 where code='"+code+"' and flow_index<"+currentFlowIndex;
		dao.executeLocalSQL(sql);
		
	}


	public ProductSeqflow getLatestForInsert(String  sn) {
		String queryString=" select * from product_seqflow where code='"+sn  
				 + "' 	 and (enter_time is not null  or exit_time is not null) order by flow_index desc ,update_datetime desc  limit 1  ";
		System.out.println("get getLatestForInsert sql="+queryString);
		List<ProductSeqflow> list=dao.ExecuteLocalQuery(queryString, ProductSeqflow.class);
		if(list.size()==0) return  null;
		return list.get(0);
	}


	public List getHistoryList(String wbs, String code, String status, String actualdate1, String actualdate2) {
		return dao.getHistoryList(wbs,code,status,actualdate1,actualdate2);
	}

     String dqsSeqs[]= {
    		    "S001","S102","S103","S104","S105","S106","S307","S308","S309","S310","S311","S312","S313"
     };
     String dqcSeqs[]= {
    		 "S001","S202","S203","S204","S205","S206","S208","S209","S310","S311","S312","S313"
     };
     
	public String  getNextSeqCode(String category, String currentSeq) {
		 String nextseq="";
		 if(category.equalsIgnoreCase("DQS")|| category.equalsIgnoreCase("DQN") || category.equalsIgnoreCase("DQK")) {
			    for(int i=0 ;i< dqsSeqs.length-1;i++) {
			    	     if(dqsSeqs[i].equalsIgnoreCase(currentSeq)) {
			    	    	      nextseq= dqsSeqs[i+1];
			    	     }
			    }
		 }
        if(category.equalsIgnoreCase("DQC")) {
        	for(int i=0 ;i< dqcSeqs.length-1;i++) {
	    	     if(dqcSeqs[i].equalsIgnoreCase(currentSeq)) {
	    	    	      nextseq= dqcSeqs[i+1];
	    	     }
	    }
		}
        return nextseq;
		
	}


	public ProductSeqflow getWkMacaddrLatest(int onlineMacaddr,int productId) {
		return  dao.getWkMacaddrLatest(onlineMacaddr,productId);
	}


	
}
