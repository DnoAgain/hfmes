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

import com.proiot.qc.domain.BreakerBreakinTest;

public class BreakerBreakinTestListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=breakerBreakinTestList.xls");
		Sheet  sheet= workbook.createSheet("BreakerBreakinTest List");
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
        header.createCell(9).setCellValue("breaker_type_code");
        header.createCell(10).setCellValue("start_time");
        header.createCell(11).setCellValue("end_time");
        header.createCell(12).setCellValue("result");
        header.createCell(13).setCellValue("count_of_ratedvoltage");
        header.createCell(14).setCellValue("count_of_lowvoltate");
        header.createCell(15).setCellValue("count_of_hightvoltage");

		
		int rowNum=1;
		List<BreakerBreakinTest> breakerBreakinTests = (List<BreakerBreakinTest>)model.get("breakerBreakinTestList");
		for(BreakerBreakinTest breakerBreakinTest:breakerBreakinTests){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(breakerBreakinTest.getCode());
			        row.createCell(1).setCellValue(breakerBreakinTest.getId( ));
        row.createCell(2).setCellValue(breakerBreakinTest.getNameCn( ));
        row.createCell(3).setCellValue(breakerBreakinTest.getNameEn( ));
        row.createCell(4).setCellValue(breakerBreakinTest.getCreateBy( ));
        row.createCell(5).setCellValue(breakerBreakinTest.getUpdateBy( ));
        row.createCell(6).setCellValue(StringTool.formateDate(breakerBreakinTest.getCreateDatetime( )));
        row.createCell(7).setCellValue(StringTool.formateDate(breakerBreakinTest.getUpdateDatetime( )));
        row.createCell(8).setCellValue(breakerBreakinTest.getVersion( ));
        row.createCell(9).setCellValue(breakerBreakinTest.getBreakerTypeCode( ));
        row.createCell(10).setCellValue(StringTool.formateDate(breakerBreakinTest.getStartTime( )));
        row.createCell(11).setCellValue(StringTool.formateDate(breakerBreakinTest.getEndTime( )));
        row.createCell(12).setCellValue(breakerBreakinTest.getResult( ));
        row.createCell(13).setCellValue(breakerBreakinTest.getCountOfRatedvoltage( ));
        row.createCell(14).setCellValue(breakerBreakinTest.getCountOfLowvoltate( ));
        row.createCell(15).setCellValue(breakerBreakinTest.getCountOfHightvoltage( ));

			}
	}

}
