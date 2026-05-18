package com.proiot.process.controller;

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
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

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

import com.itextpdf.text.PageSize;
import com.itextpdf.text.Rectangle;
//import com.proiot.process.domain.ProductBomInstalled;
import com.proiot.process.domain.ProductWorkingHistory;
import com.proiot.process.domain.ProductWorkingParts;
//import com.proiot.process.service.impl.ProductBomInstalledServiceImpl;
import com.proiot.process.service.impl.ProductWorkingHistoryServiceImpl;
import com.proiot.process.service.impl.ProductWorkingPartsServiceImpl;
import com.proiot.process.service.impl.ProductWorkingServiceImpl;
import com.proiot.product.domain.LoadProduct;
import com.proiot.product.domain.ProductPlan;
import com.proiot.product.domain.ProductPlanBreaker;
import com.proiot.product.domain.ProductPlanDetailOutput;
import com.proiot.bas.domain.ProductlineSequence;
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.bas.domain.Supplier;
import com.proiot.bas.service.impl.ProductlineSequenceServiceImpl;
import com.proiot.bas.service.impl.ProductlineWorkstationServiceImpl;
import com.proiot.bas.service.impl.SupplierServiceImpl;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.plc.domain.PlcStatus;
import com.proiot.plc.service.impl.PlcStatusServiceImpl;
import com.proiot.product.service.ProductPlanDetailOutputService;
import com.proiot.product.service.impl.LoadProductServiceImpl;
import com.proiot.product.service.impl.ProductPlanBreakerServiceImpl;
import com.proiot.product.service.impl.ProductPlanDetailOutputServiceImpl;
import com.proiot.product.service.impl.ProductPlanServiceImpl;
import com.proiot.product.view.ProductPlanDetailOutputListExcelView;
import com.proiot.product.view.ProductPlanDetailOutputListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.switchgear.domain.ProductBom;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.switchgear.service.impl.ProductBomServiceImpl;
import com.proiot.switchgear.service.impl.ProductPlanSwitchgearServiceImpl;
import com.proiot.swprocess.domain.ProductSeqConst;
import com.proiot.swprocess.service.impl.ProductSeqflowServiceImpl;
import com.proiot.utils.spring.PaginationSupport;
import com.proiot.webservice.SAPResponse;
import com.proiot.webservice.XMHFWebservice;

@Controller
@RequestMapping(value = "/process")
public class AssembleBreakerController extends BaseController {
	@Autowired
	private ProductPlanDetailOutputServiceImpl productPlanDetailOutputService;
	
	@Autowired
	private ProductWorkingServiceImpl productWorkingService;
	
	@Autowired
	private ProductWorkingPartsServiceImpl productWorkingPartsService;
	
	@Autowired
	private SupplierServiceImpl supplierService;
	
	@Autowired
	private ProductlineWorkstationServiceImpl productlineWorkstationService;
	
	@Autowired
	private ProductWorkingHistoryServiceImpl productWorkingHistoryService;
	
	@Autowired
    PlcStatusServiceImpl plcStatusService;
	
	
	@PostConstruct
	public void register() {
		logger.debug("ProductPlanDetailOutputController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProductPlanDetailOutputController will destory");
	}
    @Autowired
    LoadProductServiceImpl  loadProductService;
    @Autowired
    ProductlineSequenceServiceImpl productlineSequenceService;
    @Autowired
	ProductPlanSwitchgearServiceImpl productSwitchgearService;
	@RequestMapping(value = "/startAssemleBreaker.ef")
	@ResponseBody 
	public ModelAndView startPage(HttpServletRequest request) {
		List<ProductlineWorkstation> wkList= productlineWorkstationService.getAllAssembleStations() ;
	    ModelAndView mv = new ModelAndView("swprocess/breakerAssemble");
	    String  temp=(String)request.getSession().getAttribute("remotemac");
		temp=temp.trim();
		int remotemac = Integer.valueOf(temp);
		

		
		String clientIP = request.getRemoteAddr();
		int clientMacAddr = 1;
		User user = (User) request.getSession().getAttribute("user");
		if (user.getUserCode().equalsIgnoreCase("clark")) {
			mv.addObject("superroot", 1);
		} else {
			mv.addObject("superroot", 0);
		}
		ProductlineWorkstation wk = productlineWorkstationService.getWorkstationByComputerIP(clientIP);
		
		System.out.println("process startProduct remote wk mac=" + remotemac + "," + clientIP);

		
		
		mv.addObject("clientmac", remotemac);
		mv.addObject("clientMacAddr", clientMacAddr);
		    
		
	      return mv;
	}
	/****for changjiang ***/
	@Autowired
	XMHFWebservice sapWebservice;
	@Autowired
	ProductPlanBreakerServiceImpl  productPlanBreakerService;
	@Autowired
	ProductSeqflowServiceImpl  productSeqflowService;
	@RequestMapping(value = "/confirmBreakerAssemble.ef")
	@ResponseBody
	public synchronized String confirmAssemble(ProductPlanDetailOutput productPlanDetailOutput,
			HttpServletRequest request) {
		User user = (User) (request.getSession().getAttribute("user"));
		if (user == null) {
			Result result = new Result("User.Expired");
			result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		
		String bars[] = request.getParameterValues("scanbar");
		
		String sn=request.getParameter("sn");
		
		String  asnCylinder= request.getParameter("asnCylinder");
        String  bsnCylinder= request.getParameter("bsnCylinder");
        String  csnCylinder= request.getParameter("csnCylinder");
		
		String  asn= request.getParameter("asn");
        String  bsn= request.getParameter("bsn");
        String  csn= request.getParameter("csn");
        
        String  jasn= request.getParameter("jasn");
        String  jbsn= request.getParameter("jbsn");
        String  jcsn= request.getParameter("jcsn");
        
        String lijua1=request.getParameter("lijua1");
        String lijua2=request.getParameter("lijua2");
        String lijub1=request.getParameter("lijub1");
        String lijub2=request.getParameter("lijub2");
        String lijuc1=request.getParameter("lijuc1");
        String lijuc2=request.getParameter("lijuc2");
        if(StringUtils.isBlank(sn) || StringUtils.isBlank(asn) || StringUtils.isBlank(bsn)
        		|| StringUtils.isBlank(csn)|| StringUtils.isBlank(asnCylinder) || StringUtils.isBlank(bsnCylinder)
        		 || StringUtils.isBlank(csnCylinder) || StringUtils.isBlank(jasn) || StringUtils.isBlank(jbsn)
        		  || StringUtils.isBlank(jcsn)) {
        	      Result result =new Result(Result.Failed);
        	      result.setMessage(this.getLocalMessage("BreakerSnsNotComplete"));
        	      return com.alibaba.fastjson.JSON.toJSONString(result);
        }
        boolean created=true;
        ProductPlanBreaker item=productPlanBreakerService.findByCode(sn);
        if(item==null) {
        	   created= false;
        	   item= new ProductPlanBreaker();
        }
     
        item.setCode(sn);
        item.setAsn(asn);
        item.setBsn(bsn);
        item.setCsn(csn);
        item.setInsulatedbarrela(asnCylinder);
        item.setInsulatedbarrelb(bsnCylinder);
        item.setInsulatedbarrelc(csnCylinder);
        item.setCompleteDate(new Date());
        item.setActualEndDatetime(new Date());
        
        item.setJasn(jasn);
        item.setJbsn(jbsn);
        item.setJcsn(jcsn);
        
        item.setLijua1(lijua1);
        item.setLijua2(lijua2);
        item.setLijub1(lijub1);
        item.setLijub2(lijub2);
        item.setLijuc1(lijuc1);
        item.setLijuc2(lijuc2);
        item.setQty(1);
        item.setCompleteQty(0);
        
        item.setWorkingQty(1);
        
        item.setUpdateBy(user.getUserCode());
        if(created) {
           	productPlanBreakerService.updateProductPlanBreaker(item);
        }else {
            productPlanBreakerService.addProductPlanBreaker(item);
        }
        
        System.out.println("breaker sn="+item.getSerialCode());
        SAPResponse rep=sapWebservice.sendStartEnd("start", item.getSerialCode(),item.getCode(),item.getWbs(), "PA301","583-080-1350");
       System.out.println("break start rep="+rep.getCode()+","+rep.getMessage());
       if(!rep.getCode().equalsIgnoreCase("0")) {
    	     Result result =new Result(Result.Failed);
    	    result.setMessage(rep.getMessage());
   		return com.alibaba.fastjson.JSON.toJSONString(result);
       }else {
		Result result =new Result(Result.Success);
		return com.alibaba.fastjson.JSON.toJSONString(result);
       }

	}
    @Autowired
	ProductPlanServiceImpl productPlanService;
	public void saveProductAssemble(String sn,  int platformCode,int crossNextSeqmac,String userCode,int workingWkAddr,String bars[],String breakersn ) {
		if(StringUtils.isBlank(sn)) {
			return;
		}
		
		

		ProductPlanSwitchgear detail = productSwitchgearService.findByCode(sn);
		String planCode = detail.getWbs();
		
		detail.setActualStartDatetime(new Date());
	     detail.setWorkingQty(1);
	     if(workingWkAddr==5 || workingWkAddr==55 || workingWkAddr==6 || workingWkAddr==56 || workingWkAddr==25 ) {
	    	     detail.setBreakersn(breakersn);
	     }
		productSwitchgearService.updateProductPlanSwitchgear(detail);
		detail.setUpdateBy(userCode);
		productSwitchgearService.updateProductPlanSwitchgear(detail);
		updateProductBomList(planCode, detail.getCode(), bars, workingWkAddr);
		
		
		if(productlineWorkstationService.checkAtferStation(workingWkAddr)) {
			System.out.println(".checkAtferStation after "+  workingWkAddr);
			LoadProduct lp= loadProductService.getByPlatformAndSn(platformCode, sn);
			if(lp!=null) {
				lp.setCrossNextSeqmac(crossNextSeqmac);
				lp.setUpdateDatetime(new Date());
				lp.setUpdateBy(userCode);
				loadProductService.updateLoadProduct(lp);
			}
		}else {
			System.out.println(".checkAtferStation NOT after "+  workingWkAddr);
			LoadProduct lp= loadProductService.getByPlatformAndSn(platformCode, sn);
			if(lp!=null) {
				lp.setCrossNextSeqmac(0);
				lp.setUpdateDatetime(new Date());
				lp.setUpdateBy(userCode);
				loadProductService.updateLoadProduct(lp);
			}
			
		}
		
	}
	
	@RequestMapping(value = "/cancelBreakerAssemble.ef")
	@ResponseBody
	public synchronized String cancelAssemble(ProductPlanDetailOutput productPlanDetailOutput,
			HttpServletRequest request) {
		User user = (User) (request.getSession().getAttribute("user"));
		if (user == null) {
			Result result = new Result("User.Expired");
			result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		String wkaddr = request.getParameter("wkmacAddr");
		System.out.println("start cancel install ****wkmacAddr=" + wkaddr);
		if (StringUtils.isBlank(wkaddr)) {
			Result result = new Result("no.station");
			result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		
		PlcStatus plcStatus = plcStatusService.getByMacAddr(Integer.valueOf(wkaddr));
		
		int wkMacaddr = Integer.valueOf(wkaddr);
		if(plcStatus.getPlatformCode()!= productPlanDetailOutput.getPlatformCode()) {
			Result result = new Result("PlatformNotSameOnStation");
			result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		LoadProduct loadProduct= loadProductService.getByPlatform(plcStatus.getPlatformCode());
		if(!loadProduct.getSerialCode().equalsIgnoreCase(productPlanDetailOutput.getCode())) {
			Result result = new Result("ProductNotOnOnlineMac");
			result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		
		String productSn = productPlanDetailOutput.getCode();
		 productBomService.cancelCheckin(productSn,Integer.valueOf(wkaddr));
		

		productlineWorkstationService.updateStationIdle(wkMacaddr);
		
		
		Result result=new Result(Result.Success);
		result.setMessage(this.getLocalMessage("CancelOperationComplete"));
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}
	
	
	
	
	@Autowired
	ProductBomServiceImpl productBomService;
	private void updateProductBomList(String planCode,String productSn, String[] bars,int pickMacaddr) {
		if(bars==null)return;
		System.out.println("planCode="+planCode+","+productSn+","+bars.toString());
		
		for(String bar:bars) {
		ProductBom item= productBomService.getBySnAndBar(productSn, bar);
		if(item!=null) {
			
		
			
			item.setPickMacaddr(pickMacaddr);
			item.setCheckinQty((float)item.getRequiredQty());
			item.setSerialSns(bar);
			item.setUpdateDatetime(new Date());
			productBomService.updateProductBom(item);
			
		}
		}
		
	}
	
	
	
	

    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
    
    
    
    
    
    
   
    

	
    
}
