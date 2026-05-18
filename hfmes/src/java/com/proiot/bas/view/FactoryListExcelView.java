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

import com.proiot.bas.domain.Factory;

public class FactoryListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=factoryList.xls");
		Sheet  sheet= workbook.createSheet("Factory List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(1).setCellValue("id");
        header.createCell(2).setCellValue("name_cn");
        header.createCell(3).setCellValue("name_en");
        header.createCell(4).setCellValue("country_code");
        header.createCell(5).setCellValue("province_code");
        header.createCell(6).setCellValue("city_code");
        header.createCell(7).setCellValue("address");
        header.createCell(8).setCellValue("create_by");
        header.createCell(9).setCellValue("update_by");
        header.createCell(10).setCellValue("create_datetime");
        header.createCell(11).setCellValue("update_datetime");
        header.createCell(12).setCellValue("version");

		
		int rowNum=1;
		List<Factory> factorys = (List<Factory>)model.get("factoryList");
		for(Factory factory:factorys){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(factory.getCode());
			        row.createCell(1).setCellValue(factory.getId( ));
        row.createCell(2).setCellValue(factory.getNameCn( ));
        row.createCell(3).setCellValue(factory.getNameEn( ));
        row.createCell(4).setCellValue(factory.getCountryCode( ));
        row.createCell(5).setCellValue(factory.getProvinceCode( ));
        row.createCell(6).setCellValue(factory.getCityCode( ));
        row.createCell(7).setCellValue(factory.getAddress( ));
        row.createCell(8).setCellValue(factory.getCreateBy( ));
        row.createCell(9).setCellValue(factory.getUpdateBy( ));
        row.createCell(10).setCellValue(StringTool.formateDate(factory.getCreateDatetime( )));
        row.createCell(11).setCellValue(StringTool.formateDate(factory.getUpdateDatetime( )));
        row.createCell(12).setCellValue(factory.getVersion( ));

			}
	}

}
