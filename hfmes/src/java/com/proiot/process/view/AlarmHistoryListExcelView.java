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

import com.proiot.process.domain.AlarmHistory;

public class AlarmHistoryListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=alarmHistoryList.xls");
		Sheet  sheet= workbook.createSheet("AlarmHistory List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(1).setCellValue("id");
        header.createCell(2).setCellValue("create_by");
        header.createCell(3).setCellValue("update_by");
        header.createCell(4).setCellValue("create_datetime");
        header.createCell(5).setCellValue("update_datetime");
        header.createCell(6).setCellValue("version");
        header.createCell(7).setCellValue("reason");
        header.createCell(8).setCellValue("handle_description");
        header.createCell(9).setCellValue("status");
        header.createCell(10).setCellValue("handler");
        header.createCell(11).setCellValue("handle_startdatetime");
        header.createCell(12).setCellValue("complete_datetime");
        header.createCell(13).setCellValue("name_cn");
        header.createCell(14).setCellValue("name_en");

		
		int rowNum=1;
		List<AlarmHistory> alarmHistorys = (List<AlarmHistory>)model.get("alarmHistoryList");
		for(AlarmHistory alarmHistory:alarmHistorys){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(alarmHistory.getCode());
			        row.createCell(1).setCellValue(alarmHistory.getId( ));
        row.createCell(2).setCellValue(alarmHistory.getCreateBy( ));
        row.createCell(3).setCellValue(alarmHistory.getUpdateBy( ));
        row.createCell(4).setCellValue(StringTool.formateDate(alarmHistory.getCreateDatetime( )));
        row.createCell(5).setCellValue(StringTool.formateDate(alarmHistory.getUpdateDatetime( )));
        row.createCell(6).setCellValue(alarmHistory.getVersion( ));
        row.createCell(7).setCellValue(alarmHistory.getReason( ));
        row.createCell(8).setCellValue(alarmHistory.getHandleDescription( ));
        row.createCell(9).setCellValue(alarmHistory.getStatus( ));
        row.createCell(10).setCellValue(alarmHistory.getHandler( ));
        row.createCell(11).setCellValue(StringTool.formateDate(alarmHistory.getHandleStartdatetime( )));
        row.createCell(12).setCellValue(StringTool.formateDate(alarmHistory.getCompleteDatetime( )));
        row.createCell(13).setCellValue(alarmHistory.getNameCn( ));
        row.createCell(14).setCellValue(alarmHistory.getNameEn( ));

			}
	}

}
