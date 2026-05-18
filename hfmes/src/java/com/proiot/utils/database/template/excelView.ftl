package ${moduleBase}.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import ${moduleBase}.domain.${className};

public class ${className}ListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=${entityName}List.xls");
		Sheet sheet= workbook.createSheet("${className} List");
		Row header = sheet.createRow(0);
		int columnIndex=0;
		header.createCell(0).setCellValue("Code");
		${columnStr}
		
		int rowNum=1;
		List<${className}> ${entityName}s = (List<${className}>)model.get("${entityName}List");
		for(${className} ${entityName}:${entityName}s){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(${entityName}.getCode());
			${propertyGeters}
			}
	}

}
