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

import com.proiot.qc.domain.BreakerFinalTest;

public class BreakerFinalTestListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=breakerFinalTestList.xls");
		Sheet  sheet= workbook.createSheet("BreakerFinalTest List");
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
        header.createCell(11).setCellValue("withstand_voltage_result");
        header.createCell(12).setCellValue("resistance_result");
        header.createCell(13).setCellValue("switchonoff_result");
        header.createCell(14).setCellValue("line_result");
        header.createCell(15).setCellValue("resistance_a");
        header.createCell(16).setCellValue("resistance_b");
        header.createCell(17).setCellValue("resistance_c");
        header.createCell(18).setCellValue("inspector_code");

		
		int rowNum=1;
		List<BreakerFinalTest> breakerFinalTests = (List<BreakerFinalTest>)model.get("breakerFinalTestList");
		for(BreakerFinalTest breakerFinalTest:breakerFinalTests){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(breakerFinalTest.getCode());
			        row.createCell(1).setCellValue(breakerFinalTest.getId( ));
        row.createCell(2).setCellValue(breakerFinalTest.getNameCn( ));
        row.createCell(3).setCellValue(breakerFinalTest.getNameEn( ));
        row.createCell(4).setCellValue(breakerFinalTest.getCreateBy( ));
        row.createCell(5).setCellValue(breakerFinalTest.getUpdateBy( ));
        row.createCell(6).setCellValue(StringTool.formateDate(breakerFinalTest.getCreateDatetime( )));
        row.createCell(7).setCellValue(StringTool.formateDate(breakerFinalTest.getUpdateDatetime( )));
        row.createCell(8).setCellValue(breakerFinalTest.getVersion( ));
        row.createCell(9).setCellValue(StringTool.formateDate(breakerFinalTest.getStartTime( )));
        row.createCell(10).setCellValue(StringTool.formateDate(breakerFinalTest.getEndTime( )));
        row.createCell(11).setCellValue(breakerFinalTest.getWithstandVoltageResult( ));
        row.createCell(12).setCellValue(breakerFinalTest.getResistanceResult( ));
        row.createCell(13).setCellValue(breakerFinalTest.getSwitchonoffResult( ));
        row.createCell(14).setCellValue(breakerFinalTest.getLineResult( ));
        row.createCell(15).setCellValue(breakerFinalTest.getResistanceA( ));
        row.createCell(16).setCellValue(breakerFinalTest.getResistanceB( ));
        row.createCell(17).setCellValue(breakerFinalTest.getResistanceC( ));
        row.createCell(18).setCellValue(breakerFinalTest.getInspectorCode( ));

			}
	}

}
