package com.proiot.process.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.process.domain.ProcessRecord;

public class ProcessRecordListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=processRecordList.xls");
		Sheet  sheet= workbook.createSheet("ProcessRecord List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(1).setCellValue("name_cn");
        header.createCell(2).setCellValue("name_en");
        header.createCell(3).setCellValue("create_by");
        header.createCell(4).setCellValue("update_by");
        header.createCell(5).setCellValue("create_datetime");
        header.createCell(6).setCellValue("update_datetime");
        header.createCell(7).setCellValue("version");
        header.createCell(8).setCellValue("device_code");
        header.createCell(9).setCellValue("parameter_code");
        header.createCell(10).setCellValue("digital_value");
        header.createCell(11).setCellValue("id");
        header.createCell(12).setCellValue("text_value");
        header.createCell(13).setCellValue("occur_datetime");
        header.createCell(14).setCellValue("validated");
        header.createCell(15).setCellValue("datetime_value");

		
		int rowNum=1;
		List<ProcessRecord> processRecords = (List<ProcessRecord>)model.get("processRecordList");
		for(ProcessRecord processRecord:processRecords){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(processRecord.getCode());
			        row.createCell(1).setCellValue(processRecord.getNameCn( ));
        row.createCell(2).setCellValue(processRecord.getNameEn( ));
        row.createCell(3).setCellValue(processRecord.getCreateBy( ));
        row.createCell(4).setCellValue(processRecord.getUpdateBy( ));
        row.createCell(5).setCellValue(StringTool.formateDate(processRecord.getCreateDatetime( )));
        row.createCell(6).setCellValue(StringTool.formateDate(processRecord.getUpdateDatetime( )));
        row.createCell(7).setCellValue(processRecord.getVersion( ));
        row.createCell(8).setCellValue(processRecord.getDeviceCode( ));
        row.createCell(9).setCellValue(processRecord.getParameterCode( ));
        row.createCell(10).setCellValue(processRecord.getDigitalValue( ));
        row.createCell(11).setCellValue(processRecord.getId( ));
        row.createCell(12).setCellValue(processRecord.getTextValue( ));
        row.createCell(13).setCellValue(StringTool.formateDate(processRecord.getOccurDatetime( )));
        row.createCell(14).setCellValue(processRecord.getValidated( ));
        row.createCell(15).setCellValue(StringTool.formateDate(processRecord.getDatetimeValue( )));

			}
	}

}
