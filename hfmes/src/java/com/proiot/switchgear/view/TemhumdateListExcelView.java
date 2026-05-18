package com.proiot.switchgear.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.switchgear.domain.Temhumdate;

public class TemhumdateListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=temhumdateList.xls");
		Sheet sheet= workbook.createSheet("Temhumdate List");
		Row header = sheet.createRow(0);
		int columnIndex=0;
		header.createCell(0).setCellValue("Code");
		        header.createCell(columnIndex++).setCellValue("id");
        header.createCell(columnIndex++).setCellValue("name_en");
        header.createCell(columnIndex++).setCellValue("name_cn");
        header.createCell(columnIndex++).setCellValue("create_by");
        header.createCell(columnIndex++).setCellValue("update_by");
        header.createCell(columnIndex++).setCellValue("create_datetime");
        header.createCell(columnIndex++).setCellValue("update_datetime");
        header.createCell(columnIndex++).setCellValue("version");
        header.createCell(columnIndex++).setCellValue("tem");
        header.createCell(columnIndex++).setCellValue("hum");

		
		int rowNum=1;
		List<Temhumdate> temhumdates = (List<Temhumdate>)model.get("temhumdateList");
		for(Temhumdate temhumdate:temhumdates){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(temhumdate.getCode());
			        row.createCell(columnIndex++).setCellValue(temhumdate.getId( ));
        row.createCell(columnIndex++).setCellValue(temhumdate.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(temhumdate.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(temhumdate.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(temhumdate.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(temhumdate.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(temhumdate.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(temhumdate.getVersion( ));
        row.createCell(columnIndex++).setCellValue(temhumdate.getTem( ));
        row.createCell(columnIndex++).setCellValue(temhumdate.getHum( ));

			}
	}

}
