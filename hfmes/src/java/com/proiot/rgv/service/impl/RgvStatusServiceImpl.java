package com.proiot.rgv.service.impl;

import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.rgv.dao.RgvStatusDao;
import com.proiot.rgv.domain.Movetask;
import com.proiot.rgv.domain.RgvDemoUtil;
import com.proiot.rgv.domain.RgvStatus;
import com.proiot.rgv.domain.RgvStatusDemo;
import com.proiot.rgv.service.RgvStatusService;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class RgvStatusServiceImpl implements RgvStatusService{
	@Autowired
	private RgvStatusDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public RgvStatus  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public RgvStatus getById(int id){
		return dao.get(id);
	}

		
	public Result updateRgvStatus(RgvStatus rgvStatus){
		dao.update(rgvStatus);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addRgvStatus(RgvStatus rgvStatus){
		if(dao.getByPropertyEq("code",rgvStatus.getCode())!=null){
			Result result = new Result();
			result.setResultCode("rgvStatus.exists");
			return result;
		}
		dao.add(rgvStatus);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteRgvStatus(int id){
		RgvStatus rgvStatus = dao.get(id);
		dao.delete(rgvStatus);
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
	
	public Result validateUpdate(RgvStatus rgvStatus) {
		RgvStatus searchObj=dao.getByPropertyEq("code", rgvStatus.getCode());
		if(searchObj!=null && searchObj.getId()!=rgvStatus.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public int checkMoveEnable(int fromMacAddr, int toMacAddr) {
		RgvStatus status= dao.getById(1);
		RgvStatusDemo demo= RgvDemoUtil.getStatusDemo(status);
		if(!demo.getExitEnables()[fromMacAddr]) {
			System.out.println("exitenbale failed="+fromMacAddr);
			return 2;
		}
		if(!demo.getEnterEnables()[toMacAddr]) {
			System.out.println("EnterEnables failed="+toMacAddr);
			return 3;
		}
		return 1;
	}
	/***if the tocell is free, then the rgv will send this product to tocell.
	 * when the tocell workstation is occupied, will send this product to the buffer 
	 * 
	 * @param tocell,worksation_macaddr
	 * @return
	 */
	public int getSuitable(int toCell) {
		int dest=-1;
		RgvStatus rgvStatus=getById(1);
		RgvStatusDemo demo= RgvDemoUtil.getStatusDemo(rgvStatus);
		System.out.println("getSuitable demo.getEnterEnables()["+toCell+"="+demo.getEnterEnables()[toCell]);
		if(demo.getEnterEnables()[toCell]) {
			if(!checkDestInOrdered(demo, toCell)) {
			   dest=toCell;
			   return dest;
			}
		}
		int currentBfs[]=wkbuffers[toCell];
		int wkaddr;
		for(int i=0;i<currentBfs.length;i++) {
			wkaddr=currentBfs[i];
			if(wkaddr==-1)break;
			if(demo.getEnterEnables()[wkaddr]) {
				if(!checkDestInOrdered(demo, wkaddr)) {
				   dest=currentBfs[i];
				   break;
				}
			}
		}
		return dest;
	}
	/*** some workstations in one sequence **/
	public int getSuitable(List<ProductlineWorkstation> wklist) {
		if(wklist==null || wklist.size()==0)return -1;
		int dest=-1;
		RgvStatus rgvStatus=getById(1);
		RgvStatusDemo demo= RgvDemoUtil.getStatusDemo(rgvStatus);
		int toCell=0;
		/**check all to_cell is enterEnable */
		for(ProductlineWorkstation wk:wklist) {
			toCell=wk.getMacAddr();
			if(demo.getEnterEnables()[toCell]) {
				if(!checkDestInOrdered(demo, toCell)) {
				   dest=toCell;
				   return dest;
				}
			}
		}
		
		toCell= wklist.get(0).getMacAddr();
		int currentBfs[]=wkbuffers[toCell];
		int wkaddr;
		for(int i=0;i<currentBfs.length;i++) {
			wkaddr=currentBfs[i];
			if(wkaddr==-1)break;
			if(demo.getEnterEnables()[wkaddr]) {
				if(!checkDestInOrdered(demo, wkaddr)) {
				   dest=currentBfs[i];
				   break;
				}
			}
		}
		return dest;
	}
	/** check the workstation is ordered by rgv task
	 *  if the destion workstation is registered, can't add the 
	 *  movetask **/
	public boolean checkDestInOrdered(RgvStatusDemo demo,int wkaddr) {
		List<Movetask> tasks=getMovetasksTodo();
		for(Movetask task:tasks) {
			if(task.getToCell()==wkaddr)return  true;
		}
		return false;
	}
	/****the buffers 20200716**/
	int wkbuffers[][]= {
			{-1},
			{15,16,17},/**st1_buffer**/
			{15,16,17},/**st2_buffer**/
			{15,16,17},/**st3_buffer**/
			{15,16,17},/**st4_buffer**/
			{18,19,20,12},/**st5_buffer**/
			{18,19,20,12},/**st6_buffer**/
			{18,19,20,12},/**st7_buffer**/
			{18,19,20,12},/**st8_buffer**/
			{18,19,20,12},/**st9_buffer**/
			{18,19,20,12},/**st10_buffer**/
			{18,19,20,12},/**st11_buffer**/
			{-1},/**st12_buffer**/
			{18,19,20,12},/**st13_buffer**/
			{18,19,20,12},/**st14_buffer**/
			{-1},/**st15_buffer**/
			{-1},/**st16_buffer**/
			{-1},/**st17_buffer**/
			{-1},/**st18_buffer**/
			{-1},/**st19_buffer**/
			{-1},/**st20_buffer**/
			{18,19,20,12},/**st21_buffer**/
			{18,19,20,12}/**st22_buffer**/
	};
	
	public List<Movetask> getMovetasksTodo(){
		String queryString="select * from movetask where status=0 or status=1 order by create_datetime";
		List<Movetask> tasks= dao.ExecuteLocalQuery(queryString, Movetask.class);
		return tasks;
	}
	
}
