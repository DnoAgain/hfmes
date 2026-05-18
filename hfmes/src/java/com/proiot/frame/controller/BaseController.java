package com.proiot.frame.controller;

import java.beans.PropertyEditorSupport;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.annotation.PostConstruct;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Cell;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.itextpdf.text.pdf.PdfStructTreeController.returnType;
import com.proiot.bas.domain.BasDictData;
import com.proiot.bas.service.impl.BasDictDataServiceImpl;
import com.proiot.bas.service.impl.BasDictTypeServiceImpl;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.frame.domain.SystemError;
import com.proiot.security.domain.User;
import com.proiot.torque.domain.NiujuCompleterecord;
import com.proiot.torque.domain.NiujuTaskrecord;
import com.proiot.torque.domain.TorqueGun;
import com.proiot.torque.service.impl.NiujuTaskrecordServiceImpl;
import com.proiot.torque.service.impl.TorqueGunServiceImpl;

import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.core.util.StatusPrinter;

public class BaseController {
	/*** 在构造函数后执行 ***/
	protected Logger logger;

	@Autowired
	public BasDictTypeServiceImpl basDictTypeService;

	@PostConstruct
	public void setLogger() {
		logger = LoggerFactory.getLogger("controllerLogger");
		logger.info("BasController is created:");

	}

	/*** 为日期类型判断 **/
	@InitBinder
	protected void initBinder(WebDataBinder binder) {
		// binder.setValidator(new ProductPlanValidator());
		binder.registerCustomEditor(Date.class, new PropertyEditorSupport() {
			public void setAsText(String value) {
				System.out.println("binding date value=" + value);
				try {
					if (!StringUtils.isBlank(value) && value.contains(":")) {
						setValue(new SimpleDateFormat("yyyy/MM/dd HH:mm:ss").parse(value));
						// System.out.println("initBinder timer="+(new SimpleDateFormat("yyyy/MM/dd
						// HH:mm:ss").parse(value)));
					} else if (!StringUtils.isBlank(value) && !value.equalsIgnoreCase("null")) {
						setValue(new SimpleDateFormat("yyyy/MM/dd").parse(value));
					} else {
						System.out.println("date is null");
						setValue(null);
					}
				} catch (ParseException e) {
					System.out.println("binding exception " + e.toString());
					setValue(null);
				}
			}
		});
	}

	/*** 这个是所有Exception入口，没办法统配一切 ***/
	/*
	 * @ExceptionHandler(Exception.class) public String
	 * runtimeExceptionHandler(Exception runtimeException) {
	 * logger.error("BaseController catch exception resolve:"+runtimeException.
	 * getLocalizedMessage()); BaseError err = new BaseError(); err.setCode(999999);
	 * err.setCodeName("sys.err"); err.setDescription("System Problem"); return
	 * "exception/exception"; }
	 */

	private String allowSuffix = "jpg,png,gif,jpeg";// 允许文件格式
	private long allowSize = 2L;// 允许文件大小
	private String fileName;
	private String[] fileNames;

	public String getAllowSuffix() {
		return allowSuffix;
	}

	public void setAllowSuffix(String allowSuffix) {
		this.allowSuffix = allowSuffix;
	}

	public long getAllowSize() {
		return allowSize * 1024 * 1024;
	}

	public void setAllowSize(long allowSize) {
		this.allowSize = allowSize;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String[] getFileNames() {
		return fileNames;
	}

	public void setFileNames(String[] fileNames) {
		this.fileNames = fileNames;
	}

	/**
	 * 
	 * <p class="detail">
	 * 功能：重新命名文件
	 * </p>
	 * 
	 * @author wangsheng
	 * @date 2014年9月25日
	 * @return
	 */
	private String getFileNameNew() {
		SimpleDateFormat fmt = new SimpleDateFormat("yyyyMMddHHmmssSSS");
		return fmt.format(new Date());
	}

	/**
	 * 
	 * <p class="detail">
	 * 功能：文件上传
	 * </p>
	 * 
	 * @author wangsheng
	 * @date 2014年9月25日
	 * @param files
	 * @param destDir
	 * @throws Exception
	 */
	public void uploads(MultipartFile[] files, String destDir, HttpServletRequest request) throws Exception {
		String path = request.getContextPath();
		String basePath = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + path;
		try {
			fileNames = new String[files.length];
			int index = 0;
			for (MultipartFile file : files) {
				String suffix = file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf(".") + 1);
				int length = getAllowSuffix().indexOf(suffix);
				if (length == -1) {
					throw new Exception("请上传允许格式的文件");
				}
				if (file.getSize() > getAllowSize()) {
					throw new Exception("您上传的文件大小已经超出范围");
				}
				String realPath = request.getSession().getServletContext().getRealPath("/");
				File destFile = new File(realPath + destDir);
				if (!destFile.exists()) {
					destFile.mkdirs();
				}
				String fileNameNew = getFileNameNew() + "." + suffix;//
				File f = new File(destFile.getAbsoluteFile() + "\\" + fileNameNew);
				file.transferTo(f);
				f.createNewFile();
				fileNames[index++] = basePath + destDir + fileNameNew;
			}
		} catch (Exception e) {
			throw e;
		}
	}

	/**
	 * 
	 * <p class="detail">
	 * 功能：文件上传
	 * </p>
	 * 
	 * @author wangsheng
	 * @date 2014年9月25日
	 * @param files
	 * @param destDir
	 * @throws Exception
	 */
	public void upload(MultipartFile file, String destDir, HttpServletRequest request) throws Exception {
		String path = request.getContextPath();
		String basePath = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + path;
		try {
			String suffix = file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf(".") + 1);
			int length = getAllowSuffix().indexOf(suffix);
			if (length == -1) {
				throw new Exception("请上传允许格式的文件");
			}
			if (file.getSize() > getAllowSize()) {
				throw new Exception("您上传的文件大小已经超出范围");
			}

			String realPath = request.getSession().getServletContext().getRealPath("/");
			File destFile = new File(realPath + destDir);
			if (!destFile.exists()) {
				destFile.mkdirs();
			}
			String fileNameNew = getFileNameNew() + "." + suffix;
			File f = new File(destFile.getAbsoluteFile() + "/" + fileNameNew);
			file.transferTo(f);
			f.createNewFile();
			fileName = basePath + destDir + fileNameNew;
		} catch (Exception e) {
			throw e;
		}
	}

	public String getLocalErrorMessage(String messageCode) {
		Locale myLocale = Locale.SIMPLIFIED_CHINESE;
		ResourceBundle bundle = ResourceBundle.getBundle("i18n/error_message", myLocale);
		return bundle.getString(messageCode);
	}

	public String getCellFormatValue(Cell cell) {
		String cellvalue = "";
		if (cell != null) {
			switch (cell.getCellType()) {
			case NUMERIC:
			case FORMULA: {
				if (DateUtil.isCellDateFormatted(cell)) {
					Date date = cell.getDateCellValue();
					SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
					cellvalue = sdf.format(date);
				} else {
					cellvalue = String.valueOf(cell.getNumericCellValue());
				}
				break;
			}
			case STRING:
				cellvalue = cell.getRichStringCellValue().getString();
				break;
			default:
				cellvalue = " ";
			}
		} else {
			cellvalue = "";
		}
		return cellvalue;

	}

	@Autowired
	private NiujuTaskrecordServiceImpl niujuTaskrecordService;
	@Autowired
	private TorqueGunServiceImpl torqueGunService;
	@Autowired
	private BasDictDataServiceImpl basDictDataService;

	public void sendniujutask(String task) {

//		System.err.println("wbs is =" + wbs);
//    	NiujuTaskrecord niujuTaskrecord = niujuTaskrecordService.getNiujuTaskrecord(wbs,seq);
//    	
//    	String task = niujuTaskrecord.getNiujutask();

		String[] tasklist = task.split(",");
		for (int i = 0; i < tasklist.length; i++) {

			TorqueGun torqueGun = torqueGunService.getniuju(tasklist[i]);

			//String writeResult = writeFile(torqueGun, "0001", "0060", "000");
			//2025 0508 niuju 0001 cancel
			//String writeResult = writecommand(torqueGun, "0001", "0060", "000");
//			System.err.println("writeResult is =" + writeResult);
//			if (!writeResult.equalsIgnoreCase("success")) {
//				torqueGun.setGunStatus("0");
//				torqueGunService.updateTorqueGun(torqueGun);
//
//			}

		//	torqueGun.setGunStatus("1");
		//	torqueGunService.updateTorqueGun(torqueGun);

		}

	}

	public String resetniujutask(String sn, String seq) {
		String[] wbss = sn.split("-");
		String wbs = wbss[0];

		NiujuTaskrecord niujuTaskrecord = niujuTaskrecordService.getNiujuTaskrecord(wbs, seq);
		if (niujuTaskrecord != null) {
			String niujuguncodes = niujuTaskrecord.getGuncode();
			String[] guncodes = niujuguncodes.split(",");
			System.err.println("guncodes" + guncodes);
			if (guncodes != null) {
				for (String item : guncodes) {
					TorqueGun torqueGun = torqueGunService.findByCode(item);
					if (torqueGun.getGunStatus().equalsIgnoreCase("3")) {
						//String writeResult = writeFile(torqueGun, "0020", "0043", "0010");// 任务完成确认 将枪启动
						String writeResult = writecommand(torqueGun, "0043", "0010", "0010");// 任务完成确认 将枪启动
						if (!writeResult.equalsIgnoreCase("success")) {
							Result result = new Result();
							result.setResultCode(Result.Success);
							result.setMessage("命令下发失败，清除任务重新下发");
							return com.alibaba.fastjson.JSON.toJSONString(result);
						}

						torqueGun.setJobSrewnum(0);
						torqueGun.setCurrentProductsn("");
						torqueGun.setCurrentSeq("");
						torqueGun.setGunJobnum("");
						torqueGun.setGunStatus("0");
						torqueGun.setCurrentJob("");
						torqueGunService.updateTorqueGun(torqueGun);
					}
					int i = 0;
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
			}
		} else {
			System.out.println("no niujutask");
			// resetniujutask(sn1,wkaddr);
		}

		// end 20241101pan niujukakong
		return "success";

	}

	public String writeFile(TorqueGun controlGun, String mid, String version, String pset) {
		// 生成文件名 (IP_port 格式)
		String gunIp = controlGun.getGunIp();
		String gunPort = controlGun.getGunPort();
		String ipPort = gunIp + "_" + gunPort;
		String filePath = "D:\\niuju\\send\\" + ipPort + ".txt";
 
		// 检查是否有相同的文件名
		File file = new File(filePath);
		if (file.exists()) {
			System.out.println("文件名已存在，请检查！" + filePath);
			return "文件名已存在，请检查！";
		}
		String content = "";

		System.err.println("pset" + pset);
		content = "mid=" + mid + "\n" + "version=" + version + "\n" + "jobnum=" + pset;

		// 写入文件
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
			writer.write(content);
			System.out.println("文件写入成功: " + filePath);
			writer.close();
		} catch (IOException e) {
			e.printStackTrace();
			return "文件写入失败！";
		}

		return "Success";
	}
	
	
	public String writecommand(TorqueGun controlGun, String mid, String version, String pset) {
		// 生成文件名 (IP_port 格式)
		String gunIp = controlGun.getGunIp();
		String gunPort = controlGun.getGunPort();
		String ipPort = gunIp + "_" + gunPort;
		//String filePath = "D:\\niuju\\send\\" + ipPort + ".txt";
 
		
		if (!(controlGun.getCommendjson()==null||controlGun.getCommendjson().isEmpty())) {
			System.out.println("前一条命令未删除");
			return "前一条命令未删除";
		}
		
		String commendJsonStr = String.format("{\"mid\": \"%s\", \"version\": \"%s\", \"jobnum\": \"%s\"}", mid, version, pset);

		    // 设置Commendjson
	   controlGun.setCommendjson(commendJsonStr);
	   controlGun.setUpdateBy("PCS");
	   controlGun.setUpdateDatetime(new java.util.Date());
	   torqueGunService.updateTorqueGun(controlGun);

		System.err.println("pset" + pset);
		System.err.println("gunIp:" + gunIp+"gunPort:"+gunPort);
		
		
		

		return "Success";
	}

}
