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
import com.proiot.qc.domain.Naiya;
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
public class NaiyaController extends BaseController {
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

	@RequestMapping(value = "/naiyaInput.ef")
	@ResponseBody
	public ModelAndView startInputPage(HttpServletRequest request) {
		ModelAndView mv = new ModelAndView("qc/naiya");
		Naiya item=new Naiya();
		mv.addObject("item",item);
		
		
	
		return mv;

	}
	
	
	
	@Autowired
	QcRecordServiceImpl qcRecordService;
	@Autowired
	QcRecordItemServiceImpl qcRecordItemService;
	
	@RequestMapping(value = "/confirmNaiya.ef")
	@ResponseBody
	public String confirmNaiya(HttpServletRequest request) {
		logger.debug("start confirm Naiya *****");
		 User user= (User)(request.getSession().getAttribute("user"));
    	 
		String sn = request.getParameter("code");
		String jufanga = request.getParameter("jufanga");
		String jufangb = request.getParameter("jufangb");
		String jufangc = request.getParameter("jufangc");
		String naiyaresult = request.getParameter("naiyaresult");
        QcRecord record=new QcRecord();
        record.setProductId(sn);
        record.setBeginTime(new Date());
        record.setEndTime(new Date());
        record.setStationCode("90");
        record.setCreateBy("manual");
        record.setUpdateBy("manual");
        record.setCreateDatetime(new Date());
        record.setUpdateDatetime(new Date());
        record.setTestor(user.getUserCode());
        record.setResult(1);/**1-passed ,2-failed **/
        qcRecordService.addQcRecord(record);
        if(record.getId()>0) {
        	    QcRecordItem itema=new QcRecordItem();
        	    itema.setQcRecordId(record.getId());
        	    itema.setRecordId("jufang_a");
        	    itema.setRecordName("V1:CC/Aa");
        	    itema.setRecordValue(jufanga);
        	    
        	    QcRecordItem itemb=new QcRecordItem();
        	    itemb.setQcRecordId(record.getId());
        	    itemb.setRecordId("jufang_b");
        	    itemb.setRecordName("V1:CC/Bb");
        	    itemb.setRecordValue(jufangb);
        	    
        	    QcRecordItem itemc=new QcRecordItem();
        	    itemc.setQcRecordId(record.getId());
        	    itemc.setRecordId("jufang_c");
        	    itemc.setRecordName("V1:CC/Cc");
        	    itemc.setRecordValue(jufangc);
        	    
        	    QcRecordItem item=new QcRecordItem();
        	    item.setQcRecordId(record.getId());
        	    item.setRecordId("naiya");
        	    item.setRecordName("耐压试验汇总");
        	    item.setRecordValue(naiyaresult);
        	    
        	    qcRecordItemService.addQcRecordItem(itema);
        	    qcRecordItemService.addQcRecordItem(itemb);
        	    qcRecordItemService.addQcRecordItem(itemc);
        	    qcRecordItemService.addQcRecordItem(item);
        	    
        	    
        	    
        }
			
			Result result = new Result(Result.Success);
			result.setMessage(getLocalErrorMessage(Result.Success));
			return com.alibaba.fastjson.JSON.toJSONString(result);
			
		
		

	}


	

}
