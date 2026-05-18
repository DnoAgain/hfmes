package com.proiot.qa.controller;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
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
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.jsoup.helper.StringUtil;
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
import net.sf.ehcache.search.expression.And;

import com.itextpdf.text.PageSize;
import com.itextpdf.text.Rectangle;
import com.proiot.qa.domain.QaCategory;
import com.proiot.qa.domain.QaRecordItem;
import com.proiot.qa.domain.QaTemplateCategory;
import com.proiot.qa.domain.QaTemplateItem;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.product.domain.ProductPlanBreaker;
import com.proiot.product.service.impl.ProductPlanBreakerServiceImpl;
import com.proiot.qa.service.QaCategoryService;
import com.proiot.qa.service.QaTemplateItemService;
import com.proiot.qa.service.impl.QaCategoryServiceImpl;
import com.proiot.qa.service.impl.QaRecordItemServiceImpl;
import com.proiot.qa.service.impl.QaTemplateCategoryServiceImpl;
import com.proiot.qa.service.impl.QaTemplateItemServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.qa.view.QaCategoryListExcelView;
import com.proiot.qa.view.QaCategoryListItext5PDFView;
import com.proiot.qc.domain.QcRecord;
import com.proiot.qc.service.impl.QcRecordServiceImpl;
import com.proiot.security.domain.User;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.switchgear.service.impl.ProductPlanSwitchgearServiceImpl;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/qa")
public class QaCategoryController extends BaseController {
	@Autowired
	private QaCategoryServiceImpl qaCategoryService;
	@Autowired
	private QcRecordServiceImpl qcRecordService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("QaCategoryController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end QaCategoryController will destory");
	}

	@RequestMapping(value = "/qaCategoryList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("qa/qaCategoryList");
	    return mv;
		//return "qa/qaCategoryList";
	}

	@RequestMapping(value = "/ajaxSearchQaCategoryList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchQaCategoryList(
			HttpServletRequest request) {
		logger.info("QaCategory Controller ajaxSearch QaCategory List----");

		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		int startIndex = 0;
		int rowsPerPage = 10;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		PaginationSupport page = qaCategoryService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}
	
	
	@RequestMapping(value = "/qaStart.ef")
	@ResponseBody 
	public ModelAndView startQa() {
	    ModelAndView mv = new ModelAndView("qa/qaStart");
	    return mv;
		//return "qa/qaCategoryList";
	}
	
	@RequestMapping(value = "/qaBreakerStart.ef")
	@ResponseBody 
	public ModelAndView startBreakerQa() {
	    ModelAndView mv = new ModelAndView("qa/qaBreakerStart");
	    return mv;
		//return "qa/qaCategoryList";
	}
	

	@Autowired
	ProductPlanBreakerServiceImpl productPlanBreakerService;
	@Autowired
	ProductPlanSwitchgearServiceImpl productPlanSwitchgearService;
	@RequestMapping(value = "/getCategoryBySn.ef")
	@ResponseBody
	public String getCategoryBySn(HttpServletRequest request) {
		
		String sn = request.getParameter("sn");
		String breakerOrSwitchgearString=request.getParameter("isbreaker");
		if(StringUtil.isBlank(sn)) {
			Result result=new Result(Result.NoDataFound);
			result.setMessage(this.getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		String productCode="";
		boolean isBreaker=false;
		System.err.println("sn="+sn);
		System.err.println("breakerorswitchgear="+breakerOrSwitchgearString);
		if (breakerOrSwitchgearString.equals("switchgear")) {
			ProductPlanSwitchgear swgear= productPlanSwitchgearService.findByCode(sn);
			if(swgear==null) {
				System.err.println("no swithgear data");
				Result result=new Result(Result.NoDataFound);
				result.setMessage(this.getLocalMessage(result.getResultCode()));
				return com.alibaba.fastjson.JSON.toJSONString(result);	
			}else {
				productCode=swgear.getProductCode();
			}
		}
		if (breakerOrSwitchgearString.equals("breaker")) {
			ProductPlanBreaker breaker= productPlanBreakerService.findByCode(sn);
			if(breaker==null) {
				System.err.println("no breaker data");
				Result result=new Result(Result.NoDataFound);
				result.setMessage(this.getLocalMessage(result.getResultCode()));
				return com.alibaba.fastjson.JSON.toJSONString(result);
			}else {
				productCode=sn.substring(9,11);
				isBreaker=true;
			}
		}
		
		
		List<QaCategory>  list= qaCategoryService.findAllData(sn, null, null, "seq", "ASC");
		List<QcRecord> qclist = qcRecordService.findQcTestorAndResultByProductId(sn);
		// 检查 qclist 是否不为空且不为 null
		if (qclist != null && !qclist.isEmpty()) {
		    switch (productCode) {
				case "24":
				//DQS-12
				 case "41":
				//DQK-12
					for (QcRecord qcRecord : qclist) {
		                String stationCode = qcRecord.getStationCode();
		                switch (stationCode) {
	                	case "11":
	                    case "12":
	                    case "13":
	                    case "14":
		                        // 如果 station_code 等于 12，则执行相关操作
		                        // 针对 productCode = "26", "27", "28", "40", "41" 的操作
		                        // ...
								QaCategory qaCategory12 = list.get(6);
								System.out.println(qaCategory12.getSeq());
								if (qcRecord.getTestor() != null && qcRecord.getTestor() != "") {
									qaCategory12.setApprover(qcRecord.getTestor());
								}
								qaCategoryService.updateQaCategory(qaCategory12);
		                        break;
	                        case "15":
		                    case "65":
		                        // 如果 station_code 等于 65，则执行相关操作                   	
		                        // 针对 productCode = "26", "27", "28", "40", "41" 的操作
		                        // ...
		                    	if (qcRecord.getTestor() != null && !qcRecord.getTestor().isEmpty()) {
		                    		  for (int i = 7; i <= 9; i++) {
		                    		    QaCategory qaCategory = list.get(i);
		                    		    System.out.println(qaCategory.getSeq());
		                    		    qaCategory.setApprover(qcRecord.getTestor());
		                    		    qaCategoryService.updateQaCategory(qaCategory);
		                    		  }
		                    		}
		                        
						case "42":
		                        // 如果 station_code 等于 42，则执行相关操作
		                        // 针对 productCode = "26", "27", "28", "40", "41" 的操作
		                        // ...
	                    	if (qcRecord.getTestor() != null && !qcRecord.getTestor().isEmpty()) {
	                    		 
	                    		    QaCategory qaCategory = list.get(10);
	                    		    System.out.println(qaCategory.getSeq());
	                    		    qaCategory.setApprover(qcRecord.getTestor());
	                    		    qaCategoryService.updateQaCategory(qaCategory);
	                    		 
	                    		}	        
		                    default:
		                        // 处理其他情况（如果有的话）
		                        break;
		                }
		            }
		            break;		
				case "25":
				//DQS-24
		        case "26":
				//DQS-40.5
		       
			    case "42":
					//DQK-24		
					for (QcRecord qcRecord : qclist) {
		                String stationCode = qcRecord.getStationCode();
		                switch (stationCode) {
	                	case "11":
	                    case "12":
	                    case "13":
	                    case "14":
		                        // 如果 station_code 等于 12，则执行相关操作
		                        // 针对 productCode = "26", "27", "28", "40", "41" 的操作
		                        // ...
								QaCategory qaCategory12 = list.get(6);
								System.out.println(qaCategory12.getSeq());
								if (qcRecord.getTestor() != null && qcRecord.getTestor() != "") {
									qaCategory12.setApprover(qcRecord.getTestor());
								}
								qaCategoryService.updateQaCategory(qaCategory12);
		                        break;
	                        case "15":
		                    case "65":
		                        // 如果 station_code 等于 65，则执行相关操作                   	
		                        // 针对 productCode = "26", "27", "28", "40", "41" 的操作
		                        // ...
		                    	if (qcRecord.getTestor() != null && !qcRecord.getTestor().isEmpty()) {
		                    		  for (int i = 7; i <= 9; i++) {
		                    		    QaCategory qaCategory = list.get(i);
		                    		    System.out.println(qaCategory.getSeq());
		                    		    qaCategory.setApprover(qcRecord.getTestor());
		                    		    qaCategoryService.updateQaCategory(qaCategory);
		                    		  }
		                    		}
		                        
						case "42":
		                        // 如果 station_code 等于 42，则执行相关操作
		                        // 针对 productCode = "26", "27", "28", "40", "41" 的操作
		                        // ...
	                    	if (qcRecord.getTestor() != null && !qcRecord.getTestor().isEmpty()) {
	                    		 
	                    		    QaCategory qaCategory = list.get(10);
	                    		    System.out.println(qaCategory.getSeq());
	                    		    qaCategory.setApprover(qcRecord.getTestor());
	                    		    qaCategoryService.updateQaCategory(qaCategory);
	                    		 
	                    		}
	                    	
						 case "90":
		                        // 如果 station_code 等于 65，则执行相关操作                   	
		                        // 针对 productCode = "26", "27", "28", "40", "41" 的操作
		                        // ...
		                    	if (qcRecord.getTestor() != null && !qcRecord.getTestor().isEmpty()) {
		                    		  for (int i = 12; i <= 13; i++) {
		                    		    QaCategory qaCategory = list.get(i);
		                    		    System.out.println(qaCategory.getSeq());
		                    		    qaCategory.setApprover(qcRecord.getTestor());
		                    		    qaCategoryService.updateQaCategory(qaCategory);
		                    		  }
		                    		}
		                        break;
		                    default:
		                        // 处理其他情况（如果有的话）
		                        break;
		                }
		            }
		            break;
		        case "27":
				//DQC-12
		        case "28":
				//DQC-24
		        case "29":
				//DQC-40.5
		        	for (QcRecord qcRecord : qclist) {
		                String stationCode = qcRecord.getStationCode();
		                switch (stationCode) {
	                	case "34":
	                    case "35":
	                    	if (qcRecord.getTestor() != null && !qcRecord.getTestor().isEmpty()) {
                    		    QaCategory qaCategory9 = list.get(9);
                    		    qaCategory9.setApprover(qcRecord.getTestor());
                    		    qaCategoryService.updateQaCategory(qaCategory9);
                    		    QaCategory qaCategory13 = list.get(13);
                    		    qaCategory13.setApprover(qcRecord.getTestor());
                    		    qaCategoryService.updateQaCategory(qaCategory13);
	                    	}
	                    	 break;
	                    case "90":
	                    	if (qcRecord.getTestor() != null && !qcRecord.getTestor().isEmpty()) {
                    		    QaCategory qaCategory9 = list.get(9);
                    		    qaCategory9.setApprover(qcRecord.getTestor());
                    		    qaCategoryService.updateQaCategory(qaCategory9);
                    		    QaCategory qaCategory13 = list.get(13);
                    		    qaCategory13.setApprover(qcRecord.getTestor());
                    		    qaCategoryService.updateQaCategory(qaCategory13);
	                    	}
	                    	 break;
		                    default:
		                        // 处理其他情况（如果有的话）
		                        break;
		                }
		            }
		            break;		
		        case "30":
		        //DQC-38
		        	for (QcRecord qcRecord : qclist) {
		                String stationCode = qcRecord.getStationCode();
		                switch (stationCode) {	                       
	                    case "42":
	                    	if (qcRecord.getTestor() != null && !qcRecord.getTestor().isEmpty()) {
                    		    QaCategory qaCategory18 = list.get(18);
                    		    qaCategory18.setApprover(qcRecord.getTestor());
                    		    qaCategoryService.updateQaCategory(qaCategory18);
                    		    QaCategory qaCategory22 = list.get(22);
                    		    qaCategory22.setApprover(qcRecord.getTestor());
                    		    qaCategoryService.updateQaCategory(qaCategory22);
                    		    QaCategory qaCategory27 = list.get(27);
                    		    qaCategory27.setApprover(qcRecord.getTestor());
                    		    qaCategoryService.updateQaCategory(qaCategory27);
                    		    QaCategory qaCategory28 = list.get(28);
                    		    qaCategory28.setApprover(qcRecord.getTestor());
                    		    qaCategoryService.updateQaCategory(qaCategory28);
                    		    QaCategory qaCategory32 = list.get(32);
                    		    qaCategory32.setApprover(qcRecord.getTestor());
                    		    qaCategoryService.updateQaCategory(qaCategory32);                    		    
                    		}
	                    	 break;
		                    default:
		                        // 处理其他情况（如果有的话）
		                        break;
		                }
		            }
		            break;		
		        	
		        
				case "44":
				//DQN-12
		            
		        default:
		            // 处理 productCode 不是 "26", "27", "28", "40", "41" 的情况
		            break;
		    }
		} else {
		    // 处理 qclist 为空或为 null 的情况
		    System.out.println("未找到给定产品 ID 的 QC 记录。");
		}
		if(list.size()==0) {
			
			//list=initFromtemplateSwitchgear(swgear.getProductCode(),sn);
			list=initFromtemplateSwitchgear(productCode,sn,isBreaker);
		}
		for(QaCategory item:list) {
			if(item.getChecker()==null)item.setChecker("");
			if(item.getApprover()==null)item.setApprover("");
			//System.out.println("checker="+item.getSeq()+","+item.getChecker());
		}
		
		Result result = new Result();
		result.setResultCode(Result.Success);
		result.setSimpleObject(list);
		//result.setRetObject(swgear);
		result.setMessage(getLocalMessage(Result.Success));
		
		com.alibaba.fastjson.JSON.toJSONString(result,com.alibaba.fastjson.serializer.SerializerFeature.WriteNullStringAsEmpty) ;
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}
	
	
	
	
	
	@Autowired
	QaTemplateCategoryServiceImpl qaTemplateCategoryService;
	@Autowired
	QaTemplateItemServiceImpl qaTemplateItemService;
	@Autowired
	QaRecordItemServiceImpl qaRecordItemService;
	private List<QaCategory> initFromtemplateSwitchgear(String productCode,String sn,boolean isBreaker) {
		int ptype= Integer.valueOf(productCode);
		String templateCode="";
		if(isBreaker) {
			switch(ptype) {
			  case 24:
				templateCode="Breaker";
				break;
			  case 25:
				  templateCode="Breaker";
					break;
			  case 26:
				  templateCode="Breaker";
					break;
			  case 27:
			  case 28:
			  case 29:
					templateCode="Breaker";
					break;
			  case 30:
				  templateCode="DQC-38BREAKER";
				  break;
			  case 44:
				  templateCode="Breaker";
					break;
			}
		}
		if(isBreaker==false) {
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

	@RequestMapping(value = "/ajaxUpdateQaCategory.ef")
	@ResponseBody
	public String ajaxUpdateQaCategory(HttpServletRequest request) {
		System.out.println("QaCategory Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			QaCategory qaCategory = (QaCategory) (qaCategoryService
					.getById(id));

			qaCategory.setCode(code);
			qaCategory.setNameCn(nameCn);
			qaCategory.setNameEn(nameEn);
			

			qaCategory.increaseVersion();
			qaCategory.setUpdateDatetime(new Date());
			qaCategoryService.updateQaCategory(qaCategory);
			logger.debug("updateqaCategory nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ qaCategory.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			QaCategory qaCategory = new QaCategory();
			qaCategory.setCode(code);
			qaCategory.setNameCn(nameCn);
			qaCategory.setNameEn(nameEn);
			qaCategory.setVersion(1);
			qaCategory.setUpdateDatetime(new Date());
			qaCategory.setCreateDatetime(new Date());
			qaCategoryService.addQaCategory(qaCategory);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteQaCategoryes.ef")
	@ResponseBody
	public String ajaxDeleteQaCategoryes(HttpServletRequest request) {
		System.out
				.println("QaCategory controller :ajaxDelete QaCategoryes.ef ");
		String qaCategoryIdStr = request.getParameter("qaCategoryId");
		String[] qaCategoryIdStrs = StringUtils.split(qaCategoryIdStr, ",");
		for (int i = 0; i < qaCategoryIdStrs.length; i++) {
			System.out
					.println("qaCategory controller :start delete rows  data qaCategory:"
							+ qaCategoryIdStrs[i]);
			int qaCategoryId = Integer.valueOf(qaCategoryIdStrs[i])
					.intValue();
			//qaCategoryService.deleteQaCategory(qaCategoryId);
			
			
			Result result=qaCategoryService.deleteQaCategory(qaCategoryId);
			if(!result.getResultCode().equalsIgnoreCase(Result.Success)) {
				 result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
			}
		}
		Result result = new Result();
		result.setResultCode(Result.Success);
		result.setMessage(getLocalMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}

	@RequestMapping(value = "/exportQaCategoryListToExcel.ef")
	public ModelAndView exportQaCategoryListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportQaCategoryListToExcel  rowsPerPageStr:"
				+ rowsPerPageStr);
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		int startIndex = 0;
		int rowsPerPage = 10;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		List retList = qaCategoryService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		QaCategoryListExcelView view = new QaCategoryListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("qaCategoryList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportQaCategoryListToPDF.ef")
	public ModelAndView exportQaCategoryListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportQaCategoryListToPDF   rowsPerPageStr:"
				+ rowsPerPageStr);
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		int startIndex = 0;
		int rowsPerPage = 10;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		List retList = qaCategoryService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :QaCategoryListItext5PDFView view = new QaCategoryListItext5PDFView(rectangle.rotate());
		
		QaCategoryListItext5PDFView view = new QaCategoryListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("qaCategoryList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportQaCategoryCurrentListToExcel.ef")
	public ModelAndView exportQaCategoryCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportqaCategory current page  rowsPerPageStr:"
				+ rowsPerPageStr);
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		int startIndex = 0;
		int rowsPerPage = 10;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		PaginationSupport page = qaCategoryService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("qaCategoryList", page.getItems());
		md.setView(new QaCategoryListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportQaCategoryCurrentListToPDF.ef")
	public ModelAndView exportQaCategoryCurrentListToPDF(
			HttpServletRequest request) {
		Enumeration names= request.getHeaderNames();
		String userAgent= request.getHeader("user-agent");
		String osname="";
		if(userAgent.indexOf("Windows")>0){
			osname="windows";
		}
        if(userAgent.indexOf("Mac OS")>0){
    	  osname="ios";
		}
        System.out.println("request from os:"+osname);
		/*
		 * request header:user-agent,Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/39.0.2171.95 Safari/537.36

           request header:user-agent,Mozilla/5.0 (iPad; U; CPU OS 4_3_5 like Mac OS X; zh-cn) AppleWebKit/533.17.9 (KHTML, like Gecko) Version/5.0.2 Mobile/8L1 Safari/6533.18.5
		 */
		/*while(names.hasMoreElements()){
			String ename= (String)(names.nextElement());
			System.out.println("request header:"+ename+","+request.getHeader(ename));
		}*/
		
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out
				.println(" exportqaCategoryCurrentListToPDF.ef    rowsPerPageStr:"
						+ rowsPerPageStr);
		String orderProperty = request.getParameter("orderProperty");
		String orderAsc = request.getParameter("orderAsc");
		int startIndex = 0;
		int rowsPerPage = 10;
		if (!StringUtils.isBlank(startIndexStr)) {
			startIndex = Integer.parseInt(startIndexStr);
		}
		if (!StringUtils.isBlank(rowsPerPageStr)) {
			rowsPerPage = Integer.parseInt(rowsPerPageStr);
		}

		PaginationSupport page = qaCategoryService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//QaCategoryListItext5PDFView view = new QaCategoryListItext5PDFView(rectangle.rotate());
		
		QaCategoryListItext5PDFView view = new QaCategoryListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("qaCategoryList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadQaCategoryList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadQaCategoryList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadQaCategoryList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("QaCategory Controller ajaxUploadQaCategoryList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadQaCategoryListByFile(files[i]);
				 if(uploadReturnCode==SystemErrorCode.OK){
					 err.addUploadOKFile(files[i].getOriginalFilename());
				 }else{
					 err.addUploadFailedFile(files[i].getOriginalFilename());
					 err.addUploadFailedErr(uploadReturnCode);
				 }
			 }
			 if(err.getFailedUploadList().size()>0){
				 err.setCode(SystemErrorCode.UPLOAD_FAILED);
			 }else{
				 err.setCode(SystemErrorCode.OK);	 
			 }
		   return err;

	}
	
	
	public int uploadQaCategoryListByFile(MultipartFile file) {
		logger.info("uploadqaCategoryListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("QaCategoryController ajaxUpload QaCategory List.ef- is not empty ,file name:"
						+ file.getName()
						+ ","
						+ file.getContentType()
						+ ",original:" + file.getOriginalFilename());
				/*
				 * byte[] bytes = file.getBytes(); file.transferTo(new
				 * File("g:/temp/next.xls"));
				 */
				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				HSSFWorkbook wb = new HSSFWorkbook(fs);
				HSSFSheet sheet = wb.getSheetAt(0);
				HSSFRow row = sheet.getRow(0);
				int colNum = row.getPhysicalNumberOfCells();
				int rowNum = sheet.getLastRowNum();
				logger.debug("colNum:" + colNum + ",rowNum:" + rowNum);
				String[] title = new String[colNum];
				for (int i = 0; i < colNum; i++) {

					title[i] = getCellFormatValue(row.getCell( i));
					logger.debug("uploadqaCategoryListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						QaCategory qaCategory = new QaCategory();
						qaCategory.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						qaCategory.setNameEn(getCellFormatValue(row
								.getCell(1)));
						qaCategory.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//qaCategory.setEmail(getCellFormatValue(row.getCell(3)));
						qaCategory.setUpdateDatetime(new Date());
						qaCategory.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(qaCategory.getCode())
								&& ! StringUtils.isBlank(qaCategory.getNameCn())
								&& ! StringUtils.isBlank(qaCategory.getNameEn())) {

							System.out.println("qaCategory:" + qaCategory.toString());
							qaCategoryService.addQaCategory(qaCategory);
						}
					}
				}
				
			}
		} catch (Exception e) {
			e.printStackTrace();
			Class exceptionClass=e.getClass();
			System.out.println("upload exception class:"+exceptionClass.getSimpleName());
			return SystemErrorCode.UPLOAD_FILETYPE_FAILED;
		}

		return SystemErrorCode.OK;

	}
	public String trimCode(String source){
		String des[]= StringUtils.split(source,".");
		return des[0];
	}

	
    
   @RequestMapping(value = "/qaCategoryEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditQaCategory(HttpServletRequest request) {
		System.out.println("QaCategory controller :qaCategoryEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/qa/qaCategoryEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			QaCategory qaCategory = new QaCategory();
			mv.addObject("qaCategory",qaCategory);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  QaCategory qaCategory = qaCategoryService.getById(id);
		  mv.addObject("qaCategory",qaCategory);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/qaCategoryCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditQaCategoryCopy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/qa/qaCategoryEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		QaCategory qaCategory = qaCategoryService.getById(id);
		qaCategory.setId(0);
		mv.addObject("qaCategory",qaCategory);
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveQaCategoryDetail.ef")
    @ResponseBody 
    public String   ajaxSaveQaCategoryDetail(@Valid   QaCategory qaCategory,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update QaCategory  to update :="+qaCategory.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "qaCategory."+fieldError.getField()+"."+fieldError.getCode();
    			 BaseError basErr= new BaseError();
    			 basErr.setFieldName(fieldError.getField());
    			 basErr.setCodeName(fieldError.getCode());
    			 basErr.setDescription(getLocalMessage(errCode));
    			 baseErrList.add(basErr);
    		 }
    		 result.setBaseErrors(baseErrList);
    		 
    		 return com.alibaba.fastjson.JSON.toJSONString(result);
    	 }
    	     User user= (User)(request.getSession().getAttribute("user"));
    	     qaCategory.setUpdateBy(user.getUserCode());
    	     Result validateResult=qaCategoryService.validateUpdate(qaCategory);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( qaCategory.getId()<=0){
             
        	  qaCategory.setCreateBy(user.getUserCode());
        	  
              Result result=qaCategoryService.addQaCategory(qaCategory);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			QaCategory qaCategoryEdit= (QaCategory)( qaCategoryService.getById(qaCategory.getId()));
			String createByOrginal= qaCategoryEdit.getCreateBy();
			Date   creteDatetimeOrginal= qaCategoryEdit.getCreateDatetime();
			if(qaCategoryEdit.getVersion()!=qaCategory.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          qaCategoryEdit.setId(qaCategory.getId());
       	          qaCategoryEdit.setCode(qaCategory.getCode());
       	          qaCategoryEdit.setProductCode(qaCategory.getProductCode());
       	          qaCategoryEdit.setSeq(qaCategory.getSeq());
       	          qaCategoryEdit.setSeqCode(qaCategory.getSeqCode());
       	          qaCategoryEdit.setAudited(qaCategory.getAudited());
       	          qaCategoryEdit.setApproved(qaCategory.getApproved());
       	          qaCategoryEdit.setApprover(qaCategory.getApprover());
       	          qaCategoryEdit.setNameEn(qaCategory.getNameEn());
       	          qaCategoryEdit.setNameCn(qaCategory.getNameCn());
       	          qaCategoryEdit.setAutoinput(qaCategory.getAutoinput());
       	          qaCategoryEdit.setVersion(qaCategory.getVersion());
       	          qaCategoryEdit.setCreateDatetime(qaCategory.getCreateDatetime());
       	          qaCategoryEdit.setUpdateDatetime(qaCategory.getUpdateDatetime());
       	          qaCategoryEdit.setCreateBy(qaCategory.getCreateBy());
       	          qaCategoryEdit.setUpdateBy(qaCategory.getUpdateBy());
			
			//qaCategoryEdit.setCode(qaCategory.getCode());
			//qaCategoryEdit.setNameCn(qaCategory.getNameCn());
			//qaCategoryEdit.setNameEn(qaCategory.getNameEn());
			
			qaCategoryEdit.increaseVersion();
			qaCategoryEdit.setUpdateDatetime(new Date());
			qaCategoryEdit.setUpdateBy(user.getUserCode());
			
			qaCategoryEdit.setCreateBy(createByOrginal);
			qaCategoryEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= qaCategoryService.updateQaCategory( qaCategoryEdit);
	        result.setMessage(result.getResultCode());
        	return com.alibaba.fastjson.JSON.toJSONString(result);   
	    }   
    }
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
    
}
