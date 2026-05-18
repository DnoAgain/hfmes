package com.proiot.qc.report;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.qc.domain.QcRecord;

public class QcRecordListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=qcRecordList.xls");
		Sheet sheet= workbook.createSheet("QcRecord List");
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
        header.createCell(columnIndex++).setCellValue("station_code");
        header.createCell(columnIndex++).setCellValue("product_id");
        header.createCell(columnIndex++).setCellValue("product_type");
        header.createCell(columnIndex++).setCellValue("begin_time");
        header.createCell(columnIndex++).setCellValue("end_time");
        header.createCell(columnIndex++).setCellValue("result");

		
		int rowNum=1;
		List<QcRecord> qcRecords = (List<QcRecord>)model.get("qcRecordList");
		for(QcRecord qcRecord:qcRecords){
			Row row = sheet.createRow(rowNum++);
			columnIndex=0;
			row.createCell(0).setCellValue(qcRecord.getCode());
			        row.createCell(columnIndex++).setCellValue(qcRecord.getId( ));
        row.createCell(columnIndex++).setCellValue(qcRecord.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(qcRecord.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(qcRecord.getVersion( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(qcRecord.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(qcRecord.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(qcRecord.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(qcRecord.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(qcRecord.getStationCode( ));
        row.createCell(columnIndex++).setCellValue(qcRecord.getProductId( ));
        row.createCell(columnIndex++).setCellValue(qcRecord.getProductType( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(qcRecord.getBeginTime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(qcRecord.getEndTime( )));
        row.createCell(columnIndex++).setCellValue(qcRecord.getResult( ));

			}
	}

}
