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

import com.proiot.bas.domain.BasDictType;

public class BasDictTypeListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=basDictTypeList.xls");
		Sheet  sheet= workbook.createSheet("BasDictType List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(1).setCellValue("id");
        header.createCell(2).setCellValue("type_code");
        header.createCell(3).setCellValue("name_cn");
        header.createCell(4).setCellValue("name_en");
        header.createCell(5).setCellValue("version");
        header.createCell(6).setCellValue("create_datetime");
        header.createCell(7).setCellValue("update_datetime");
        header.createCell(8).setCellValue("create_by");
        header.createCell(9).setCellValue("update_by");

		
		int rowNum=1;
		List<BasDictType> basDictTypes = (List<BasDictType>)model.get("basDictTypeList");
		for(BasDictType basDictType:basDictTypes){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(basDictType.getCode());
			        row.createCell(1).setCellValue(basDictType.getId( ));
        row.createCell(2).setCellValue(basDictType.getCode( ));
        row.createCell(3).setCellValue(basDictType.getNameCn( ));
        row.createCell(4).setCellValue(basDictType.getNameEn( ));
        row.createCell(5).setCellValue(basDictType.getVersion( ));
        row.createCell(6).setCellValue(StringTool.formateDate(basDictType.getCreateDatetime( )));
        row.createCell(7).setCellValue(StringTool.formateDate(basDictType.getUpdateDatetime( )));
        row.createCell(8).setCellValue(basDictType.getCreateBy( ));
        row.createCell(9).setCellValue(basDictType.getUpdateBy( ));

			}
	}

}
