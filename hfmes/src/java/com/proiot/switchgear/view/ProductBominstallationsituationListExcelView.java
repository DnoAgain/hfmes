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

import com.proiot.switchgear.domain.ProductBominstallationsituation;

public class ProductBominstallationsituationListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=productBominstallationsituationList.xls");
		Sheet sheet= workbook.createSheet("ProductBominstallationsituation List");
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
		List<ProductBominstallationsituation> productBominstallationsituations = (List<ProductBominstallationsituation>)model.get("productBominstallationsituationList");
		for(ProductBominstallationsituation productBominstallationsituation:productBominstallationsituations){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(productBominstallationsituation.getCode());
			        row.createCell(columnIndex++).setCellValue(productBominstallationsituation.getId( ));
        row.createCell(columnIndex++).setCellValue(productBominstallationsituation.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(productBominstallationsituation.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(productBominstallationsituation.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(productBominstallationsituation.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productBominstallationsituation.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productBominstallationsituation.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(productBominstallationsituation.getVersion( ));
        row.createCell(columnIndex++).setCellValue(productBominstallationsituation.getInstallatecode( ));
        row.createCell(columnIndex++).setCellValue(productBominstallationsituation.getOline( ));
        row.createCell(columnIndex++).setCellValue(productBominstallationsituation.getKaiguan( ));
        row.createCell(columnIndex++).setCellValue(productBominstallationsituation.getJigou( ));
        row.createCell(columnIndex++).setCellValue(productBominstallationsituation.getTongpai( ));

			}
	}

}
