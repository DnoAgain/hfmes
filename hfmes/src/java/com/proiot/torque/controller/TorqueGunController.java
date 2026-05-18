package com.proiot.torque.controller;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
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
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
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
import com.proiot.torque.domain.NiujuCompleterecord;
import com.proiot.torque.domain.NiujuTaskrecord;
import com.proiot.torque.domain.TorqueGun;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.torque.service.TorqueGunService;
import com.proiot.torque.service.impl.NiujuCompleterecordServiceImpl;
import com.proiot.torque.service.impl.NiujuTaskrecordServiceImpl;
import com.proiot.torque.service.impl.TorqueGunServiceImpl;
import com.proiot.bas.domain.BasDictData;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.torque.view.TorqueGunListExcelView;
import com.proiot.torque.view.TorqueGunListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/torque")
public class TorqueGunController extends BaseController {
	@Autowired
	private TorqueGunServiceImpl torqueGunService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("TorqueGunController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end TorqueGunController will destory");
	}

	@RequestMapping(value = "/torqueGunList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("torque/torqueGunList");
	    return mv;
		//return "torque/torqueGunList";
	}
	
	@RequestMapping(value = "/confirmGun.ef")
	@ResponseBody 
	public ModelAndView confirmCode(HttpServletRequest request) {
	    ModelAndView mv = new ModelAndView("torque/confirmGunView");

		String gunCode = request.getParameter("gunCode");
		String productsn = request.getParameter("productsn");
		String seqaddr = request.getParameter("seqaddr");
		TorqueGun gunInformation = torqueGunService.findByCode(gunCode);
		if (gunInformation == null) {
			//gunInformation = new TorqueGun();
			return null;
		}
		if (productsn == null||seqaddr==null) {
			//gunInformation = new TorqueGun();
			return null;
		}
		gunInformation.setCurrentSeq(seqaddr);
		gunInformation.setCurrentProductsn(productsn);
		torqueGunService.updateTorqueGun(gunInformation);
		
		System.out.println("gunCode is =" + gunCode);
		mv.addObject("TorqueGun", gunInformation);
		List<BasDictData> macAddrForGun = basDictDataService.getDataListByTypeCode("NJWORKSTATION");
		for (BasDictData data : macAddrForGun) {
	        System.out.println("Code: " + data.getValue() + ", Name: " + data.getNameCn());
	    }
		mv.addObject("SelectMacAddr", macAddrForGun);
	    return mv;
	}
	
	

    @Autowired
	private NiujuTaskrecordServiceImpl niujuTaskrecordService;
	
	
	@RequestMapping(value = "/confirmPset.ef")
	@ResponseBody 
	public void confirmPset(HttpServletRequest request) {
		
		String productsn = request.getParameter("productSn");
		String seqaddr = request.getParameter("seqaddr");
		String wbs = request.getParameter("wbs");
		
		System.err.println("wbs is =" + wbs);
    	NiujuTaskrecord niujuTaskrecord = niujuTaskrecordService.getNiujuTaskrecord(wbs,seqaddr);
    	
    	String task = niujuTaskrecord.getNiujutask();
    	
    	resetniujutask(wbs,seqaddr);
    	
    	String[] tasklist = task.split(",");
    	for(int i=0;i<tasklist.length;i++) {
    		
    		TorqueGun torqueGun = torqueGunService.getniuju(tasklist[i]);
    		
//    		String writeResult = writeFile(torqueGun,"0001","0060","000");
//    		System.err.println("writeResult is =" + writeResult);
//    		if (!writeResult.equalsIgnoreCase("success")) {
//    			torqueGun.setGunStatus("0");
//    			torqueGunService.updateTorqueGun(torqueGun);
//    			
//    		}
//    		torqueGun.setGunStatus("1");
//    		torqueGunService.updateTorqueGun(torqueGun);
    		
    		String jneednum = "";
    		List<BasDictData> jobneednumlist = basDictDataService.getDataListByTypeCode("NJJOBNUMBER",tasklist[i]);
 		    if(jobneednumlist.size()>0) {
 		    	BasDictData jitem=jobneednumlist.get(0);
 		    	System.out.println("job任务:"+task+",任务需要数量"+jitem.getNameCn());
 		    	jneednum = jitem.getNameCn();
 		    	
 		    }
 		
 		   System.err.println("jneednum:"+jneednum);
    		
    		List<BasDictData> psetlist = basDictDataService.getDataListByTypeCode("NIUJUPSET",tasklist[i]);
    		String psetcode = "";
    		 if(psetlist.size()>0) {
    		    	BasDictData psetitem=psetlist.get(0);
    		    	System.out.println("pset:"+psetitem.getNameCn());
    		    	psetcode = psetitem.getNameCn();
    		   }
    		 
    		 System.err.println("psetcode:"+psetcode);
    		 
    		 try {
				Thread.sleep(5000);
			//	String writeResult1 = writeFile(torqueGun,"0018","0010",psetcode);
				
				String writeResult1 = writecommand(torqueGun,"0018","0010",psetcode);
	    		if (!writeResult1.equalsIgnoreCase("success")) {
	    			Result result = new Result();
	    			result.setResultCode(Result.Success);
	    			System.out.println("命令下发失败，清除任务重新下发");
	    			//result.setMessage("命令下发失败，清除任务重新下发");
	    			return;
	    		}
	    		torqueGun.setJobSrewnum(0);
	    		torqueGun.setCurrentProductsn(productsn);
	    		torqueGun.setCurrentSeq(seqaddr);
	    		torqueGun.setGunJobnum(jneednum);
	    		torqueGun.setGunStatus("2");
	    		torqueGun.setCurrentJob(tasklist[i]);
	    		torqueGunService.updateTorqueGun(torqueGun);
	    		
	    		}
			 catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
    	}
    		
    	
	}
	
	@RequestMapping(value = "/getUpdateTorque.ef")
	@ResponseBody 
	public String getUpdateTorque(HttpServletRequest request) {
		String gunCode = request.getParameter("nameCn");	
		TorqueGun updateGun = torqueGunService.findByCode(gunCode);	
		Result result = new Result();
		result.setResultCode(Result.Success);
		result.setMessage(getLocalMessage(Result.Success));
		result.setSimpleObject(updateGun);
		return com.alibaba.fastjson.JSON.toJSONString(result);
	}
	
	
	@RequestMapping(value = "/errorniuju.ef")
	@ResponseBody 
	public String geterrorTorque(HttpServletRequest request) {
		String gunCode = request.getParameter("gunCode");
		System.err.println("gunCode:"+gunCode);
		//String productsn = request.getParameter("productSn");
		String seqaddr = request.getParameter("seqaddr");
		//String wbs = request.getParameter("wbs");
			
		TorqueGun updateGun = torqueGunService.findByCode(gunCode);	
	
		
		//String writeResult = writeFile(updateGun,"0020","0043","0010");//任务完成确认 将枪启动
		
		String writeResult = writecommand(updateGun,"0043","0010","0010");
		
		if (!writeResult.equalsIgnoreCase("success")) {
			Result result = new Result();
			result.setResultCode(Result.Success);
			result.setMessage("命令下发失败，清除任务重新下发");
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		
		updateGun.setGunStatus("3");
		torqueGunService.updateTorqueGun(updateGun);
		
		Result result = new Result();
		result.setResultCode(Result.Success);
		result.setMessage(getLocalMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);
	}
	
	@Autowired
	private NiujuCompleterecordServiceImpl niujuCompleterecordService;
	
	@RequestMapping(value = "/torqueendControl.ef")
	@ResponseBody 
	public String torqueCancelControl(HttpServletRequest request) {
		String gunCode = request.getParameter("gunCode");
		String jobCode = request.getParameter("job");
		String macAddr = request.getParameter("macAddr");
		System.out.println("guncode is="+gunCode+";"+"jobcode is="+jobCode+";"+"macAddr is ="+ macAddr);
		TorqueGun controlGun = torqueGunService.findByCode(gunCode);
		
		if (controlGun==null) {
			Result result = new Result();
			result.setResultCode(Result.Failed);
			result.setMessage("扭矩抢不存在");
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		
		String gunStatus = controlGun.getGunStatus();
		System.err.println("gunStatus is =" + gunStatus);
		if (!gunStatus.equalsIgnoreCase("2")) {
			Result result = new Result();
			result.setResultCode(Result.Failed);
			result.setMessage("无任务取消！");
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		
		controlGun.setJobSrewnum(0);
		controlGun.setGunStatus("1");
		controlGun.setCurrentJob("");
		torqueGunService.updateTorqueGun(controlGun);
		
		//String writeResult = writeFile(controlGun,"0020","0043","0010");//任务完成确认 将枪启动
		
		String writeResult = writecommand(controlGun,"0020","0043","0010");//任务完成确认 将枪启动
		if (!writeResult.equalsIgnoreCase("success")) {
			Result result = new Result();
			result.setResultCode(Result.Success);
			result.setMessage("命令下发失败，清除任务重新下发");
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		
		String sn = controlGun.getCurrentProductsn();
		String seq = controlGun.getCurrentSeq();
		NiujuCompleterecord niujuCompleterecord = new NiujuCompleterecord();
		niujuCompleterecord.setSn(sn);
		niujuCompleterecord.setTaskGun(gunCode);
		niujuCompleterecord.setNiujutask(jobCode);
		niujuCompleterecord.setSeqcode(seq);
		niujuCompleterecord.setTaskGun(gunCode);
		niujuCompleterecord.setTaskComplete(1);
		niujuCompleterecordService.addNiujuCompleterecord(niujuCompleterecord);
			
		Result result = new Result();
		result.setResultCode(Result.Success);
		result.setMessage(getLocalMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);

		
	}
	
	@RequestMapping(value = "/torqueReConnectControl.ef")
	@ResponseBody 
	public String torqueReConnectControl(HttpServletRequest request) {
		String gunCode = request.getParameter("gunCode");
		String jobCode = request.getParameter("job");
		String macAddr = request.getParameter("macAddr");
		System.out.println("guncode is="+gunCode+";"+"jobcode is="+jobCode+";"+"macAddr is ="+ macAddr);
		TorqueGun controlGun = torqueGunService.findByCode(gunCode);
		if (controlGun==null) {
			Result result = new Result();
			result.setResultCode(Result.Failed);
			result.setMessage("扭矩抢不存在");
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		String gunStatus = controlGun.getGunStatus();
		System.err.println("gunStatus is =" + gunStatus);
//		if (!gunStatus.equalsIgnoreCase("2")) {
//			Result result = new Result();
//			result.setResultCode(Result.Failed);
//			result.setMessage("无任务取消！");
//			return com.alibaba.fastjson.JSON.toJSONString(result);
//		}
		
		//String writeResult = writeFile(controlGun,"0020","0043","0010");//任务完成确认 将枪启动
		
		String writeResult = writecommand(controlGun,"0020","0043","0010");//任务完成确认 将枪启动
		
		if (!writeResult.equalsIgnoreCase("success")) {
			Result result = new Result();
			result.setResultCode(Result.Success);
			result.setMessage("命令下发失败，清除任务重新下发");
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		
		controlGun.setJobSrewnum(0);
		controlGun.setCurrentJob("");
		controlGun.setGunStatus("0");
		torqueGunService.updateTorqueGun(controlGun);
		
		Result result = new Result();
		result.setResultCode(Result.Success);
		result.setMessage(getLocalMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);

		
	}
	

	@RequestMapping(value = "/torqueConnectControl.ef")
	@ResponseBody 
	public String torqueConnectControl(HttpServletRequest request) {
		String gunCode = request.getParameter("gunCode");
		String jobCode = request.getParameter("job");
		String macAddr = request.getParameter("macAddr");
		System.out.println("guncode is="+gunCode+";"+"jobcode is="+jobCode+";"+"macAddr is ="+ macAddr);
		TorqueGun controlGun = torqueGunService.findByCode(gunCode);
		if (controlGun==null) {
			Result result = new Result();
			result.setResultCode(Result.Failed);
			result.setMessage("扭矩抢不存在");
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		String gunStatus = controlGun.getGunStatus();
		System.err.println("gunStatus is =" + gunStatus);
		if (!gunStatus.equalsIgnoreCase("0")) {
			Result result = new Result();
			result.setResultCode(Result.Failed);
			result.setMessage("已连接！");
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		controlGun.setGunStatus("1");
		torqueGunService.updateTorqueGun(controlGun);
		
		//String writeResult = writeFile(controlGun,"0001","0060","000");
		
		String writeResult = writecommand(controlGun,"0001","0060","000");
		
		System.err.println("writeResult is =" + writeResult);
		if (!writeResult.equalsIgnoreCase("success")) {
			Result result = new Result();
			result.setResultCode(Result.Success);
			result.setMessage("命令下发失败，清除任务重新下发");
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		Result result = new Result();
		result.setResultCode(Result.Success);
		result.setMessage(getLocalMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);

	}
	
	@RequestMapping(value = "/torqueControl.ef")
	@ResponseBody 
	public String torqueControl(HttpServletRequest request) {
		String gunCode = request.getParameter("gunCode");
		String jobCode = request.getParameter("job");
		String macAddr = request.getParameter("macAddr");
		System.out.println("guncode is="+gunCode+";"+"jobcode is="+jobCode+";"+"macAddr is ="+ macAddr);
		TorqueGun controlGun = torqueGunService.findByCode(gunCode);
		if (controlGun==null) {
			Result result = new Result();
			result.setResultCode(Result.Failed);
			result.setMessage("扭矩抢不存在");
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		String haveTask = controlGun.getCurrentJob();
		if (!haveTask.isEmpty()) {
			Result result = new Result();
			result.setResultCode(Result.Failed);
			result.setMessage("已经存在任务，请先取消任务！");
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		String gunStatus = controlGun.getGunStatus();
		System.err.println("gunStatus is =" + gunStatus);
		if (gunStatus.equalsIgnoreCase("0")) {
			Result result = new Result();
			result.setResultCode(Result.Failed);
			result.setMessage("未连接，请先连接！");
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		
		controlGun.setMacAddr(Integer.valueOf(macAddr));
		controlGun.setCurrentJob(jobCode);
		String jneednum = "";
		
		//BasDictData jobneednum = basDictDataService.findByNameCn(jobCode);
		
		 List<BasDictData> jobneednumlist = basDictDataService.getDataListByTypeCode("NJJOBNUMBER",jobCode);
		    if(jobneednumlist.size()>0) {
		    	BasDictData jitem=jobneednumlist.get(0);
		    	System.out.println("job任务:"+jobCode+",任务需要数量"+jitem.getNameCn());
		    	jneednum = jitem.getNameCn();
		    }
		
		List<BasDictData> psetlist = basDictDataService.getDataListByTypeCode("NIUJUPSET",jobCode);
		String psetcode = "";
		 if(psetlist.size()>0) {
		    	BasDictData psetitem=psetlist.get(0);
		    	System.out.println("pset:"+psetitem.getNameCn());
		    	psetcode = psetitem.getNameCn();
		    }
		
		if (psetlist.size()==0) {
			Result result = new Result();
			result.setResultCode(Result.Failed);
			result.setMessage("任务pset配置有误！");
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		controlGun.setJobSrewnum(0);
		controlGun.setGunJobnum(jneednum);
		controlGun.setGunStatus("2");
		torqueGunService.updateTorqueGun(controlGun);
		//String writeResult = writeFile(controlGun,"0018","0010",psetcode);
		
		String writeResult = writecommand(controlGun,"0018","0010",psetcode);
		
		if (!writeResult.equalsIgnoreCase("success")) {
			Result result = new Result();
			result.setResultCode(Result.Success);
			result.setMessage("命令下发失败，清除任务重新下发");
			return com.alibaba.fastjson.JSON.toJSONString(result);
		}
		Result result = new Result();
		result.setResultCode(Result.Success);
		result.setMessage(getLocalMessage(Result.Success));
		return com.alibaba.fastjson.JSON.toJSONString(result);

		
	}
	
//	private String writeFile(TorqueGun controlGun, String mid, String version,String pset) {
//	    // 生成文件名 (IP_port 格式)
//		String gunIp=controlGun.getGunIp();
//		String gunPort=controlGun.getGunPort();
//	    String ipPort = gunIp + "_" +gunPort;  
//	    String filePath = "D:\\niuju\\send\\" + ipPort + ".txt";
//
//	    // 检查是否有相同的文件名
//	    File file = new File(filePath);
//	    if (file.exists()) {
//	        return "文件名已存在，请检查！";
//	    }
//	    String content = "";
//	    
//	    System.err.println("pset"+pset);
//	    content = "mid=" + mid + "\n" + "version=" + version +"\n" +"jobnum="+pset;
//	  
//	    // 写入文件
//	    try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
//	        writer.write(content);
//	        System.out.println("文件写入成功: " + filePath);
//	    } catch (IOException e) {
//	        e.printStackTrace();
//	        return "文件写入失败！";
//	    }
//
//	    return "Success";
//	}

	@RequestMapping(value = "/ajaxSearchTorqueGunList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchTorqueGunList(
			HttpServletRequest request) {
		logger.info("TorqueGun Controller ajaxSearch TorqueGun List----");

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

		PaginationSupport page = torqueGunService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateTorqueGun.ef")
	@ResponseBody
	public String ajaxUpdateTorqueGun(HttpServletRequest request) {
		System.out.println("TorqueGun Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			TorqueGun torqueGun = (TorqueGun) (torqueGunService
					.getById(id));

			torqueGun.setCode(code);
			torqueGun.setNameCn(nameCn);
			torqueGun.setNameEn(nameEn);
			torqueGun.increaseVersion();
			torqueGun.setUpdateDatetime(new Date());
			torqueGunService.updateTorqueGun(torqueGun);
			logger.debug("updatetorqueGun nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ torqueGun.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			TorqueGun torqueGun = new TorqueGun();
			torqueGun.setCode(code);
			torqueGun.setNameCn(nameCn);
			torqueGun.setNameEn(nameEn);
			torqueGun.setVersion(1);
			torqueGun.setUpdateDatetime(new Date());
			torqueGun.setCreateDatetime(new Date());
			torqueGunService.addTorqueGun(torqueGun);
		}
		String successStr = "0";
		return successStr;
	}

	@RequestMapping(value = "/ajaxDeleteTorqueGunes.ef")
	@ResponseBody
	public String ajaxDeleteTorqueGunes(HttpServletRequest request) {
		System.out.println("TorqueGun controller :ajaxDelete TorqueGunes.ef ");
		String torqueGunIdStr = request.getParameter("torqueGunId");
		String[] torqueGunIdStrs = StringUtils.split(torqueGunIdStr, ",");
		for (int i = 0; i < torqueGunIdStrs.length; i++) {
			System.out
					.println("torqueGun controller :start delete rows  data torqueGun:"
							+ torqueGunIdStrs[i]);
			int torqueGunId = Integer.valueOf(torqueGunIdStrs[i])
					.intValue();
			//torqueGunService.deleteTorqueGun(torqueGunId);
			Result result=torqueGunService.deleteTorqueGun(torqueGunId);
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

	@RequestMapping(value = "/exportTorqueGunListToExcel.ef")
	public ModelAndView exportTorqueGunListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportTorqueGunListToExcel  rowsPerPageStr:"+ rowsPerPageStr);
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
		List retList = torqueGunService.findAllData(code, nameCn,nameEn, orderProperty, orderAsc);
		// return retList;
		TorqueGunListExcelView view = new TorqueGunListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("torqueGunList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportTorqueGunListToPDF.ef")
	public ModelAndView exportTorqueGunListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportTorqueGunListToPDF   rowsPerPageStr:"+ rowsPerPageStr);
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
		List retList = torqueGunService.findAllData(code, nameCn,nameEn, orderProperty, orderAsc);
		// return retList;
		Rectangle rectangle = PageSize.A4;
		//you can do :TorqueGunListItext5PDFView view = new TorqueGunListItext5PDFView(rectangle.rotate());
		
		TorqueGunListItext5PDFView view = new TorqueGunListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("torqueGunList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportTorqueGunCurrentListToExcel.ef")
	public ModelAndView exportTorqueGunCurrentListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exporttorqueGun current page  rowsPerPageStr:"+ rowsPerPageStr);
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

		PaginationSupport page = torqueGunService.findLikeCombindToPage(code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("torqueGunList", page.getItems());
		md.setView(new TorqueGunListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportTorqueGunCurrentListToPDF.ef")
	public ModelAndView exportTorqueGunCurrentListToPDF(HttpServletRequest request) {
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
				.println(" exporttorqueGunCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = torqueGunService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//TorqueGunListItext5PDFView view = new TorqueGunListItext5PDFView(rectangle.rotate());
		
		TorqueGunListItext5PDFView view = new TorqueGunListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("torqueGunList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadTorqueGunList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadTorqueGunList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadTorqueGunList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("TorqueGun Controller ajaxUploadTorqueGunList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadTorqueGunListByFile(files[i]);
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
	
	
	public int uploadTorqueGunListByFile(MultipartFile file) {
		logger.info("uploadtorqueGunListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("TorqueGunController ajaxUpload TorqueGun List.ef- is not empty ,file name:"
						+ file.getName()
						+ ","
						+ file.getContentType()
						+ ",original:" + file.getOriginalFilename());
				/*
				 * byte[] bytes = file.getBytes(); file.transferTo(new
				 * File("g:/temp/next.xls"));
				 */
				//POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				//HSSFWorkbook wb = new HSSFWorkbook(fs);
				XSSFWorkbook wb=new XSSFWorkbook(file.getInputStream());
			  
				Sheet sheet = wb.getSheetAt(0);
				Row row = sheet.getRow(0);
				int colNum = row.getPhysicalNumberOfCells();
				int rowNum = sheet.getLastRowNum();
				logger.debug("colNum:" + colNum + ",rowNum:" + rowNum);
				String[] title = new String[colNum];
				for (int i = 0; i < colNum; i++) {

					title[i] = getCellFormatValue(row.getCell( i));
					logger.debug("uploadtorqueGunListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						TorqueGun torqueGun = new TorqueGun();
						torqueGun.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						torqueGun.setNameEn(getCellFormatValue(row
								.getCell(1)));
						torqueGun.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//torqueGun.setEmail(getCellFormatValue(row.getCell(3)));
						torqueGun.setUpdateDatetime(new Date());
						torqueGun.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(torqueGun.getCode())
								&& ! StringUtils.isBlank(torqueGun.getNameCn())
								&& ! StringUtils.isBlank(torqueGun.getNameEn())) {

							System.out.println("torqueGun:" + torqueGun.toString());
							torqueGunService.addTorqueGun(torqueGun);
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

	
    
   @RequestMapping(value = "/torqueGunEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditTorqueGun(HttpServletRequest request) {
		System.out.println("TorqueGun controller :torqueGunEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/torque/torqueGunEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			TorqueGun torqueGun = new TorqueGun();
			mv.addObject("torqueGun",torqueGun);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  TorqueGun torqueGun = torqueGunService.getById(id);
		  mv.addObject("torqueGun",torqueGun);
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/torqueGunCopy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEditTorqueGunCopy(HttpServletRequest request) {
	  ModelAndView mv = new ModelAndView("/torque/torqueGunEdit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		TorqueGun torqueGun = torqueGunService.getById(id);
		torqueGun.setId(0);
		mv.addObject("torqueGun",torqueGun);
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSaveTorqueGunDetail.ef")
    @ResponseBody 
    public String   ajaxSaveTorqueGunDetail(@Valid   TorqueGun torqueGun,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update TorqueGun  to update :="+torqueGun.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "torqueGun."+fieldError.getField()+"."+fieldError.getCode();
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
    	     torqueGun.setUpdateBy(user.getUserCode());
    	     Result validateResult=torqueGunService.validateUpdate(torqueGun);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( torqueGun.getId()<=0){
             
        	  torqueGun.setCreateBy(user.getUserCode());
        	  
              Result result=torqueGunService.addTorqueGun(torqueGun);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			TorqueGun torqueGunEdit= (TorqueGun)( torqueGunService.getById(torqueGun.getId()));
			String createByOrginal= torqueGunEdit.getCreateBy();
			Date   creteDatetimeOrginal= torqueGunEdit.getCreateDatetime();
			if(torqueGunEdit.getVersion()!=torqueGun.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          torqueGunEdit.setMacAddr(torqueGun.getMacAddr());
       	          torqueGunEdit.setNameCn(torqueGun.getNameCn());
       	          torqueGunEdit.setType(torqueGun.getType());
       	          torqueGunEdit.setCreateDatetime(torqueGun.getCreateDatetime());
       	          torqueGunEdit.setUpdateDatetime(torqueGun.getUpdateDatetime());
       	          torqueGunEdit.setVersion(torqueGun.getVersion());
       	          torqueGunEdit.setId(torqueGun.getId());
       	          torqueGunEdit.setCode(torqueGun.getCode());
       	          torqueGunEdit.setCreateBy(torqueGun.getCreateBy());
       	          torqueGunEdit.setUpdateBy(torqueGun.getUpdateBy());
       	          torqueGunEdit.setControlCode(torqueGun.getControlCode());
       	          torqueGunEdit.setGunIp(torqueGun.getGunIp());
       	          torqueGunEdit.setGunPort(torqueGun.getGunPort());
       	          torqueGunEdit.setGunPset(torqueGun.getGunPset());
       	          torqueGunEdit.setGunJobnum(torqueGun.getGunJobnum());
       	          torqueGunEdit.setCurrentJob(torqueGun.getCurrentJob());
       	          torqueGunEdit.setJobSrewnum(torqueGun.getJobSrewnum());
       	          torqueGunEdit.setGunStatus(torqueGun.getGunStatus());
			
			//torqueGunEdit.setCode(torqueGun.getCode());
			//torqueGunEdit.setNameCn(torqueGun.getNameCn());
			//torqueGunEdit.setNameEn(torqueGun.getNameEn());
			
			torqueGunEdit.increaseVersion();
			torqueGunEdit.setUpdateDatetime(new Date());
			torqueGunEdit.setUpdateBy(user.getUserCode());
			
			torqueGunEdit.setCreateBy(createByOrginal);
			torqueGunEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= torqueGunService.updateTorqueGun( torqueGunEdit);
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
