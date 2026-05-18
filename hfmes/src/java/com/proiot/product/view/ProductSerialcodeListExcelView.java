package com.proiot.product.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.product.domain.ProductSerialcode;

public class ProductSerialcodeListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=productSerialcodeList.xls");
		Sheet  sheet= workbook.createSheet("ProductSerialcode List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(1).setCellValue("number_code");
        header.createCell(2).setCellValue("serial_code");
        header.createCell(3).setCellValue("create_by");
        header.createCell(4).setCellValue("update_by");
        header.createCell(5).setCellValue("create_datetime");
        header.createCell(6).setCellValue("update_datetime");
        header.createCell(7).setCellValue("version");
        header.createCell(8).setCellValue("in_used");

		
		int rowNum=1;
		List<ProductSerialcode> productSerialcodes = (List<ProductSerialcode>)model.get("productSerialcodeList");
		for(ProductSerialcode productSerialcode:productSerialcodes){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue("");
			        row.createCell(1).setCellValue(productSerialcode.getNumberCode( ));
        row.createCell(2).setCellValue(productSerialcode.getSerialCode( ));
        row.createCell(3).setCellValue(productSerialcode.getCreateBy( ));
        row.createCell(4).setCellValue(productSerialcode.getUpdateBy( ));
        row.createCell(5).setCellValue(StringTool.formateDate(productSerialcode.getCreateDatetime( )));
        row.createCell(6).setCellValue(StringTool.formateDate(productSerialcode.getUpdateDatetime( )));
        row.createCell(7).setCellValue(productSerialcode.getVersion( ));
        row.createCell(8).setCellValue(productSerialcode.getInUsed( ));

			}
	}

}
