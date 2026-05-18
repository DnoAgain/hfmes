package com.proiot.bas.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.bas.domain.Breaker;

public class BreakerListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=breakerList.xls");
		Sheet  sheet= workbook.createSheet("Breaker List");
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
        header.createCell(9).setCellValue("barcode");
        header.createCell(10).setCellValue("rated_valtage");
        header.createCell(11).setCellValue("withstand_voltage");
        header.createCell(12).setCellValue("rated_current");
        header.createCell(13).setCellValue("impulse_withstand_voltage");
        header.createCell(14).setCellValue("rated_frequency");
        header.createCell(15).setCellValue("rated_breakingwithstandcurrent");
        header.createCell(16).setCellValue("rated_makingcurrent");
        header.createCell(17).setCellValue("opening_mintime");
        header.createCell(18).setCellValue("opening_maxtime");
        header.createCell(19).setCellValue("closing_mintime");
        header.createCell(20).setCellValue("closing_maxtime");
        header.createCell(21).setCellValue("rated_peakwithstand_current");
        header.createCell(22).setCellValue("rated_shortcuttime");
        header.createCell(23).setCellValue("rated_withstand_current");
        header.createCell(24).setCellValue("pole_distance");

		
		int rowNum=1;
		List<Breaker> breakers = (List<Breaker>)model.get("breakerList");
		for(Breaker breaker:breakers){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(breaker.getCode());
			        row.createCell(1).setCellValue(breaker.getId( ));
        row.createCell(2).setCellValue(breaker.getNameCn( ));
        row.createCell(3).setCellValue(breaker.getNameEn( ));
        row.createCell(4).setCellValue(breaker.getCreateBy( ));
        row.createCell(5).setCellValue(breaker.getUpdateBy( ));
        row.createCell(6).setCellValue(StringTool.formateDate(breaker.getCreateDatetime( )));
        row.createCell(7).setCellValue(StringTool.formateDate(breaker.getUpdateDatetime( )));
        row.createCell(8).setCellValue(breaker.getVersion( ));
        row.createCell(9).setCellValue(breaker.getBarcode( ));
        row.createCell(10).setCellValue(breaker.getRatedVoltage( ));
        row.createCell(11).setCellValue(breaker.getWithstandVoltage( ));
        row.createCell(12).setCellValue(breaker.getRatedCurrent( ));
        row.createCell(13).setCellValue(breaker.getImpulseWithstandVoltage( ));
        row.createCell(14).setCellValue(breaker.getRatedFrequency( ));
        row.createCell(15).setCellValue(breaker.getRatedBreakingwithstandcurrent( ));
        row.createCell(16).setCellValue(breaker.getRatedMakingcurrent( ));
        row.createCell(17).setCellValue(breaker.getOpeningMintime( ));
        row.createCell(18).setCellValue(breaker.getOpeningMaxtime( ));
        row.createCell(19).setCellValue(breaker.getClosingMintime( ));
        row.createCell(20).setCellValue(breaker.getClosingMaxtime( ));
        row.createCell(21).setCellValue(breaker.getRatedPeakwithstandCurrent( ));
        row.createCell(22).setCellValue(breaker.getRatedShortcuttime( ));
        row.createCell(23).setCellValue(breaker.getRatedWithstandCurrent( ));
        row.createCell(24).setCellValue(breaker.getPhraseDistance( ));

			}
	}

}
