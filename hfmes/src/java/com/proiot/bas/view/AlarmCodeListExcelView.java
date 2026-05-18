package com.proiot.bas.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.bas.domain.AlarmCode;

public class AlarmCodeListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=alarmCodeList.xls");
		Sheet  sheet= workbook.createSheet("AlarmCode List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(1).setCellValue("id");
        header.createCell(2).setCellValue("name_cn");
        header.createCell(3).setCellValue("name_en");
        header.createCell(4).setCellValue("create_by");
        header.createCell(5).setCellValue("update_by");
        header.createCell(6).setCellValue("create_datetime");
        header.createCell(7).setCellValue("update_datetime");
        header.createCell(8).setCellValue("version");
        header.createCell(9).setCellValue("level");
        header.createCell(10).setCellValue("factory_code");
        header.createCell(11).setCellValue("productline_code");
        header.createCell(12).setCellValue("workstation_code");

		
		int rowNum=1;
		List<AlarmCode> alarmCodes = (List<AlarmCode>)model.get("alarmCodeList");
		for(AlarmCode alarmCode:alarmCodes){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(alarmCode.getCode());
			        row.createCell(1).setCellValue(alarmCode.getId( ));
        row.createCell(2).setCellValue(alarmCode.getNameCn( ));
        row.createCell(3).setCellValue(alarmCode.getNameEn( ));
        row.createCell(4).setCellValue(alarmCode.getCreateBy( ));
        row.createCell(5).setCellValue(alarmCode.getUpdateBy( ));
        row.createCell(6).setCellValue(StringTool.formateDate(alarmCode.getCreateDatetime( )));
        row.createCell(7).setCellValue(StringTool.formateDate(alarmCode.getUpdateDatetime( )));
        row.createCell(8).setCellValue(alarmCode.getVersion( ));
        row.createCell(9).setCellValue(alarmCode.getLevel( ));
        row.createCell(10).setCellValue(alarmCode.getFactoryCode( ));
        row.createCell(11).setCellValue(alarmCode.getProductlineCode( ));
        row.createCell(12).setCellValue(alarmCode.getWorkstationCode( ));

			}
	}

}
