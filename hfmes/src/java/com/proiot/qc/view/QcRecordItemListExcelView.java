package com.proiot.qc.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.qc.domain.QcRecordItem;

public class QcRecordItemListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=qcRecordItemList.xls");
		Sheet sheet= workbook.createSheet("QcRecordItem List");
		int columnIndex=0;
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(columnIndex++).setCellValue("id");
        header.createCell(columnIndex++).setCellValue("name_en");
        header.createCell(columnIndex++).setCellValue("name_cn");
        header.createCell(columnIndex++).setCellValue("version");
        header.createCell(columnIndex++).setCellValue("create_datetime");
        header.createCell(columnIndex++).setCellValue("update_datetime");
        header.createCell(columnIndex++).setCellValue("create_by");
        header.createCell(columnIndex++).setCellValue("update_by");
        header.createCell(columnIndex++).setCellValue("record_id");
        header.createCell(columnIndex++).setCellValue("record_name");
        header.createCell(columnIndex++).setCellValue("record_value");

		
		int rowNum=1;
		List<QcRecordItem> qcRecordItems = (List<QcRecordItem>)model.get("qcRecordItemList");
		for(QcRecordItem qcRecordItem:qcRecordItems){
			Row row = sheet.createRow(rowNum++);
			columnIndex=0;
			row.createCell(0).setCellValue(qcRecordItem.getCode());
			        row.createCell(columnIndex++).setCellValue(qcRecordItem.getId( ));
        row.createCell(columnIndex++).setCellValue(qcRecordItem.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(qcRecordItem.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(qcRecordItem.getVersion( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(qcRecordItem.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(qcRecordItem.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(qcRecordItem.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(qcRecordItem.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(qcRecordItem.getRecordId( ));
        row.createCell(columnIndex++).setCellValue(qcRecordItem.getRecordName( ));
        row.createCell(columnIndex++).setCellValue(qcRecordItem.getRecordValue( ));

			}
	}

}
