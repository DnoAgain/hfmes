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

import com.proiot.process.domain.ProductError;

public class ProductErrorListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=productErrorList.xls");
		Sheet sheet= workbook.createSheet("ProductError List");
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
        header.createCell(columnIndex++).setCellValue("product_sn");
        header.createCell(columnIndex++).setCellValue("error_type");
        header.createCell(columnIndex++).setCellValue("error_user");

		
		int rowNum=1;
		List<ProductError> productErrors = (List<ProductError>)model.get("productErrorList");
		for(ProductError productError:productErrors){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(productError.getCode());
			        row.createCell(columnIndex++).setCellValue(productError.getId( ));
        row.createCell(columnIndex++).setCellValue(productError.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(productError.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(productError.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(productError.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productError.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productError.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(productError.getVersion( ));
        row.createCell(columnIndex++).setCellValue(productError.getProductSn( ));
        row.createCell(columnIndex++).setCellValue(productError.getErrorType( ));
        row.createCell(columnIndex++).setCellValue(productError.getErrorUser( ));

			}
	}

}
