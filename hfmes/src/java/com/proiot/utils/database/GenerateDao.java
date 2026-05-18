package com.proiot.utils.database;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.springframework.core.io.DefaultResourceLoader;

import com.proiot.utils.file.FileUtils;

import freemarker.template.Configuration;
import freemarker.template.Template;

public class GenerateDao {
	
	String tplPath="";
	String daoFileName="";
	
	public String getFileFullPath(String moduleBase, String className) throws Exception {
		File projectPath = new DefaultResourceLoader().getResource("").getFile();
		String separator = File.separator;
		while(!new File(projectPath.getPath()+separator+"src"+separator+"java").exists()){
			projectPath = projectPath.getParentFile();
		}
		System.out.println("projectPath:"+projectPath.getPath());
		
		 tplPath = StringUtils.replace(projectPath+"/src/java/com/proiot/utils/database/template", "/", separator);
		
		String daoPath = StringUtils.replaceEach(projectPath+"/src/java/"+StringUtils.lowerCase(moduleBase)+"/dao", 
				new String[]{"/", "."}, new String[]{separator, separator});
		//String fileName = "g:/temp/javaFiles/" + className + "Dao.java";
		String fileName =daoPath+separator + className + "Dao.java";
		return fileName;
	}
	
	public void init(String moduleBase, String className) throws Exception{
		File projectPath = new DefaultResourceLoader().getResource("").getFile();
		String separator = File.separator;
		while(!new File(projectPath.getPath()+separator+"src"+separator+"java").exists()){
			projectPath = projectPath.getParentFile();
		}
		System.out.println("projectPath:"+projectPath.getPath());
		
		 tplPath = StringUtils.replace(projectPath+"/src/java/com/proiot/utils/database/template", "/", separator);
		
		String daoPath = StringUtils.replaceEach(projectPath+"/src/java/"+StringUtils.lowerCase(moduleBase)+"/dao", 
				new String[]{"/", "."}, new String[]{separator, separator});
		daoFileName=daoPath+separator + className + "Dao.java";
		
		
	}
	
	/**首字母变成小 写*/
	 public  String lowcaseFirstLetter(String name) {	
		        char[] cs=name.toCharArray();
		        if(cs[0]<90)cs[0]+=32;
		        return String.valueOf(cs);
	 }
	public void getDaoFile(String moduleBase, String className,String tableName, ArrayList<DataField> fields) throws Exception {
		
		
		init( moduleBase,  className);
		//String fileName = "g:/temp/javaFiles/" + className + "Dao.java";

		Configuration cfg = new Configuration();
		cfg.setDirectoryForTemplateLoading(new File(tplPath));
		HashMap<String, String> model = new HashMap<String,String>();
		model.put("moduleBase", moduleBase);
		model.put("className", className);
		model.put("entityName",lowcaseFirstLetter(className));
		
		Template template = cfg.getTemplate("dao.ftl");
		String content = FreeMarkers.renderTemplate(template, model);
		FileUtils.writeWithFileChannerDMA(content, daoFileName);
		
		
	}
	
}
