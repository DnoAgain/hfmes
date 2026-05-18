package com.proiot.exchange.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;
import com.proiot.utils.others.StringTool;

import com.proiot.exchange.domain.MesProductStart;

public class MesProductStartListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=mesProductStartList.xls");
	    Sheet sheet= workbook.createSheet("MesProductStart List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(1).setCellValue("id");
        header.createCell(2).setCellValue("seq_flow");
        header.createCell(3).setCellValue("create_by");
        header.createCell(4).setCellValue("update_by");
        header.createCell(5).setCellValue("create_datetime");
        header.createCell(6).setCellValue("update_datetime");
        header.createCell(7).setCellValue("version");
        header.createCell(8).setCellValue("upload_status");

		
		int rowNum=1;
		List<MesProductStart> mesProductStarts = (List<MesProductStart>)model.get("mesProductStartList");
		for(MesProductStart mesProductStart:mesProductStarts){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(mesProductStart.getCode());
			        row.createCell(1).setCellValue(mesProductStart.getId( ));
        row.createCell(2).setCellValue(mesProductStart.getSeqFlow( ));
        row.createCell(3).setCellValue(mesProductStart.getCreateBy( ));
        row.createCell(4).setCellValue(mesProductStart.getUpdateBy( ));
        row.createCell(5).setCellValue(StringTool.formateDate(mesProductStart.getCreateDatetime( )));
        row.createCell(6).setCellValue(StringTool.formateDate(mesProductStart.getUpdateDatetime( )));
        row.createCell(7).setCellValue(mesProductStart.getVersion( ));
        row.createCell(8).setCellValue(mesProductStart.getUploadStatus( ));

			}
	}

}
