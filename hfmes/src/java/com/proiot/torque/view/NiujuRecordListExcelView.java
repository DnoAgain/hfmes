package com.proiot.torque.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.torque.domain.NiujuRecord;

public class NiujuRecordListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=niujuRecordList.xls");
		Sheet sheet= workbook.createSheet("NiujuRecord List");
		Row header = sheet.createRow(0);
		int columnIndex=0;
		header.createCell(0).setCellValue("Code");
		        header.createCell(columnIndex++).setCellValue("id");
        header.createCell(columnIndex++).setCellValue("name_cn");
        header.createCell(columnIndex++).setCellValue("name_en");
        header.createCell(columnIndex++).setCellValue("create_by");
        header.createCell(columnIndex++).setCellValue("update_by");
        header.createCell(columnIndex++).setCellValue("create_datetime");
        header.createCell(columnIndex++).setCellValue("update_datetime");
        header.createCell(columnIndex++).setCellValue("version");
        header.createCell(columnIndex++).setCellValue("sn");
        header.createCell(columnIndex++).setCellValue("seqcode");
        header.createCell(columnIndex++).setCellValue("torque");
        header.createCell(columnIndex++).setCellValue("angle");
        header.createCell(columnIndex++).setCellValue("tightening_status");

		
		int rowNum=1;
		List<NiujuRecord> niujuRecords = (List<NiujuRecord>)model.get("niujuRecordList");
		for(NiujuRecord niujuRecord:niujuRecords){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(niujuRecord.getCode());
			        row.createCell(columnIndex++).setCellValue(niujuRecord.getId( ));
        row.createCell(columnIndex++).setCellValue(niujuRecord.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(niujuRecord.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(niujuRecord.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(niujuRecord.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(niujuRecord.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(niujuRecord.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(niujuRecord.getVersion( ));
        row.createCell(columnIndex++).setCellValue(niujuRecord.getSn( ));
        row.createCell(columnIndex++).setCellValue(niujuRecord.getSeqcode( ));
        row.createCell(columnIndex++).setCellValue(niujuRecord.getTorque( ));
        row.createCell(columnIndex++).setCellValue(niujuRecord.getAngle( ));
        row.createCell(columnIndex++).setCellValue(niujuRecord.getTighteningStatus( ));

			}
	}

}
