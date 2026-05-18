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

import com.proiot.qa.domain.QaRecordItem;

public class QaRecordItemListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=qaRecordItemList.xls");
		Sheet sheet= workbook.createSheet("QaRecordItem List");
		Row header = sheet.createRow(0);
		int columnIndex=0;
		header.createCell(0).setCellValue("Code");
		        header.createCell(columnIndex++).setCellValue("id");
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
        header.createCell(columnIndex++).setCellValue("record_id");
        header.createCell(columnIndex++).setCellValue("record_name");
        header.createCell(columnIndex++).setCellValue("record_value");
        header.createCell(columnIndex++).setCellValue("qcpassed");
        header.createCell(columnIndex++).setCellValue("approve_by");
        header.createCell(columnIndex++).setCellValue("approve_datetime");

		
		int rowNum=1;
		List<QaRecordItem> qaRecordItems = (List<QaRecordItem>)model.get("qaRecordItemList");
		for(QaRecordItem qaRecordItem:qaRecordItems){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(qaRecordItem.getCode());
			        row.createCell(columnIndex++).setCellValue(qaRecordItem.getId( ));
        row.createCell(columnIndex++).setCellValue(qaRecordItem.getCategoryCode( ));
        row.createCell(columnIndex++).setCellValue(qaRecordItem.getSeq( ));
        row.createCell(columnIndex++).setCellValue(qaRecordItem.getSeqCode( ));
        row.createCell(columnIndex++).setCellValue(qaRecordItem.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(qaRecordItem.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(qaRecordItem.getVersion( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(qaRecordItem.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(qaRecordItem.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(qaRecordItem.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(qaRecordItem.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(qaRecordItem.getRecordId( ));
        row.createCell(columnIndex++).setCellValue(qaRecordItem.getRecordName( ));
        row.createCell(columnIndex++).setCellValue(qaRecordItem.getRecordValue( ));
        row.createCell(columnIndex++).setCellValue(qaRecordItem.getQcpassed( ));
        row.createCell(columnIndex++).setCellValue(qaRecordItem.getApprover( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(qaRecordItem.getApproveTime( )));

			}
	}

}
