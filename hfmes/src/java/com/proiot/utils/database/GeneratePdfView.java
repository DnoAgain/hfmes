package com.proiot.utils.database;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.HashMap;

import org.apache.commons.lang3.StringUtils;
import org.springframework.core.io.DefaultResourceLoader;

import com.itextpdf.text.Element;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPCell;
import com.proiot.utils.file.FileUtils;
import com.proiot.utils.pdf.PDFUtil;

import freemarker.template.Configuration;
import freemarker.template.Template;

public class GeneratePdfView {
	String tplPath="";
	String pdfViewFileName="";
	
	/**首字母变成大写*/
	 public  String captureName(String name) {	
		        char[] cs=name.toCharArray();
		        if(cs[0]>96)cs[0]-=32;
		        return String.valueOf(cs);
	 }
	
	/**首字母变成小写*/
	 public  String lowcaseFirstLetter(String name) {	
		        char[] cs=name.toCharArray();
		        if(cs[0]<90)cs[0]+=32;
		        return String.valueOf(cs);
	 }
	/* public String getDataName(String fieldName) {
			String dataName = "";
			if(fieldName.indexOf("_")>0){
				String ds[]= StringUtils.split(fieldName,"_");
				dataName=ds[0]+captureName(ds[1]);
			}else{
				dataName= fieldName;
			}

			return dataName;
		}*/
	 
	 public String getDataName(String fieldName) {
			String dataName = "";
			if (fieldName.indexOf("_") > 0) {
				String ds[] = StringUtils.split(fieldName, "_");
				dataName = ds[0];
				for(int i=1;i<ds.length;i++)
				dataName = dataName + captureName(ds[i]);
			} else {
				dataName = fieldName;
			}

			return dataName;
		}
	 public String getColumnHeaderStr(ArrayList<DataField> fields){
		 StringBuffer bf = new StringBuffer();
		 /* dataTable.addCell(PDFUtil.getColumnHeader("序号", FontChinese,
				Element.ALIGN_CENTER)); */
		 int i=1;
		 for(DataField field:fields){
			 if(!field.getFieldName().equalsIgnoreCase("code"))
			 bf.append("        dataTable.addCell(PDFUtil.getColumnHeader(\""+field.getFieldName()+
					 "\",FontChinese, 	Element.ALIGN_CENTER));\n");
		 }
		 return bf.toString();
	 }
	 
	 public String getFieldPropertiesStr(ArrayList<DataField> fields, String className){
		 StringBuffer bf = new StringBuffer();
		 /* dataCell = new PdfPCell(new Paragraph(country.getCode(),
						FontChinese)); */
		 int i=1;
		 for(DataField field:fields){
			 if(!field.getFieldName().equalsIgnoreCase("code"))
			 bf.append("        dataCell = new PdfPCell(new Paragraph(\" \"+"+lowcaseFirstLetter(className)+".get"
			 +captureName(getDataName(field.getFieldName()))+"( ),FontChinese));\n");
			 bf.append("        dataTable.addCell(dataCell);\n\n");
		 }
		 return bf.toString();
	 }
	
	public void init(String moduleBase, String className) throws Exception{
		File projectPath = new DefaultResourceLoader().getResource("").getFile();
		String separator = File.separator;
		while(!new File(projectPath.getPath()+separator+"src"+separator+"java").exists()){
			projectPath = projectPath.getParentFile();
		}
		System.out.println("projectPath:"+projectPath.getPath());
		
		 tplPath = StringUtils.replace(projectPath+"/src/java/com/proiot/utils/database/template", "/", separator);
		
		String daoPath = StringUtils.replaceEach(projectPath+"/src/java/"+StringUtils.lowerCase(moduleBase)+"/view", 
				new String[]{"/", "."}, new String[]{separator, separator});
		pdfViewFileName=daoPath+separator + className + "ListItext5PDFView.java";
		
		
	}
	
	
	public void getPdfViewFile(String moduleBase, String className,String tableName, ArrayList<DataField> fields, String rootMap) throws Exception {
		
		
		init( moduleBase,  className);
		String columnHeader = getColumnHeaderStr(fields);
		String propertiesGeters= getFieldPropertiesStr(fields, className);
		//String fileName = "g:/temp/javaFiles/" + className + "Dao.java";

		Configuration cfg = new Configuration();
		cfg.setDirectoryForTemplateLoading(new File(tplPath));
		HashMap<String, String> model = new HashMap<String,String>();
		model.put("moduleBase", moduleBase);
		model.put("className", className);
		model.put("entityName",lowcaseFirstLetter(className));
		model.put("rootMap", rootMap);
		model.put("columnStr", columnHeader);
		model.put("propertyGeters", propertiesGeters);
		
		Template template = cfg.getTemplate("pdfView.ftl");
		String content = FreeMarkers.renderTemplate(template, model);
		FileUtils.writeWithFileChannerDMA(content, pdfViewFileName);
		
		
	}
	
	
}

