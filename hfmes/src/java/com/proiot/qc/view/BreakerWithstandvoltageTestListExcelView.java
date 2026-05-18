package com.proiot.qc.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.qc.domain.BreakerWithstandvoltageTest;

public class BreakerWithstandvoltageTestListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=breakerWithstandvoltageTestList.xls");
		Sheet  sheet= workbook.createSheet("BreakerWithstandvoltageTest List");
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
        header.createCell(9).setCellValue("start_time");
        header.createCell(10).setCellValue("end_time");
        header.createCell(11).setCellValue("result");

		
		int rowNum=1;
		List<BreakerWithstandvoltageTest> breakerWithstandvoltageTests = (List<BreakerWithstandvoltageTest>)model.get("breakerWithstandvoltageTestList");
		for(BreakerWithstandvoltageTest breakerWithstandvoltageTest:breakerWithstandvoltageTests){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(breakerWithstandvoltageTest.getCode());
			        row.createCell(1).setCellValue(breakerWithstandvoltageTest.getId( ));
        row.createCell(2).setCellValue(breakerWithstandvoltageTest.getNameCn( ));
        row.createCell(3).setCellValue(breakerWithstandvoltageTest.getNameEn( ));
        row.createCell(4).setCellValue(breakerWithstandvoltageTest.getCreateBy( ));
        row.createCell(5).setCellValue(breakerWithstandvoltageTest.getUpdateBy( ));
        row.createCell(6).setCellValue(StringTool.formateDate(breakerWithstandvoltageTest.getCreateDatetime( )));
        row.createCell(7).setCellValue(StringTool.formateDate(breakerWithstandvoltageTest.getUpdateDatetime( )));
        row.createCell(8).setCellValue(breakerWithstandvoltageTest.getVersion( ));
        row.createCell(9).setCellValue(StringTool.formateDate(breakerWithstandvoltageTest.getStartTime( )));
        row.createCell(10).setCellValue(StringTool.formateDate(breakerWithstandvoltageTest.getEndTime( )));
        row.createCell(11).setCellValue(breakerWithstandvoltageTest.getResult( ));

			}
	}

}
