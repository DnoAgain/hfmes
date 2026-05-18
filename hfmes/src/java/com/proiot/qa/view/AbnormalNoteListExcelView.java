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

import com.proiot.qa.domain.AbnormalNote;

public class AbnormalNoteListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=abnormalNoteList.xls");
		Sheet sheet= workbook.createSheet("AbnormalNote List");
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
        header.createCell(columnIndex++).setCellValue("wk_addr");
        header.createCell(columnIndex++).setCellValue("sn");
        header.createCell(columnIndex++).setCellValue("bomcode");
        header.createCell(columnIndex++).setCellValue("reason");
        header.createCell(columnIndex++).setCellValue("version");

		
		int rowNum=1;
		List<AbnormalNote> abnormalNotes = (List<AbnormalNote>)model.get("abnormalNoteList");
		for(AbnormalNote abnormalNote:abnormalNotes){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(abnormalNote.getCode());
			        row.createCell(columnIndex++).setCellValue(abnormalNote.getId( ));
        row.createCell(columnIndex++).setCellValue(abnormalNote.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(abnormalNote.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(abnormalNote.getCategory( ));
        row.createCell(columnIndex++).setCellValue(abnormalNote.getDisplayIndex( ));
        row.createCell(columnIndex++).setCellValue(abnormalNote.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(abnormalNote.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(abnormalNote.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(abnormalNote.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(abnormalNote.getWkAddr( ));
        row.createCell(columnIndex++).setCellValue(abnormalNote.getSn( ));
        row.createCell(columnIndex++).setCellValue(abnormalNote.getBomcode( ));
        row.createCell(columnIndex++).setCellValue(abnormalNote.getReason( ));
        row.createCell(columnIndex++).setCellValue(abnormalNote.getVersion( ));

			}
	}

}
