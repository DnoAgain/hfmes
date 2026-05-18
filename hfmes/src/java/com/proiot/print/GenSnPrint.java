package com.proiot.print;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.springframework.core.io.DefaultResourceLoader;

import com.proiot.product.domain.ProductPlanBreaker;
import com.proiot.switchgear.domain.ProductBom;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.utils.database.FreeMarkers;
import com.proiot.utils.file.FileUtils;

import freemarker.template.Configuration;
import freemarker.template.Template;

public class GenSnPrint {

	/** 首字母变成小写 */
	public String lowcaseFirstLetter(String name) {
		char[] cs = name.toCharArray();
		if (cs[0] < 90)
			cs[0] += 32;
		return String.valueOf(cs);
	}

	public String getBarAirboxPrint(String templatefile, ProductPlanSwitchgear item) throws Exception {

		int i = templatefile.lastIndexOf(File.separator);

		System.out.println("getBarAirboxPrint templatefile=" + templatefile);
		// String tplPath="/Users/raohanmin/Documents/temp/zebraprint/";
		String tplPath = templatefile.substring(0, i + 1);
		String actualfile = templatefile.substring(i + 1);
		String exportfile = "/Users/raohanmin/Documents/temp/zebraprint/" + item.getCode() + ".prn";
		if (System.getProperty("os.name").toUpperCase().indexOf("WIN") >= 0) {
			exportfile = "d:/temp/print/" + item.getCode() + ".prn";
		}
		Configuration cfg = new Configuration();
		cfg.setDirectoryForTemplateLoading(new File(tplPath));
		cfg.setDefaultEncoding("UTF-8");
		HashMap<String, Object> model = new HashMap<String, Object>();

		model.put("sn", item.getCode());
		model.put("combinetype", item.getCombineType());

		model.put("customer", item.getCustomerNameCn());
		model.put("groupNo", item.getWbs());
		// Template template = cfg.getTemplate("rmdq.prn");
		Template template = cfg.getTemplate(actualfile);

		String content = FreeMarkers.renderTemplate(template, model);
		// FileUtils.writeWithFileChannerDMA(content, exportfile,true);
		FileUtils.writeWithFile(content, exportfile, true);
		return exportfile;

	}

	public String getBomPrint(String templatefile, ProductBom item) throws Exception {

		int i = templatefile.lastIndexOf(File.separator);

		System.out.println("getBomPrint templatefile=" + templatefile);
		// String tplPath="/Users/raohanmin/Documents/temp/zebraprint/";
		String tplPath = templatefile.substring(0, i + 1);
		String actualfile = templatefile.substring(i + 1);
		String exportfile = "/Users/raohanmin/Documents/temp/zebraprint/" + item.getCode() + ".prn";
		if (System.getProperty("os.name").toUpperCase().indexOf("WIN") >= 0) {
			exportfile = "d:/temp/print/" + item.getCode() + ".prn";
		}
		Configuration cfg = new Configuration();
		cfg.setDirectoryForTemplateLoading(new File(tplPath));
		cfg.setDefaultEncoding("UTF-8");
		HashMap<String, Object> model = new HashMap<String, Object>();

		model.put("code", item.getCode());
		model.put("materialCode", item.getMaterialNo());
		model.put("materialname", item.getMaterialDescription());
		model.put("unit", item.getBomUnit());
		model.put("unmber", item.getRequiredQty());
		// Template template = cfg.getTemplate("rmdq.prn");
		Template template = cfg.getTemplate(actualfile);

		String content = FreeMarkers.renderTemplate(template, model);
		// FileUtils.writeWithFileChannerDMA(content, exportfile,true);
		FileUtils.writeWithFile(content, exportfile, true);
		return exportfile;

	}

	public String getBarBreakerPrint(String templatefile, ProductPlanBreaker item) throws Exception {

		int i = templatefile.lastIndexOf(File.separator);

		System.out.println("getBarAirboxPrint templatefile=" + templatefile);
		// String tplPath="/Users/raohanmin/Documents/temp/zebraprint/";
		String tplPath = templatefile.substring(0, i + 1);
		String actualfile = templatefile.substring(i + 1);
		String exportfile = "/Users/raohanmin/Documents/temp/zebraprint/" + item.getCode() + ".prn";
		if (System.getProperty("os.name").toUpperCase().indexOf("WIN") >= 0) {
			exportfile = "d:/temp/print/" + item.getCode() + ".prn";
		}
		Configuration cfg = new Configuration();
		cfg.setDirectoryForTemplateLoading(new File(tplPath));
		HashMap<String, Object> model = new HashMap<String, Object>();

		model.put("sn", item.getCode());

		model.put("customer", item.getCustomerNameCn());
		// Template template = cfg.getTemplate("rmdq.prn");
		Template template = cfg.getTemplate(actualfile);

		String content = FreeMarkers.renderTemplate(template, model);
		// FileUtils.writeWithFileChannerDMA(content, exportfile,true);
		FileUtils.writeWithFile(content, exportfile, true);
		return exportfile;

	}

	public String getCurrentDate() {
		java.util.Date dt = new java.util.Date();
		String strDateFormat = "yyyy-MM-dd";
		SimpleDateFormat sdf = new SimpleDateFormat(strDateFormat);
		return sdf.format(dt);
	}

}
