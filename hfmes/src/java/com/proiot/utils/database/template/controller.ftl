package ${moduleBase}.controller;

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
import ${moduleBase}.domain.${className};
import com.proiot.frame.constansts.SystemErrorCode;
import com.proiot.frame.controller.BaseController;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.FileUploadError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.login.command.LoginCommand;
import ${moduleBase}.service.${className}Service;
import ${moduleBase}.service.impl.${className}ServiceImpl;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import ${moduleBase}.view.${className}ListExcelView;
import ${moduleBase}.view.${className}ListItext5PDFView;
import com.proiot.security.domain.User;
import com.proiot.utils.spring.PaginationSupport;

@Controller
@RequestMapping(value = "/${rootMap}")
public class ${className}Controller extends BaseController {
	@Autowired
	private ${className}ServiceImpl ${entityName}Service;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	@PostConstruct
	public void register() {
		logger.debug("${className}Controller is created");
	}

	@PreDestroy
	public void beforeDestory() {
		logger.info("end ${className}Controller will destory");
	}

	@RequestMapping(value = "/${entityName}List.ef")
	@ResponseBody 
	public ModelAndView startPage() {
	    ModelAndView mv = new ModelAndView("${rootMap}/${entityName}List");
	    return mv;
		//return "${rootMap}/${entityName}List";
	}

	@RequestMapping(value = "/ajaxSearch${className}List.ef")
	@ResponseBody
	public PaginationSupport ajaxSearch${className}List(
			HttpServletRequest request) {
		logger.info("${className} Controller ajaxSearch ${className} List----");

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

		PaginationSupport page = ${entityName}Service.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		// return retList;
		return page;

	}

	@RequestMapping(value = "/ajaxUpdate${className}.ef")
	@ResponseBody
	public String ajaxUpdate${className}(HttpServletRequest request) {
		System.out.println("${className} Controller : single ajaxUpdate.ef ");
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String email = request.getParameter("email");

		String oper = request.getParameter("oper");
		/*** edit ***/
		if (oper.equalsIgnoreCase("edit")) {
			int id = Integer.valueOf(request.getParameter("id"))
					.intValue();
			${className} ${entityName} = (${className}) (${entityName}Service
					.getById(id));

			${entityName}.setCode(code);
			${entityName}.setNameCn(nameCn);
			${entityName}.setNameEn(nameEn);
			

			${entityName}.increaseVersion();
			${entityName}.setUpdateDatetime(new Date());
			${entityName}Service.update${className}(${entityName});
			logger.debug("update${entityName} nameCn="
					+ nameCn + ",nameEn="
					+ nameEn + ",version="
					+ ${entityName}.getVersion());
		}

		if (oper.equalsIgnoreCase("add")) {
			${className} ${entityName} = new ${className}();
			${entityName}.setCode(code);
			${entityName}.setNameCn(nameCn);
			${entityName}.setNameEn(nameEn);
			${entityName}.setVersion(1);
			${entityName}.setUpdateDatetime(new Date());
			${entityName}.setCreateDatetime(new Date());
			${entityName}Service.add${className}(${entityName});

		}

		String successStr = "0";
		return successStr;

	}

	@RequestMapping(value = "/ajaxDelete${className}es.ef")
	@ResponseBody
	public String ajaxDelete${className}es(HttpServletRequest request) {
		System.out
				.println("${className} controller :ajaxDelete ${className}es.ef ");
		String ${entityName}IdStr = request.getParameter("${entityName}Id");
		String[] ${entityName}IdStrs = StringUtils.split(${entityName}IdStr, ",");
		for (int i = 0; i < ${entityName}IdStrs.length; i++) {
			System.out
					.println("${entityName} controller :start delete rows  data ${entityName}:"
							+ ${entityName}IdStrs[i]);
			int ${entityName}Id = Integer.valueOf(${entityName}IdStrs[i])
					.intValue();
			//${entityName}Service.delete${className}(${entityName}Id);
			
			
			Result result=${entityName}Service.delete${className}(${entityName}Id);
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

	@RequestMapping(value = "/export${className}ListToExcel.ef")
	public ModelAndView export${className}ListToExcel(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" export${className}ListToExcel  rowsPerPageStr:"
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

		List retList = ${entityName}Service
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		${className}ListExcelView view = new ${className}ListExcelView();
		ModelAndView md = new ModelAndView();
		md.addObject("${entityName}List", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/export${className}ListToPDF.ef")
	public ModelAndView export${className}ListToPDF(HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");

		String rowsPerPageStr = request.getParameter("rowsPerPage");

		System.out.println(" export${className}ListToPDF   rowsPerPageStr:"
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

		List retList = ${entityName}Service
				.findAllData(code, nameCn,
						nameEn, orderProperty, orderAsc);

		// return retList;
		Rectangle rectangle = PageSize.A4;
				
		//you can do :${className}ListItext5PDFView view = new ${className}ListItext5PDFView(rectangle.rotate());
		
		${className}ListItext5PDFView view = new ${className}ListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("${entityName}List", retList);
		md.setView(view);
		return md;
	}

	@RequestMapping(value = "/export${className}CurrentListToExcel.ef")
	public ModelAndView export${className}CurrentListToExcel(
			HttpServletRequest request) {
		String nameEn = request.getParameter("nameEn");
		String nameCn = request.getParameter("nameCn");
		String code = request.getParameter("code");
		String startIndexStr = request.getParameter("startIndex");
		String rowsPerPageStr = request.getParameter("rowsPerPage");
		System.out.println(" export${entityName} current page  rowsPerPageStr:"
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

		PaginationSupport page = ${entityName}Service.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;

		ModelAndView md = new ModelAndView();
		md.addObject("${entityName}List", page.getItems());
		md.setView(new ${className}ListExcelView());
		return md;
	}

	@RequestMapping(value = "/export${className}CurrentListToPDF.ef")
	public ModelAndView export${className}CurrentListToPDF(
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
				.println(" export${entityName}CurrentListToPDF.ef    rowsPerPageStr:"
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

		PaginationSupport page = ${entityName}Service.findLikeCombindToPage(
				code, nameCn, nameEn,
				startIndex, rowsPerPage, orderProperty, orderAsc);
		System.out.println("total records:" + page.getTotalCount());
		List retList = page.getItems();
		System.out.println("total records:" + page.getTotalCount()
				+ ",retList count:" + retList.size());
		// return retList;
		Rectangle rectangle = PageSize.A4;
		// 纵向排列		
		//${className}ListItext5PDFView view = new ${className}ListItext5PDFView(rectangle.rotate());
		
		${className}ListItext5PDFView view = new ${className}ListItext5PDFView(rectangle);
		ModelAndView md = new ModelAndView();
		md.addObject("${entityName}List", page.getItems());
		md.setView(view);
		return md;
	}

	/*
	 * public String ajaxUpload${className}List(@RequestParam("name") String
	 * fileName,
	 * 
	 * @RequestParam("file") MultipartFile file)
	 */
	/****支持多文件同时上传***/
	@RequestMapping(value = "/ajaxUpload${className}List.ef")
	@ResponseBody
	public FileUploadError  ajaxUpload${className}List(
			@RequestParam("file") MultipartFile[] files) {
		logger.info("${className} Controller ajaxUpload${className}List.ef----");
		FileUploadError err = new FileUploadError();		
			 for(int i = 0;i<files.length;i++){
				 int uploadReturnCode= upload${className}ListByFile(files[i]);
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
	
	
	public int upload${className}ListByFile(MultipartFile file) {
		logger.info("upload${entityName}ListByFile.ef----");
		try {
			
			if (!file.isEmpty()) {
				logger.info("${className}Controller ajaxUpload ${className} List.ef- is not empty ,file name:"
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
					logger.debug("upload${entityName}ListByFile  title:" + title[i]);
				}
				if (rowNum > 0) {
					for (int i = 1; i <= rowNum; i++) {
						row = sheet.getRow(i);
						${className} ${entityName} = new ${className}();
						${entityName}.setCode(trimCode(getCellFormatValue(row
								.getCell(0))));
						${entityName}.setNameEn(getCellFormatValue(row
								.getCell(1)));
						${entityName}.setNameCn(getCellFormatValue(row
								.getCell(2)));
						//${entityName}.setEmail(getCellFormatValue(row.getCell(3)));
						${entityName}.setUpdateDatetime(new Date());
						${entityName}.setCreateDatetime(new Date());
						if (!StringUtils.isBlank(${entityName}.getCode())
								&& ! StringUtils.isBlank(${entityName}.getNameCn())
								&& ! StringUtils.isBlank(${entityName}.getNameEn())) {

							System.out.println("${entityName}:" + ${entityName}.toString());
							${entityName}Service.add${className}(${entityName});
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

	
    
   @RequestMapping(value = "/${entityName}Edit.ef")
    @ResponseBody 
    public ModelAndView   ajaxEdit${className}(HttpServletRequest request) {
		System.out.println("${className} controller :${entityName}Edit.ef ");
		
		ModelAndView mv = new ModelAndView("/${rootMap}/${entityName}Edit");
		String idStr=  request.getParameter("id"); 
		
		if(StringUtils.isBlank(idStr) || StringUtils.isEmpty(idStr)){
			${className} ${entityName} = new ${className}();
			mv.addObject("${entityName}",${entityName});
		}else{
		  int id = Integer.valueOf( idStr).intValue();
		  ${className} ${entityName} = ${entityName}Service.getById(id);
		  mv.addObject("${entityName}",${entityName});
		}
	
		return mv;
    }
    
   @RequestMapping(value = "/${entityName}Copy.ef")
   @ResponseBody 
   public ModelAndView   ajaxEdit${className}Copy(HttpServletRequest request) {
	    
	  ModelAndView mv = new ModelAndView("/${rootMap}/${entityName}Edit");
		String idStr=  request.getParameter("id"); 
		int id = Integer.valueOf( idStr).intValue();
		${className} ${entityName} = ${entityName}Service.getById(id);
		${entityName}.setId(0);
		mv.addObject("${entityName}",${entityName});
		
	
		return mv;
   }
    
    @RequestMapping(value = "/ajaxSave${className}Detail.ef")
    @ResponseBody 
    public String   ajaxSave${className}Detail(@Valid   ${className} ${entityName},BindingResult bindingResult,HttpServletRequest request) {
    	 logger.debug("update ${className}  to update :="+${entityName}.toString());
    	 if(bindingResult.hasErrors()){
    		 Result result =new Result();
    		 result.setResultCode("ValidationError"); 
    		 result.setMessage(getLocalMessage("ValidationError"));
    		 List<FieldError> errList=  bindingResult.getFieldErrors();
    		 ArrayList<BaseError> baseErrList = new ArrayList<BaseError>();
    		 for(FieldError fieldError: errList ){
    			 String errCode = "${entityName}."+fieldError.getField()+"."+fieldError.getCode();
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
    	     ${entityName}.setUpdateBy(user.getUserCode());
    	     Result validateResult=${entityName}Service.validateUpdate(${entityName});
    	    if(!validateResult.getResultCode().equalsIgnoreCase(Result.Success)){
    	    	    validateResult.setMessage(getLocalMessage(validateResult.getResultCode()));
    	    	    return com.alibaba.fastjson.JSON.toJSONString(validateResult);
    	    }
        if( ${entityName}.getId()<=0){
             
        	  ${entityName}.setCreateBy(user.getUserCode());
        	  
              Result result=${entityName}Service.add${className}(${entityName});
              result.setMessage(getLocalMessage(result.getResultCode()));   
          	  return com.alibaba.fastjson.JSON.toJSONString(result);   
        }else{
			${className} ${entityName}Edit= (${className})( ${entityName}Service.getById(${entityName}.getId()));
			String createByOrginal= ${entityName}Edit.getCreateBy();
			Date   creteDatetimeOrginal= ${entityName}Edit.getCreateDatetime();
			if(${entityName}Edit.getVersion()!=${entityName}.getVersion()){
				Result result= new Result();
				result.setResultCode(Result.versionChanged);
				result.setMessage(getLocalMessage(Result.versionChanged));
				return com.alibaba.fastjson.JSON.toJSONString(result);  
			}
			
			<#list columns as item>
       	          ${entityName}Edit.${item.setterName}(${entityName}.${item.getterName}());
			</#list>
			
			//${entityName}Edit.setCode(${entityName}.getCode());
			//${entityName}Edit.setNameCn(${entityName}.getNameCn());
			//${entityName}Edit.setNameEn(${entityName}.getNameEn());
			
			${entityName}Edit.increaseVersion();
			${entityName}Edit.setUpdateDatetime(new Date());
			${entityName}Edit.setUpdateBy(user.getUserCode());
			
			${entityName}Edit.setCreateBy(createByOrginal);
			${entityName}Edit.setCreateDatetime(creteDatetimeOrginal);
       	    
       	    
       	    
       	    
	        Result result= ${entityName}Service.update${className}( ${entityName}Edit);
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
