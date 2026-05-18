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

import com.proiot.plc.domain.PlcAskplatform;

public class PlcAskplatformListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=plcAskplatformList.xls");
		Sheet sheet= workbook.createSheet("PlcAskplatform List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		int columnIndex=0;
		        header.createCell(columnIndex++).setCellValue("id");
        header.createCell(columnIndex++).setCellValue("platform_type");
        header.createCell(columnIndex++).setCellValue("ask_macaddr");
        header.createCell(columnIndex++).setCellValue("version");
        header.createCell(columnIndex++).setCellValue("start_time");
        header.createCell(columnIndex++).setCellValue("end_time");
        header.createCell(columnIndex++).setCellValue("status");

		
		int rowNum=1;
		List<PlcAskplatform> plcAskplatforms = (List<PlcAskplatform>)model.get("plcAskplatformList");
		for(PlcAskplatform plcAskplatform:plcAskplatforms){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue("");
			        row.createCell(columnIndex++).setCellValue(plcAskplatform.getId( ));
        row.createCell(columnIndex++).setCellValue(plcAskplatform.getPlatformType( ));
        row.createCell(columnIndex++).setCellValue(plcAskplatform.getAskMacaddr( ));
        row.createCell(columnIndex++).setCellValue(plcAskplatform.getVersion( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(plcAskplatform.getStartTime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(plcAskplatform.getEndTime( )));
        row.createCell(columnIndex++).setCellValue(plcAskplatform.getStatus( ));

			}
	}

}
