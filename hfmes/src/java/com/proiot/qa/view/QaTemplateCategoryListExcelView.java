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

import com.proiot.qa.domain.QaTemplateCategory;

public class QaTemplateCategoryListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=qaTemplateCategoryList.xls");
		Sheet sheet= workbook.createSheet("QaTemplateCategory List");
		Row header = sheet.createRow(0);
		int columnIndex=0;
		header.createCell(0).setCellValue("Code");
		        header.createCell(columnIndex++).setCellValue("id");
        header.createCell(columnIndex++).setCellValue("product_code");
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
		List<QaTemplateCategory> qaTemplateCategorys = (List<QaTemplateCategory>)model.get("qaTemplateCategoryList");
		for(QaTemplateCategory qaTemplateCategory:qaTemplateCategorys){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(qaTemplateCategory.getCode());
			        row.createCell(columnIndex++).setCellValue(qaTemplateCategory.getId( ));
        row.createCell(columnIndex++).setCellValue(qaTemplateCategory.getProductCode( ));
        row.createCell(columnIndex++).setCellValue(qaTemplateCategory.getSeq( ));
        row.createCell(columnIndex++).setCellValue(qaTemplateCategory.getSeqCode( ));
        row.createCell(columnIndex++).setCellValue(qaTemplateCategory.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(qaTemplateCategory.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(qaTemplateCategory.getVersion( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(qaTemplateCategory.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(qaTemplateCategory.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(qaTemplateCategory.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(qaTemplateCategory.getUpdateBy( ));

			}
	}

}
