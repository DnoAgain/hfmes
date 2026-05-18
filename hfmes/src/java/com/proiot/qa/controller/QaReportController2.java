package com.proiot.qa.controller;

import java.io.File;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.ResourceBundle;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jsoup.helper.StringUtil;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.core.util.StatusPrinter;


import com.itextpdf.text.BaseColor;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Rectangle;
import com.proiot.bas.domain.BasDictType;
import com.proiot.bas.service.impl.BasDictTypeServiceImpl;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.product.domain.ProductParameters;
import com.proiot.product.domain.ProductPlan;
import com.proiot.product.domain.ProductPlanBreaker;
import com.proiot.product.domain.ProductPlanDetailOutput;
import com.proiot.product.service.ProductPlanDetailOutputService;
import com.proiot.product.service.impl.ProductParametersServiceImpl;
import com.proiot.product.service.impl.ProductPlanBreakerServiceImpl;
import com.proiot.product.service.impl.ProductPlanDetailOutputServiceImpl;
import com.proiot.product.service.impl.ProductPlanServiceImpl;
import com.proiot.qa.domain.QaReportData;
import com.proiot.qa.domain.HeJianData;
import com.proiot.qa.domain.JixieCheck;
import com.proiot.qa.domain.NaiyaData;
import com.proiot.qa.domain.QaCategory;
import com.proiot.qa.domain.QaRecordItem;
import com.proiot.qa.domain.QaResultItem;
import com.proiot.qa.domain.QaTemplateCategory;
import com.proiot.qa.domain.QaTemplateItem;
import com.proiot.qa.domain.QcJixieTestData;
import com.proiot.qa.domain.SangongweiCheck;
import com.proiot.qa.domain.YidunMap;
import com.proiot.qa.service.impl.QaCategoryServiceImpl;
import com.proiot.qa.service.impl.QaRecordItemServiceImpl;
import com.proiot.qa.service.impl.QaTemplateCategoryServiceImpl;
import com.proiot.qa.service.impl.QaTemplateItemServiceImpl;
import com.proiot.qa.service.impl.YidunMapServiceImpl;
import com.proiot.qa.view.DQC38ExcelView;
import com.proiot.qa.view.DQCExcelView;
import com.proiot.qa.view.DQN12ExcelView;
import com.proiot.qa.view.DQS12ExcelView;
import com.proiot.qa.view.DQS24ExcelView;
import com.proiot.qa.view.DQS40ExcelView;
import com.proiot.qa.view2023.DQC402ExcelView;
import com.proiot.qa.view2023.DQN122ExcelView;
import com.proiot.qa.view2023.DQSExcelView;
import com.proiot.qc.domain.QCReportData;
import com.proiot.qc.domain.QcRecord;
import com.proiot.qc.domain.QcRecordItem;
import com.proiot.qc.service.impl.QcRecordItemServiceImpl;
import com.proiot.qc.service.impl.QcRecordServiceImpl;
import com.proiot.qc.view.ProductTestHeadListExcelView;

import com.proiot.security.domain.User;
import com.proiot.security.service.impl.SysUserRoleServiceImpl;
import com.proiot.security.service.impl.UserServiceImpl;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.switchgear.service.impl.ProductPlanSwitchgearServiceImpl;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/qc2")
public class QaReportController2 extends BaseController {

	@Autowired
	ProductPlanSwitchgearServiceImpl productPlanSwitchgearService;
	@Autowired
	BasDictTypeServiceImpl basDictTypeService;
	
	@Autowired
	public  SysUserRoleServiceImpl sysUserRoleService;
	

	@RequestMapping(value = "/exportQaReportForPrint2.ef")
	public ModelAndView exportQaReportForPrint(HttpServletRequest request) {
		String productCode = request.getParameter("productCodeToPrint");
		System.out.println("export report product code=" + productCode );
		User user = (User) request.getSession().getAttribute("user");
		//String qcCode = user.getQcCode();
		//查询code 查找出来就是完整的对象
		ProductPlanSwitchgear item = productPlanSwitchgearService.findByCode(productCode);
		
		//将对象和模板（对应模板名称）一起传入
		if(item.getProductCode().equalsIgnoreCase("24")) {
			
			return getDQSReport(item,"DQS-12N.xlsx");
		}
		
		if(item.getProductCode().equalsIgnoreCase("25")) {
			//return getDQSReport(item,"DQS-24.xlsx");
			return getDQSReport(item,"DQS-12N.xlsx");
		}
		if(item.getProductCode().equalsIgnoreCase("26")) {
			//return getDQSReport(item,"DQS-40.xlsx");
			return getDQSReport(item,"DQS-12N.xlsx");
		}
		if(item.getProductCode().equalsIgnoreCase("27")
				|| item.getProductCode().equalsIgnoreCase("28")
				|| item.getProductCode().equalsIgnoreCase("29")
				) {
			return getDQCReport(item,"DQCN.xlsx",item.getProductCode());
		}
		if(item.getProductCode().equalsIgnoreCase("30")) {
			return getDQC38Report(item,"DQC-38.xlsx");
		}
		
		if(item.getProductCode().equalsIgnoreCase("41")) {
			System.out.println("item  product code will do="+item.getProductCode());
			return getDQSReport(item,"DQS-12N.xlsx");
		}
		if(item.getProductCode().equalsIgnoreCase("42")) {
			return getDQSReport(item,"DQS-12N.xlsx");
		}
		
		
		
		if(item.getProductCode().equalsIgnoreCase("44")) {
			return getDQNReport(item,"DQN-12.xlsx");
		}
		//没有 返回空对象
		ModelAndView mv = new ModelAndView("qc/qcReportList");
	    return mv;
	}

	
	
	
	private ModelAndView getDQSReport(ProductPlanSwitchgear item, String qaTemplateFile) {
		ModelAndView md = new ModelAndView();
		QaReportData data=new QaReportData(item);
		Hashtable<String, QaResultItem> rHashtable = getQaChecklist(item.getProductCode(),item.getCode());
		data.setChecklist(rHashtable);
		System.out.println("getDQSReportcode:"+item.getCode());
		System.out.println("getHuiLuTestData:"+getHuiLuTestData(item.getCode()));
		data.setBreakerList(getBreakers(item.getCode()));
		data.setJixieCheck(getJixieCheck(item.getCode()));
		data.setJixieList(getJixieTestData(item.getCode()));
		data.setMoheList(getMoheTestData(item.getCode()));
		data.setHuiluList(getHuiLuTestData(item.getCode()));
		data.setJufangList(getJufangTestData(item.getCode()));
		
		data.setHejian(getHejianData(item.getCode()));
		//data.setNaiyadata(getNaiya(item));
		//地址
		String fpath = basDictTypeService.findByCode("QC_TEMPLATE_NEW_FOLDER").getSingleValue();
		if(System.getProperty("os.name").toUpperCase().indexOf("MAC")>=0)
			fpath = basDictTypeService.findByCode("QC_TEMPLATE_NEW_FOLDER_MAC").getSingleValue();
		fpath=fpath+"/"+qaTemplateFile;
		md.addObject("tempplatepath", fpath);
		md.addObject("qcData",data);
		System.out.println("(item.getProductCode()="+item.getProductCode()+",qaTemplateFile="+qaTemplateFile);
		md.addObject("combineType",item.getCombineType());
		if(item.getProductCode().equalsIgnoreCase("24"))		
			md.setView(new  DQSExcelView());
		if(item.getProductCode().equalsIgnoreCase("25"))		
			md.setView(new  DQSExcelView());
		if(item.getProductCode().equalsIgnoreCase("26")) {
			md.setView(new  DQSExcelView());
		}
		
		if(item.getProductCode().equalsIgnoreCase("41"))
			md.setView(new  DQSExcelView());
		if(item.getProductCode().equalsIgnoreCase("42"))
			md.setView(new  DQSExcelView());
		
		return md;
		
	}
	private ModelAndView getDQNReport(ProductPlanSwitchgear item, String qaTemplateFile) {
		ModelAndView md = new ModelAndView();
		QaReportData data=new QaReportData(item);
		data.setChecklist(getQaChecklist(item.getProductCode(),item.getCode()));
		data.setBreakerList(getBreakers(item.getCode()));
		data.setJixieCheck(getJixieCheck(item.getCode()));
		data.setJixieList(getJixieTestData(item.getCode()));
		data.setHejian(getHejianData(item.getCode()));
		data.setNaiyadata(getNaiya(item));
		String fpath = basDictTypeService.findByCode("QC_TEMPLATE_NEW_FOLDER").getSingleValue();
		if(System.getProperty("os.name").toUpperCase().indexOf("MAC")>=0)
			fpath = basDictTypeService.findByCode("QC_TEMPLATE_NEW_FOLDER_MAC").getSingleValue();
		
		fpath=fpath+"/"+qaTemplateFile;
		md.addObject("tempplatepath", fpath);
		md.addObject("qcData",data);
		md.addObject("combineType",item.getCombineType());
		md.setView(new  DQN122ExcelView());
		
		return md;
		
	}
	private JixieCheck getJixieCheck(String code) {
		QcRecord qcRecord= qcRecordService.getJixieCheck(code);
		if(qcRecord==null) {
			JixieCheck checkitem= new JixieCheck();
			return checkitem;
		}
		JixieCheck hdata= new JixieCheck();
		hdata.setCode(code);
		hdata.setChecker(getUserNameCN(qcRecord.getTestor()));
		
		//QCNYAPPROVER
		//hdata.setApprover(getUserNameCN("31433"));
		hdata.setApprover(getApproverByRole("QCJXAPPROVER"));
		hdata.setChecktime(this.converDate(qcRecord.getEndTime()));
		System.err.println("jixieapprover="+hdata.getApprover());
		System.err.println("jixiechecktime="+hdata.getChecktime());
		return hdata;
	}
	@Autowired
	BasDictTypeServiceImpl basDataTypeService;
	private String getApproverByRole(String roleCode) {
		System.out.println("get approver="+roleCode);
	    BasDictType basType=basDataTypeService.findByCode(roleCode);
	    if(basType==null)return "";
	    System.out.println("get approver name="+basType.getSingleValue());
		return basType.getSingleValue();
	}
	@Autowired
	QcRecordServiceImpl qcRecordService;
	private HeJianData getHejianData(String code) {
		QcRecord qcRecord= qcRecordService.getHejian(code);
		if(qcRecord==null) {
			HeJianData hdata=new HeJianData();
			return hdata;
		}
		HeJianData hdata= new HeJianData();
		hdata.setCode(code);
		hdata.setChecker(getUserNameCN(qcRecord.getTestor()));
		//hdata.setApprover(getUserNameCN("17149"));
		hdata.setApprover(getApproverByRole("QCHJAPPROVER"));
		hdata.setChecktime(this.converDate(qcRecord.getBeginTime()));
		QcRecordItem qcitem=qcRecordItemService.getItemByQcRecordAndCode(qcRecord.getId(), "HJ01");
		if(qcitem!=null) {
			hdata.setRecordv(qcitem.getRecordValue());
		}
		
		return hdata;
	}
	
	
	private NaiyaData getNaiya(ProductPlanSwitchgear item) {
		QcRecord qcRecord= qcRecordService.getNaiya(item.getCode());
		if(qcRecord==null)return null;
		NaiyaData hdata= new NaiyaData();
		hdata.setCode(item.getCode());
		hdata.setChecker(getUserNameCN(qcRecord.getTestor()));
		//hdata.setApprover(getUserNameCN("17149"));
		hdata.setApprover(this.getApproverByRole("QCNYAPPROVER"));
		hdata.setChecktime(this.converDate(qcRecord.getBeginTime()));
		List<QcRecordItem> list=qcRecordItemService.getItemByQcRecordId(qcRecord.getId());
		for(QcRecordItem qcitem:list) {
			if(qcitem.getRecordId().equalsIgnoreCase("jufang_a"))hdata.setJufangA(calJufang(qcitem.getRecordValue()));
			if(qcitem.getRecordId().equalsIgnoreCase("jufang_b"))hdata.setJufangB(calJufang(qcitem.getRecordValue()));
			if(qcitem.getRecordId().equalsIgnoreCase("jufang_c"))hdata.setJufangC(calJufang(qcitem.getRecordValue()));
			if(qcitem.getRecordId().equalsIgnoreCase("naiya")) {
				hdata.setNaiya1A(calNaiyaStandard(qcitem.getRecordValue()));
				hdata.setNaiya2A(calNaiyaStandard(qcitem.getRecordValue()));
				hdata.setNaiya3A(calNaiyaStandard(qcitem.getRecordValue()));
				hdata.setNaiya4A(calNaiyaStandard(qcitem.getRecordValue()));
				hdata.setNaiya1B(calNaiyaStandard(qcitem.getRecordValue()));
				hdata.setNaiya2B(calNaiyaStandard(qcitem.getRecordValue()));
				hdata.setNaiya3B(calNaiyaStandard(qcitem.getRecordValue()));
				hdata.setNaiya4B(calNaiyaStandard(qcitem.getRecordValue()));
				hdata.setNaiya1C(calNaiyaStandard(qcitem.getRecordValue()));
				hdata.setNaiya2C(calNaiyaStandard(qcitem.getRecordValue()));
				hdata.setNaiya3C(calNaiyaStandard(qcitem.getRecordValue()));
				hdata.setNaiya4C(calNaiyaStandard(qcitem.getRecordValue()));
			}
		}
		
		
		return hdata;
	}
	
	private String calJufang(String s) {
		if(StringUtil.isBlank(s))return "-";
		String s1="";
		String s2="";
		int i=s.indexOf("/");
		if(i<=0)return "-";
		
		s1=s.substring(0,i);
		s1=s1.toUpperCase();
		s2=s.substring(i+1);
		
		float v=Float.valueOf(s1.replace("KV", ""));
		if(v<15) s1="13.2kV";
		if(v>15 && v<30) s1="26.4kV";
		if(v>30 && v<41) s1="39.6kV";
		if(v>43)s1="44.5kV";
		/**DQC :41.8kV";*/
		return s2+"/"+s1;
	}




	String calNaiyaStandard(String s){
	    String temp="";
	    if(StringUtils.isBlank(s)) temp="-";
	    float v = Float.parseFloat(s.replace("kV", "").trim());
	    //float v= Float.valueOf(s);
	    if(v<35) temp="28";
	    if(v>35 && v<45) temp="42";
	    if(v>45 && v<55) temp="50";
	    if(v>55 && v<65) temp="60";
	    if(v>65 && v<75) temp="70";
	    if(v>75 && v<85) temp="80";
	    if(v>85) temp="95";
	    return temp ;
	    
}
	
	private String getUserNameCN(String userCode) {
		User user= userService.findUserByUserCode(userCode);
		if(user==null)return  "";
		return user.getUserNameCN();
	}


	
	@Autowired
	UserServiceImpl userService;
	@Autowired
	ProductPlanBreakerServiceImpl productPlanBreakerService;
	private List<ProductPlanBreaker> getBreakers(String code) {
		List<ProductPlanBreaker> list=productPlanBreakerService.findAllData(code, null, null, "code", "ASC");
		System.out.println("getBreaker ="+ code + ","+list.size());
		for(ProductPlanBreaker item :list) {
			System.out.println("service getBreakers breaker sn="+item.getCode());
			 item.setCheckTime(converDate(item.getCompleteDate()));
			 item.setChecker(getUserNameCN(item.getUpdateBy()));
			 System.out.println("Breaker Check Time: " + item.getCheckTime());
		     System.out.println("Breaker Checker: " + item.getChecker());
		}
		
		return list;
	}
	
	
	@Autowired
	QcRecordItemServiceImpl qcRecordItemService;
	private Hashtable<String,String> getJixieTestData(String code) {
		
		ArrayList<QcRecordItem> retList=new ArrayList<QcRecordItem>();
		
		//String units=" 0=1 ";
		
		//units=units + "  or  record_id like 'A%'  or   record_id like 'B%'  or   record_id like 'C%'  or   record_id like 'D%' ";
		List<QcRecordItem> list=qcRecordItemService.getJixieData(code,null);
		Hashtable<String,String> htable=new Hashtable<String,String>();
		for(QcRecordItem qcitem:list) {
//			htable.put(qcitem.getRecordId(), qcitem.getRecordValue());
			if (qcitem != null) {
		        String recordId = qcitem.getRecordId();
		        String recordValue = qcitem.getRecordValue();

		        // 在添加到 hashtable 之前，检查 recordId 和 recordValue 是否为 null
		        if (recordId != null && recordValue != null) {
		            htable.put(recordId, recordValue);
		        }
		    }
		}
		
        System.out.println("dqs jixie test list table size ="+htable.size());
        htable.forEach((key, value) -> {
        	  System.out.println(key + ": " + value);
        });
		return htable;
	}
	
	private Hashtable<String,String> getMoheTestData(String code) {
		
		ArrayList<QcRecordItem> retList=new ArrayList<QcRecordItem>();
		
		//String units=" 0=1 ";
		
		//units=units + "  or  record_id like 'A%'  or   record_id like 'B%'  or   record_id like 'C%'  or   record_id like 'D%' ";
		List<QcRecordItem> list=qcRecordItemService.getMoheData(code,null);
		Hashtable<String,String> htable=new Hashtable<String,String>();
		for(QcRecordItem qcitem:list) {
//			htable.put(qcitem.getRecordId(), qcitem.getRecordValue());
			if (qcitem != null) {
		        String recordId = qcitem.getRecordId();
		        String recordValue = qcitem.getRecordValue();

		        // 在添加到 hashtable 之前，检查 recordId 和 recordValue 是否为 null
		        if (recordId != null && recordValue != null) {
		            htable.put(recordId, recordValue);
		        }
		    }
		}
		
        System.out.println("dqs jixie test list table size ="+htable.size());
        htable.forEach((key, value) -> {
        	  System.out.println(key + ": " + value);
        });
		return htable;
	}
	
	
	private Hashtable<String,String> getHuiLuTestData(String code) {
		
		ArrayList<QcRecordItem> retList=new ArrayList<QcRecordItem>();
		
		//String units=" 0=1 ";
		
		//units=units + "  or  record_id like 'A%'  or   record_id like 'B%'  or   record_id like 'C%'  or   record_id like 'D%' ";
		List<QcRecordItem> list=qcRecordItemService.gethuiluR(code,null);
		Hashtable<String,String> htable=new Hashtable<String,String>();
		for(QcRecordItem qcitem:list) {
//			htable.put(qcitem.getRecordId(), qcitem.getRecordValue());
			if (qcitem != null) {
		        String recordId = qcitem.getRecordId();
		        String recordValue = qcitem.getRecordValue();

		        // 在添加到 hashtable 之前，检查 recordId 和 recordValue 是否为 null
		        if (recordId != null && recordValue != null) {
		            htable.put(recordId, recordValue);
		        }
		    }
		}
		
        System.out.println("dqs huilu test list table size ="+htable.size());
        htable.forEach((key, value) -> {
        	  System.out.println(key + ": " + value);
        });
		return htable;
	}
	
	

	
	private Hashtable<String,String> getJufangTestData(String code) {
		
		ArrayList<QcRecordItem> retList=new ArrayList<QcRecordItem>();
		
		//String units=" 0=1 ";
		
		//units=units + "  or  record_id like 'A%'  or   record_id like 'B%'  or   record_id like 'C%'  or   record_id like 'D%' ";
		List<QcRecordItem> list=qcRecordItemService.getJufang(code,null);
		Hashtable<String,String> htable=new Hashtable<String,String>();
		for(QcRecordItem qcitem:list) {
//			htable.put(qcitem.getRecordId(), qcitem.getRecordValue());
			if (qcitem != null) {
		        String recordId = qcitem.getRecordId();
		        String recordValue = qcitem.getRecordValue();

		        // 在添加到 hashtable 之前，检查 recordId 和 recordValue 是否为 null
		        if (recordId != null && recordValue != null) {
		            htable.put(recordId, recordValue);
		        }
		    }
		}
		
        System.out.println("dqs Jufang test list table size ="+htable.size());
        htable.forEach((key, value) -> {
        	  System.out.println(key + ": " + value);
        });
		return htable;
	}
	
	@Autowired
	QaCategoryServiceImpl qaCategoryService;
	@Autowired
	QaRecordItemServiceImpl qaRecordItemService;
	private Hashtable<String, QaResultItem> getQaChecklist(String productCode,String code) {
		Hashtable<String, QaResultItem> htable=new Hashtable<String, QaResultItem>();
		List<QaRecordItem> list=qaRecordItemService.findAllData(code, null, null, "seq", "ASC");
		if(list.size()==0) {
			initFromtemplateSwitchgear(productCode,code);
			list=qaRecordItemService.findAllData(code, null, null, "seq", "ASC");
		}
		for(QaRecordItem item:list) {
			QaResultItem newitem=new QaResultItem();
			newitem.setSeqCode(item.getCode());
			if(item.getQcpassed()==1) {
				newitem.setResult("OK");
			}
			if(item.getQcpassed()==2) {
				newitem.setResult("NG");
			}
			newitem.setTextvalue(item.getTextvalue());
			newitem.setChecker(item.getChecker());
			newitem.setCheckdate(converDate(item.getCheckTime()));
			newitem.setApprover(item.getApprover());
			htable.put(item.getSeqCode(), newitem);
		}
		htable.forEach((key, value) -> {
			  System.out.println("自检节点:" + key);
			  
			  System.out.println("结果:" + value.getResult());
			  System.out.println("文本值:" + value.getTextvalue()); 
			  System.out.println("检查人:" + value.getChecker());
			  System.out.println("检查日期:" + value.getCheckdate());
			  System.out.println("审批人:" + value.getApprover());

			  System.out.println(); 
			});
		return htable;
	}


	
	
	@Autowired
	QaTemplateCategoryServiceImpl qaTemplateCategoryService;
	@Autowired
	QaTemplateItemServiceImpl qaTemplateItemService;
	
	private List<QaCategory> initFromtemplateSwitchgear(String productCode,String sn) {
		int ptype= Integer.valueOf(productCode);
		String templateCode="";
		switch(ptype) {
		  case 24:
			templateCode="DQS-12New";
			break;
		  case 25:
				templateCode="DQS-24New";
				break;
		  case 26:
				templateCode="DQS-40New";
				break;
		  case 27:
		  case 28:
		  case 29:
				templateCode="DQCNew";
				break;
		  case 30:
			  templateCode="DQC-38";
			  break;
		  case 41:
			  templateCode="DQS-12New";
			  break;
		  case 42:
			  templateCode="DQS-24New";
			  break;
		  case 44:
				templateCode="DQN-12";
				break;
		}
		List<QaTemplateCategory> clist= qaTemplateCategoryService.getListByTemplateCode(templateCode);
		System.out.println("QaTemplateCategory size:"+clist.size());
		ArrayList<QaCategory> rlist=new ArrayList<QaCategory>();
		for(QaTemplateCategory item:clist) {
			QaCategory newitem = new QaCategory();
			newitem.setCode(sn);
			newitem.setNameCn(item.getNameCn());
			newitem.setNameEn(item.getNameEn());
			newitem.setSeq(item.getSeq());
			newitem.setSeqCode(item.getSeqCode());
			newitem.setAutoinput(item.getAutoinput());
			
			qaCategoryService.addQaCategory(newitem);
			System.out.println("new category item="+newitem.getId());
			
			 
			List<QaTemplateItem> qlist= qaTemplateItemService.getListByCategory(item.getId());
			for(QaTemplateItem qitem:qlist) {
				QaRecordItem newqitem= new  QaRecordItem();
				newqitem.setCode(sn);
				newqitem.setQaCategoryId(newitem.getId());
				newqitem.setSeq(qitem.getSeq());
				newqitem.setSeqCode(qitem.getSeqCode());
				newqitem.setNameCn(qitem.getNameCn());
				newqitem.setNameEn(qitem.getNameEn());
				newqitem.setInputType(qitem.getInputType());
				qaRecordItemService.addQaRecordItem(newqitem);
				
			}
			rlist.add(newitem);
			
		}
		return  rlist;
	}





	private static String converDate(Date checkTime) {
		if(checkTime==null)return "";
		java.text.SimpleDateFormat df = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm");
		return df.format(checkTime);
		
	}


	private ModelAndView getDQCReport(ProductPlanSwitchgear item,String qaTemplateFile,String ProductCode) {
		ModelAndView md = new ModelAndView();
		QaReportData data=new QaReportData(item);
		data.setChecklist(getQaChecklist(item.getProductCode(),item.getCode()));
		/**DQC have uppper and down case **/
		String shortsn= item.getCode().substring(0,14);
		System.out.println("DQC shortsn="+shortsn);
		
		data.setBreakerList(getBreakers(shortsn));
		String breakersn=shortsn+"V01";
		data.setJixieCheck(getJixieCheck(breakersn));
		data.setJixieList(getJixieTestData(breakersn));
		
		data.setSangongweiCheck(getSangongweiCheck(item.getCode()));
		data.setHejian(getHejianData(item.getCode()));
		data.setNaiyadata(getNaiya(item));
		String fpath = basDictTypeService.findByCode("QC_TEMPLATE_NEW_FOLDER").getSingleValue();
		if(System.getProperty("os.name").toUpperCase().indexOf("MAC")>=0)
			fpath = basDictTypeService.findByCode("QC_TEMPLATE_NEW_FOLDER_MAC").getSingleValue();
		fpath=fpath+"/"+qaTemplateFile;
		md.addObject("tempplatepath", fpath);
		md.addObject("qcData",data);
		md.addObject("combineType",item.getCombineType());
		if(ProductCode.equalsIgnoreCase("27")){
			md.addObject("type","DQC-12");
			md.addObject("type2","DQV-X-12");
		}else if(ProductCode.equalsIgnoreCase("28")){
			md.addObject("type","DQC-24");
			md.addObject("type2","DQV-X-24");
		}else if(ProductCode.equalsIgnoreCase("29")){
			md.addObject("type","DQC-40.5");
			md.addObject("type2","DQV-X-40.5");
		}
		md.setView(new DQC402ExcelView());
		
		
		return md;
	}
	
	@Autowired
	YidunMapServiceImpl yidunMapService;
	@Autowired
	ProductPlanServiceImpl productPlanService;
	private ModelAndView getDQC38Report(ProductPlanSwitchgear item,String qaTemplateFile) {
		ModelAndView md = new ModelAndView();
		QaReportData data=new QaReportData(item);
		ProductPlan plan=productPlanService.findByCode(item.getWbs());
		if(plan!=null)data.setCustomerOrder(plan.getCustomerOrder());
		data.setSolution(item.getSolutionCode());
		data.setChecklist(getQaChecklist(item.getProductCode(),item.getCode()));
		YidunMap yidunMap=getYidunMap(item.getSolutionCode());
		data.setYidunMap(yidunMapService.findByCode(item.getSolutionCode()));
		/**DQC have uppper and down case **/
		String shortsn= item.getCode().substring(0,14);
		System.out.println("DQC shortsn="+shortsn);
		
		data.setBreakerList(getBreakers(shortsn));
		
		String breakersn=shortsn+"V01";
		data.setJixieCheck(getJixieCheck(breakersn));
		data.setJixieList(getJixieTestData(breakersn));
		
		data.setSangongweiCheck(getSangongweiCheck(item.getCode()));
		data.setHejian(getHejianData(item.getCode()));
		data.setNaiyadata(getNaiya(item));
		String fpath = basDictTypeService.findByCode("QC_TEMPLATE_NEW_FOLDER").getSingleValue();
		
		fpath=fpath+"/"+qaTemplateFile;
		md.addObject("tempplatepath", fpath);
		md.addObject("qcData",data);
		md.addObject("combineType",item.getCombineType());
		md.setView(new DQC38ExcelView());
		
		
		return md;
	}
    private YidunMap getYidunMap(String soultionCode) {
    	    YidunMap map=yidunMapService.findByCode(soultionCode);
    	    if(map==null) {
    	    	   map=new YidunMap();
    	    	   
    	    }
    	    return  map;
    }

	private SangongweiCheck getSangongweiCheck(String code) {
		QcRecord qcRecord= qcRecordService.getSangongwei(code);
		if(qcRecord==null)return null;
		SangongweiCheck hdata= new SangongweiCheck();
		hdata.setCode(code);
		hdata.setChecker(getUserNameCN(qcRecord.getTestor()));
		hdata.setChecktime(this.converDate(qcRecord.getBeginTime()));
		List<QcRecordItem> list=qcRecordItemService.getItemByQcRecordId(qcRecord.getId());
		for(QcRecordItem qcitem:list) {
			if(qcitem.getRecordId().equalsIgnoreCase("133_302_01"))hdata.setResistanceA(qcitem.getRecordValue());
			if(qcitem.getRecordId().equalsIgnoreCase("133_303_01"))hdata.setResistanceB(qcitem.getRecordValue());
			if(qcitem.getRecordId().equalsIgnoreCase("133_304_01"))hdata.setResistanceC(qcitem.getRecordValue());
		}
		hdata.setApprover(getApproverByRole("QCSGAPPROVER"));
		//hdata.setApprover(getUserNameCN("31433"));
		return hdata;
	}




	private String getTemplateFile(ProductPlanSwitchgear item) {
		// TODO Auto-generated method stub
		return null;
	}

	
	public String getLocalMessage(String messageCode) {
		Locale myLocale = Locale.SIMPLIFIED_CHINESE;
		ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message", myLocale);
		return bundle.getString(messageCode);
	}

}
