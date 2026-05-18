package com.proiot.demo.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.demo.domain.DayData;

public class DayDataListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=dayDataList.xls");
		Sheet sheet= workbook.createSheet("DayData List");
		int columnIndex=0;
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(columnIndex++).setCellValue("id");
        header.createCell(columnIndex++).setCellValue("name_cn");
        header.createCell(columnIndex++).setCellValue("name_en");
        header.createCell(columnIndex++).setCellValue("create_by");
        header.createCell(columnIndex++).setCellValue("update_by");
        header.createCell(columnIndex++).setCellValue("create_datetime");
        header.createCell(columnIndex++).setCellValue("update_datetime");
        header.createCell(columnIndex++).setCellValue("version");
        header.createCell(columnIndex++).setCellValue("report_date");
        header.createCell(columnIndex++).setCellValue("plan_qty");
        header.createCell(columnIndex++).setCellValue("complete_qty");
        header.createCell(columnIndex++).setCellValue("working_qty");
        header.createCell(columnIndex++).setCellValue("qc_passed");
        header.createCell(columnIndex++).setCellValue("aver_mohe");
        header.createCell(columnIndex++).setCellValue("aver_chubi");
        header.createCell(columnIndex++).setCellValue("aver_naiya");
        header.createCell(columnIndex++).setCellValue("aver_endtest");
        header.createCell(columnIndex++).setCellValue("aver_produce");
        header.createCell(columnIndex++).setCellValue("plans_todo");

		
		int rowNum=1;
		List<DayData> dayDatas = (List<DayData>)model.get("dayDataList");
		for(DayData dayData:dayDatas){
			Row row = sheet.createRow(rowNum++);
			columnIndex=0;
			row.createCell(0).setCellValue(dayData.getCode());
			        row.createCell(columnIndex++).setCellValue(dayData.getId( ));
        row.createCell(columnIndex++).setCellValue(dayData.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(dayData.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(dayData.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(dayData.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(dayData.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(dayData.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(dayData.getVersion( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(dayData.getReportDate( )));
         row.createCell(columnIndex++).setCellValue(dayData.getQcPassed( ));
        row.createCell(columnIndex++).setCellValue(dayData.getAverMohe( ));
        row.createCell(columnIndex++).setCellValue(dayData.getAverChubi( ));
        row.createCell(columnIndex++).setCellValue(dayData.getAverNaiya( ));
        row.createCell(columnIndex++).setCellValue(dayData.getAverEndtest( ));
        row.createCell(columnIndex++).setCellValue(dayData.getAverProduce( ));
        row.createCell(columnIndex++).setCellValue(dayData.getPlansTodo( ));

			}
	}

}
