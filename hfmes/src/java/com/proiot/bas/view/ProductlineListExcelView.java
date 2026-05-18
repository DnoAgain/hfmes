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

import com.proiot.bas.domain.Productline;

public class ProductlineListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=productlineList.xls");
		Sheet  sheet= workbook.createSheet("Productline List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(1).setCellValue("id");
        header.createCell(2).setCellValue("name_en");
        header.createCell(3).setCellValue("name_cn");
        header.createCell(4).setCellValue("create_by");
        header.createCell(5).setCellValue("update_by");
        header.createCell(6).setCellValue("create_datetime");
        header.createCell(7).setCellValue("update_datetime");
        header.createCell(8).setCellValue("version");
        header.createCell(9).setCellValue("factory_code");
        header.createCell(10).setCellValue("oncharge_code");

		
		int rowNum=1;
		List<Productline> productlines = (List<Productline>)model.get("productlineList");
		for(Productline productline:productlines){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(productline.getCode());
			        row.createCell(1).setCellValue(productline.getId( ));
        row.createCell(2).setCellValue(productline.getNameEn( ));
        row.createCell(3).setCellValue(productline.getNameCn( ));
        row.createCell(4).setCellValue(productline.getCreateBy( ));
        row.createCell(5).setCellValue(productline.getUpdateBy( ));
        row.createCell(6).setCellValue(StringTool.formateDate(productline.getCreateDatetime( )));
        row.createCell(7).setCellValue(StringTool.formateDate(productline.getUpdateDatetime( )));
        row.createCell(8).setCellValue(productline.getVersion( ));
        row.createCell(9).setCellValue(productline.getFactoryCode( ));
        row.createCell(10).setCellValue(productline.getOnchargeCode( ));

			}
	}

}
