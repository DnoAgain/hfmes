package com.proiot.process.controller;

import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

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
import com.proiot.process.service.impl.ProductWorkingHistoryServiceImpl;
import com.proiot.process.service.impl.ProductWorkingPartsServiceImpl;
import com.proiot.process.service.impl.ProductWorkingServiceImpl;
import com.proiot.product.domain.LoadProduct;
import com.proiot.product.domain.ProductPlan;
import com.proiot.product.domain.ProductPlanBreaker;
import com.proiot.product.domain.ProductPlanDetailOutput;
import com.proiot.bas.domain.BasDictType;
import com.proiot.bas.domain.Factory;
import com.proiot.bas.domain.ProductlineSequence;
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.bas.service.impl.FactoryServiceImpl;
import com.proiot.bas.service.impl.ProductlineSequenceServiceImpl;
import com.proiot.bas.service.impl.ProductlineServiceImpl;
import com.proiot.bas.service.impl.ProductlineWorkstationServiceImpl;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.plc.domain.PlcStatus;
import com.proiot.plc.domain.Plctask;
import com.proiot.plc.domain.PlineStatus;
import com.proiot.plc.service.impl.PlcStatusServiceImpl;
import com.proiot.plc.service.impl.PlctaskServiceImpl;
import com.proiot.plc.service.impl.PlineStatusServiceImpl;
import com.proiot.product.service.ProductPlanBreakerService;
import com.proiot.product.service.ProductPlanService;
import com.proiot.product.service.impl.LoadProductServiceImpl;
import com.proiot.product.service.impl.ProductPlanBreakerServiceImpl;
import com.proiot.product.service.impl.ProductPlanDetailOutputServiceImpl;
import com.proiot.product.service.impl.ProductPlanDetailseqflowServiceImpl;
import com.proiot.product.service.impl.ProductPlanServiceImpl;
import com.proiot.product.service.impl.ProductSerialcodeServiceImpl;
import com.proiot.qc.domain.QcProductInfo;
import com.proiot.qc.service.impl.BreakerBreakinTestServiceImpl;
import com.proiot.qc.service.impl.BreakerCharactersTestServiceImpl;
import com.proiot.qc.service.impl.BreakerFinalTestServiceImpl;
import com.proiot.qc.service.impl.BreakerWithstandvoltageTestServiceImpl;
import com.proiot.qc.service.impl.ProductTestHeadServiceImpl;
import com.proiot.security.domain.User;
import com.proiot.switchgear.domain.ProductBom;
import com.proiot.switchgear.domain.ProductBominstall;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.switchgear.domain.Sroute;
import com.proiot.switchgear.service.impl.ProductBomServiceImpl;
import com.proiot.switchgear.service.impl.ProductBominstallServiceImpl;
import com.proiot.switchgear.service.impl.ProductPlanSwitchgearServiceImpl;
import com.proiot.switchgear.service.impl.SrouteServiceImpl;
import com.proiot.swprocess.domain.ProductSeqflow;
import com.proiot.swprocess.service.impl.ProductSeqflowServiceImpl;
import com.proiot.torque.domain.NiujuCompleterecord;
import com.proiot.torque.domain.NiujuTaskrecord;
import com.proiot.torque.domain.TorqueGun;
import com.proiot.torque.service.impl.NiujuCompleterecordServiceImpl;
import com.proiot.torque.service.impl.NiujuTaskrecordServiceImpl;
import com.proiot.torque.service.impl.TorqueGunServiceImpl;
import com.proiot.utils.spring.PaginationSupport;
import com.proiot.webservice.SAPResponse;
import com.proiot.webservice.XMHFWebservice;

@Controller
@RequestMapping(value = "/process")
public class StartLocationController extends BaseController {
	@Autowired
	private ProductPlanServiceImpl productPlanService;

	@Autowired
	private FactoryServiceImpl factoryService;

	@Autowired
	private ProductlineServiceImpl productlineService;

	@Autowired
	private ProductPlanDetailOutputServiceImpl productPlanDetailOutputService;

	@Autowired
	private ProductSerialcodeServiceImpl productSerialcodeService;
	@Autowired
	private LoadProductServiceImpl loadProductService;

	@Autowired
	private ProductPlanDetailseqflowServiceImpl productPlanDetailseqflowServiceImpl;
	@Autowired
	private ProductWorkingServiceImpl productWorkingService;

	@Autowired
	ProductWorkingPartsServiceImpl productWorkingPartsServiceImpl;

	@Autowired
	private ProductWorkingHistoryServiceImpl productWorkingHistoryService;

	

	@Autowired
	private BreakerBreakinTestServiceImpl breakinTestService;
	@Autowired
	private BreakerCharactersTestServiceImpl charactersTestService;
	@Autowired
	private BreakerFinalTestServiceImpl finalTestService;
	@Autowired
	private BreakerWithstandvoltageTestServiceImpl withstandVoltageTestService;
	@Autowired
	private ProductTestHeadServiceImpl testHeadService;

	@PostConstruct
	public void register() {
		logger.debug("ProductPlanController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ProductPlanController will destory");
	}

	@Autowired
	PlcStatusServiceImpl plcStatusService;

	@Autowired
	private ProductlineWorkstationServiceImpl productlineWorkstationService;
    @Autowired
    PlineStatusServiceImpl plineStatusService;
    @Autowired
	TorqueGunServiceImpl torqueGunService;
	/** start product online **/
	@RequestMapping(value = "/startProduct.ef")
	@ResponseBody
	public ModelAndView startProduct(HttpServletRequest request) {
		ModelAndView mv = new ModelAndView("swprocess/startProduct");
		System.out.println("first install remote wk mac=" + request.getSession().getAttribute("remotemac"));
		String temp = (String) request.getSession().getAttribute("remotemac");
		temp = temp.trim();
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
		if (wk != null) {
			System.out.println(
					"process startProduct remote wk mac=" + remotemac + "," + clientIP + "," + wk.getMacAddr());
			clientMacAddr = wk.getMacAddr();
			PlcStatus plcStatus = plcStatusService.getByMacAddr(clientMacAddr);
			if (plcStatus.getPlatformCode() > 0) {

				mv.addObject("platformCode", plcStatus.getPlatformCode());
			}

		}
		System.out.println("process startProduct remote wk mac=" + remotemac + "," + clientIP);

		mv.addObject("clientmac", remotemac);
		mv.addObject("clientMacAddr", clientMacAddr);

		List<ProductlineWorkstation> wks = productlineWorkstationService.getProductLineWorkstationsForOnline();
		mv.addObject("wks", wks);
		mv.addObject("clientmac", remotemac);
		
		PlineStatus plineStatus= plineStatusService.findByCode("XMHF");
		mv.addObject("longPlatformInDuiduo",plineStatus.getPlatformLongNum());
		mv.addObject("shortPlatformInDuiduo",plineStatus.getPlatformShortNum());
		
		List<TorqueGun>  allGunList = torqueGunService.findAllGunData();
		mv.addObject("gunCodes", allGunList);
		
		
		

		return mv;

	}
   @Autowired
	ProductPlanSwitchgearServiceImpl productSwitchgearService;
    @Autowired
    ProductSeqflowServiceImpl productSeqflowService;
    
    @Autowired
	private NiujuTaskrecordServiceImpl niujuTaskrecordService;
    
    @Autowired
	private NiujuCompleterecordServiceImpl niujuCompleterecordService;
    
    @Autowired
    XMHFWebservice sapWebservice;
	@RequestMapping(value = "/startInstallation.ef")
	@ResponseBody
	
	public synchronized String startInstallation(
			HttpServletRequest request) {
		int niujuflag = 1;
		User user = (User) (request.getSession().getAttribute("user"));
		if (user == null) {
			Result result = new Result("User.Expired");
			result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		String wkaddr = request.getParameter("wkmacAddr");
		System.out.println("start confirm install ****wkmacAddr=" + wkaddr);
		if (StringUtils.isBlank(wkaddr)) {
			Result result = new Result("no.station");
			result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		int onlineMacaddr = Integer.valueOf(wkaddr);
		int platformCode =Integer.valueOf( request.getParameter("platformCode"));
		String  sn1= request.getParameter("productsn1");
        String  sn2= request.getParameter("productsn2");
        String  sn3= request.getParameter("productsn3");
        String  sn4= request.getParameter("productsn4");
        
        if( basDictTypeService.findByCode("OPENNIUJU").getSingleValue().equalsIgnoreCase("Y")) {
        
        //20241128pan niujukakong
		
      		String[] wbss = sn1.split("-");
      		String wbs = wbss[0];

      		NiujuTaskrecord niujuTaskrecord = niujuTaskrecordService.getNiujuTaskrecord(wbs, wkaddr);
      		if(niujuTaskrecord!=null) {
      		String niujuguncodes =  niujuTaskrecord.getGuncode();
      		
      		String[] guncodes = niujuguncodes.split(",");
      		if(guncodes!=null) {
      		for (String item : guncodes) {
      			System.out.println("guncodes:"+item);
      			TorqueGun torqueGun = torqueGunService.findByCode(item);
      		
      			if(torqueGun.getGunStatus().equalsIgnoreCase("3")) {
      				//String writeResult = writeFile(torqueGun,"0020","0042","0010");//任务完成确认 将枪启动
      				
      				String writeResult = writecommand(torqueGun,"0020","0042","0010");//任务完成确认 将枪启动
      				
      				
      				if (!writeResult.equalsIgnoreCase("success")) {
     					Result result = new Result();
     					result.setResultCode(Result.Success);
    					result.setMessage("命令下发失败，清除任务重新下发");
    					return com.alibaba.fastjson.JSON.toJSONString(result);
    				}
      				NiujuCompleterecord niujuCompleterecord = new NiujuCompleterecord();
      				niujuCompleterecord.setSn(sn1);
      				niujuCompleterecord.setTaskGun(item);
      				niujuCompleterecord.setNiujutask(torqueGun.getCurrentJob());
      				niujuCompleterecord.setSeqcode(wkaddr);
      				niujuCompleterecord.setTaskComplete(1);
      				niujuCompleterecordService.addNiujuCompleterecord(niujuCompleterecord);
      				
      				
      				torqueGun.setJobSrewnum(0);
    	    		torqueGun.setCurrentProductsn("");
    	    		torqueGun.setCurrentSeq("");
    	    		torqueGun.setGunJobnum("");
    	    		torqueGun.setGunStatus("1");
    	    		torqueGun.setCurrentJob("");
    	    		torqueGunService.updateTorqueGun(torqueGun);
      				
      				
      			}else {
    				System.err.println(item+"扭矩任务未完成");
    				niujuflag = 0;
    				
    			}
      			
      			int i =0;
    			try {
    				Thread.sleep(300);
    				i++;
    				if (i == 30) {
    					break;
    				}
    			} catch (InterruptedException e) {
    				// TODO Auto-generated catch block
    				e.printStackTrace();
    			
    			}
      			
      			
      		}
      		if(niujuflag < 1) {
    			Result result = new Result();
    			result.setResultCode(Result.Failed);
    			result.setMessage("扭矩枪任务未执行完请确认，如异常已经处理点击异常开机强制扭矩任务完成");
    			return com.alibaba.fastjson.JSON.toJSONString(result);
    		}
      		
      		}
      		}else {
      			System.out.println("no niujutask");
      			//resetniujutask(sn1,wkaddr);
      		}
      		
      		//end 20241101pan niujukakong
        
        }
        
        
        System.out.println("start product sn1="+sn1 +",sn2="+sn2+",sn3="+sn3 +".platform="+platformCode);
		LoadProduct loadProduct1= loadProductService.getByPlatformAndSn(platformCode, sn1);
		if(loadProduct1!=null) {
			/***need check the status **/
			if(loadProduct1.getOnlineMacaddr()==onlineMacaddr ) {
				/**need check the productline power off **/
				System.out.println("case 11");
				String workflows= getWorkFlows(loadProduct1.getProductType());   
			       String[] nextarr= workflows.split(";");
			       String nextwks=nextarr[0];
				checkAndUpdateNextSeq_Poweroff(onlineMacaddr,sn1,nextwks);
				Result result = new Result("AlreadyConfirm");
				result.setMessage(getLocalMessage(result.getResultCode()));
				return com.alibaba.fastjson.JSON.toJSONString(result);
			}
		}
		 System.out.println("start product 2 sn1="+sn1 +",sn2="+sn2+",sn3="+sn3 +".platform="+platformCode);
			
		LoadProduct loadProduct2= loadProductService.getByPlatformAndSn(platformCode, sn2);
		if(loadProduct2!=null) {
			if(loadProduct2.getOnlineMacaddr()==onlineMacaddr ) {
				System.out.println("case 21");
				Result result = new Result("AlreadyConfirm");
				result.setMessage(getLocalMessage(result.getResultCode()));
				return com.alibaba.fastjson.JSON.toJSONString(result);
			}
		}
		 System.out.println("start product 22 sn1="+sn1 +",sn2="+sn2+",sn3="+sn3 +".platform="+platformCode);
			
		LoadProduct loadProduct3= loadProductService.getByPlatformAndSn(platformCode, sn3);
		if(loadProduct3!=null) {
			if(loadProduct3.getOnlineMacaddr()==onlineMacaddr ) {
				System.out.println("case 23");
				Result result = new Result("AlreadyConfirm");
				result.setMessage(getLocalMessage(result.getResultCode()));
				return com.alibaba.fastjson.JSON.toJSONString(result);
			}
		}
		
		LoadProduct loadProduct4= loadProductService.getByPlatformAndSn(platformCode, sn4);
		if(loadProduct4!=null) {
			if(loadProduct3.getOnlineMacaddr()==onlineMacaddr ) {
				System.out.println("case 24");
				Result result = new Result("AlreadyConfirm");
				result.setMessage(getLocalMessage(result.getResultCode()));
				return com.alibaba.fastjson.JSON.toJSONString(result);
			}
		}
		
		
		 System.out.println("start product  3   sn1="+sn1 +",sn2="+sn2+",sn3="+sn3 +".platform="+platformCode);
			
		if (loadProductService.haveUncomplete(onlineMacaddr)) {
			LoadProduct lp=loadProductService.getOneLoadProductByMac(onlineMacaddr);
			if(lp.getPlatformCode()!=platformCode) {
				/*** add by clark ,20211224,avoid platform move by manual **/
				loadProductService.updateLoadProductReaded(lp.getPlatformCode(),onlineMacaddr);
			}else {
				/**** 已经上线，但还没被PLC行驶前进的*,禁止新加入 ***/
				Result result = new Result("container.NotStarted");
				result.setMessage(getLocalMessage(result.getResultCode()));
				return com.alibaba.fastjson.JSON.toJSONString(result);
			}
		}
		
		
        
		 System.out.println("start product 4 sn1="+sn1 +",sn2="+sn2+",sn3="+sn3 +".platform="+platformCode);
			
        
        ProductPlanSwitchgear item1 = productSwitchgearService.findByCode(sn1);
        ProductPlanSwitchgear item2 = productSwitchgearService.findByCode(sn2);
        ProductPlanSwitchgear item3 = productSwitchgearService.findByCode(sn3);
        ProductPlanSwitchgear item4 = productSwitchgearService.findByCode(sn4);
        if(item1!=null && item2!=null) {
        	 if(!item1.getCategory().equalsIgnoreCase(item2.getCategory())) {
          	   Result result =new Result("CategoryNotSameInPlatform");
          	   result.setMessage(getLocalMessage(result.getResultCode()));
         	  return com.alibaba.fastjson.JSON.toJSONString(result);
          }
        }
        if(item1!=null && item3!=null) {
       	 if(!item1.getCategory().equalsIgnoreCase(item3.getCategory())) {
         	   Result result =new Result("CategoryNotSameInPlatform");
         	   result.setMessage(getLocalMessage(result.getResultCode()));
        	      return com.alibaba.fastjson.JSON.toJSONString(result);
         }
       }
        
        if(item2!=null && item3!=null) {
          	 if(!item2.getCategory().equalsIgnoreCase(item3.getCategory())) {
            	   Result result =new Result("CategoryNotSameInPlatform");
            	   result.setMessage(getLocalMessage(result.getResultCode()));
           	      return com.alibaba.fastjson.JSON.toJSONString(result);
            }
          }
        if(item3!=null && item4!=null) {
         	 if(!item3.getCategory().equalsIgnoreCase(item4.getCategory())) {
           	   Result result =new Result("CategoryNotSameInPlatform");
           	   result.setMessage(getLocalMessage(result.getResultCode()));
          	      return com.alibaba.fastjson.JSON.toJSONString(result);
           }
         }
       
        String bars[] = request.getParameterValues("scanbar");
        System.out.println("bar:"+bars);
        System.out.println("sn="+sn1+",sn2="+sn2+",sn3="+sn3+",sn4="+sn4+",platform="+platformCode);
        loadProductService.deletePlatforms(platformCode);
        System.out.println("start product sn5="+sn1 +",sn2="+sn2+",sn3="+sn3 +".platform="+platformCode);
		
        String workflows= getWorkFlows(item1.getCategory());
        
       String[] nextarr= workflows.split(";");
       String nextwks=nextarr[0];
       
       //System.out.println("material:"+bars.toString());
       
       
		
        saveSnToPlatform(sn1, platformCode,workflows,user.getUserCode(),onlineMacaddr, bars,user);
        saveSnToPlatform(sn2, platformCode,workflows,user.getUserCode(),onlineMacaddr, bars,user);
        saveSnToPlatform(sn3, platformCode,workflows,user.getUserCode(),onlineMacaddr, bars,user);
        saveSnToPlatform(sn4, platformCode,workflows,user.getUserCode(),onlineMacaddr, bars,user);
       
        sendPlcPlatform(onlineMacaddr,platformCode);
        BasDictType mesControl = basDictTypeService.findByCode("UPLOAD_MES");
        if(mesControl.getSingleValue().equalsIgnoreCase("Y")) {
		
        updateStartToSAPMES(item1,sn1);
        updateStartToSAPMES(item2,sn2);
        updateStartToSAPMES(item3,sn3);
        }
        
//        if(item1!=null) {
//        	      setNextSeqcode(item1,onlineMacaddr,nextwks);
//        }else  if(item2!=null){
//        	    setNextSeqcode(item2,onlineMacaddr,nextwks);
//        }else if(item3!=null){
//          	setNextSeqcode(item3,onlineMacaddr,nextwks);
//        }
        List<ProductPlanSwitchgear> items = Arrays.asList(item1, item2, item3);

        for (ProductPlanSwitchgear item : items) {
            if (item != null) {
                setNextSeqcode(item, onlineMacaddr, nextwks);
                break;
            }
        }

        System.out.println("start product sn1="+sn1 +",sn2="+sn2+",sn3="+sn3 +".platform="+platformCode);
		
		
		Result result= new Result(Result.Success);
		result.setMessage(getLocalMessage(result.getResultCode()));
		
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}
	//write plc task to sql
	@Autowired
	PlctaskServiceImpl plctaskService;
	private void sendPlcPlatform(int onlineMacaddr, int platformCode) {
		
		int pos1= onlineMacaddr*4-2;
		int pos2=pos1+1;
		Plctask task1=new Plctask();
		task1.setBytepos(pos1);
		task1.setBytevalue((byte)(platformCode/256));
		plctaskService.addPlctask(task1);
		
		Plctask task2=new Plctask();
		task2.setBytepos(pos2);
		task2.setBytevalue((byte)(platformCode%256));
		plctaskService.addPlctask(task2);
		
	}
	


	private String getWorkFlowsrebind(String category,int maddr) {
		if(category.equalsIgnoreCase("1"))category="C-GIS";
		if(category.equalsIgnoreCase("2"))category="HWG";
		if(category.equalsIgnoreCase("3"))category="HWPT";
		Sroute sroute=srouteService.findByCode(category);
		StringBuffer  bf=new StringBuffer();
		/*if(sroute.getWkip1()>0) {
			bf.append(sroute.getWkip1());
			bf.append(sroute.getWkip1St());
			bf.append(";");
		}*/
		
		System.err.println("maddr:"+maddr);
		
		
		
		if(sroute.getWkip2()>0) {
			 String[] elements = sroute.getWkip2St().substring(1, sroute.getWkip2St().length() - 1).split(",");
		        List<Integer> list = Arrays.stream(elements)
		                                   .map(Integer::parseInt)
		                                   .collect(Collectors.toList());
		    boolean contains = list.contains(maddr);
		    System.err.println("contains2:"+contains);
		    if(contains) {
		    	bf.append(sroute.getWkip2());
				bf.append(sroute.getWkip2St());
				bf.append(";");
				
				  if(sroute.getWkip3()>0) {
						bf.append(sroute.getWkip3());
						bf.append(sroute.getWkip3St());
						bf.append(";");
					}
					if(sroute.getWkip4()>0) {
						bf.append(sroute.getWkip4());
						bf.append(sroute.getWkip4St());
						bf.append(";");
					}
					
					if(sroute.getWkip5()>0) {
						bf.append(sroute.getWkip5());
						bf.append(sroute.getWkip5St());
						bf.append(";");
					}
					if(sroute.getWkip6()>0) {
						bf.append(sroute.getWkip6());
						bf.append(sroute.getWkip6St());
						bf.append(";");
					}
					if(sroute.getWkip7()>0) {
						bf.append(sroute.getWkip7());
						bf.append(sroute.getWkip7St());
						bf.append(";");
					}
					if(sroute.getWkip8()>0) {
						bf.append(sroute.getWkip8());
						bf.append(sroute.getWkip8St());
						bf.append(";");
					}
					if(sroute.getWkip9()>0) {
						bf.append(sroute.getWkip9());
						bf.append(sroute.getWkip9St());
						bf.append(";");
					}
					if(sroute.getWkip10()>0) {
						bf.append(sroute.getWkip10());
						bf.append(sroute.getWkip10St());
						bf.append(";");
					}
					if(sroute.getWkip11()>0) {
						bf.append(sroute.getWkip11());
						bf.append(sroute.getWkip11St());
						bf.append(";");
					}
					if(sroute.getWkip12()>0) {
						bf.append(sroute.getWkip12());
						bf.append(sroute.getWkip12St());
						bf.append(";");
					}
					if(sroute.getWkip13()>0) {
						bf.append(sroute.getWkip13());
						bf.append(sroute.getWkip13St());
						bf.append(";");
					}
					if(sroute.getWkip14()>0) {
						bf.append(sroute.getWkip14());
						bf.append(sroute.getWkip14St());
						bf.append(";");
					}
					return bf.toString();
		    }

		}
		
		
		if(sroute.getWkip3()>0) {
			 String[] elements = sroute.getWkip3St().substring(1, sroute.getWkip3St().length() - 1).split(",");
		        List<Integer> list = Arrays.stream(elements)
		                                   .map(Integer::parseInt)
		                                   .collect(Collectors.toList());

		    boolean contains = list.contains(maddr);
		    System.err.println("contains3:"+contains);
		    if(contains) {
		    	bf.append(sroute.getWkip3());
				bf.append(sroute.getWkip3St());
				bf.append(";");
				
				if(sroute.getWkip4()>0) {
					bf.append(sroute.getWkip4());
					bf.append(sroute.getWkip4St());
					bf.append(";");
				}
				
				if(sroute.getWkip5()>0) {
					bf.append(sroute.getWkip5());
					bf.append(sroute.getWkip5St());
					bf.append(";");
				}
				if(sroute.getWkip6()>0) {
					bf.append(sroute.getWkip6());
					bf.append(sroute.getWkip6St());
					bf.append(";");
				}
				if(sroute.getWkip7()>0) {
					bf.append(sroute.getWkip7());
					bf.append(sroute.getWkip7St());
					bf.append(";");
				}
				if(sroute.getWkip8()>0) {
					bf.append(sroute.getWkip8());
					bf.append(sroute.getWkip8St());
					bf.append(";");
				}
				if(sroute.getWkip9()>0) {
					bf.append(sroute.getWkip9());
					bf.append(sroute.getWkip9St());
					bf.append(";");
				}
				if(sroute.getWkip10()>0) {
					bf.append(sroute.getWkip10());
					bf.append(sroute.getWkip10St());
					bf.append(";");
				}
				if(sroute.getWkip11()>0) {
					bf.append(sroute.getWkip11());
					bf.append(sroute.getWkip11St());
					bf.append(";");
				}
				if(sroute.getWkip12()>0) {
					bf.append(sroute.getWkip12());
					bf.append(sroute.getWkip12St());
					bf.append(";");
				}
				if(sroute.getWkip13()>0) {
					bf.append(sroute.getWkip13());
					bf.append(sroute.getWkip13St());
					bf.append(";");
				}
				if(sroute.getWkip14()>0) {
					bf.append(sroute.getWkip14());
					bf.append(sroute.getWkip14St());
					bf.append(";");
				}
				
				return bf.toString();
				
		    }
		    
			
		}
		
		
		if(sroute.getWkip4()>0) {
			 String[] elements = sroute.getWkip4St().substring(1, sroute.getWkip4St().length() - 1).split(",");
		        List<Integer> list = Arrays.stream(elements)
		                                   .map(Integer::parseInt)
		                                   .collect(Collectors.toList());

		    boolean contains = list.contains(maddr);
		    System.err.println("contains4:"+contains);
		    if(contains) {
		    	bf.append(sroute.getWkip4());
				bf.append(sroute.getWkip4St());
				bf.append(";");
				
				
				if(sroute.getWkip5()>0) {
					bf.append(sroute.getWkip5());
					bf.append(sroute.getWkip5St());
					bf.append(";");
				}
				if(sroute.getWkip6()>0) {
					bf.append(sroute.getWkip6());
					bf.append(sroute.getWkip6St());
					bf.append(";");
				}
				if(sroute.getWkip7()>0) {
					bf.append(sroute.getWkip7());
					bf.append(sroute.getWkip7St());
					bf.append(";");
				}
				if(sroute.getWkip8()>0) {
					bf.append(sroute.getWkip8());
					bf.append(sroute.getWkip8St());
					bf.append(";");
				}
				if(sroute.getWkip9()>0) {
					bf.append(sroute.getWkip9());
					bf.append(sroute.getWkip9St());
					bf.append(";");
				}
				if(sroute.getWkip10()>0) {
					bf.append(sroute.getWkip10());
					bf.append(sroute.getWkip10St());
					bf.append(";");
				}
				if(sroute.getWkip11()>0) {
					bf.append(sroute.getWkip11());
					bf.append(sroute.getWkip11St());
					bf.append(";");
				}
				if(sroute.getWkip12()>0) {
					bf.append(sroute.getWkip12());
					bf.append(sroute.getWkip12St());
					bf.append(";");
				}
				if(sroute.getWkip13()>0) {
					bf.append(sroute.getWkip13());
					bf.append(sroute.getWkip13St());
					bf.append(";");
				}
				if(sroute.getWkip14()>0) {
					bf.append(sroute.getWkip13());
					bf.append(sroute.getWkip13St());
					bf.append(";");
				}
				return bf.toString();
				
		    }

		}
		
		if(sroute.getWkip5()>0) {
			 String[] elements = sroute.getWkip5St().substring(1, sroute.getWkip5St().length() - 1).split(",");
		        List<Integer> list = Arrays.stream(elements)
		                                   .map(Integer::parseInt)
		                                   .collect(Collectors.toList());

		    boolean contains = list.contains(maddr);
		    if(contains) {
		    	bf.append(sroute.getWkip5());
				bf.append(sroute.getWkip5St());
				bf.append(";");
				
				
				if(sroute.getWkip6()>0) {
					bf.append(sroute.getWkip6());
					bf.append(sroute.getWkip6St());
					bf.append(";");
				}
				if(sroute.getWkip7()>0) {
					bf.append(sroute.getWkip7());
					bf.append(sroute.getWkip7St());
					bf.append(";");
				}
				if(sroute.getWkip8()>0) {
					bf.append(sroute.getWkip8());
					bf.append(sroute.getWkip8St());
					bf.append(";");
				}
				if(sroute.getWkip9()>0) {
					bf.append(sroute.getWkip9());
					bf.append(sroute.getWkip9St());
					bf.append(";");
				}
				if(sroute.getWkip10()>0) {
					bf.append(sroute.getWkip10());
					bf.append(sroute.getWkip10St());
					bf.append(";");
				}
				if(sroute.getWkip11()>0) {
					bf.append(sroute.getWkip11());
					bf.append(sroute.getWkip11St());
					bf.append(";");
				}
				if(sroute.getWkip12()>0) {
					bf.append(sroute.getWkip12());
					bf.append(sroute.getWkip12St());
					bf.append(";");
				}
				if(sroute.getWkip13()>0) {
					bf.append(sroute.getWkip13());
					bf.append(sroute.getWkip13St());
					bf.append(";");
				}
				if(sroute.getWkip14()>0) {
					bf.append(sroute.getWkip13());
					bf.append(sroute.getWkip13St());
					bf.append(";");
				}
				return bf.toString();
				
		    }
		    
			
		}
		
		
		if(sroute.getWkip6()>0) {
			 String[] elements = sroute.getWkip6St().substring(1, sroute.getWkip6St().length() - 1).split(",");
		        List<Integer> list = Arrays.stream(elements)
		                                   .map(Integer::parseInt)
		                                   .collect(Collectors.toList());

		    boolean contains = list.contains(maddr);
		    if(contains) {
		    	bf.append(sroute.getWkip6());
				bf.append(sroute.getWkip6St());
				bf.append(";");
				
				if(sroute.getWkip7()>0) {
					bf.append(sroute.getWkip7());
					bf.append(sroute.getWkip7St());
					bf.append(";");
				}
				if(sroute.getWkip8()>0) {
					bf.append(sroute.getWkip8());
					bf.append(sroute.getWkip8St());
					bf.append(";");
				}
				if(sroute.getWkip9()>0) {
					bf.append(sroute.getWkip9());
					bf.append(sroute.getWkip9St());
					bf.append(";");
				}
				if(sroute.getWkip10()>0) {
					bf.append(sroute.getWkip10());
					bf.append(sroute.getWkip10St());
					bf.append(";");
				}
				if(sroute.getWkip11()>0) {
					bf.append(sroute.getWkip11());
					bf.append(sroute.getWkip11St());
					bf.append(";");
				}
				if(sroute.getWkip12()>0) {
					bf.append(sroute.getWkip12());
					bf.append(sroute.getWkip12St());
					bf.append(";");
				}
				if(sroute.getWkip13()>0) {
					bf.append(sroute.getWkip13());
					bf.append(sroute.getWkip13St());
					bf.append(";");
				}
				if(sroute.getWkip14()>0) {
					bf.append(sroute.getWkip13());
					bf.append(sroute.getWkip13St());
					bf.append(";");
				}
				return bf.toString();
		    }

		}
		
		
		if(sroute.getWkip7()>0) {
			 String[] elements = sroute.getWkip7St().substring(1, sroute.getWkip7St().length() - 1).split(",");
		        List<Integer> list = Arrays.stream(elements)
		                                   .map(Integer::parseInt)
		                                   .collect(Collectors.toList());

		    boolean contains = list.contains(maddr);
		    if(contains) {
		    	bf.append(sroute.getWkip7());
				bf.append(sroute.getWkip7St());
				bf.append(";");
				
				if(sroute.getWkip8()>0) {
					bf.append(sroute.getWkip8());
					bf.append(sroute.getWkip8St());
					bf.append(";");
				}
				if(sroute.getWkip9()>0) {
					bf.append(sroute.getWkip9());
					bf.append(sroute.getWkip9St());
					bf.append(";");
				}
				if(sroute.getWkip10()>0) {
					bf.append(sroute.getWkip10());
					bf.append(sroute.getWkip10St());
					bf.append(";");
				}
				if(sroute.getWkip11()>0) {
					bf.append(sroute.getWkip11());
					bf.append(sroute.getWkip11St());
					bf.append(";");
				}
				if(sroute.getWkip12()>0) {
					bf.append(sroute.getWkip12());
					bf.append(sroute.getWkip12St());
					bf.append(";");
				}
				if(sroute.getWkip13()>0) {
					bf.append(sroute.getWkip13());
					bf.append(sroute.getWkip13St());
					bf.append(";");
				}
				if(sroute.getWkip14()>0) {
					bf.append(sroute.getWkip13());
					bf.append(sroute.getWkip13St());
					bf.append(";");
				}
				return bf.toString();
			    
				
		    }
		    
		    
		}
		
		
		if(sroute.getWkip8()>0) {
			 String[] elements = sroute.getWkip8St().substring(1, sroute.getWkip8St().length() - 1).split(",");
		        List<Integer> list = Arrays.stream(elements)
		                                   .map(Integer::parseInt)
		                                   .collect(Collectors.toList());

		    boolean contains = list.contains(maddr);
		    if(contains) {
		    	bf.append(sroute.getWkip8());
				bf.append(sroute.getWkip8St());
				bf.append(";");
				
				
				if(sroute.getWkip9()>0) {
					bf.append(sroute.getWkip9());
					bf.append(sroute.getWkip9St());
					bf.append(";");
				}
				if(sroute.getWkip10()>0) {
					bf.append(sroute.getWkip10());
					bf.append(sroute.getWkip10St());
					bf.append(";");
				}
				if(sroute.getWkip11()>0) {
					bf.append(sroute.getWkip11());
					bf.append(sroute.getWkip11St());
					bf.append(";");
				}
				if(sroute.getWkip12()>0) {
					bf.append(sroute.getWkip12());
					bf.append(sroute.getWkip12St());
					bf.append(";");
				}
				if(sroute.getWkip13()>0) {
					bf.append(sroute.getWkip13());
					bf.append(sroute.getWkip13St());
					bf.append(";");
				}
				if(sroute.getWkip14()>0) {
					bf.append(sroute.getWkip13());
					bf.append(sroute.getWkip13St());
					bf.append(";");
				}
				return bf.toString();
		    }
		    
		    
		}
		
		
		if(sroute.getWkip9()>0) {
			 String[] elements = sroute.getWkip9St().substring(1, sroute.getWkip9St().length() - 1).split(",");
		        List<Integer> list = Arrays.stream(elements)
		                                   .map(Integer::parseInt)
		                                   .collect(Collectors.toList());

		    boolean contains = list.contains(maddr);
		    if(contains) {
		    	bf.append(sroute.getWkip9());
				bf.append(sroute.getWkip9St());
				bf.append(";");
				
				
				
		    }
		    
		    
		    
		}
		if(sroute.getWkip10()>0) {
			 String[] elements = sroute.getWkip10St().substring(1, sroute.getWkip10St().length() - 1).split(",");
		        List<Integer> list = Arrays.stream(elements)
		                                   .map(Integer::parseInt)
		                                   .collect(Collectors.toList());

		    boolean contains = list.contains(maddr);
		    if(contains) {
		    	bf.append(sroute.getWkip10());
				bf.append(sroute.getWkip10St());
				bf.append(";");
				
				if(sroute.getWkip11()>0) {
					bf.append(sroute.getWkip11());
					bf.append(sroute.getWkip11St());
					bf.append(";");
				}
				if(sroute.getWkip12()>0) {
					bf.append(sroute.getWkip12());
					bf.append(sroute.getWkip12St());
					bf.append(";");
				}
				if(sroute.getWkip13()>0) {
					bf.append(sroute.getWkip13());
					bf.append(sroute.getWkip13St());
					bf.append(";");
				}
				if(sroute.getWkip14()>0) {
					bf.append(sroute.getWkip13());
					bf.append(sroute.getWkip13St());
					bf.append(";");
				}
				return bf.toString();
		    }
		 
			
		    
		    
		}
		if(sroute.getWkip11()>0) {
			 String[] elements = sroute.getWkip11St().substring(1, sroute.getWkip11St().length() - 1).split(",");
		        List<Integer> list = Arrays.stream(elements)
		                                   .map(Integer::parseInt)
		                                   .collect(Collectors.toList());

		    boolean contains = list.contains(maddr);
		    if(contains) {
		    	bf.append(sroute.getWkip11());
				bf.append(sroute.getWkip11St());
				bf.append(";");
				
				if(sroute.getWkip12()>0) {
					bf.append(sroute.getWkip12());
					bf.append(sroute.getWkip12St());
					bf.append(";");
				}
				if(sroute.getWkip13()>0) {
					bf.append(sroute.getWkip13());
					bf.append(sroute.getWkip13St());
					bf.append(";");
				}
				if(sroute.getWkip14()>0) {
					bf.append(sroute.getWkip13());
					bf.append(sroute.getWkip13St());
					bf.append(";");
				}
				return bf.toString();
				
		    }

			
		}
		
		if(sroute.getWkip12()>0) {
			 String[] elements = sroute.getWkip12St().substring(1, sroute.getWkip12St().length() - 1).split(",");
		        List<Integer> list = Arrays.stream(elements)
		                                   .map(Integer::parseInt)
		                                   .collect(Collectors.toList());

		    boolean contains = list.contains(maddr);
		    if(contains) {
		    	bf.append(sroute.getWkip12());
				bf.append(sroute.getWkip12St());
				bf.append(";");
				
				 if(sroute.getWkip13()>0) {
						bf.append(sroute.getWkip13());
						bf.append(sroute.getWkip13St());
						bf.append(";");
					}
					if(sroute.getWkip14()>0) {
						bf.append(sroute.getWkip13());
						bf.append(sroute.getWkip13St());
						bf.append(";");
					}
					return bf.toString();
				
		    }
		    
		   
		}
		if(sroute.getWkip13()>0) {
			 String[] elements = sroute.getWkip13St().substring(1, sroute.getWkip13St().length() - 1).split(",");
		        List<Integer> list = Arrays.stream(elements)
		                                   .map(Integer::parseInt)
		                                   .collect(Collectors.toList());

		    boolean contains = list.contains(maddr);
		    if(contains) {
		    	bf.append(sroute.getWkip13());
				bf.append(sroute.getWkip13St());
				bf.append(";");
				
				if(sroute.getWkip14()>0) {
					bf.append(sroute.getWkip13());
					bf.append(sroute.getWkip13St());
					bf.append(";");
				}
			    return bf.toString();
		    }
		    
		}
		if(sroute.getWkip14()>0) {
			 String[] elements = sroute.getWkip14St().substring(1, sroute.getWkip14St().length() - 1).split(",");
		        List<Integer> list = Arrays.stream(elements)
		                                   .map(Integer::parseInt)
		                                   .collect(Collectors.toList());

		    boolean contains = list.contains(maddr);
		    if(contains) {
		    	bf.append(sroute.getWkip14());
				bf.append(sroute.getWkip14St());
				bf.append(";");
		    }
		   
		}
		 return bf.toString();
		
	}

	@Autowired
	SrouteServiceImpl srouteService;
	private String getWorkFlows(String category) {
		if(category.equalsIgnoreCase("1"))category="C-GIS";
		if(category.equalsIgnoreCase("2"))category="HWG";
		Sroute sroute=srouteService.findByCode(category);
		StringBuffer  bf=new StringBuffer();
		/*if(sroute.getWkip1()>0) {
			bf.append(sroute.getWkip1());
			bf.append(sroute.getWkip1St());
			bf.append(";");
		}*/
		if(sroute.getWkip2()>0) {
			bf.append(sroute.getWkip2());
			bf.append(sroute.getWkip2St());
			bf.append(";");
		}
		if(sroute.getWkip3()>0) {
			bf.append(sroute.getWkip3());
			bf.append(sroute.getWkip3St());
			bf.append(";");
		}
		if(sroute.getWkip4()>0) {
			bf.append(sroute.getWkip4());
			bf.append(sroute.getWkip4St());
			bf.append(";");
		}
		
		if(sroute.getWkip5()>0) {
			bf.append(sroute.getWkip5());
			bf.append(sroute.getWkip5St());
			bf.append(";");
		}
		if(sroute.getWkip6()>0) {
			bf.append(sroute.getWkip6());
			bf.append(sroute.getWkip6St());
			bf.append(";");
		}
		if(sroute.getWkip7()>0) {
			bf.append(sroute.getWkip7());
			bf.append(sroute.getWkip7St());
			bf.append(";");
		}
		if(sroute.getWkip8()>0) {
			bf.append(sroute.getWkip8());
			bf.append(sroute.getWkip8St());
			bf.append(";");
		}
		if(sroute.getWkip9()>0) {
			bf.append(sroute.getWkip9());
			bf.append(sroute.getWkip9St());
			bf.append(";");
		}
		if(sroute.getWkip10()>0) {
			bf.append(sroute.getWkip10());
			bf.append(sroute.getWkip10St());
			bf.append(";");
		}
		if(sroute.getWkip11()>0) {
			bf.append(sroute.getWkip11());
			bf.append(sroute.getWkip11St());
			bf.append(";");
		}
		if(sroute.getWkip12()>0) {
			bf.append(sroute.getWkip12());
			bf.append(sroute.getWkip12St());
			bf.append(";");
		}
		if(sroute.getWkip13()>0) {
			bf.append(sroute.getWkip13());
			bf.append(sroute.getWkip13St());
			bf.append(";");
		}
		
		if(sroute.getWkip14()>0) {
			bf.append(sroute.getWkip14());
			bf.append(sroute.getWkip14St());
			bf.append(";");
		}
		return bf.toString();
	}

	private void updateStartToSAPMES(ProductPlanSwitchgear detail,String sn) {
		if(StringUtils.isBlank(sn))return;
		if(detail==null)return;
		if(detail.getCreateBy().equalsIgnoreCase("SAPMes")) {
			/***add send DQS breaker complete ,20230910 ,clark***/
			if(detail.getCategory().equalsIgnoreCase("DQS"))
			sendCompleteDQSBreakerToSAP(detail.getCode());
			SAPResponse rep=sapWebservice.sendStartEnd("start", detail.getSerialCode(), detail.getCode(),detail.getWbs(),"PA302","583-054-1350");
			if(!rep.getCode().equalsIgnoreCase("0")) {
				Result result = new Result(Result.Success);
				result.setMessage(rep.getMessage());
				//return com.alibaba.fastjson.JSON.toJSONString(result);
			}
			//System.out.println("start rep="+rep.getCode()+","+rep.getMessage());
		}
		
	}
	/***add by clark ,20230910 **/
   @Autowired
   ProductPlanBreakerServiceImpl productPlanBreakerService;
	private void sendCompleteDQSBreakerToSAP(String code) {
		List<ProductPlanBreaker> list=productPlanBreakerService.getByparentCode(code);
		for(ProductPlanBreaker detail:list) {
		SAPResponse rep=sapWebservice.sendStartEnd("end", detail.getSerialCode(), detail.getCode(),detail.getWbs(),"PA301","583-054-1350");
		if(!rep.getCode().equalsIgnoreCase("0")) {
			Result result = new Result(Result.Success);
			result.setMessage(rep.getMessage());
			//return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		}
		
	}

	/**need check the workstation,2022/1/5 ,clark **/
	private void checkAndUpdateNextSeq_Poweroff(int onlineMacaddr, String serialNo,String nextwks) {
		ProductPlanSwitchgear item = productSwitchgearService.findByCode(serialNo);
		setNextSeqcode(item,onlineMacaddr,nextwks);
		
	}

	public void setNextSeqcode( ProductPlanSwitchgear item,int onlineMacaddr,String nextwks) {
		String category=item.getCategory();
		System.out.println("set next seqcode "+ category + ","+onlineMacaddr +","+nextwks);
		if(category.equalsIgnoreCase("1"))category="C-GIS";
		if(category.equalsIgnoreCase("2"))category="HWG";
		if(category.equalsIgnoreCase("C-GIS")) {
           	productlineWorkstationService.updateStationCompleteOK(onlineMacaddr,"S202",202,nextwks);
        }
		if(category.equalsIgnoreCase("HWG")) {
           	productlineWorkstationService.updateStationCompleteOK(onlineMacaddr,"S102",102,nextwks);
        }
        
	}
	public void addProductFlowOnline(String wbs,String sn,int onlineMacaddr, int platformCode, User user) {
		     ProductSeqflow currentFlow= new ProductSeqflow();
		     java.util.Date nowDate=new  java.util.Date();
	        currentFlow.setWbs(wbs);
	        if(platformCode>=2000) {
	          currentFlow.setSeqCode("S101");
	        }else {
	        	currentFlow.setSeqCode("S201");
	        }
	        currentFlow.setNameCn("上线");
	        currentFlow.setFlowIndex(100);
	        currentFlow.setApplyExitTime(nowDate);
	        currentFlow.setCode(sn);
	        currentFlow.setPlatformCode(platformCode);
	        currentFlow.setWkMacAddr(onlineMacaddr);
	        if(onlineMacaddr==1) {
	        	   currentFlow.setWkNamecn("上线1");
	        }
           if(onlineMacaddr==2) {
        	       currentFlow.setWkNamecn("上线2");
	        }
           currentFlow.setEnterTime(nowDate);
           currentFlow.setApplyExitTime(nowDate);
           currentFlow.setOperatorId(user.getUserId());
           currentFlow.setOperatorName(user.getUserNameCN());
           productSeqflowService.addProductSeqflow(currentFlow);
	        
	}
	

	public void saveSnToPlatform(String sn, int platformCode, String workflows,String userCode,int onlineMacaddr,String bars[] , User currentUser) {
		if(StringUtils.isBlank(sn)) {
			return;
		}
		loadProductService.deleteByProductSerialCode(sn);
		productPlanDetailOutputService.deleteBySerialCode(sn);
		
	

		ProductPlanSwitchgear detail = productSwitchgearService.findByCode(sn);
		String planCode = detail.getWbs();
		
		detail.setActualStartDatetime(new Date());
	    detail.setWorkingQty(1);
	    detail.setStatus(ProductPlan.Status_Running);
		productSwitchgearService.updateProductPlanSwitchgear(detail);
		ProductPlanDetailOutput productPlanDetailOutput=new ProductPlanDetailOutput();
		productPlanDetailOutput.setCode(sn);
		productPlanDetailOutput.setPlatformCode(platformCode);
		productPlanDetailOutput.setPlanDetail(detail);
		//productPlanDetailOutput.setProductCode(detail.getProductCode());
		productPlanDetailOutput.setProductCode(detail.getCategory());
		productPlanDetailOutput.setCreateBy(userCode);
		productPlanDetailOutput.setUpdateBy(userCode);
		productPlanDetailOutput.setCreateDatetime(new Date());
		
		detail.setActualStartDatetime(new Date());
		detail.setUpdateBy(userCode);
		productSwitchgearService.updateProductPlanSwitchgear(detail);
		ProductPlan productPlan = productPlanService.findByCode(detail.getWbs());
		if (productPlan.getStatus() == ProductPlan.Status_Approved) {
			productPlan.setStatus(ProductPlan.Status_Running);

			if (productPlan.getActualStartTime() == null) {
				productPlan.setActualStartTime(new Date());

			}
		}

		productPlan.setUpdateBy(userCode);
		productPlan.setUpdateDatetime(new Date());
		productPlanService.updateProductPlan(productPlan);
		productPlanService.updateWorkingQty(productPlan.getCode());

		
		LoadProduct loadProduct = new LoadProduct();
		loadProduct.setOnlineMacaddr(onlineMacaddr);
		loadProduct.setCreateBy(userCode);
		loadProduct.setCreateDatetime(new Date());
		loadProduct.setUpdateBy(userCode);
		loadProduct.setUpdateDatetime(new Date());

		loadProduct.setPlatformCode(productPlanDetailOutput.getPlatformCode());
		//loadProduct.setProductlineCode(productPlan.getProductlineCode());
		loadProduct.setProductlineCode("Y001");
		loadProduct.setSerialCode(productPlanDetailOutput.getCode());
		loadProduct.setProductType(productPlanDetailOutput.getProductCode());
		loadProduct = this.updateLoadProductLatest(loadProduct, detail);
		loadProduct.setWorkstationFlow(workflows);
		loadProductService.addLoadProduct(loadProduct);
		productPlanDetailOutputService.addProductPlanDetailOutput(productPlanDetailOutput);
		updateProductBomList(planCode, detail.getCode(), bars, onlineMacaddr);
		updateProductinstallateList(planCode, detail.getCode(), bars, onlineMacaddr);
		addProductFlowOnline(planCode,sn,onlineMacaddr,platformCode,currentUser);
		
	}

	public LoadProduct updateLoadProductLatest(LoadProduct loadProduct, ProductPlanSwitchgear detail) {
		return loadProduct;
	}

	@Autowired
	ProductBomServiceImpl productBomService;

	private void updateProductBomList(String planCode, String productSn, String[] bars, int pickMacaddr) {
		if (bars == null)
			return;
		System.out.println("planCode=" + planCode + "," + productSn + "," + bars.toString());

		for (String bar : bars) {
			ProductBom item = productBomService.getBySnAndBar(productSn, bar);
			if (item != null) {
				item.setPickMacaddr(pickMacaddr);
				item.setCheckinQty((float) item.getRequiredQty());
				item.setSerialSns(bar);
				item.setUpdateDatetime(new Date());
				productBomService.updateProductBom(item);
			}
		}

	}
	
	@Autowired
	private ProductBominstallServiceImpl productBominstallService;
	
	private void updateProductinstallateList(String planCode, String productSn, String[] bars, int pickMacaddr) {
		if (bars == null)
			return;
		System.out.println("updateProductinstallateList:planCode=" + planCode + "," + productSn + "," + bars.toString());
		
		ProductBominstall bominstall =  productBominstallService.findByCode(productSn);
		
		if(bominstall==null) {
			ProductBominstall bominstallnew = new ProductBominstall();
			StringBuffer sb = new StringBuffer();
			for (String bar : bars) {
				sb.append(bar);
				sb.append(",");
				}
			String bomonline = sb.toString();
			bominstallnew.setCode(productSn);
			bominstallnew.setOline(1);
			bominstallnew.setOlinecode(bomonline);
			bominstallnew.setOlinecode(bomonline);	
			productBominstallService.addProductBominstall(bominstallnew);
			
		}
		else {
		StringBuffer sb = new StringBuffer();
		for (String bar : bars) {
			sb.append(bar);
			sb.append(",");
			}
		String bomonline = sb.toString();
		bominstall.setCode(productSn);
		
		if(pickMacaddr==22||pickMacaddr==23) {
			bominstall.setKaiguan(1);
			bominstall.setKaiguancode(bomonline);
		}else if(pickMacaddr==24||pickMacaddr==25){
			bominstall.setJigou(1);
			bominstall.setJigoucode(bomonline);
		}else if(pickMacaddr==26||pickMacaddr==27){
			bominstall.setTongpai(1);
			bominstall.setTongpaicode(productSn);
		}
		
		productBominstallService.updateProductBominstall(bominstall);
		
		}
		
		}

	
	
	@RequestMapping(value = "/cancelInstallation.ef")
	@ResponseBody
	public synchronized String CancelInstallation(ProductPlanDetailOutput productPlanDetailOutput,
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
		int onlineMacaddr = Integer.valueOf(wkaddr);
		LoadProduct loadProduct=loadProductService.getByOnlineMacaddr(onlineMacaddr);
		
		if(loadProduct.getPlatformCode()!= productPlanDetailOutput.getPlatformCode()) {
			Result result = new Result("PlatformNotSameToOnline");
			result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		if(!loadProduct.getSerialCode().equalsIgnoreCase(productPlanDetailOutput.getCode())) {
			Result result = new Result("ProductNotOnOnlineMac");
			result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		if(loadProduct.getRead()) {
			Result result = new Result("PlatformReadyMove");
			result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		
		int platformCode = productPlanDetailOutput.getPlatformCode();
		String sn = productPlanDetailOutput.getCode();

		loadProductService.deletePlatforms(platformCode);
		
		productPlanDetailOutputService.deleteBySerialCode(sn);

		ProductPlanSwitchgear detail = productSwitchgearService.findByCode(productPlanDetailOutput.getCode());
		String planCode = detail.getWbs();
		detail.setActualStartDatetime(null);
	    detail.setWorkingQty(0);
		productSwitchgearService.updateProductPlanSwitchgear(detail);
		productPlanDetailOutput.setPlanDetail(detail);
		productPlanDetailOutput.setProductCode(detail.getProductCode());
		productPlanDetailOutput.setCreateBy(user.getUserCode());
		productPlanDetailOutput.setUpdateBy(user.getUserCode());
		productPlanDetailOutput.setCreateDatetime(new Date());
		Result result = productPlanDetailOutputService.addProductPlanDetailOutput(productPlanDetailOutput);
		result.setMessage(getLocalMessage("CancelOperationComplete"));
		/** add online date ,20210322 ,clark **/
		detail.setUpdateBy(user.getUserCode());
		productSwitchgearService.updateProductPlanSwitchgear(detail);
		loadProductService.deleteByProductSerialCode(sn);
		ProductPlan productPlan = productPlanService.findByCode(detail.getWbs());
		productPlanService.updateWorkingQty(productPlan.getCode());
		productPlanDetailOutputService.deleteBySerialCode(sn);
		productlineWorkstationService.updateStationIdle(onlineMacaddr);
		
		cancelProductBomOnMac( detail.getCode(),  onlineMacaddr);
		/*
		 * QcProductInfo info = productParametersService.getQcProductInfo(detail);
		 * qcSendService.sendProductInfo(info);
		 */
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}
	
	private void cancelProductBomOnMac(String productSn, int pickMacaddr) {
		
		    productBomService.cancelCheckin(productSn,pickMacaddr);
			
			
		

	}
	@Autowired
    ProductlineSequenceServiceImpl productlineSequenceService;
	@RequestMapping(value = "/rebindProduct.ef")
	@ResponseBody
	public ModelAndView reinstall() {
		ModelAndView mv = new ModelAndView("swprocess/rebindProduct");
		List<ProductlineWorkstation> wks= productlineWorkstationService.getAllAssembleStations();
		 mv.addObject("wks",wks);
	      
	      
		return mv;
		
	}
	
	/** start product online **/
	@RequestMapping(value = "/confirmRebindProduct.ef")
	@ResponseBody
	public synchronized String confirmRebindProduct(HttpServletRequest request) {
		User user = (User) (request.getSession().getAttribute("user"));
		if (user == null) {
			Result result = new Result("User.Expired");
			result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		String wkaddr = request.getParameter("wkmacAddr");
		System.out.println("start confirm install ****wkmacAddr=" + wkaddr);
		if (StringUtils.isBlank(wkaddr)) {
			Result result = new Result("no.station");
			result.setMessage(getLocalMessage(result.getResultCode()));
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		int onlineMacaddr = Integer.valueOf(wkaddr);
		int platformCode =Integer.valueOf( request.getParameter("platformCode"));
		String  sn1= request.getParameter("productsn1");
        String  sn2= request.getParameter("productsn2");
        String  sn3= request.getParameter("productsn3");
        String  sn4= request.getParameter("productsn4");
        
		LoadProduct loadProduct1= loadProductService.getByPlatformAndSn(platformCode, sn1);
		if(loadProduct1!=null) {
			/***need check the status **/
			if(loadProduct1.getOnlineMacaddr()==onlineMacaddr ) {
				/** don't set next seqcode ,2022/01/14 ,clark **/
				//checkAndUpdateNextSeq_Poweroff(onlineMacaddr,sn1);
				Result result = new Result("AlreadyConfirm");
				result.setMessage(getLocalMessage(result.getResultCode()));
				return com.alibaba.fastjson.JSON.toJSONString(result);
			}
		}
		
		LoadProduct loadProduct2= loadProductService.getByPlatformAndSn(platformCode, sn2);
		if(loadProduct2!=null) {
			if(loadProduct2.getOnlineMacaddr()==onlineMacaddr ) {
				Result result = new Result("AlreadyConfirm");
				result.setMessage(getLocalMessage(result.getResultCode()));
				return com.alibaba.fastjson.JSON.toJSONString(result);
			}
		}
		
		LoadProduct loadProduct3= loadProductService.getByPlatformAndSn(platformCode, sn3);
		if(loadProduct3!=null) {
			if(loadProduct3.getOnlineMacaddr()==onlineMacaddr ) {
				Result result = new Result("AlreadyConfirm");
				result.setMessage(getLocalMessage(result.getResultCode()));
				return com.alibaba.fastjson.JSON.toJSONString(result);
			}
		}
        
        ProductPlanSwitchgear item1 = productSwitchgearService.findByCode(sn1);
        ProductPlanSwitchgear item2 = productSwitchgearService.findByCode(sn2);
        ProductPlanSwitchgear item3 = productSwitchgearService.findByCode(sn3);
        ProductPlanSwitchgear item4 = productSwitchgearService.findByCode(sn4);
        if(item1!=null && item2!=null) {
        	 if(!item1.getCategory().equalsIgnoreCase(item2.getCategory())) {
          	   Result result =new Result("CategoryNotSameInPlatform");
          	   result.setMessage(getLocalMessage(result.getResultCode()));
         	  return com.alibaba.fastjson.JSON.toJSONString(result);
          }
        }
        if(item1!=null && item3!=null) {
       	 if(!item1.getCategory().equalsIgnoreCase(item3.getCategory())) {
         	   Result result =new Result("CategoryNotSameInPlatform");
         	   result.setMessage(getLocalMessage(result.getResultCode()));
        	      return com.alibaba.fastjson.JSON.toJSONString(result);
         }
       }
        
        if(item2!=null && item3!=null) {
          	 if(!item2.getCategory().equalsIgnoreCase(item3.getCategory())) {
            	   Result result =new Result("CategoryNotSameInPlatform");
            	   result.setMessage(getLocalMessage(result.getResultCode()));
           	      return com.alibaba.fastjson.JSON.toJSONString(result);
            }
          }
       
        String bars[] = request.getParameterValues("scanbar");
        System.out.println("sn="+sn1+",sn2="+sn2+",sn3="+sn3+",platform="+platformCode);
        loadProductService.deletePlatforms(platformCode);
		
        String workflows= getWorkFlowsrebind(item1.getCategory(),onlineMacaddr);
        
        System.err.println("workflows:"+workflows);

        saveSnToPlatform(sn1, platformCode,workflows,user.getUserCode(),onlineMacaddr, bars,user);
        saveSnToPlatform(sn2, platformCode,workflows,user.getUserCode(),onlineMacaddr, bars,user);
        saveSnToPlatform(sn3, platformCode,workflows,user.getUserCode(),onlineMacaddr, bars,user);
        saveSnToPlatform(sn4, platformCode,workflows,user.getUserCode(),onlineMacaddr, bars,user);
        loadProductService. updateLoadProductReaded(platformCode,onlineMacaddr);
       
		Result result= new Result(Result.Success);
		result.setMessage(getLocalMessage(result.getResultCode()));
		
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}

	

	public String getLocalMessage(String messageCode) {
		Locale myLocale = Locale.SIMPLIFIED_CHINESE;
		ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message", myLocale);
		return bundle.getString(messageCode);
	}

}