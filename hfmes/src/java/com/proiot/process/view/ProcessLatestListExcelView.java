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

import com.proiot.process.domain.ProcessLatest;

public class ProcessLatestListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=processLatestList.xls");
		Sheet  sheet= workbook.createSheet("ProcessLatest List");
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
		List<ProcessLatest> processLatests = (List<ProcessLatest>)model.get("processLatestList");
		for(ProcessLatest processLatest:processLatests){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(processLatest.getCode());
			        row.createCell(1).setCellValue(processLatest.getNameCn( ));
        row.createCell(2).setCellValue(processLatest.getNameEn( ));
        row.createCell(3).setCellValue(processLatest.getCreateBy( ));
        row.createCell(4).setCellValue(processLatest.getUpdateBy( ));
        row.createCell(5).setCellValue(StringTool.formateDate(processLatest.getCreateDatetime( )));
        row.createCell(6).setCellValue(StringTool.formateDate(processLatest.getUpdateDatetime( )));
        row.createCell(7).setCellValue(processLatest.getVersion( ));
        row.createCell(8).setCellValue(processLatest.getDeviceCode( ));
        row.createCell(9).setCellValue(processLatest.getParameterCode( ));
        row.createCell(10).setCellValue(processLatest.getDigitalValue( ));
        row.createCell(11).setCellValue(processLatest.getId( ));
        row.createCell(12).setCellValue(processLatest.getTextValue( ));
        row.createCell(13).setCellValue(StringTool.formateDate(processLatest.getOccurDatetime( )));
        row.createCell(14).setCellValue(processLatest.getValidated( ));
        row.createCell(15).setCellValue(StringTool.formateDate(processLatest.getDatetimeValue( )));

			}
	}

}
