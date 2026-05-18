package com.proiot.switchgear.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.switchgear.domain.ProductBominstall;

public class ProductBominstallListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=productBominstallList.xls");
		Sheet sheet= workbook.createSheet("ProductBominstall List");
		Row header = sheet.createRow(0);
		int columnIndex=0;
		header.createCell(0).setCellValue("Code");
		        header.createCell(columnIndex++).setCellValue("id");
        header.createCell(columnIndex++).setCellValue("name_en");
        header.createCell(columnIndex++).setCellValue("name_cn");
        header.createCell(columnIndex++).setCellValue("create_by");
        header.createCell(columnIndex++).setCellValue("update_by");
        header.createCell(columnIndex++).setCellValue("create_datetime");
        header.createCell(columnIndex++).setCellValue("update_datetime");
        header.createCell(columnIndex++).setCellValue("version");
        header.createCell(columnIndex++).setCellValue("installatecode");
        header.createCell(columnIndex++).setCellValue("oline");
        header.createCell(columnIndex++).setCellValue("kaiguan");
        header.createCell(columnIndex++).setCellValue("jigou");
        header.createCell(columnIndex++).setCellValue("tongpai");

		
		int rowNum=1;
		List<ProductBominstall> productBominstalls = (List<ProductBominstall>)model.get("productBominstallList");
		for(ProductBominstall productBominstall:productBominstalls){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(productBominstall.getCode());
			        row.createCell(columnIndex++).setCellValue(productBominstall.getId( ));
        row.createCell(columnIndex++).setCellValue(productBominstall.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(productBominstall.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(productBominstall.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(productBominstall.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productBominstall.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productBominstall.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(productBominstall.getVersion( ));
    //    row.createCell(columnIndex++).setCellValue(productBominstall.getInstallatecode( ));
        row.createCell(columnIndex++).setCellValue(productBominstall.getOline( ));
        row.createCell(columnIndex++).setCellValue(productBominstall.getKaiguan( ));
        row.createCell(columnIndex++).setCellValue(productBominstall.getJigou( ));
        row.createCell(columnIndex++).setCellValue(productBominstall.getTongpai( ));

			}
	}

}
