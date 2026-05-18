package com.proiot.process.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.process.domain.ProductMissbom;

public class ProductMissbomListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=productMissbomList.xls");
		Sheet sheet= workbook.createSheet("ProductMissbom List");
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
        header.createCell(columnIndex++).setCellValue("product_seqcode");
        header.createCell(columnIndex++).setCellValue("missbom");
        header.createCell(columnIndex++).setCellValue("needbom");
        header.createCell(columnIndex++).setCellValue("registrant");

		
		int rowNum=1;
		List<ProductMissbom> productMissboms = (List<ProductMissbom>)model.get("productMissbomList");
		for(ProductMissbom productMissbom:productMissboms){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(productMissbom.getCode());
			        row.createCell(columnIndex++).setCellValue(productMissbom.getId( ));
        row.createCell(columnIndex++).setCellValue(productMissbom.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(productMissbom.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(productMissbom.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(productMissbom.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productMissbom.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productMissbom.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(productMissbom.getVersion( ));
        row.createCell(columnIndex++).setCellValue(productMissbom.getProductSeqcode( ));
        row.createCell(columnIndex++).setCellValue(productMissbom.getMissbom( ));
        row.createCell(columnIndex++).setCellValue(productMissbom.getNeedbom( ));
        row.createCell(columnIndex++).setCellValue(productMissbom.getRegistrant( ));

			}
	}

}
