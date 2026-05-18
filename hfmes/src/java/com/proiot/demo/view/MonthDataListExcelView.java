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

import com.proiot.demo.domain.MonthData;

public class MonthDataListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=monthDataList.xls");
		Sheet sheet= workbook.createSheet("MonthData List");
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
        header.createCell(columnIndex++).setCellValue("report_month");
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
		List<MonthData> monthDatas = (List<MonthData>)model.get("monthDataList");
		for(MonthData monthData:monthDatas){
			Row row = sheet.createRow(rowNum++);
			columnIndex=0;
			row.createCell(0).setCellValue(monthData.getCode());
			        row.createCell(columnIndex++).setCellValue(monthData.getId( ));
        row.createCell(columnIndex++).setCellValue(monthData.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(monthData.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(monthData.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(monthData.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(monthData.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(monthData.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(monthData.getVersion( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(monthData.getReportMonth( )));
        row.createCell(columnIndex++).setCellValue(monthData.getPlanQty( ));
        row.createCell(columnIndex++).setCellValue(monthData.getCompleteQty( ));
        row.createCell(columnIndex++).setCellValue(monthData.getWorkingQty( ));
        row.createCell(columnIndex++).setCellValue(monthData.getQcPassed( ));
        row.createCell(columnIndex++).setCellValue(monthData.getAverMohe( ));
        row.createCell(columnIndex++).setCellValue(monthData.getAverChubi( ));
        row.createCell(columnIndex++).setCellValue(monthData.getAverNaiya( ));
        row.createCell(columnIndex++).setCellValue(monthData.getAverEndtest( ));
        row.createCell(columnIndex++).setCellValue(monthData.getAverProduce( ));
        row.createCell(columnIndex++).setCellValue(monthData.getPlansTodo( ));

			}
	}

}
