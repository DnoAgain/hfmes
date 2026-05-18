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

import com.proiot.process.domain.ProductPeriodStandard;

public class ProductPeriodStandardListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=productPeriodStandardList.xls");
		Sheet sheet= workbook.createSheet("ProductPeriodStandard List");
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
        header.createCell(columnIndex++).setCellValue("product_code");
        header.createCell(columnIndex++).setCellValue("product_seqcode");
        header.createCell(columnIndex++).setCellValue("time_period");

		
		int rowNum=1;
		List<ProductPeriodStandard> productPeriodStandards = (List<ProductPeriodStandard>)model.get("productPeriodStandardList");
		for(ProductPeriodStandard productPeriodStandard:productPeriodStandards){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(productPeriodStandard.getCode());
			        row.createCell(columnIndex++).setCellValue(productPeriodStandard.getId( ));
        row.createCell(columnIndex++).setCellValue(productPeriodStandard.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(productPeriodStandard.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(productPeriodStandard.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(productPeriodStandard.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productPeriodStandard.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productPeriodStandard.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(productPeriodStandard.getVersion( ));
        row.createCell(columnIndex++).setCellValue(productPeriodStandard.getProductCode( ));
        row.createCell(columnIndex++).setCellValue(productPeriodStandard.getProductSeqcode( ));
        row.createCell(columnIndex++).setCellValue(productPeriodStandard.getTimePeriod( ));

			}
	}

}
