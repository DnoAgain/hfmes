package com.proiot.stats.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.stats.domain.MonthPlan;

public class MonthPlanListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=monthPlanList.xls");
		Sheet  sheet= workbook.createSheet("MonthPlan List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(1).setCellValue("id");
        header.createCell(2).setCellValue("year");
        header.createCell(3).setCellValue("month");
        header.createCell(4).setCellValue("plan_qty");
        header.createCell(5).setCellValue("actual_qty");
        header.createCell(6).setCellValue("create_by");
        header.createCell(7).setCellValue("create_datetime");
        header.createCell(8).setCellValue("update_by");
        header.createCell(9).setCellValue("update_datetime");
        header.createCell(10).setCellValue("version");

		
		int rowNum=1;
		List<MonthPlan> monthPlans = (List<MonthPlan>)model.get("monthPlanList");
		for(MonthPlan monthPlan:monthPlans){
			Row row = sheet.createRow(rowNum++);
			
        row.createCell(2).setCellValue(monthPlan.getYear( ));
        row.createCell(3).setCellValue(monthPlan.getMonth( ));
        row.createCell(4).setCellValue(monthPlan.getPlanQty( ));
        row.createCell(5).setCellValue(monthPlan.getActualQty( ));
        row.createCell(6).setCellValue(monthPlan.getCreateBy( ));
        row.createCell(7).setCellValue(StringTool.formateDate(monthPlan.getCreateDatetime( )));
        row.createCell(8).setCellValue(monthPlan.getUpdateBy( ));
        row.createCell(9).setCellValue(StringTool.formateDate(monthPlan.getUpdateDatetime( )));
        row.createCell(10).setCellValue(monthPlan.getVersion( ));

			}
	}

}
