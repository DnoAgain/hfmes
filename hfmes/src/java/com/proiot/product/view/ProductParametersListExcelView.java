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

import com.proiot.product.domain.ProductParameters;

public class ProductParametersListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=productParametersList.xls");
		Sheet sheet= workbook.createSheet("ProductParameters List");
		Row header = sheet.createRow(0);
		int columnIndex=1;
		header.createCell(0).setCellValue("物料编号");
		        header.createCell(columnIndex++).setCellValue("特征编码");
        header.createCell(columnIndex++).setCellValue("特征描述");
        header.createCell(columnIndex++).setCellValue("特征值");

		
		int rowNum=1;
		List<ProductParameters> productParameterss = (List<ProductParameters>)model.get("productParametersList");
		for(ProductParameters productParameters:productParameterss){
			columnIndex=0;
			Row row = sheet.createRow(rowNum++);
			row.createCell(columnIndex++).setCellValue(productParameters.getProductCode());
			row.createCell(columnIndex++).setCellValue(productParameters.getCode( ));
             row.createCell(columnIndex++).setCellValue(productParameters.getNameCn( ));
             row.createCell(columnIndex++).setCellValue(productParameters.getTextValue( ));

			}
	}

}
