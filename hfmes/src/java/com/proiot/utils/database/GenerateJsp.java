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

public class GenerateJsp {
	
	String tplPath="";
	String editJspFileName= "";
	String listJspFileName="";
	String listHeaderJspFileName="";
	String searJspFileName="";
	
	
	
	public void init(String moduleBase, String className) throws Exception{
		File projectPath = new DefaultResourceLoader().getResource("").getFile();
		String separator = File.separator;
		while(!new File(projectPath.getPath()+separator+"src"+separator+"java").exists()){
			projectPath = projectPath.getParentFile();
		}
		System.out.println("projectPath:"+projectPath.getPath());
		
		 tplPath = StringUtils.replace(projectPath+"/src/java/com/proiot/utils/database/template/popupjsp", "/", separator);
		
		String jspPath = StringUtils.replaceEach(projectPath+"/WebContent/pages/"+StringUtils.lowerCase(moduleBase), 
				new String[]{"/", "."}, new String[]{separator, separator});
		
		editJspFileName= jspPath+separator + lowcaseFirstLetter(className) + "Edit.jsp";
		listJspFileName=jspPath+separator + lowcaseFirstLetter(className) + "List.jsp";
		listHeaderJspFileName=jspPath+separator + lowcaseFirstLetter(className) + "ListHeader.jsp";
		searJspFileName=jspPath+separator + lowcaseFirstLetter(className) + "Search.jsp";
		
		
	}
	
	/**首字母变成小写*/
	 public  String lowcaseFirstLetter(String name) {	
		        char[] cs=name.toCharArray();
		        if(cs[0]<90)cs[0]+=32;
		        return String.valueOf(cs);
	 }
	public void getPopupJspFiles(String moduleBase, String className,String tableName, ArrayList<DataField> fields,String rootMap,String pageGroupHeader,String pageMenuHeader) throws Exception {
		
		
		init( rootMap,  className);
		

		Configuration cfg = new Configuration();
		cfg.setDirectoryForTemplateLoading(new File(tplPath));
		HashMap<String, Object> model = new HashMap<String,Object>();
		model.put("moduleBase", moduleBase);
		model.put("className", className);
		model.put("entityName",lowcaseFirstLetter(className));
		model.put("rootMap", rootMap);
		model.put("pageGroupHeader", pageGroupHeader);
		model.put("pageMenuHeader", pageMenuHeader);
		model.put("columns",fields);
		
		Template template = cfg.getTemplate("Edit.ftl");
		
		String content = FreeMarkers.renderTemplate(template, model);
		FileUtils.writeWithFileChannerDMA(content, editJspFileName);
		
		
		template = cfg.getTemplate("List.ftl");
		content = FreeMarkers.renderTemplate(template, model);
		FileUtils.writeWithFileChannerDMA(content, listJspFileName);
		
		template = cfg.getTemplate("ListHeader.ftl");
		content = FreeMarkers.renderTemplate(template, model);
		FileUtils.writeWithFileChannerDMA(content, listHeaderJspFileName);
		
		template = cfg.getTemplate("Search.ftl");
		content = FreeMarkers.renderTemplate(template, model);
		FileUtils.writeWithFileChannerDMA(content, searJspFileName);
		
		
	}
	
}
