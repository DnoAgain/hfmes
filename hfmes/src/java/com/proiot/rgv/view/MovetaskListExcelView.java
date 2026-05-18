package com.proiot.rgv.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.rgv.domain.Movetask;

public class MovetaskListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=movetaskList.xls");
		Sheet  sheet= workbook.createSheet("Movetask List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		int columnIndex=0;
		        header.createCell(columnIndex++).setCellValue("id");
        header.createCell(columnIndex++).setCellValue("from_cell");
        header.createCell(columnIndex++).setCellValue("to_cell");
        header.createCell(columnIndex++).setCellValue("status");
        header.createCell(columnIndex++).setCellValue("wbs");
        header.createCell(columnIndex++).setCellValue("switch_no");
        header.createCell(columnIndex++).setCellValue("name_en");
        header.createCell(columnIndex++).setCellValue("name_cn");
        header.createCell(columnIndex++).setCellValue("create_by");
        header.createCell(columnIndex++).setCellValue("update_by");
        header.createCell(columnIndex++).setCellValue("create_datetime");
        header.createCell(columnIndex++).setCellValue("update_datetime");
        header.createCell(columnIndex++).setCellValue("version");

		
		int rowNum=1;
		List<Movetask> movetasks = (List<Movetask>)model.get("movetaskList");
		for(Movetask movetask:movetasks){
			Row row = sheet.createRow(rowNum++);
			columnIndex=0;
			row.createCell(0).setCellValue(movetask.getCode());
			        row.createCell(columnIndex++).setCellValue(movetask.getId( ));
        row.createCell(columnIndex++).setCellValue(movetask.getFromCell( ));
        row.createCell(columnIndex++).setCellValue(movetask.getToCell( ));
        row.createCell(columnIndex++).setCellValue(movetask.getStatus( ));
        row.createCell(columnIndex++).setCellValue(movetask.getWbs( ));
        row.createCell(columnIndex++).setCellValue(movetask.getSwitchNo( ));
        row.createCell(columnIndex++).setCellValue(movetask.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(movetask.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(movetask.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(movetask.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(movetask.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(movetask.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(movetask.getVersion( ));

			}
	}

}
