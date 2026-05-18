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

import com.proiot.exchange.domain.MesProductQc;

public class MesProductQcListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=mesProductQcList.xls");
		Sheet sheet= workbook.createSheet("MesProductQc List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(1).setCellValue("id");
        header.createCell(2).setCellValue("create_by");
        header.createCell(3).setCellValue("update_by");
        header.createCell(4).setCellValue("create_datetime");
        header.createCell(5).setCellValue("update_datetime");
        header.createCell(6).setCellValue("version");
        header.createCell(7).setCellValue("upload_status");

		
		int rowNum=1;
		List<MesProductQc> mesProductQcs = (List<MesProductQc>)model.get("mesProductQcList");
		for(MesProductQc mesProductQc:mesProductQcs){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(mesProductQc.getCode());
			        row.createCell(1).setCellValue(mesProductQc.getId( ));
        row.createCell(2).setCellValue(mesProductQc.getCreateBy( ));
        row.createCell(3).setCellValue(mesProductQc.getUpdateBy( ));
        row.createCell(4).setCellValue(StringTool.formateDate(mesProductQc.getCreateDatetime( )));
        row.createCell(5).setCellValue(StringTool.formateDate(mesProductQc.getUpdateDatetime( )));
        row.createCell(6).setCellValue(mesProductQc.getVersion( ));
        row.createCell(7).setCellValue(mesProductQc.getUploadStatus( ));

			}
	}

}
