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

import com.proiot.bas.domain.BasDictData;

public class BasDictDataListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=basDictDataList.xls");
		Sheet  sheet= workbook.createSheet("BasDictData List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(1).setCellValue("id");
        header.createCell(2).setCellValue("type_id");
        header.createCell(3).setCellValue("value");
        header.createCell(4).setCellValue("version");
        header.createCell(5).setCellValue("create_datetime");
        header.createCell(6).setCellValue("update_datetime");
        header.createCell(7).setCellValue("create_by");
        header.createCell(8).setCellValue("update_by");
        header.createCell(9).setCellValue("name_cn");
        header.createCell(10).setCellValue("name_en");

		
		int rowNum=1;
		List<BasDictData> basDictDatas = (List<BasDictData>)model.get("basDictDataList");
		for(BasDictData basDictData:basDictDatas){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue("");
			        row.createCell(1).setCellValue(basDictData.getId( ));
        row.createCell(2).setCellValue(basDictData.getTypeId( ));
        row.createCell(3).setCellValue(basDictData.getValue( ));
        row.createCell(4).setCellValue(basDictData.getVersion( ));
        row.createCell(5).setCellValue(StringTool.formateDate(basDictData.getCreateDatetime( )));
        row.createCell(6).setCellValue(StringTool.formateDate(basDictData.getUpdateDatetime( )));
        row.createCell(7).setCellValue(basDictData.getCreateBy( ));
        row.createCell(8).setCellValue(basDictData.getUpdateBy( ));
        row.createCell(9).setCellValue(basDictData.getNameCn( ));
        row.createCell(10).setCellValue(basDictData.getNameEn( ));

			}
	}

}
