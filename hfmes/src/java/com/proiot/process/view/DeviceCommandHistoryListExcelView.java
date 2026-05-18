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

import com.proiot.process.domain.DeviceCommandHistory;

public class DeviceCommandHistoryListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=deviceCommandHistoryList.xls");
		Sheet  sheet= workbook.createSheet("DeviceCommandHistory List");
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
        header.createCell(9).setCellValue("id");
        header.createCell(10).setCellValue("occur_datetime");
        header.createCell(11).setCellValue("parameter_code");
        header.createCell(12).setCellValue("digital_value");

		
		int rowNum=1;
		List<DeviceCommandHistory> deviceCommandHistorys = (List<DeviceCommandHistory>)model.get("deviceCommandHistoryList");
		for(DeviceCommandHistory deviceCommandHistory:deviceCommandHistorys){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(deviceCommandHistory.getCode());
			        row.createCell(1).setCellValue(deviceCommandHistory.getNameCn( ));
        row.createCell(2).setCellValue(deviceCommandHistory.getNameEn( ));
        row.createCell(3).setCellValue(deviceCommandHistory.getCreateBy( ));
        row.createCell(4).setCellValue(deviceCommandHistory.getUpdateBy( ));
        row.createCell(5).setCellValue(StringTool.formateDate(deviceCommandHistory.getCreateDatetime( )));
        row.createCell(6).setCellValue(StringTool.formateDate(deviceCommandHistory.getUpdateDatetime( )));
        row.createCell(7).setCellValue(deviceCommandHistory.getVersion( ));
        row.createCell(8).setCellValue(deviceCommandHistory.getDeviceCode( ));
        row.createCell(9).setCellValue(deviceCommandHistory.getId( ));
        row.createCell(10).setCellValue(StringTool.formateDate(deviceCommandHistory.getOccurDatetime( )));
        row.createCell(11).setCellValue(deviceCommandHistory.getParameterCode( ));
        row.createCell(12).setCellValue(deviceCommandHistory.getDigitalValue( ));

			}
	}

}
