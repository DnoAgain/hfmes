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

import com.proiot.security.domain.Depart;

public class DepartsListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=departsList.xls");
		Sheet  sheet= workbook.createSheet("Departs List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(1).setCellValue("id");
        header.createCell(2).setCellValue("name_en");
        header.createCell(3).setCellValue("name_cn");
        header.createCell(4).setCellValue("version");
        header.createCell(5).setCellValue("create_datetime");
        header.createCell(6).setCellValue("update_datetime");
        header.createCell(7).setCellValue("create_by");
        header.createCell(8).setCellValue("update_by");
        header.createCell(9).setCellValue("parent_code");

		
		int rowNum=1;
		List<Depart> departss = (List<Depart>)model.get("departsList");
		for(Depart departs:departss){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(departs.getCode());
			        row.createCell(1).setCellValue(departs.getId( ));
        row.createCell(2).setCellValue(departs.getNameEn( ));
        row.createCell(3).setCellValue(departs.getNameCn( ));
        row.createCell(4).setCellValue(departs.getVersion( ));
        row.createCell(5).setCellValue(StringTool.formateDate(departs.getCreateDatetime( )));
        row.createCell(6).setCellValue(StringTool.formateDate(departs.getUpdateDatetime( )));
        row.createCell(7).setCellValue(departs.getCreateBy( ));
        row.createCell(8).setCellValue(departs.getUpdateBy( ));
        row.createCell(9).setCellValue(departs.getParentCode( ));

			}
	}

}
