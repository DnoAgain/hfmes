package com.proiot.plc.controller;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.Vector;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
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

import com.alibaba.fastjson.JSON;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Rectangle;
import com.proiot.bas.domain.Breaker;
import com.proiot.bas.domain.Factory;
import com.proiot.bas.domain.Platform;
import com.proiot.bas.domain.Productline;
import com.proiot.bas.domain.ProductlineSequence;
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.plc.domain.RFIDMovement;
import com.proiot.process.domain.WorkstationMonitor;
import com.proiot.rgv.domain.Movetask;
import com.proiot.rgv.service.impl.MovetaskServiceImpl;
import com.proiot.rgv.service.impl.RgvStatusServiceImpl;
import com.proiot.bas.service.ProductlineWorkstationService;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.bas.service.impl.FactoryServiceImpl;
import com.proiot.bas.service.impl.PlatformServiceImpl;
import com.proiot.bas.service.impl.ProductlineSequenceServiceImpl;
import com.proiot.bas.service.impl.ProductlineServiceImpl;
import com.proiot.bas.service.impl.ProductlineWorkstationServiceImpl;
import com.proiot.bas.view.ProductlineWorkstationListExcelView;
import com.proiot.bas.view.ProductlineWorkstationListItext5PDFView;
import com.proiot.security.domain.Organization;
import com.proiot.security.domain.User;
import com.proiot.swprocess.domain.ProductSeqflow;
import com.proiot.swprocess.service.impl.ProductSeqflowServiceImpl;
import com.proiot.util.constants.AppConstanst;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/plc")
public class PLCWorkstationController extends BaseController {
	@Autowired
	private ProductlineWorkstationServiceImpl productlineWorkstationService;
	@Autowired
	private ProductlineServiceImpl  productlineService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;
	
	@Autowired
	private FactoryServiceImpl factoryService;
	
	@Autowired
	private ProductlineSequenceServiceImpl productlineSequenceService;
    
	@Autowired
	private PlatformServiceImpl platformService;
	
	
	
	@PostConstruct
	public void register() {
		logger.debug("ProductlineWorkstationController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProductlineWorkstationController will destory");
	}
	
	@RequestMapping(value = "/workstationActive.ef")
	@ResponseBody 
	public ModelAndView workStationActive(HttpServletRequest request,
			HttpServletResponse response) {
		System.out.println("client ip:"+request.getRemoteAddr());
	    ModelAndView mv = new ModelAndView("plc/workstationActive");
	    List<Factory> factoryList=factoryService.getAllFactoryList();
		System.out.println("startPage factory size:"+factoryList.size());
		List<ProductlineWorkstation> wks= productlineWorkstationService.getWorkstationsForDisplay();
		int memBase=0;
	    	int len=39;
	   
		mv.addObject("workstations",getDisplayList(wks));
		
		
		
		mv.addObject("factoryList",factoryList);
	    return mv;
		
	}
	
	
	private Object getDisplayList(List<ProductlineWorkstation> wks) {
		ProductlineWorkstation empty= new ProductlineWorkstation();
		empty.setMacAddr(-1);
		List<ProductlineWorkstation> wklist=new ArrayList<ProductlineWorkstation>();
		wklist.add(wks.get(0));
		wklist.add(wks.get(1));
		wklist.add(wks.get(2));
		wklist.add(wks.get(3));
		wklist.add(wks.get(4));
		wklist.add(empty);
		wklist.add(wks.get(6));
		wklist.add(wks.get(7));
		wklist.add(wks.get(8));
		wklist.add(wks.get(9));
		wklist.add(wks.get(10));
		wklist.add(wks.get(11));
		wklist.add(wks.get(12));
		wklist.add(empty);
		wklist.add(wks.get(22));
		
		wklist.add(empty);
		wklist.add(empty);
		wklist.add(wks.get(15));
		wklist.add(wks.get(16));
		wklist.add(wks.get(17));
		wklist.add(wks.get(5));
		wklist.add(wks.get(18));
		wklist.add(empty);
		wklist.add(wks.get(19));
		wklist.add(empty);
		wklist.add(wks.get(20));
		wklist.add(empty);
		wklist.add(wks.get(21));
		wklist.add(wks.get(13));
		wklist.add(wks.get(14));
		
		
		
		return wklist;
	}

	@RequestMapping("/confirmWorkstationActive.ef")
	@ResponseBody
	public String confirmWorkstationActive(HttpServletRequest request,
			HttpServletResponse response) {
		/*String macAddrStr=request.getParameter("macAddr");
		String rfidStr=request.getParameter("rfid");
		int macAddr= Integer.valueOf(macAddrStr).intValue();
		int rfid=Integer.valueOf(rfidStr).intValue();
		plcWriteSevice.updateWorkstationRFID(macAddr,rfid);*/
		
		String[] actives= request.getParameterValues("active");
		String[] inactives=request.getParameterValues("inactive");
		productlineWorkstationService.activeWorkstations(actives);
		productlineWorkstationService.inactiveWorkstations(inactives);
		
		
		
		Result result= new Result(Result.Success);
		return JSON.toJSONString(result);
		
	}
	
	@RequestMapping(value = "/workstationRFID.ef")
	@ResponseBody 
	public ModelAndView workStationRFID() {
	    ModelAndView mv = new ModelAndView("plc/workstationRFID");
	   
	    
	    List<Factory> factoryList=factoryService.getAllFactoryList();
		System.out.println("startPage factory size:"+factoryList.size());
		List<ProductlineWorkstation> wks= productlineWorkstationService.getWorkstationsForDisplay();
		
    	
		mv.addObject("workstations",getDisplayList(wks));
		mv.addObject("factoryList",factoryList);
		
	    return mv;
		
	}
	/***only for chuankai**/
	@RequestMapping(value = "/getCurrentWorkstations.ef")
	@ResponseBody 
	public String getCurrentWorkstations() {
	    
		List<ProductlineWorkstation> wks= productlineWorkstationService.getWorkstationsForDisplay();
		
		
	    return com.alibaba.fastjson.JSON.toJSONString(wks);
		
	}
	
	
	@RequestMapping(value = "/workstationRFIDMove.ef")
    @ResponseBody 
	  public ModelAndView workstationRFIDMove(HttpServletRequest request) {
		    ModelAndView mv = new ModelAndView("plc/workstationRFIDMove");
		    String workstationCode = request.getParameter("workstation");
		    
		    ProductlineWorkstation wk = productlineWorkstationService.findByCodeInYihe(workstationCode);
		    mv.addObject("productlineWorkstation",wk);
		    List<Factory> factoryList=factoryService.getAllFactoryList();
			System.out.println("startPage factory size:"+factoryList.size());
			List<ProductlineWorkstation> wks= productlineWorkstationService.getWorkstationsForDisplay();
			mv.addObject("workstations",wks);
			mv.addObject("factoryList",factoryList);
		    return mv;
			
		}
	
	@RequestMapping(value = "/workstationRFIDMoveFromTo.ef")
    @ResponseBody 
	  public ModelAndView workstationRFIDMoveFromTo(HttpServletRequest request) {
		    ModelAndView mv = new ModelAndView("plc/workstationRFIDMoveTo");
		    String fromwk = request.getParameter("fromwk");
		    String  towk= request.getParameter("towk");
		    
		    ProductlineWorkstation wk1 = productlineWorkstationService.findByCodeInYihe(fromwk);
		    ProductlineWorkstation wk2 = productlineWorkstationService.findByCodeInYihe(towk);
		    //mv.addObject("productlineWorkstation",wk);
		    RFIDMovement movement= new RFIDMovement();
		    movement.setFromwk(wk1);
		    movement.setTowk(wk2);
		    mv.addObject("movement",movement);
		    List<Factory> factoryList=factoryService.getAllFactoryList();
			System.out.println("startPage factory size:"+factoryList.size());
			List<ProductlineWorkstation> wks= productlineWorkstationService.getWorkstationsForDisplay();
			mv.addObject("workstations",wks);
			mv.addObject("factoryList",factoryList);
		    return mv;
			
		}
	
	@Autowired RgvStatusServiceImpl rgvStatusService;
	@Autowired MovetaskServiceImpl movetaskService;
	@Autowired ProductSeqflowServiceImpl productSeqflowService;
	@RequestMapping("/confirmMoveRFID.ef")
	@ResponseBody
	public String confirmMoveRFID(HttpServletRequest request,
			HttpServletResponse response) {
		String fromMacAddrStr=request.getParameter("fromMacAddr");
		String toMacAddrStr=request.getParameter("toMacAddr");
		int fromMacAddr= Integer.valueOf(fromMacAddrStr).intValue();
		int toMacAddr=Integer.valueOf(toMacAddrStr).intValue();
		
		
		ProductlineWorkstation src= productlineWorkstationService.getbyMacAddr(fromMacAddr);
		
		if(src.getSafelock()==1) {
			Result result= new Result(Result.Failed);
			result.setMessage(getLocalMessage("StationIsLock"));
			return JSON.toJSONString(result);
		}
		ProductlineWorkstation target= productlineWorkstationService.getbyMacAddr(toMacAddr);
		
		if(fromMacAddr==0 || toMacAddr==0) {
			Result result= new Result(Result.Failed);
			result.setMessage(getLocalMessage("RFID.Move.PINGUI"));
			return JSON.toJSONString(result);
		}
		
		if(src.getProductlineseqCode().equalsIgnoreCase("BUFFER") && target.getProductlineseqCode().equalsIgnoreCase("BUFFER")) {
			Result result= new Result(Result.Failed);
			result.setMessage(getLocalMessage("RFID.Move.BUFFER_BUFFER"));
			return JSON.toJSONString(result);
		}
		
		Movetask mk= movetaskService.findMovetaskLastest(fromMacAddr, toMacAddr);
		if(mk!=null && (mk.getStatus()==Movetask.Status_NEW || mk.getStatus()==Movetask.Status_Onging) ) {
			Result result= new Result(Result.Failed);
			result.setMessage(getLocalMessage("RFID.Task.Pending"));
			return JSON.toJSONString(result);
		}
		
		int enable=rgvStatusService.checkMoveEnable(fromMacAddr,toMacAddr);
		if(enable!=1){
			Result result= new Result(Result.Failed);
			if(enable==2) {
				result.setMessage(getLocalMessage("RFID.Move.ExitDisable"));
			}else if(enable==3) {
				result.setMessage(getLocalMessage("RFID.Move.EnterDisable"));
			}else {
				result.setMessage(getLocalMessage("RFID.Move.DISENABLE"));
			}
			
			return JSON.toJSONString(result);
		}
		
		Movetask sameTargetTask=movetaskService.findMovetaskSameTargetlastest( toMacAddr);
		if(sameTargetTask!=null) {
			Result result= new Result(Result.Failed);
			result.setMessage(getLocalMessage("RFID.Move.SameTarget"));
			return JSON.toJSONString(result);
		}
		User user= (User)(request.getSession().getAttribute("user")); 
		
		Movetask mv=new Movetask();
		
		mv.setFromCell(fromMacAddr);
		mv.setToCell(toMacAddr);
		mv.setWbs(src.getWbs());
		mv.setSwitchNo(src.getSwitchNo());
		mv.setSn(src.getSn());
		mv.setCreateBy("man_st"+fromMacAddr+","+user.getUserCode());
	
		movetaskService.addMovetask(mv);
		
		ProductSeqflow currentSeqPoint= productSeqflowService.getCurrentPointBySn(src.getSn(),fromMacAddr);
		if(currentSeqPoint==null) {
			Result result= new Result(Result.Success);
			return JSON.toJSONString(result);
		}
		/***need check the manual operation is same to normal sequence,2020/07/15,clark */
		ProductSeqflow nextSeqPointAsPlan= productSeqflowService.getNextPointBySn(src.getSn(),currentSeqPoint.getFlowIndex());
		
		ProductlineSequence  nextseqManul= productlineSequenceService.getByWorkstationMacaddr(toMacAddr); 
		if(nextseqManul==null) {
			Result result= new Result(Result.Success);
			return JSON.toJSONString(result);
		}
		if(nextSeqPointAsPlan!=null && nextSeqPointAsPlan.getSeqCode().equalsIgnoreCase(nextseqManul.getCode())) {
			Result result= new Result(Result.Success);
			return JSON.toJSONString(result);
		}
		
		
		if(currentSeqPoint!=null) {
			ProductSeqflow flowPoint =new ProductSeqflow();
			flowPoint.setCode(src.getSn());
			flowPoint.setProductId(currentSeqPoint.getProductId());
			flowPoint.setFlowIndex(currentSeqPoint.getFlowIndex()+1);
			flowPoint.setSeqCode(nextseqManul.getCode());
			flowPoint.setNameCn(nextseqManul.getNameCn());
			flowPoint.setCreateBy(user.getUserCode());
			flowPoint.setCreateDatetime(new Date());
			flowPoint.setVersion(1);
			flowPoint.setLocked(0);/*locked=0**/
			Calendar  cal=Calendar.getInstance();
			flowPoint.setPlanEnterTime(cal.getTime());
		    cal.add(Calendar.MINUTE, 30);
		    flowPoint.setPlanExitTime(cal.getTime());
			productSeqflowService.addProductSeqflow(flowPoint);
		}
		Result result= new Result(Result.Success);
		return JSON.toJSONString(result);
		
	}
	
	
	
	@RequestMapping(value = "/routes.ef")
	@ResponseBody 
	public ModelAndView routesList() {
	    ModelAndView mv = new ModelAndView("plc/routes");
	   
	    
	    List<Factory> factoryList=factoryService.getAllFactoryList();
		System.out.println("startPage factory size:"+factoryList.size());
		List<ProductlineWorkstation> wks= productlineWorkstationService.getWorkstationsForDisplay();
		mv.addObject("workstations",wks);
		mv.addObject("factoryList",factoryList);
	    return mv;
		
	}
		
	
    public String getLocalMessage(String messageCode){
    	Locale myLocale = Locale.SIMPLIFIED_CHINESE;    	
    	ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message" , myLocale);
    	return  bundle.getString(messageCode);
    }
    
    @RequestMapping("/getProductLineWorkstaionAutoList.ef")
	@ResponseBody
	public String getAutoList1(HttpServletRequest request,
			HttpServletResponse response) {
		String nameCnPrefix = request.getParameter("nameCnPrefix");		
		List<ProductlineWorkstation> plwList = productlineWorkstationService
				.getplwListByNamecnPrefix(nameCnPrefix);
		StringBuffer bf = new StringBuffer();
		bf.append("[");
		for (int i = 0; i < plwList.size(); i++) {
			ProductlineWorkstation plw = (ProductlineWorkstation) (plwList.get(i));
			if (i > 0)
				bf.append(",");
			bf.append(plw.getNameEn());
		}
		bf.append("]");
		return JSON.toJSONString(plwList);
		
	}
    
    
    @RequestMapping(value = "/getWorkstationsListByFactoryAndLine.ef")
   	@ResponseBody 
   	public List getWorkstationsListByFactoryAndLine(HttpServletRequest request) {
       	String productlineCode= request.getParameter("productlineCode");
       	String  factoryCode=  request.getParameter("factoryCode");
       	return productlineWorkstationService.getWorkstationsListByFactoryAndLine(factoryCode, productlineCode);
   	}
    
    
    
    /*
     * airPlatExchange.ef
     * airBaseConfig.ef
     */
    /******W10-3气箱切换托盘***/
    @RequestMapping(value = "/airPlatExchange.ef")
	@ResponseBody 
	public ModelAndView airbagPlatformExchange() {
	    ModelAndView mv = new ModelAndView("plc/airplatchange");
	   
	    
	    List<Factory> factoryList=factoryService.getAllFactoryList();
		System.out.println("startPage factory size:"+factoryList.size());
		List<ProductlineWorkstation> wks= productlineWorkstationService.getWorkstationsForDisplay();
		mv.addObject("workstations",wks);
		mv.addObject("factoryList",factoryList);
	    return mv;
		
	}
    
    /******W13-2气箱底座组合***/
    @RequestMapping(value = "/airBaseConfig.ef")
	@ResponseBody 
	public ModelAndView airBaseConfig() {
	    ModelAndView mv = new ModelAndView("plc/airbaseasset");
	   
	    
	    List<Factory> factoryList=factoryService.getAllFactoryList();
		System.out.println("startPage factory size:"+factoryList.size());
		List<ProductlineWorkstation> wks= productlineWorkstationService.getWorkstationsForDisplay();
		mv.addObject("workstations",wks);
		mv.addObject("factoryList",factoryList);
	    return mv;
		
	}
    
    
     
   
    
    
    
   
    
    @RequestMapping(value = "/startInstallToPLC.ef")
    @ResponseBody 
    public String  startInstallToPLC(HttpServletRequest request) {
    	String rfidstr= request.getParameter("rfid");
    	String routestr= request.getParameter("route");
    	int rfid=0;
    	int route=0;
    	if(StringUtils.isBlank(rfidstr) || StringUtils.isBlank(routestr)){
    		return "";
    	}
    	rfid=Integer.valueOf(rfidstr).intValue();
    	route= Integer.valueOf(routestr).intValue();
   
    	return "OK";
    	//return com.alibaba.fastjson.JSON.toJSONString(s);
    	
    }
   
    
    
    
    
    
    
   
}
