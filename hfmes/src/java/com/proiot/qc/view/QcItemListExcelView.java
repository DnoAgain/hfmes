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

import com.proiot.qc.domain.QcItem;

public class QcItemListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=qcItemList.xls");
		Sheet sheet = workbook.createSheet("QcItem List");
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
        header.createCell(9).setCellValue("category_id");
        header.createCell(10).setCellValue("active");

		
		int rowNum=1;
		List<QcItem> qcItems = (List<QcItem>)model.get("qcItemList");
		for(QcItem qcItem:qcItems){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(qcItem.getCode());
			        row.createCell(1).setCellValue(qcItem.getId( ));
        row.createCell(2).setCellValue(qcItem.getNameCn( ));
        row.createCell(3).setCellValue(qcItem.getNameEn( ));
        row.createCell(4).setCellValue(qcItem.getCreateBy( ));
        row.createCell(5).setCellValue(qcItem.getUpdateBy( ));
        row.createCell(6).setCellValue(StringTool.formateDate(qcItem.getCreateDatetime( )));
        row.createCell(7).setCellValue(StringTool.formateDate(qcItem.getUpdateDatetime( )));
        row.createCell(8).setCellValue(qcItem.getVersion( ));
        row.createCell(9).setCellValue(qcItem.getCategoryId( ));
        row.createCell(10).setCellValue(qcItem.getActive( ));

			}
	}

}
