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

import com.proiot.qa.domain.QaCategory;

public class QaCategoryListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=qaCategoryList.xls");
		Sheet sheet= workbook.createSheet("QaCategory List");
		Row header = sheet.createRow(0);
		int columnIndex=0;
		header.createCell(0).setCellValue("Code");
		        header.createCell(columnIndex++).setCellValue("id");
        header.createCell(columnIndex++).setCellValue("product_code");
        header.createCell(columnIndex++).setCellValue("seq");
        header.createCell(columnIndex++).setCellValue("seq_code");
        header.createCell(columnIndex++).setCellValue("audited");
        header.createCell(columnIndex++).setCellValue("approved");
        header.createCell(columnIndex++).setCellValue("approved_by");
        header.createCell(columnIndex++).setCellValue("name_en");
        header.createCell(columnIndex++).setCellValue("name_cn");
        header.createCell(columnIndex++).setCellValue("version");
        header.createCell(columnIndex++).setCellValue("create_datetime");
        header.createCell(columnIndex++).setCellValue("update_datetime");
        header.createCell(columnIndex++).setCellValue("create_by");
        header.createCell(columnIndex++).setCellValue("update_by");

		
		int rowNum=1;
		List<QaCategory> qaCategorys = (List<QaCategory>)model.get("qaCategoryList");
		for(QaCategory qaCategory:qaCategorys){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(qaCategory.getCode());
			        row.createCell(columnIndex++).setCellValue(qaCategory.getId( ));
        row.createCell(columnIndex++).setCellValue(qaCategory.getProductCode( ));
        row.createCell(columnIndex++).setCellValue(qaCategory.getSeq( ));
        row.createCell(columnIndex++).setCellValue(qaCategory.getSeqCode( ));
        row.createCell(columnIndex++).setCellValue(qaCategory.getAudited( ));
        row.createCell(columnIndex++).setCellValue(qaCategory.getApproved( ));
        row.createCell(columnIndex++).setCellValue(qaCategory.getApprover( ));
        row.createCell(columnIndex++).setCellValue(qaCategory.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(qaCategory.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(qaCategory.getVersion( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(qaCategory.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(qaCategory.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(qaCategory.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(qaCategory.getUpdateBy( ));

			}
	}

}
