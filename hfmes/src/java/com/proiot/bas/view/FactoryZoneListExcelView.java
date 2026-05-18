package com.proiot.bas.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.bas.domain.FactoryZone;

public class FactoryZoneListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=factoryZoneList.xls");
		Sheet  sheet= workbook.createSheet("FactoryZone List");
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
        header.createCell(9).setCellValue("factory_code");

		
		int rowNum=1;
		List<FactoryZone> factoryZones = (List<FactoryZone>)model.get("factoryZoneList");
		for(FactoryZone factoryZone:factoryZones){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(factoryZone.getCode());
			        row.createCell(1).setCellValue(factoryZone.getId( ));
        row.createCell(2).setCellValue(factoryZone.getNameCn( ));
        row.createCell(3).setCellValue(factoryZone.getNameEn( ));
        row.createCell(4).setCellValue(factoryZone.getCreateBy( ));
        row.createCell(5).setCellValue(factoryZone.getUpdateBy( ));
        row.createCell(6).setCellValue(StringTool.formateDate(factoryZone.getCreateDatetime( )));
        row.createCell(7).setCellValue(StringTool.formateDate(factoryZone.getUpdateDatetime( )));
        row.createCell(8).setCellValue(factoryZone.getVersion( ));
        row.createCell(9).setCellValue(factoryZone.getFactoryCode( ));

			}
	}

}
