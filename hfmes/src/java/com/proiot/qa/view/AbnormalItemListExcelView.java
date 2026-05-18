package com.proiot.qa.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.qa.domain.AbnormalItem;

public class AbnormalItemListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=abnormalItemList.xls");
		Sheet sheet= workbook.createSheet("AbnormalItem List");
		Row header = sheet.createRow(0);
		int columnIndex=0;
		header.createCell(0).setCellValue("Code");
		        header.createCell(columnIndex++).setCellValue("id");
        header.createCell(columnIndex++).setCellValue("name_cn");
        header.createCell(columnIndex++).setCellValue("name_en");
        header.createCell(columnIndex++).setCellValue("category");
        header.createCell(columnIndex++).setCellValue("display_index");
        header.createCell(columnIndex++).setCellValue("create_by");
        header.createCell(columnIndex++).setCellValue("update_by");
        header.createCell(columnIndex++).setCellValue("create_datetime");
        header.createCell(columnIndex++).setCellValue("update_datetime");
        header.createCell(columnIndex++).setCellValue("version");

		
		int rowNum=1;
		List<AbnormalItem> abnormalItems = (List<AbnormalItem>)model.get("abnormalItemList");
		for(AbnormalItem abnormalItem:abnormalItems){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(abnormalItem.getCode());
			        row.createCell(columnIndex++).setCellValue(abnormalItem.getId( ));
        row.createCell(columnIndex++).setCellValue(abnormalItem.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(abnormalItem.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(abnormalItem.getCategory( ));
        row.createCell(columnIndex++).setCellValue(abnormalItem.getDisplayIndex( ));
        row.createCell(columnIndex++).setCellValue(abnormalItem.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(abnormalItem.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(abnormalItem.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(abnormalItem.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(abnormalItem.getVersion( ));

			}
	}

}
