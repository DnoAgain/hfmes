package com.proiot.plc.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.plc.domain.Plctask;

public class PlctaskListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=plctaskList.xls");
		Sheet  sheet= workbook.createSheet("Plctask List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		int columnIndex=0;
		        header.createCell(columnIndex++).setCellValue("id");
        header.createCell(columnIndex++).setCellValue("bytepos");
        header.createCell(columnIndex++).setCellValue("bytevalue");
        header.createCell(columnIndex++).setCellValue("name_en");
        header.createCell(columnIndex++).setCellValue("name_cn");
        header.createCell(columnIndex++).setCellValue("create_by");
        header.createCell(columnIndex++).setCellValue("update_by");
        header.createCell(columnIndex++).setCellValue("create_datetime");
        header.createCell(columnIndex++).setCellValue("update_datetime");
        header.createCell(columnIndex++).setCellValue("version");
        header.createCell(columnIndex++).setCellValue("priority");
        header.createCell(columnIndex++).setCellValue("start_time");
        header.createCell(columnIndex++).setCellValue("end_time");

		
		int rowNum=1;
		List<Plctask> plctasks = (List<Plctask>)model.get("plctaskList");
		for(Plctask plctask:plctasks){
			Row row = sheet.createRow(rowNum++);
			columnIndex=0;
			row.createCell(0).setCellValue(plctask.getCode());
			        row.createCell(columnIndex++).setCellValue(plctask.getId( ));
        row.createCell(columnIndex++).setCellValue(plctask.getBytepos( ));
        row.createCell(columnIndex++).setCellValue(plctask.getBytevalue( ));
        row.createCell(columnIndex++).setCellValue(plctask.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(plctask.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(plctask.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(plctask.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(plctask.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(plctask.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(plctask.getVersion( ));
        row.createCell(columnIndex++).setCellValue(plctask.getPriority( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(plctask.getStartTime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(plctask.getEndTime( )));

			}
	}

}
