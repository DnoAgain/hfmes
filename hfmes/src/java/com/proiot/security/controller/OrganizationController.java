package com.proiot.security.controller;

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
import com.proiot.security.domain.Organization;
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import com.proiot.security.service.OrganizationService;
import com.proiot.security.service.impl.OrganizationServiceImpl;
import com.proiot.security.view.OrganizationListExcelView;
import com.proiot.security.view.OrganizationListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/security")
public class OrganizationController extends BaseController {
	@Autowired
	private OrganizationServiceImpl organizationService;

	@PostConstruct
	public void register() {
		logger.debug("OrganizationController is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end OrganizationController will destory");
	}

	@RequestMapping(value = "/organizationList.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("security/organizationList");
	    return mv;
		//return "security/organizationList";
	}

	@RequestMapping(value = "/ajaxSearchOrganizationList.ef")
	@ResponseBody
	public PaginationSupport ajaxSearchOrganizationList(
			HttpServletRequest request) {
		logger.info("Organization Controller ajaxSearch Organization List----");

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

		PaginationSupport page = organizationService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdateOrganization.ef")
	@ResponseBody
	public String ajaxUpdateOrganization(HttpServletRequest request) {
		System.out.println("Organization Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			Organization organization = (Organization) (organizationService
					.getById(id));

			organization.setCode(code);
			organization.setNameCn(nameCn);
			organization.setNameEn(nameEn);
			

			organization.increaseVersion();
			organization.setUpdateDatetime(new Date());
			organizationService.updateOrganization(organization);
			logger.debug("updateorganization nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ organization.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			Organization organization = new Organization();
			organization.setCode(code);
			organization.setNameCn(nameCn);
			organization.setNameEn(nameEn);
			organization.setVersion(1);
			organization.setUpdateDatetime(new Date());
			organization.setCreateDatetime(new Date());
			organizationService.addOrganization(organization);

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDeleteOrganizationes.ef")
	@ResponseBody
	public String ajaxDeleteOrganizationes(HttpServletRequest request) {
		System.out
				.println("Organization controller :ajaxDelete Organizationes.ef ");
		String organizationIdStr = request.getParameter("organizationId");
		String[] organizationIdStrs = StringUtils.split(organizationIdStr, ",");
		for (int i = 0; i < organizationIdStrs.length; i++) {
			System.out
					.println("organization controller :start delete rows  data organization:"
							+ organizationIdStrs[i]);
			int organizationId = Integer.valueOf(organizationIdStrs[i])
					.intValue();
			//organizationService.deleteOrganization(organizationId);
			
			
			Result result=organizationService.deleteOrganization(organizationId);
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

	@RequestMapping(value = "/exportOrganizationListToExcel.ef")
	public ModelAndView exportOrganizationListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportOrganizationListToExcel  rowsPerPageStr:"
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

		List retList = organizationService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		OrganizationListExcelView view = new OrganizationListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("organizationList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportOrganizationListToPDF.ef")
	public ModelAndView exportOrganizationListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" exportOrganizationListToPDF   rowsPerPageStr:"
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

		List retList = organizationService
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :OrganizationListItext5PDFView view = new OrganizationListItext5PDFView(rectangle.rotate());
		
		OrganizationListItext5PDFView view = new OrganizationListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("organizationList", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/exportOrganizationCurrentListToExcel.ef")
	public ModelAndView exportOrganizationCurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" exportorganization current page  rowsPerPageStr:"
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

		PaginationSupport page = organizationService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("organizationList", page.getItems());
		md.setView(new OrganizationListExcelView());
		return md;
	}

	@RequestMapping(value = "/exportOrganizationCurrentListToPDF.ef")
	public ModelAndView exportOrganizationCurrentListToPDF(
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
				.println(" exportorganizationCurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = organizationService.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//OrganizationListItext5PDFView view = new OrganizationListItext5PDFView(rectangle.rotate());
		
		OrganizationListItext5PDFView view = new OrganizationListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("organizationList", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUploadOrganizationList(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUploadOrganizationList.ef")
	@ResponseBody
	public FileUploadError  ajaxUploadOrganizationList(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("Organization Controller ajaxUploadOrganizationList.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= uploadOrganizationListByFile(files[i]);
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
	
	
	public int uploadOrganizationListByFile(MultipartFile file) {
		logger.info("uploadorganizationListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("OrganizationController ajaxUpload Organization List.ef- is not empty ,file name:"
						+ file.getName()
						+ ","
						+ file.getContentType()
						+ ",original:" + file.getOriginalFilename());
				/*
				 * byte[] bytes = file.getBytes(); file.transferTo(new
				 * File("g:/temp/next.xls"));
				 */
				////
				XSSFWorkbook wb=new XSSFWorkbook(file.getInputStream());
				Sheet  sheet = wb.getSheetAt(0);
				Row row = sheet.getRow(0);
				int colNum = row.getPhysicalNumberOfCells();
				int rowNum = sheet.getLastRowNum();
				logger.debug("colNum:" + colNum + ",rowNum:" + rowNum);
				String[] title = new String[colNum];
				for (int i = 0; i < colNum; i++) {

					title[i] = getCellFormatValue(row.getCell( i));
					logger.debug("uploadorganizationListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						Organization organization = new Organization();
						organization.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						organization.setNameEn(getCellFormatValue(row
								.getCell(1)));
						organization.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//organization.setEmail(getCellFormatValue(row.getCell(3)));
						organization.setUpdateDatetime(new Date());
						organization.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(organization.getCode())
								&& ! StringUtils.isBlank(organization.getNameCn())
								&& ! StringUtils.isBlank(organization.getNameEn())) {

							System.out.println("organization:" + organization.toString());
							organizationService.addOrganization(organization);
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

	
    
   @RequestMapping(value = "/organizationEdit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEditOrganization(HttpServletRequest request) {
		System.out.println("Organization controller :organizationEdit.ef ");
		
		ModelAndView mv = new ModelAndView("/security/organizationEdit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			Organization organization = new Organization();
			mv.addObject("organization",organization);
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  Organization organization = organizationService.getById(id);
		  mv.addObject("organization",organization);
		}
	
		return mv;
    }
    
    @RequestMapping(value = "/ajaxSaveOrganizationDetail.ef")
    @ResponseBody 
    public String   ajaxSaveOrganizationDetail(@Valid   Organization organization,BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update Organization  to update :="+organization.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "organization."+fieldError.getField()+"."+fieldError.getCode();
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
    	     organization.setUpdateBy(user.getUserCode());
    	     Result validateResult=organizationService.validateUpdate(organization);
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( organization.getId()<=0){
             
        	  organization.setCreateBy(user.getUserCode());
        	  
              Result result=organizationService.addOrganization(organization);
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			Organization organizationEdit= (Organization)( organizationService.getById(organization.getId()));
			String createByOrginal= organizationEdit.getCreateBy();
			Date   creteDatetimeOrginal= organizationEdit.getCreateDatetime();
			if(organizationEdit.getVersion()!=organization.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
       	          organizationEdit.setCode(organization.getCode());
       	          organizationEdit.setId(organization.getId());
       	          organizationEdit.setSuperCode(organization.getSuperCode());
       	          organizationEdit.setCreateDatetime(organization.getCreateDatetime());
       	          organizationEdit.setUpdateDatetime(organization.getUpdateDatetime());
       	          organizationEdit.setVersion(organization.getVersion());
       	          organizationEdit.setContact(organization.getContact());
       	          organizationEdit.setTelephone(organization.getTelephone());
       	          organizationEdit.setFax(organization.getFax());
       	          organizationEdit.setAddress(organization.getAddress());
       	          organizationEdit.setNameCn(organization.getNameCn());
       	          organizationEdit.setWeixinNo(organization.getWeixinNo());
       	          organizationEdit.setEmail(organization.getEmail());
       	          organizationEdit.setNameEn(organization.getNameEn());
       	          organizationEdit.setCountryCode(organization.getCountryCode());
       	          organizationEdit.setProvinceCode(organization.getProvinceCode());
       	          organizationEdit.setCityCode(organization.getCityCode());
       	          organizationEdit.setZoneCode(organization.getZoneCode());
       	          organizationEdit.setStreeCode(organization.getStreeCode());
       	          organizationEdit.setCreateBy(organization.getCreateBy());
       	          organizationEdit.setUpdateBy(organization.getUpdateBy());
			
			//organizationEdit.setCode(organization.getCode());
			//organizationEdit.setNameCn(organization.getNameCn());
			//organizationEdit.setNameEn(organization.getNameEn());
			
			organizationEdit.increaseVersion();
			organizationEdit.setUpdateDatetime(new Date());
			organizationEdit.setUpdateBy(user.getUserCode());
			
			organizationEdit.setCreateBy(createByOrginal);
			organizationEdit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= organizationService.updateOrganization( organizationEdit);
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
