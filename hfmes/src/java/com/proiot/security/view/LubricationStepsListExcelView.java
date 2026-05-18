package com.proiot.security.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.security.domain.LubricationSteps;

public class LubricationStepsListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=lubricationStepsList.xls");
		Sheet  sheet= workbook.createSheet("LubricationSteps List");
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
        header.createCell(9).setCellValue("lubrication_spec_code");
        header.createCell(10).setCellValue("seqindex");
        header.createCell(11).setCellValue("guideline");
        header.createCell(12).setCellValue("imagefile");
        header.createCell(13).setCellValue("imagefile2");

		
		int rowNum=1;
		List<LubricationSteps> lubricationStepss = (List<LubricationSteps>)model.get("lubricationStepsList");
		for(LubricationSteps lubricationSteps:lubricationStepss){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(lubricationSteps.getCode());
			        row.createCell(1).setCellValue(lubricationSteps.getId( ));
        row.createCell(2).setCellValue(lubricationSteps.getNameCn( ));
        row.createCell(3).setCellValue(lubricationSteps.getNameEn( ));
        row.createCell(4).setCellValue(lubricationSteps.getCreateBy( ));
        row.createCell(5).setCellValue(lubricationSteps.getUpdateBy( ));
        row.createCell(6).setCellValue(StringTool.formateDate(lubricationSteps.getCreateDatetime( )));
        row.createCell(7).setCellValue(StringTool.formateDate(lubricationSteps.getUpdateDatetime( )));
        row.createCell(8).setCellValue(lubricationSteps.getVersion( ));
        row.createCell(9).setCellValue(lubricationSteps.getLubricationSpec( ));
        row.createCell(10).setCellValue(lubricationSteps.getSeqindex( ));
        row.createCell(11).setCellValue(lubricationSteps.getGuideline( ));
        row.createCell(12).setCellValue(lubricationSteps.getImagefile( ));
        row.createCell(13).setCellValue(lubricationSteps.getImagefile2( ));

			}
	}

}
