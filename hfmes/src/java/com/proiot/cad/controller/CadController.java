package com.proiot.cad.controller;

import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.Path;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.proiot.bas.domain.BasDictType;
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.bas.service.impl.BasDictTypeServiceImpl;
import com.proiot.bas.service.impl.ProductlineWorkstationServiceImpl;
import com.proiot.cad.domain.CADFileDesc;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.Result;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.switchgear.service.impl.ProductPlanSwitchgearServiceImpl;

@Controller
@RequestMapping(value = "/map")
public class CadController extends BaseController {

	@Autowired
	private ProductPlanSwitchgearServiceImpl  productPlanSwitchgearService;
	@Autowired
	private BasDictTypeServiceImpl basDictTypeService;
	@Autowired
	private ProductlineWorkstationServiceImpl productlineWorkstationService;
	/****
	 * 一次原理图
	 * 
	 * @throws UnsupportedEncodingException
	 ***/
	@RequestMapping(value = "/getFirst.m")
	@ResponseBody
	public ModelAndView getFirst(HttpServletRequest request) throws UnsupportedEncodingException {
		// logger.debug("get second.m map");
		String sn = request.getParameter("sn");
		// logger.debug("cabinetId="+cabinetId);
		ProductPlanSwitchgear productPlanSwitchgear = productPlanSwitchgearService
				.findByCode(sn);
		String url = request.getRequestURL().toString();
		String context = request.getContextPath();

		int i = url.indexOf(context);
		url = url.substring(0, i);
		String wbs =productPlanSwitchgear.getWbs();
		wbs = wbs.replace("/", ".");
		//if(wbs.indexOf(".02")<0) {
			wbs=wbs.substring(0,9)+"."+wbs.substring(9);
			//wbs=wbs+".02";
		//}
		
		
		
		//wbs = wbs.substring(0, 12);
         
		String s =productPlanSwitchgear.getSwitchNo();
		
		String suffix = getPdfJpgFileNameLatestVersion(wbs, "DQ", "Y");
		System.out.println(" first picture suffix=" + suffix);
		suffix = URLEncoder.encode(suffix, "UTF-8");
		suffix = suffix.replace("+", "%20");

		url = url + "/molecad/" + wbs + "/DQ/" + suffix;

		String redirect = "redirect:" + url;
		ModelAndView mv = new ModelAndView(redirect);

		return mv;
	}

	/****
	 * 二次原理图
	 * 
	 * @throws UnsupportedEncodingException
	 ***/
	@RequestMapping(value = "/getSecond.m")
	@ResponseBody
	public ModelAndView getSecond(HttpServletRequest request) throws UnsupportedEncodingException {
		// logger.debug("get second.m map");
		String sn = request.getParameter("sn");
		logger.debug("sn=" + sn);
		ProductPlanSwitchgear productPlanSwitchgear = productPlanSwitchgearService
				.findByCode(sn);
		String url = request.getRequestURL().toString();
		String context = request.getContextPath();

		int i = url.indexOf(context);
		url = url.substring(0, i);
		String wbs =productPlanSwitchgear.getWbs();
		wbs = wbs.replace("/", ".");
		wbs = wbs.substring(0, 12);
		String sec =productPlanSwitchgear.getCategory();
		
		if (StringUtils.isBlank(sec)) {
			Result result = new Result("CAD.NoSecondPDF");
			result.setMessage(this.getLocalErrorMessage("CAD.NoSecondPDF"));
			url = "errorCad";
			ModelAndView mv = new ModelAndView(url);
			mv.addObject("result", result);
			return mv;

		}
		String suffix = getPdfJpgFileNameLatestVersion(wbs, "DQ", "E-" + sec + "-V");

		suffix = URLEncoder.encode(suffix, "UTF-8");
		suffix = suffix.replace("+", "%20");
		// url=url+"/molecad/"+wbs+"/DQ/E-"+sec+"-V"+suffix+".pdf";
		url = url + "/molecad/" + wbs + "/DQ/" + suffix;
		String redirect = "redirect:" + url;
		ModelAndView mv = new ModelAndView(redirect);

		return mv;
	}

	/****
	 * 二次原理图 WBS +sectype
	 * 
	 * @throws UnsupportedEncodingException
	 ***/
	@RequestMapping(value = "/readSecCuit.m")
	@ResponseBody
	public ModelAndView readSecCuit(HttpServletRequest request) throws UnsupportedEncodingException {

		String url = request.getRequestURL().toString();
		String context = request.getContextPath();

		int i = url.indexOf(context);
		url = url.substring(0, i);
		String wbs = request.getParameter("wbs");
		if (!wbs.startsWith("D")) {
			wbs = "D" + wbs;
		}
		wbs = wbs.replace("/", ".");
		wbs = wbs.substring(0, 12);
		String sec = request.getParameter("sec");
		System.out.println("wbs=" + wbs + ",second circuit=" + sec);
		if (StringUtils.isBlank(sec)) {
			Result result = new Result("CAD.NoSecondPDF");
			result.setMessage(this.getLocalErrorMessage("CAD.NoSecondPDF"));
			url = "errorCad";
			ModelAndView mv = new ModelAndView(url);
			mv.addObject("result", result);
			return mv;

		}
		String suffix = getPdfJpgFileNameLatestVersion(wbs, "DQ", "E-" + sec + "-V");

		suffix = URLEncoder.encode(suffix, "UTF-8");
		suffix = suffix.replace("+", "%20");
		url = url + "/molecad/" + wbs + "/DQ/" + suffix;
		String redirect = "redirect:" + url;
		ModelAndView mv = new ModelAndView(redirect);

		return mv;
	}
	
	@RequestMapping(value = "/readSecCuitPost.m")
	@ResponseBody
	public String readSecCuitPost(HttpServletRequest request) throws UnsupportedEncodingException {

		String url = request.getRequestURL().toString();
		String context = request.getContextPath();

		int i = url.indexOf(context);
		url = url.substring(0, i);
		String wbs = request.getParameter("wbs");
		if (!wbs.startsWith("D")) {
			wbs = "D" + wbs;
		}
		wbs = wbs.replace("/", ".");
		wbs = wbs.substring(0, 12);
		String sec = request.getParameter("sec");
		System.out.println("wbs=" + wbs + ",second circuit=" + sec);
		if (StringUtils.isBlank(sec)) {
			Result result = new Result("CAD.NoSecondPDF");
			result.setMessage(this.getLocalErrorMessage("CAD.NoSecondPDF"));
			url = "errorCad";
			ModelAndView mv = new ModelAndView(url);
			mv.addObject("result", result);
			return url;

		}
		String suffix = getPdfJpgFileNameLatestVersion(wbs, "DQ", "E-" + sec + "-V");

		suffix = URLEncoder.encode(suffix, "UTF-8");
		suffix = suffix.replace("+", "%20");
		url = url + "/molecad/" + wbs + "/DQ/" + suffix;
		return  url;
		//String redirect = "redirect:" + url;
		//ModelAndView mv = new ModelAndView(redirect);

		//return mv;
	}

	@RequestMapping(value = "/getHLQD.m")
	@ResponseBody
	public ModelAndView getHLQD(HttpServletRequest request) throws UnsupportedEncodingException {
		// logger.debug("get second.m map");
		String wbs = request.getParameter("wbs");
		ProductPlanSwitchgear   productPlanSwitchgear =null;
		if (StringUtils.isBlank(wbs)) {
			String sn = request.getParameter("sn");
			logger.debug("sn=" + sn);
			productPlanSwitchgear = productPlanSwitchgearService
					.findByCode(sn);
			wbs =productPlanSwitchgear.getWbs();
		}
		String url = request.getRequestURL().toString();
		String context = request.getContextPath();

		int i = url.indexOf(context);
		url = url.substring(0, i);

		wbs = wbs.replace("/", ".");
		wbs = wbs.substring(0, 12);
		
		String suffix = getPdfJpgFileNameLatestVersion(wbs, "DQ", "H-");
		suffix = URLEncoder.encode(suffix, "UTF-8");
		suffix = suffix.replace("+", "%20");

		// url=url+"/molecad/"+wbs+"/DQ/E-"+sec+"-V"+suffix+".pdf";
		url = url + "/molecad/" + wbs + "/DQ/" + suffix;
		String redirect = "redirect:" + url;
		ModelAndView mv = new ModelAndView(redirect);

		return mv;
	}

	/****
	 * 柜面布置图
	 * 
	 * @throws UnsupportedEncodingException
	 ***/
	@RequestMapping(value = "/getGuimian.m")
	@ResponseBody
	public ModelAndView getGuimian(HttpServletRequest request) throws UnsupportedEncodingException {
		// logger.debug("get second.m map");
		String sn = request.getParameter("sn");
		logger.debug("sn=" + sn);
		ProductPlanSwitchgear productPlanSwitchgear = productPlanSwitchgearService
				.findByCode(sn);
		String url = request.getRequestURL().toString();
		
		String context = request.getContextPath();
		
		int i = url.indexOf(context);
		url = url.substring(0, i);
		String wbs =productPlanSwitchgear.getWbs();
		wbs = wbs.replace("/", ".");
		wbs = wbs.substring(0, 12);
		String sec =productPlanSwitchgear.getCategory();

		String suffix = getPdfJpgFileNameLatestVersion(wbs, "DQ", "G-");
		suffix = URLEncoder.encode(suffix, "UTF-8");
		suffix = suffix.replace("+", "%20");

		// url=url+"/molecad/"+wbs+"/DQ/G-V"+suffix+".pdf";
		url = url + "/molecad/" + wbs + "/DQ/" + suffix;
		String redirect = "redirect:" + url;
		ModelAndView mv = new ModelAndView(redirect);

		return mv;
	}

	/**** 非标结构图 ***/
	@RequestMapping(value = "/readNFJG.m")
	@ResponseBody
	public ModelAndView getNFJG(HttpServletRequest request) {
		// logger.debug("get second.m map");
		String sn = request.getParameter("sn");
		logger.debug("sn=" + sn);
		ProductPlanSwitchgear productPlanSwitchgear = productPlanSwitchgearService
				.findByCode(sn);
		String url = request.getRequestURL().toString();
		String context = request.getContextPath();

		int i = url.indexOf(context);
		url = url.substring(0, i);
		String wbs =productPlanSwitchgear.getWbs();
		wbs = wbs.replace("/", ".");
		wbs = wbs.substring(0, 12);
		String sec =productPlanSwitchgear.getCategory();

		String suffix = getPdfJpgFileNameLatestVersion(wbs, "JG", "JG");

		// url=url+"/molecad/"+wbs+"/JG/JG-V"+suffix+".pdf";
		url = url + "/molecad/" + wbs + "/JG/" + suffix;
		String redirect = "redirect:" + url;
		ModelAndView mv = new ModelAndView(redirect);

		return mv;
	}

	/**** 结构生产说明 ***/
	@RequestMapping(value = "/readJGSM.m")
	@ResponseBody
	public ModelAndView getJGSM(HttpServletRequest request) {
		// logger.debug("get second.m map");
		String sn = request.getParameter("sn");
		logger.debug("sn=" + sn);
		String stationMacAddr = request.getParameter("");
		ProductPlanSwitchgear productPlanSwitchgear = productPlanSwitchgearService
				.findByCode(sn);
		ProductlineWorkstation wk = productlineWorkstationService.getbyMacAddr(Integer.parseInt(stationMacAddr));
		String url = request.getRequestURL().toString();
		String context = request.getContextPath();

		int i = url.indexOf(context);
		url = url.substring(0, i);
		String wbs =productPlanSwitchgear.getWbs();
		wbs = wbs.replace("/", ".");
		wbs = wbs.substring(0, 12);
		String sec =productPlanSwitchgear.getCategory();

		//String suffix = getPdfJpgFileNameLatestVersion(wbs, "JG", "JGSM");
		String suffix = getPdfJpgFileNameLatestVersion(wbs, "JG", wk.getProductlineseqCode());

		// url=url+"/molecad/"+wbs+"/JG/JGSM-V"+suffix+".pdf";
		url = url + "/molecad/" + wbs + "/JG/" + suffix;
		String redirect = "redirect:" + url;
		ModelAndView mv = new ModelAndView(redirect);

		return mv;
	}

	/****
	 * 生产说明
	 * 
	 * @throws UnsupportedEncodingException
	 ***/
//	@RequestMapping(value = "/readSCSM.m")
//	@ResponseBody
//	public ModelAndView getSCSM(HttpServletRequest request) throws UnsupportedEncodingException {
//		// logger.debug("get second.m map");
//		String sn = request.getParameter("sn");
//		logger.debug("sn=" + sn);
//		String stationMacAddr = request.getParameter("macaddr");
//		System.err.println("wk staion is "+ stationMacAddr);
//		ProductPlanSwitchgear productPlanSwitchgear = productPlanSwitchgearService
//				.findByCode(sn);
//		ProductlineWorkstation wk = productlineWorkstationService.getbyMacAddr(Integer.parseInt(stationMacAddr));
//		String url = request.getRequestURL().toString();
//		System.out.println("url 1:"+url);
//		String context = request.getContextPath();
//		System.out.println("context :"+context);
//		
//		int i = url.indexOf(context);
//		url = url.substring(0, i);
//		if (productPlanSwitchgear != null) {
//			String wbs =productPlanSwitchgear.getWbs();
//			wbs = wbs.replace("/", ".");
//			//if(wbs.indexOf(".02")<0) {
//				wbs=wbs.substring(0,9)+"."+wbs.substring(9);
//				//wbs=wbs+".02";
//			//}
//			//wbs = wbs.substring(0, 12);
//			String sec =productPlanSwitchgear.getCategory();
//		}
//		
//
//		String suffix = getPdfJpgFileNameLatestVersion("HWG", wk.getProductlineseqCode(), "SCSM");
//		suffix = URLEncoder.encode(suffix, "UTF-8");
//		suffix = suffix.replace("+", "%20");
//
//		// url=url+"/molecad/"+wbs+"/DQ/SCSM-V"+suffix+".pdf";
//		url = url + "/drawing/" + "HWG/" + wk.getProductlineseqCode() + "/" + suffix;
//		System.err.println("true url is" + url);
//		String redirect = "redirect:" + url;
//		ModelAndView mv = new ModelAndView(redirect);
//
//		return mv;
//	}
	
	@RequestMapping(value = "/readSCSM.m", method = RequestMethod.GET)
	public void getSCSM(HttpServletRequest request, HttpServletResponse response) throws IOException {
	    String sn = request.getParameter("sn");
	    String stationMacAddr = request.getParameter("macaddr");
	    

	    
	    String url = request.getRequestURL().toString();
	    String context = request.getContextPath();
	    int i = url.indexOf(context);
	    url = url.substring(0, i);

	    if (sn != null) {
	    	
	    	 ProductPlanSwitchgear productPlanSwitchgear = productPlanSwitchgearService.findByCode(sn);

	    	
	        String wbs = productPlanSwitchgear.getWbs().replace("/", ".");
	       // wbs = wbs.substring(0, 9) + "." + wbs.substring(9);
	        
	        String suffix = getPdfJpgFileNameLatestVersion("ProcessDocuments", wbs,wbs);
	 	    suffix = URLEncoder.encode(suffix, "UTF-8").replace("+", "%20");

	 	  //  url = url + "/drawing/" + "HWG/" + wk.getProductlineseqCode() + "/" + suffix;

	 	    // 设置响应头以显示PDF
	 	    response.setContentType("application/pdf");
	 	    response.setHeader("Content-Disposition", "inline; filename=" + suffix);
	 	    
	 	   // 将PDF文件流写入响应输出流
		    Path filePath = Paths.get("D:/drawing/HWG/ProcessDocuments"  + "/" + suffix);
		    Files.copy(filePath, response.getOutputStream());
		    response.getOutputStream().flush();
	        
	        
	    }else {
	    	 ProductlineWorkstation wk = productlineWorkstationService.getbyMacAddr(Integer.parseInt(stationMacAddr));
	    	 String suffix = getPdfJpgFileNameLatestVersion("HWG", wk.getProductlineseqCode(), "SCSM");
	 	    suffix = URLEncoder.encode(suffix, "UTF-8").replace("+", "%20");

	 	    url = url + "/drawing/" + "HWG/" + wk.getProductlineseqCode() + "/" + suffix;

	 	    // 设置响应头以显示PDF
	 	    response.setContentType("application/pdf");
	 	    response.setHeader("Content-Disposition", "inline; filename=" + suffix);
	 	    
	 	    
	 	    // 将PDF文件流写入响应输出流	                                                                       
	 	    Path filePath = Paths.get("D:/drawing/HWG/" + wk.getProductlineseqCode() + "/" + suffix);
	 	    Files.copy(filePath, response.getOutputStream());
	 	    response.getOutputStream().flush();
	    	
	    }
	    
	    
	    

	   
	}


	/***
	 * 通过WBS
	 * 
	 * @throws UnsupportedEncodingException
	 ***/
	@RequestMapping(value = "/readSCSMWbs.m")
	@ResponseBody
	public ModelAndView readSCSMWbs(HttpServletRequest request) throws UnsupportedEncodingException {
		// logger.debug("get second.m map");
		String wbs = request.getParameter("wbs");

		String url = request.getRequestURL().toString();
		String context = request.getContextPath();

		int i = url.indexOf(context);
		url = url.substring(0, i);

		wbs = wbs.replace("/", ".");
		if(wbs.indexOf(".02")<0) {
			wbs=wbs.substring(0,9)+"."+wbs.substring(9);
			wbs=wbs+".02";
		}
		wbs = wbs.substring(0, 12);

		String suffix = getPdfJpgFileNameLatestVersion(wbs, "DQ", "SCSM");

		suffix = URLEncoder.encode(suffix, "UTF-8");
		suffix = suffix.replace("+", "%20");

		// url=url+"/molecad/"+wbs+"/DQ/SCSM-V"+suffix+".pdf";
		url = url + "/molecad/" + wbs + "/DQ/" + suffix;
		String redirect = "redirect:" + url;
		ModelAndView mv = new ModelAndView(redirect);

		return mv;
	}

	/**** 更改通知单 ***/
	/*
	 * @RequestMapping(value = "/readGG.m")
	 * 
	 * @ResponseBody public ModelAndView getGG(HttpServletRequest request) {
	 * //logger.debug("get second.m map"); String
	 * cabinetId=request.getParameter("productPlanCabinetId");
	 * logger.debug("cabinetId="+cabinetId); ProductPlanSwitchgearproductPlanSwitchgear
	 * =productPlanSwitchgearService.getById( Integer.valueOf(cabinetId).intValue());
	 * String url=request.getRequestURL().toString(); String context=
	 * request.getContextPath();
	 * 
	 * int i= url.indexOf(context); url=url.substring(0,i); String wbs=
	 *productPlanSwitchgear.getWbs(); wbs=wbs.replace("/", ".");
	 * wbs=wbs.substring(0,12); String sec=productPlanSwitchgear.getSecondCircuit();
	 * 
	 * String suffix=getSuffix(wbs,"DQ","GG");
	 * 
	 * 
	 * url=url+"/molecad/"+wbs+"/DQ/GG-V"+suffix+".pdf"; String redirect=
	 * "redirect:"+url; ModelAndView mv = new ModelAndView(redirect);
	 * 
	 * return mv; }
	 */

	@RequestMapping(value = "/readGG.m")
	@ResponseBody
	public ModelAndView getGG(HttpServletRequest request) {
		// logger.debug("get second.m map");
		String sn = request.getParameter("sn");
		logger.debug("sn=" + sn);
		ProductPlanSwitchgear productPlanSwitchgear = productPlanSwitchgearService
				.findByCode(sn);
		String url = request.getRequestURL().toString();
		String context = request.getContextPath();

		int i = url.indexOf(context);
		url = url.substring(0, i);
		String wbs =productPlanSwitchgear.getWbs();
		wbs = wbs.replace("/", ".");
		if(wbs.indexOf(".02")<0) {
			wbs=wbs.substring(0,9)+"."+wbs.substring(9);
			wbs=wbs+".02";
		}
		wbs = wbs.substring(0, 12);

		String suffix = getPdfJpgFileNameLatestVersion(wbs, "DQ", "GG");
		url = url + "/molecad/" + wbs + "/DQ/";
		ArrayList<CADFileDesc> gglist = getFileList(wbs, "DQ", "GG", url);

		System.out.println("readGG url=" + url);
		ModelAndView mv = new ModelAndView("genggai");
		mv.addObject("filelist", gglist);
		return mv;
	}

	@RequestMapping(value = "/readGGWbs.m")
	@ResponseBody
	public ModelAndView getGGWbs(HttpServletRequest request) {
		// logger.debug("get second.m map");
		String wbs = request.getParameter("wbs");
		String url = request.getRequestURL().toString();
		String context = request.getContextPath();

		int i = url.indexOf(context);
		url = url.substring(0, i);

		wbs = wbs.replace("/", ".");
		if(wbs.indexOf(".02")<0) {
			wbs=wbs.substring(0,9)+"."+wbs.substring(9);
			wbs=wbs+".02";
		}
		wbs = wbs.substring(0, 12);

		url = url + "/molecad/" + wbs + "/DQ/";
		ArrayList<CADFileDesc> gglist = getFileList(wbs, "DQ", "GG", url);

		System.out.println("readGG url=" + url);
		ModelAndView mv = new ModelAndView("genggai");
		mv.addObject("filelist", gglist);
		return mv;
	}

	private ArrayList<CADFileDesc> getFileList(String wbs, String subfoler, String startString, String baseUrl) {
		BasDictType btype = basDictTypeService.findByCode("CAD_FOLDER");
		String pfolder = btype.getSingleValue() + wbs + "/" + subfoler + "/";

		String fname = "";
		String temp = "";

		int i = 0;
		ArrayList<CADFileDesc> retList = new ArrayList<CADFileDesc>();
		File f = new File(pfolder);

		File[] list = f.listFiles(new FileFilter() {

			public boolean accept(File pathname) {

				String filename = pathname.getName();

				if (filename.startsWith(startString)) {

					return true;

				} else {

					return false;

				}
			}
		});

		if (list != null) {
			String url = "";
			java.text.SimpleDateFormat df = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

			for (i = 0; i < list.length; i++) {
				File f1 = list[i];
				fname = f1.getName();

				CADFileDesc item = new CADFileDesc();
				item.setFileName(fname);
				item.setSeqindex(i);
				Date d = new Date(f1.lastModified());
				item.setUpdateDate(df.format(d));
				url = baseUrl + fname;
				item.setUrl(url);
				retList.add(item);

			}
		}
		return retList;
	}

	/**** 备忘录 ***/
	/*
	 * @RequestMapping(value = "/readBWL.m")
	 * 
	 * @ResponseBody public ModelAndView getBWL(HttpServletRequest request) {
	 * //logger.debug("get second.m map"); String
	 * cabinetId=request.getParameter("productPlanCabinetId");
	 * logger.debug("cabinetId="+cabinetId); ProductPlanSwitchgearproductPlanSwitchgear
	 * =productPlanSwitchgearService.getById( Integer.valueOf(cabinetId).intValue());
	 * String url=request.getRequestURL().toString(); String context=
	 * request.getContextPath();
	 * 
	 * int i= url.indexOf(context); url=url.substring(0,i); String wbs=
	 *productPlanSwitchgear.getWbs(); wbs=wbs.replace("/", ".");
	 * wbs=wbs.substring(0,12); String sec=productPlanSwitchgear.getSecondCircuit();
	 * 
	 * String suffix=getSuffix(wbs,"DQ","BWL");
	 * 
	 * 
	 * url=url+"/molecad/"+wbs+"/DQ/BWL-V"+suffix+".pdf"; String redirect=
	 * "redirect:"+url; ModelAndView mv = new ModelAndView(redirect);
	 * 
	 * return mv; }
	 */

	@RequestMapping(value = "/readBWL.m")
	@ResponseBody
	public ModelAndView getBWL(HttpServletRequest request) {
		String sn = request.getParameter("sn");
		logger.debug("sn=" + sn);
		ProductPlanSwitchgear productPlanSwitchgear = productPlanSwitchgearService
				.findByCode(sn);
		String url = request.getRequestURL().toString();
		String context = request.getContextPath();

		int i = url.indexOf(context);
		url = url.substring(0, i);
		String wbs =productPlanSwitchgear.getWbs();
		wbs = wbs.replace("/", ".");
		wbs = wbs.substring(0, 12);

		url = url + "/molecad/" + wbs + "/DQ/";
		ArrayList<CADFileDesc> gglist = getFileList(wbs, "DQ", "BWL", url);

		System.out.println("readGG url=" + url);
		ModelAndView mv = new ModelAndView("beiwanglu");
		mv.addObject("filelist", gglist);
		return mv;
	}

	@RequestMapping(value = "/readBWLWbs.m")
	@ResponseBody
	public ModelAndView getBWLWbs(HttpServletRequest request) {
		String wbs = request.getParameter("wbs");
		String url = request.getRequestURL().toString();
		String context = request.getContextPath();

		int i = url.indexOf(context);
		url = url.substring(0, i);

		wbs = wbs.replace("/", ".");
		if(wbs.indexOf(".02")<0) {
			wbs=wbs.substring(0,9)+"."+wbs.substring(9);
			wbs=wbs+".02";
		}
		wbs = wbs.substring(0, 12);

		url = url + "/molecad/" + wbs + "/DQ/";
		ArrayList<CADFileDesc> gglist = getFileList(wbs, "DQ", "BWL", url);

		System.out.println("readGG url=" + url);
		ModelAndView mv = new ModelAndView("beiwanglu");
		mv.addObject("filelist", gglist);
		return mv;
	}

	/****
	 * 地面布置图
	 * 
	 * @throws UnsupportedEncodingException
	 ***/
	@RequestMapping(value = "/readDmap.m")
	@ResponseBody
	public ModelAndView getDmap(HttpServletRequest request) throws UnsupportedEncodingException {
		// logger.debug("get second.m map");
		String sn = request.getParameter("sn");
		logger.debug("sn=" + sn);
		ProductPlanSwitchgear productPlanSwitchgear = productPlanSwitchgearService
				.findByCode(sn);
		String url = request.getRequestURL().toString();
		String context = request.getContextPath();

		int i = url.indexOf(context);
		url = url.substring(0, i);
		String wbs =productPlanSwitchgear.getWbs();
		wbs = wbs.replace("/", ".");
		wbs = wbs.substring(0, 12);
		String sec =productPlanSwitchgear.getCategory();

		String suffix = getPdfJpgFileNameLatestVersion(wbs, "DQ", "D-");
		suffix = URLEncoder.encode(suffix, "UTF-8");
		suffix = suffix.replace("+", "%20");

		// url=url+"/molecad/"+wbs+"/DQ/D-V"+suffix+".pdf";
		url = url + "/molecad/" + wbs + "/DQ/" + suffix;
		String redirect = "redirect:" + url;
		ModelAndView mv = new ModelAndView(redirect);

		return mv;
	}

	/**** 母排图 ***/
	@RequestMapping(value = "/readMupai.m")
	@ResponseBody
	public ModelAndView getMupai(HttpServletRequest request) {
		// logger.debug("get second.m map");
		String sn = request.getParameter("sn");
		logger.debug("sn=" + sn);
		ProductPlanSwitchgear productPlanSwitchgear = productPlanSwitchgearService
				.findByCode(sn);
		String url = request.getRequestURL().toString();
		String context = request.getContextPath();

		int i = url.indexOf(context);
		url = url.substring(0, i);
		String wbs =productPlanSwitchgear.getWbs();
		wbs = wbs.replace("/", ".");
		wbs = wbs.substring(0, 12);
		String sec =productPlanSwitchgear.getCategory();

		String suffix = getPdfJpgFileNameLatestVersion(wbs, "DQ", "M-");

		// url=url+"/molecad/"+wbs+"/DQ/M-V"+suffix+".pdf";
		url = url + "/molecad/" + wbs + "/DQ/" + suffix;
		String redirect = "redirect:" + url;
		ModelAndView mv = new ModelAndView(redirect);

		return mv;
	}

	

	/**** 从父目录，获取最新版本号的jpg或者pdf, 要么都是JPG，要么都是PDF ***/
	public String getPdfJpgFileNameLatestVersion(String wbs, String subfoler, String startString) {
		BasDictType btype = basDictTypeService.findByCode("CAD_FOLDER");
		String pfolder = btype.getSingleValue() + wbs + "/" + subfoler + "/";
		System.err.println("pfolder is" + pfolder + ", START IS" + startString);
		int v = -1;/*** version，init value=-1 ***/
		//String suffix = "01.pdf";
		String suffix = startString+".pdf";
		String fname = "";
		String temp = "";
		int j = 0;
		int i = 0;
		File f = new File(pfolder);

		File[] list = f.listFiles(new FileFilter() {

			public boolean accept(File pathname) {

				String filename = pathname.getName();

				if (filename.startsWith(startString)) {

					return true;

				} else {

					return false;

				}
			}
		});

		if (list != null) {
			for (i = 0; i < list.length; i++) {
				File f1 = list[i];
				fname = f1.getName();
				j = fname.indexOf(".pdf");
				if (j < 0) {
					j = fname.indexOf(".jpg");
				}
				temp = fname.substring(j - 1, j);
				System.out.println(fname + ",get file temp=" + temp);
				/*** current file name,such as Y-V03.pdf,E-V05.jpg ***/
				if (Integer.valueOf(temp.charAt(0)).intValue() > v) {
					v = Integer.valueOf(temp.charAt(0)).intValue();
					suffix = fname;
				}

			}
		}
		System.err.println("suffix is" + suffix);
		return suffix;
	}
}
