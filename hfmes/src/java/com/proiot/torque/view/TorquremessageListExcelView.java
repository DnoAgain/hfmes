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

import com.proiot.torque.domain.Torquremessage;

public class TorquremessageListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=torquremessageList.xls");
		Sheet sheet= workbook.createSheet("Torquremessage List");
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
        header.createCell(columnIndex++).setCellValue("device");
        header.createCell(columnIndex++).setCellValue("mid");
        header.createCell(columnIndex++).setCellValue("hexmessage");
        header.createCell(columnIndex++).setCellValue("asciimessage");
        header.createCell(columnIndex++).setCellValue("wk_ip");
        header.createCell(columnIndex++).setCellValue("staff_code");

		
		int rowNum=1;
		List<Torquremessage> torquremessages = (List<Torquremessage>)model.get("torquremessageList");
		for(Torquremessage torquremessage:torquremessages){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(torquremessage.getCode());
			        row.createCell(columnIndex++).setCellValue(torquremessage.getId( ));
        row.createCell(columnIndex++).setCellValue(torquremessage.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(torquremessage.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(torquremessage.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(torquremessage.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(torquremessage.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(torquremessage.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(torquremessage.getVersion( ));
        row.createCell(columnIndex++).setCellValue(torquremessage.getDevice( ));
        row.createCell(columnIndex++).setCellValue(torquremessage.getMid( ));
        row.createCell(columnIndex++).setCellValue(torquremessage.getHexmessage( ));
        row.createCell(columnIndex++).setCellValue(torquremessage.getAsciimessage( ));
        row.createCell(columnIndex++).setCellValue(torquremessage.getWkIp( ));
        row.createCell(columnIndex++).setCellValue(torquremessage.getStaffCode( ));

			}
	}

}
