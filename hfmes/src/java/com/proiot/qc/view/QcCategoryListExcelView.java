package com.proiot.qc.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook ;
import org.springframework.web.servlet.view.document.AbstractXlsxView;
import com.proiot.utils.others.StringTool;

import com.proiot.qc.domain.QcCategory;

public class QcCategoryListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=qcCategoryList.xls");
		Sheet sheet = workbook.createSheet("QcCategory List");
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
        header.createCell(9).setCellValue("active");

		
		int rowNum=1;
		List<QcCategory> qcCategorys = (List<QcCategory>)model.get("qcCategoryList");
		for(QcCategory qcCategory:qcCategorys){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(qcCategory.getCode());
			        row.createCell(1).setCellValue(qcCategory.getId( ));
        row.createCell(2).setCellValue(qcCategory.getNameCn( ));
        row.createCell(3).setCellValue(qcCategory.getNameEn( ));
        row.createCell(4).setCellValue(qcCategory.getCreateBy( ));
        row.createCell(5).setCellValue(qcCategory.getUpdateBy( ));
        row.createCell(6).setCellValue(StringTool.formateDate(qcCategory.getCreateDatetime( )));
        row.createCell(7).setCellValue(StringTool.formateDate(qcCategory.getUpdateDatetime( )));
        row.createCell(8).setCellValue(qcCategory.getVersion( ));
        row.createCell(9).setCellValue(qcCategory.getActive( ));

			}
	}

}
