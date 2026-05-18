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

import com.proiot.qa.domain.QaTemplateItem;

public class QaTemplateItemListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=qaTemplateItemList.xls");
		Sheet sheet= workbook.createSheet("QaTemplateItem List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		int columnIndex=0;
		        header.createCell(columnIndex++).setCellValue("id");
        header.createCell(columnIndex++).setCellValue("product_code");
        header.createCell(columnIndex++).setCellValue("category_code");
        header.createCell(columnIndex++).setCellValue("seq");
        header.createCell(columnIndex++).setCellValue("seq_code");
        header.createCell(columnIndex++).setCellValue("name_en");
        header.createCell(columnIndex++).setCellValue("name_cn");
        header.createCell(columnIndex++).setCellValue("version");
        header.createCell(columnIndex++).setCellValue("create_datetime");
        header.createCell(columnIndex++).setCellValue("update_datetime");
        header.createCell(columnIndex++).setCellValue("create_by");
        header.createCell(columnIndex++).setCellValue("update_by");

		
		int rowNum=1;
		List<QaTemplateItem> qaTemplateItems = (List<QaTemplateItem>)model.get("qaTemplateItemList");
		for(QaTemplateItem qaTemplateItem:qaTemplateItems){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(qaTemplateItem.getCode());
			        row.createCell(columnIndex++).setCellValue(qaTemplateItem.getId( ));
        row.createCell(columnIndex++).setCellValue(qaTemplateItem.getProductCode( ));
        row.createCell(columnIndex++).setCellValue(qaTemplateItem.getCategoryCode( ));
        row.createCell(columnIndex++).setCellValue(qaTemplateItem.getSeq( ));
        row.createCell(columnIndex++).setCellValue(qaTemplateItem.getSeqCode( ));
        row.createCell(columnIndex++).setCellValue(qaTemplateItem.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(qaTemplateItem.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(qaTemplateItem.getVersion( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(qaTemplateItem.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(qaTemplateItem.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(qaTemplateItem.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(qaTemplateItem.getUpdateBy( ));

			}
	}

}
