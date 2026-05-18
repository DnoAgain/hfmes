package com.proiot.qc.controller;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.proiot.bas.domain.BasDictData;
import com.proiot.bas.domain.ProductlineSequence;
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.bas.service.impl.ProductlineSequenceServiceImpl;
import com.proiot.bas.service.impl.ProductlineWorkstationServiceImpl;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.Result;
import com.proiot.mes.util.QcApi;
import com.proiot.mes.util.QcItem;
import com.proiot.mes.util.QcRet;
import com.proiot.mes.util.QcStandard;
import com.proiot.mes.util.QcStandardItem;
import com.proiot.process.service.impl.ProductTimerecordServiceImpl;
import com.proiot.process.service.impl.ProductWorkingServiceImpl;
import com.proiot.process.service.impl.WorkstationProductServiceImpl;
import com.proiot.product.service.impl.ProductPlanServiceImpl;
import com.proiot.qc.domain.QcMesItem;
import com.proiot.qc.domain.QcRecord;
import com.proiot.qc.domain.QcRecordItem;
import com.proiot.qc.service.QcRecordItemService;
import com.proiot.qc.service.QcRecordService;
import com.proiot.qc.service.impl.CodeName;
import com.proiot.qc.service.impl.QcDefectCodeServiceImpl;
import com.proiot.qc.service.impl.QcMesItemServiceImpl;
import com.proiot.qc.service.impl.QcRecordItemServiceImpl;
import com.proiot.qc.service.impl.QcRecordServiceImpl;
import com.proiot.rgv.domain.Movetask;
import com.proiot.rgv.domain.RgvDemoUtil;
import com.proiot.rgv.domain.RgvStatus;
import com.proiot.rgv.domain.RgvStatusDemo;
import com.proiot.rgv.service.impl.MovetaskServiceImpl;
import com.proiot.rgv.service.impl.RgvStatusServiceImpl;
import com.proiot.security.domain.User;
import com.proiot.switchgear.domain.ProductBom;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.switchgear.domain.Sroute;
import com.proiot.switchgear.service.impl.ProductBomServiceImpl;
import com.proiot.switchgear.service.impl.ProductPlanSwitchgearServiceImpl;
import com.proiot.switchgear.service.impl.SrouteServiceImpl;
import com.proiot.swprocess.domain.ProductSeqflow;
import com.proiot.swprocess.service.impl.ProductSeqflowServiceImpl;
import com.proiot.qc.webapi.GYWebApi;
import com.proiot.qc.webapi.ProductPara;
import com.proiot.qc.webapi.RecordDetail;
import com.proiot.qc.webapi.GYRet;

@Controller
@RequestMapping(value = "/qc")
public class CKQcController extends BaseController {
     public static String GYStationNaiya="1";
     public static String GYStationGongneng="2";
	@Autowired
	private ProductPlanServiceImpl productPlanService;

	@Autowired
	private ProductlineWorkstationServiceImpl productlineWorkstationService;

	@Autowired
	private ProductTimerecordServiceImpl productTimerecordService;

	@Autowired
	ProductPlanSwitchgearServiceImpl productPlanSwitchService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;
	@Autowired
	private QcDefectCodeServiceImpl qcDefectCodeService;

	@RequestMapping(value = "/featuretest.ef")
	@ResponseBody
	public ModelAndView startPage(HttpServletRequest request) {
		ModelAndView mv = new ModelAndView("qc/ft");
		String remotemac = (String) request.getSession().getAttribute("remotemac");
		/**mock **/
		//remotemac="21";
		System.out.println("feature test remote wk mac=" + remotemac + ",");

		// List<ProductlineWorkstation> wks=
		// productlineWorkstationService.getAllProductLineWorkstation();
		List<ProductlineWorkstation> wks = productlineWorkstationService.getWorkstationsBySeqCode("K1A11", "Y001");
		List<ProductlineWorkstation> wks1 = productlineWorkstationService.getWorkstationsBySeqCode("K1A12", "Y001");
		for (ProductlineWorkstation wk : wks1)
			wks.add(wk);
		mv.addObject("wks", wks);
		mv.addObject("clientmac", remotemac);
		mv.addObject("classList",qcDefectCodeService.getFisrtClass());
		
		mv.addObject("defects", qcDefectCodeService.getAllData());
		
		ProductlineWorkstation currentwk= productlineWorkstationService.getbyMacAddr(Integer.valueOf(remotemac));
		if(currentwk!=null) {
			
			ProductPlanSwitchgear item= productPlanSwitchService.findByCode(currentwk.getSn());
			if(item!=null) {
				mv.addObject("serialCode",currentwk.getSn());
				    List<BasDictData> switchTypeList=basDictDataService.getDataListByTypeCode("SWITCH_TYPE",""+item.getSerialType());
				   
				    if(switchTypeList.size()>0) {
				    	    BasDictData data=switchTypeList.get(0);
				    	    item.setSerialTypeName(data.getNameCn());
				    }
				   mv.addObject("product",item);
			    	   
			}
		}
	
		return mv;

	}
	
	@RequestMapping(value = "/getSecondClass.ef")
	@ResponseBody
	public String getSecondClass(HttpServletRequest request) {
		String classCode= request.getParameter("classCode");
	   List<CodeName> list=qcDefectCodeService.getSecondClass(classCode);
	   Result result = new Result(Result.Success);
	   result.setSimpleObject(list);
	   
		result.setMessage(getLocalErrorMessage(Result.Success));
		//return com.alibaba.fastjson.JSON.toJSONString(result);
	
		return com.alibaba.fastjson.JSON.toJSONString(list);
	}
	
	
	@RequestMapping(value = "/getDefectcodes.ef")
	@ResponseBody
	public String getDefectcodes(HttpServletRequest request) {
		String classCode= request.getParameter("classCode");
		String subclassCode= request.getParameter("subclassCode");
	   List list=qcDefectCodeService.getDefects(classCode,subclassCode);
	   
	
		return com.alibaba.fastjson.JSON.toJSONString(list);
	}

	@Autowired
	QcMesItemServiceImpl qcMesItemService;

	@RequestMapping(value = "/confirmTraceIn.ef")
	@ResponseBody
	public String confirmTraceIn(HttpServletRequest request) {
		logger.debug("start confirm trace in *****");
		String sn = request.getParameter("sn");

		int wkMacaddr = Integer.valueOf(request.getParameter("wkmacAddr")).intValue();
		ProductlineWorkstation station = productlineWorkstationService.getbyMacAddr(wkMacaddr);
		User user = (User) (request.getSession().getAttribute("user"));
		ProductPlanSwitchgear product = productPlanSwitchService.findByCode(sn);
		if (product == null) {
			Result result = new Result(Result.NoDataFound);
			result.setMessage(getLocalErrorMessage(Result.NoDataFound));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}

		QcApi qcapi = new QcApi();
		String token = qcapi.getToken();
		String processCode = station.getProductlineseqCode();
		int preWkAddr = 10;
        /**trace in  and get qc mes items */
		QcRet qcRet = qcapi.addTraceIn(token, sn, processCode, wkMacaddr, new Date(), user.getUserCode(), preWkAddr);
		if (qcRet.getCode() == 200) {
			getQcStandard(qcapi, token, sn,"K1A11",user);
			getQcStandard(qcapi, token, sn,"K1A12",user);
		}
		
		

		Result result = new Result(Result.Success);
		result.setMessage(getLocalErrorMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}
	
	
	
	
	private void getQcStandard(QcApi qcapi ,String token,String sn, String processCode,User user ) {
		QcRet  qcRet = qcapi.getQcStandard(token, sn, processCode);
		if (qcRet.getCode() == 200) {
			QcStandard data = qcRet.getData();
			QcStandardItem items[] = data.getItems();
			for (QcStandardItem qcitem : items) {
				if (StringUtils.isBlank(qcitem.getID()) || StringUtils.isBlank(qcitem.getItemCode())
						|| StringUtils.isBlank(qcitem.getItemName())) {
					continue;
				}
				QcMesItem qcmesItem = new QcMesItem();

				qcmesItem.setCode(qcitem.getItemCode());
				qcmesItem.setItemId(qcitem.getItemId());
				qcmesItem.setItemName(qcitem.getItemName());
				qcmesItem.setMaxvalue(qcitem.getMaxValue());
				qcmesItem.setMinvalue(qcitem.getMinValue());
				qcmesItem.setGroupCode(qcRet.getData().getGroupCode());
				qcmesItem.setGroupId(qcRet.getData().getID());
				qcmesItem.setGroupName(qcRet.getData().getGroupName());
				qcmesItem.setProcessCode(processCode);
				qcmesItem.setOperaterUserName(user.getUserCode());
				qcmesItem.setSn(sn);
				qcmesItem.setValueUnit(qcitem.getUnit());
				qcmesItem.setValueType(qcitem.getValueType());
				qcmesItem.setSortCode(Integer.valueOf(qcitem.getSortCode()));
				qcmesItem.setCollectMode(qcitem.getCollectMode());
				qcmesItem.setQcPassed(false);
				qcMesItemService.addQcMesItem(qcmesItem);
			}
		}
	}
	
	
	@RequestMapping(value = "/uploadQcResultToMes.ef")
	@ResponseBody
	public String uploadQcResultToMes(HttpServletRequest request) {
		logger.debug("start confirm trace out *****");
		String sn = request.getParameter("sn");

		int wkMacaddr = Integer.valueOf(request.getParameter("wkmacAddr")).intValue();
		ProductlineWorkstation station = productlineWorkstationService.getbyMacAddr(wkMacaddr);
		User user = (User) (request.getSession().getAttribute("user"));
		ProductPlanSwitchgear product = productPlanSwitchService.findByCode(sn);
		if (product == null) {
			Result result = new Result(Result.NoDataFound);
			result.setMessage(getLocalErrorMessage(Result.NoDataFound));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		
		String[] qcCodes= request.getParameterValues("codes");
		QcItem[] items=new QcItem[qcCodes.length];
		for(int i=0;i<qcCodes.length;i++) {
			QcItem qitem=new QcItem();
			String s= qcCodes[i];
			s=s.substring(0,s.length()-2);
			qitem.setItemId(request.getParameter(s+"_h"));
			qitem.setTestValue(request.getParameter(s+"_t"));
			items[i]=qitem;
		}

		QcApi qcapi = new QcApi();
		String token = qcapi.getToken();
		String processCode = station.getProductlineseqCode();
		int preWkAddr = 10;
		
		QcRet qcRet = qcapi.commitQcResult(token, sn, processCode,user.getUserCode(), items);
		
        if(qcRet.getCode()==200) {
			Result result = new Result(Result.Success);
			result.setMessage(getLocalErrorMessage(Result.Success));
			result.setSimpleObject(qcRet);
			return com.alibaba.fastjson.JSON.toJSONString(result);
	       }else {
	    	   Result result = new Result(Result.Failed);
				result.setMessage(qcRet.getInfo());
				result.setSimpleObject(qcRet);
				return com.alibaba.fastjson.JSON.toJSONString(result);
        }

	}
	
	
	
	
	@RequestMapping(value = "/confirmSubmitFinalJudge.ef")
	@ResponseBody
	public String confirmSubmitFinalJudge(HttpServletRequest request) {
		logger.debug("start confirm SubmitFinalJudge *****");
		String sn = request.getParameter("sn");

		int wkMacaddr = Integer.valueOf(request.getParameter("wkmacAddr")).intValue();
		ProductlineWorkstation station = productlineWorkstationService.getbyMacAddr(wkMacaddr);
		User user = (User) (request.getSession().getAttribute("user"));
		ProductPlanSwitchgear product = productPlanSwitchService.findByCode(sn);
		if (product == null) {
			Result result = new Result(Result.NoDataFound);
			result.setMessage(getLocalErrorMessage(Result.NoDataFound));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		
		String testId=request.getParameter("testId");
		String finalResult=request.getParameter("finalResult");
		String defectCode=request.getParameter("defectCode");

		QcApi qcapi = new QcApi();
		String token = qcapi.getToken();
		String processCode = station.getProductlineseqCode();
		int preWkAddr = 10;
        /**trace in  and get qc mes items */
		QcRet qcRet = qcapi.submitFinalJudge(token, sn, processCode, wkMacaddr, new Date(), user.getUserCode(), testId,defectCode,"",finalResult,true);
		if (qcRet.getCode() == 200) {
			
			Result result = new Result(Result.Success);
			result.setMessage(getLocalErrorMessage(Result.Success));
			return com.alibaba.fastjson.JSON.toJSONString(result);
			
		}else {
			Result result = new Result(Result.Failed);
			result.setMessage(getLocalErrorMessage(qcRet.getInfo()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}

		

	}


	@RequestMapping(value = "/updateParaToDevice.ef")
	@ResponseBody
	public String updateParaToDevice(HttpServletRequest request) {
		logger.debug("start confirm install *****");
		String sn = request.getParameter("sn");
		int wkMacaddr = Integer.valueOf(request.getParameter("wkmacAddr")).intValue();
		ProductlineWorkstation station = productlineWorkstationService.getbyMacAddr(wkMacaddr);
		String gyStation = "";
		String processCode = "";
		if (station.getProductlineseqCode().equalsIgnoreCase("K1A11")) {
			gyStation = GYStationGongneng;
			processCode = "K1A11";
		}
		if (station.getProductlineseqCode().equalsIgnoreCase("K1A12")) {
			gyStation =GYStationNaiya;
			processCode = "K1A12";
		}
		User user = (User) (request.getSession().getAttribute("user"));
		ProductPlanSwitchgear product = productPlanSwitchService.findByCode(sn);
		if (product == null) {
			Result result = new Result(Result.NoDataFound);
			result.setMessage(getLocalErrorMessage(Result.NoDataFound));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}

		//List<QcMesItem> list = qcMesItemService.getQcMesItemList(sn, processCode, "sortCode", "ASC");
		List<QcMesItem> list = qcMesItemService.getQcMesItemList(sn, null,"sortCode", "ASC");
		for(QcMesItem qitem:list) {
			
			//System.out.println("qitem "+ qitem.getCode()+","+qitem.getItemName() +","+qitem.getMinvalue() +","+qitem.getMaxvalue());
		}
		ProductPara[] paras=getParaFromQcItem(list);
		if(paras==null || paras.length==0) {
			 // System.out.println("paras is null");
		}
		for(ProductPara qpara:paras) {
			/*System.out.println("qpara id="+ qpara.getParaId() );
			System.out.println("qpara name="+ qpara.getParaName());
			System.out.println("qpara v ="+ qpara.getParaValue() );*/
			
		}
		
		GYWebApi agent = new GYWebApi();
		product.getSerialTypeName();
		GYRet gyRet = agent.sendProductTestInfo(gyStation, sn, getSerialType(product).getSerialTypeName(), paras);
		Result result = new Result(Result.Success);
		result.setMessage(getLocalErrorMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}
	
	private ProductPlanSwitchgear getSerialType(ProductPlanSwitchgear item) {
		 List<BasDictData> switchTypeList=basDictDataService.getDataListByTypeCode("SWITCH_TYPE",""+item.getSerialType());
		    /*for(BasDictData data:switchTypeList) {
		    	     if(data.getValue().equalsIgnoreCase(""+item.getSerialType())) {
		    	    	     item.setSerialTypeName(data.getNameCn());
		    	     }
		    }*/
		    if(switchTypeList.size()>0) {
		    	    BasDictData data=switchTypeList.get(0);
		    	    item.setSerialTypeName(data.getNameCn());
		    }
		    return item;
	}
 /**gystation 1-ny, 2-function test **/
	private ProductPara[] getParaFromQcItem(List<QcMesItem> list) {
		
		
			ProductPara[] paras=new ProductPara[4];
			for(int i=0;i<4;i++) paras[i]=new ProductPara();
			ProductPara para0=new ProductPara();
			 para0.setParaId("33");
			 para0.setParaName("相间耐电压");
			 para0.setParaValue("42");
			 paras[0]=para0;
			 ProductPara para1=new ProductPara();
				
			 para1.setParaId("34");
			 para1.setParaName("断口耐电压");
			 para1.setParaValue("48");
			 paras[1]=para1;
			 
			
		
			for(QcMesItem item: list) {
				 if(item.getCode().equalsIgnoreCase("O22-1")) {
					 //System.out.println("O12---");
					 ProductPara para2=new ProductPara();
					 para2.setParaId("110");
					 para2.setParaName("回路电阻上限(μΩ)");
					 para2.setParaValue(item.getMaxvalue());
					 paras[2]=para2;
					 ProductPara para3=new ProductPara();
					 para3.setParaId("111");
					 para3.setParaName("回路电阻下限(μΩ)");
					 para3.setParaValue(item.getMinvalue());
					 paras[3]=para3;
				 }
				
			}
			return paras;
		
		
	}
	
	@Autowired
	QcRecordServiceImpl qcRecordService;
	@Autowired
	QcRecordItemServiceImpl qcRecordItemService;
	
	@RequestMapping(value = "/getQcResultFromDevice.ef")
	@ResponseBody
	public String getQcResultFromDevice(HttpServletRequest request) {
		logger.debug("start confirm install *****");
		String sn = request.getParameter("sn");
		String wkstr=request.getParameter("wkMacaddr");
		System.out.println("get result from qc sn="+sn+",wk="+wkstr);
		int wkMacaddr = Integer.valueOf(request.getParameter("wkMacaddr")).intValue();
		ProductlineWorkstation station = productlineWorkstationService.getbyMacAddr(wkMacaddr);
		User user = (User) (request.getSession().getAttribute("user"));
		ProductPlanSwitchgear product = productPlanSwitchService.findByCode(sn);
		if (product == null) {
			Result result = new Result(Result.NoDataFound);
			result.setMessage(getLocalErrorMessage(Result.NoDataFound));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		
		
       String stationCode="";
		
		String processCode = station.getProductlineseqCode();
		if(processCode.equalsIgnoreCase("K1A11")) {
			stationCode=GYStationGongneng;/**GY function test **/
		}
       if(processCode.equalsIgnoreCase("K1A12")) {
			stationCode=GYStationNaiya;/**GY naiya  test **/
		}
		
		GYWebApi gyservice=new GYWebApi();
		GYRet gyRet=gyservice.getProductTestResult(stationCode, sn);
		if(gyRet.getResult()!=0) {
			Result result = new Result(Result.NoDataFound);
			result.setMessage(gyRet.getMessage());
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		/** wait test result **/
		QcRecord qcrecordLeagy= qcRecordService.getBySNAndStationCode(sn, stationCode);
		if(qcrecordLeagy!=null) {
			int rid= qcrecordLeagy.getId();
			qcRecordItemService.deleteQcRecordItemByRecord(rid);
			qcRecordService.deleteQcRecord(rid);
			
		}
		QcRecord qcRecord=new QcRecord();
		qcRecord.setProductId(sn);
		qcRecord.setResult(gyRet.getTestResult());
		qcRecord.setBeginTime(gyRet.getBeginTime());
		qcRecord.setEndTime(gyRet.getEndTime());
		qcRecord.setStationCode(gyRet.getStationCode());
		qcRecordService.addQcRecord(qcRecord);
		
        RecordDetail[] list=gyRet.getRecordDetails();
		for(int i=0;i<list.length;i++) {
			if(!inNeedSaveRecordIds(list[i].getRecordId()))continue;
			QcRecordItem item =new QcRecordItem();
			System.out.println(list[i].getRecordId() +","+ list[i].getRecordName() + ","+ list[i].getRecordValue());
			item.setQcRecordId(qcRecord.getId());
			item.setRecordId(list[i].getRecordId() );
			item.setRecordValue( list[i].getRecordValue());
			item.setRecordName(list[i].getRecordName());
		    qcRecordItemService.addQcRecordItem(item);
		}

		Result result = new Result(Result.Success);
		result.setMessage(getLocalErrorMessage(Result.Success));
		result.setSimpleObject(getQcResultFromDB(sn));
		
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}
	
	
	
	public GYRet getQcResultFromDB(String sn) {
		logger.debug("start confirm install *****");
		
		
      
		GYRet gyRet=new GYRet();
		gyRet.setResult(0);
		
		
		/** wait test result **/
		QcRecord qcrecordLeagy= qcRecordService.getBySNAndStationCode(sn, GYStationNaiya);
		
		ArrayList<RecordDetail> arr=new ArrayList<RecordDetail>();
		
		if(qcrecordLeagy!=null) {
			gyRet.setBeginTime(qcrecordLeagy.getBeginTime());
		    gyRet.setEndTime(qcrecordLeagy.getEndTime());
			int rid= qcrecordLeagy.getId();
			List<QcRecordItem> list1=qcRecordItemService.getItemByQcRecordId(rid);
			for(int i=0;i<list1.size();i++) {
				RecordDetail item=new RecordDetail();
				item.setRecordId(list1.get(i).getRecordId());
				item.setRecordName(list1.get(i).getRecordName());
				item.setRecordValue(list1.get(i).getRecordValue());
				arr.add(item);
			}
			
		}
		
		QcRecord qcrecordLeagy2= qcRecordService.getBySNAndStationCode(sn, GYStationGongneng);
		
		if(qcrecordLeagy2!=null) {
			
			int rid= qcrecordLeagy2.getId();
			List<QcRecordItem> list2=qcRecordItemService.getItemByQcRecordId(rid);
			for(int i=0;i<list2.size();i++) {
				RecordDetail item=new RecordDetail();
				item.setRecordId(list2.get(i).getRecordId());
				item.setRecordName(list2.get(i).getRecordName());
				item.setRecordValue(list2.get(i).getRecordValue());
				arr.add(item);
			}
		}
		RecordDetail[] rslist = new RecordDetail[arr.size()];
		
		for(int i=0;i<arr.size();i++) {
			
			rslist[i]=arr.get(i);
		}
		
		
		gyRet.setRecordDetails(rslist);
		

		return gyRet;

	}
	
	
	
	
	@RequestMapping(value = "/getQcResultFromDeviceMock.ef")
	@ResponseBody
	public String getQcResultFromDeviceMock(HttpServletRequest request) {
		logger.debug("start confirm install *****");
		String sn = request.getParameter("sn");
		

		Result result = new Result(Result.Success);
		result.setMessage(getLocalErrorMessage(Result.Success));
		result.setSimpleObject(getQcResultFromDB(sn));
		
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}
	
	
   /**
    *  050_001_00 相间耐压 ，051_001_00 对地耐压 ，052_001_00断口耐压，002_001_00 回路电阻测试情况
    *  002_002_01 回路电阻A相，002_003_01 回路电阻B相，002_004_01 回路电阻C相
    * 
    * @param recordId
    * @return
    */
	private boolean inNeedSaveRecordIds(String recordId) {
		String recordIds[]= {
				"050_002_01","051_002_01","052_002_01",
				"050_001_00","051_001_00","052_001_00","002_001_00","002_002_01","002_003_01","002_004_01"
		};
		for(String item:recordIds) {
			if(item.equalsIgnoreCase(recordId))return true;
		}
		return false;
	}

	/******
	 * insert into workstation_platform (code,mac_addr) select code, mac_addr from
	 * productline_workstation
	 ***/
	@Autowired
	ProductSeqflowServiceImpl productSeqflowService;

	private String getRouteDesc(ProductPlanSwitchgear item) {
		List<ProductSeqflow> list = productSeqflowService.getBySN(item.getCode());
		if (list.size() == 0) {
			System.out.println("ready to get seq from sroute" + item.getSerialType());
			list = getSeqFlowFrom(item);
		}
		StringBuffer bf = new StringBuffer("上线");
		for (ProductSeqflow ps : list) {
			bf.append(">" + ps.getNameCn());
		}
		return bf.toString();
	}

	// @Autowired SrouteServiceImpl srouteService;
	private List<ProductSeqflow> getSeqFlowFrom(ProductPlanSwitchgear item) {
		ArrayList<ProductSeqflow> list = new ArrayList<ProductSeqflow>();
		Sroute route = srouteService.getBySerialTypeId(item.getSerialType());
		if (route == null)
			return list;
		Class routeClass = route.getClass();
		Calendar cal = Calendar.getInstance();
		String methodpre = "getWkip";
		String methodName = "";
		try {
			/*** from start location ***/
			for (int i = 2; i <= 20; i++) {
				methodName = methodpre + i;
				Method method = routeClass.getMethod(methodName, null);
				Integer retObj = (Integer) method.invoke(route, null);
				int seqMacAddr = retObj.intValue();
				if (seqMacAddr <= 0)
					continue;
				ProductlineSequence seq = productlineSequenceService.getByMacAddr(seqMacAddr);
				if (seq == null)
					continue;
				ProductSeqflow ps = new ProductSeqflow();
				ps.setCode(item.getCode());
				ps.setProductId(item.getId());
				ps.setSeqMacAddr(seqMacAddr);
				ps.setSeqCode(seq.getCode());
				ps.setNameCn(seq.getNameCn());
				// ps.setFlowIndex(i);
				ps.setFlowIndex(i * 100);
				ps.setPlanEnterTime(cal.getTime());
				if (i == 2) {
					ps.setExitTime(cal.getTime());
					ps.setOperatorId(0);
					ps.setOperatorName("");
					ps.setEnterTime(cal.getTime());
					ps.setWkMacAddr(0);
					ps.setWkNamecn("");
				}
				cal.add(Calendar.MINUTE, 30);
				ps.setPlanExitTime(cal.getTime());
				cal.add(Calendar.MINUTE, 2);

				ps.setCreateBy("");
				ps.setUpdateBy("");
				list.add(ps);
				// productSeqflowService.addProductSeqflow(ps);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@RequestMapping(value = "/getCurrentData_NEW.ef")
	@ResponseBody
	public String getCurrentData(HttpServletRequest request) {
		int wkMacaddr = Integer.valueOf(request.getParameter("wkmacAddr")).intValue();
		ProductlineWorkstation wk = productlineWorkstationService.getbyMacAddr(wkMacaddr);

		if (wk.getSn().equalsIgnoreCase("")) {
			Result result = new Result(Result.NoDataFound);
			result.setMessage(Result.NoDataFound);
			result.setMessage(getLocalErrorMessage(Result.NoDataFound));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		ProductPlanSwitchgear item = productPlanSwitchService.findByCode(wk.getSn());
		System.out.println("getCurrentData sn=" + wk.getSn());
		Result result = new Result(Result.Success);
		if (item == null) {
			result.setMessage(Result.NoDataFound);
			result.setMessage(getLocalErrorMessage(Result.NoDataFound));
		} else {

			List<BasDictData> switchTypeList = basDictDataService.getDataListByTypeCode("SWITCH_TYPE",
					"" + item.getSerialType());
			/*
			 * for(BasDictData data:switchTypeList) {
			 * if(data.getValue().equalsIgnoreCase(""+item.getSerialType())) {
			 * item.setSerialTypeName(data.getNameCn()); } }
			 */
			if (switchTypeList.size() > 0) {
				BasDictData data = switchTypeList.get(0);
				item.setSerialTypeName(data.getNameCn());
			}
			item.setRouteDesc(getRouteDesc(item));
			String serialCode = item.getCode();
			result.setRetObject(item);
			result.setMessage(getLocalErrorMessage(Result.Success));
		}

		return com.alibaba.fastjson.JSON.toJSONString(result);

	}

	/*** 确认元件安装完成 **/
	@RequestMapping(value = "/confirmFirstInstall_NEW.ef")
	@ResponseBody
	public String confirmFirstInstallation(ProductPlanSwitchgear item, HttpServletRequest request) {
		logger.debug("start confirm install *****");
		String serialCode = item.getCode();

		int wkMacaddr = Integer.valueOf(request.getParameter("wkmacAddr")).intValue();

		User user = (User) (request.getSession().getAttribute("user"));
		ProductPlanSwitchgear onlineProduct = productPlanSwitchService.findByCode(item.getCode());

		if (onlineProduct == null) {
			Result result = new Result("OnlineProduct.NoDistribute");
			result.setMessage(getLocalErrorMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		} else {
			// Sroute sroute=
			// srouteService.getBySerialTypeId(onlineProduct.getSerialType());
			int retCode = insertIntoRgvTask(onlineProduct.getId(), wkMacaddr, onlineProduct, user);
			if (retCode != 0) {
				if (retCode == -1) {
					Result result = new Result("RFID.Move.NoFreeTarget");
					result.setMessage(getLocalErrorMessage("RFID.Move.NoFreeTarget"));
					return com.alibaba.fastjson.JSON.toJSONString(result);
				}
				if (retCode == -2) {
					Result result = new Result("RFID.Move.TaskExist");
					result.setMessage(getLocalErrorMessage("RFID.Move.TaskExist"));
					return com.alibaba.fastjson.JSON.toJSONString(result);
				}
			}
			updateProductFlow(user, wkMacaddr, onlineProduct.getCode());
			String bars[] = request.getParameterValues("scanbar");
			updateProductBomList(serialCode, bars, wkMacaddr);
		}

		Result result = new Result(Result.Success);
		result.setMessage(getLocalErrorMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}

	@Autowired
	ProductBomServiceImpl productBomService;

	private void updateProductBomList(String productSn, String[] bars, int pickMacaddr) {
		if (bars == null)
			return;
		for (String bar : bars) {
			ProductBom bom = productBomService.getBySnAndBar(productSn, bar);
			if (bom != null) {
				bom.setSerialSns(bar);
				bom.setPickMacaddr(pickMacaddr);
				bom.setUpdateDatetime(new Date());
				productBomService.updateProductBom(bom);
			}
		}

	}

	private void updateProductFlow(User user, int wkMacaddr, String sn) {
		productSeqflowService.updateOperator(user.getUserId(), user.getUserNameCN(), wkMacaddr, sn);

	}

	@Autowired
	ProductlineSequenceServiceImpl productlineSequenceService;
	@Autowired
	SrouteServiceImpl srouteService;
	@Autowired
	MovetaskServiceImpl movetaskService;
	@Autowired
	RgvStatusServiceImpl rgvStatusService;

	private int insertIntoRgvTask(int switchgearId, int wkMacaddr, ProductPlanSwitchgear item, User user) {

		Movetask movetaskOngoingOrNew = movetaskService.findSourcelastest(wkMacaddr);
		if (movetaskOngoingOrNew != null) {
			return -2;
		}
		Movetask movetask = new Movetask();
		movetask.setWbs(item.getWbs());
		movetask.setSn(item.getCode());
		movetask.setSwitchNo(item.getSwitchNo());
		movetask.setFromCell(wkMacaddr);
		movetask.setCreateBy("confirm_st" + wkMacaddr);
		ProductlineWorkstation currentwk = productlineWorkstationService.getbyMacAddr(wkMacaddr);
		currentwk.setWbs(item.getWbs());
		currentwk.setSn(item.getCode());
		currentwk.setEnterDatetime(new Date());
		productlineWorkstationService.updateProductlineWorkstation(currentwk);
		// System.out.println("currentwk:"+currentwk.getProductlineseqCode() +",curent
		// seq mac="+ currentSeq.getMacAddr());
		/*** get next sequence in sroute **/
		// int nextSeq= srouteService.getNextSequence(sroute,currentwk,currentSeq);
		// System.out.println("nextseq:"+nextSeq);
		/*** get next sequence in productflow **/

		int nextSeq = productSeqflowService.getNextSequence(item.getId());
		if (nextSeq <= 0)
			return -1;
		List<ProductlineWorkstation> wklist = productlineWorkstationService.getBySequenceMacAddr(nextSeq);
		// System.out.println("towklist ="+wklist.size()+","+wklist.get(0).getId());
		RgvStatus rgvStatus = rgvStatusService.getById(1);
		RgvStatusDemo demo = RgvDemoUtil.getStatusDemo(rgvStatus);
		// int toCell= rgvStatusService.getSuitable(wklist.get(0).getMacAddr());
		int toCell = rgvStatusService.getSuitable(wklist);
		movetask.setToCell(toCell);
		// movetask.setToCell(wklist.get(0).getMacAddr());

		/*** need choose a workstation or to buffer ***/
		if (toCell > 0) {
			ProductlineWorkstation toWorkstation = productlineWorkstationService.getbyMacAddr(toCell);
			if (toWorkstation.getProductlineseqCode().equalsIgnoreCase("BUFFER")) {
				System.out.println("insert move task BUFFER=" + toCell);
				ProductSeqflow currentFlowPoint = productSeqflowService.getCurrentPoint(item.getId(), currentwk);
				if (currentFlowPoint != null) {
					System.out.println("insert move task BUFFER=" + currentFlowPoint.getFlowIndex());
					insertProductFlowedAfter(item, user, toCell, currentFlowPoint.getFlowIndex() + 1);
				}
			}
			movetaskService.addMovetask(movetask);
			return 0;
		} else {
			return -1;
		}

	}

	private void insertProductFlowedAfter(ProductPlanSwitchgear item, User user, int wkmacAddr, int flowIndex) {

		Calendar cal = Calendar.getInstance();

		ProductlineWorkstation dest = productlineWorkstationService.getbyMacAddr(wkmacAddr);
		String seqCode = dest.getProductlineseqCode();
		ProductlineSequence destSeq = productlineSequenceService.findByCode(seqCode);
		if (destSeq == null)
			return;

		ProductSeqflow ps = new ProductSeqflow();
		ps.setCode(item.getCode());
		ps.setProductId(item.getId());
		ps.setSeqMacAddr(destSeq.getMacAddr());
		ps.setSeqCode(destSeq.getCode());
		ps.setNameCn(destSeq.getNameCn());
		ps.setFlowIndex(flowIndex);
		ps.setPlanEnterTime(cal.getTime());

		cal.add(Calendar.MINUTE, 30);
		ps.setPlanExitTime(cal.getTime());
		cal.add(Calendar.MINUTE, 2);
		ps.setCreateBy(user.getUserCode());
		ps.setUpdateBy(user.getUserCode());
		productSeqflowService.addProductSeqflow(ps);
	}

}
