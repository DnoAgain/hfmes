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

import com.proiot.process.domain.ProductWorking;

public class ProductWorkingListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=productWorkingList.xls");
		Sheet  sheet= workbook.createSheet("ProductWorking List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(1).setCellValue("name_cn");
        header.createCell(2).setCellValue("name_en");
        header.createCell(3).setCellValue("create_by");
        header.createCell(4).setCellValue("update_by");
        header.createCell(5).setCellValue("create_datetime");
        header.createCell(6).setCellValue("update_datetime");
        header.createCell(7).setCellValue("version");
        header.createCell(8).setCellValue("breaker_code");
        header.createCell(9).setCellValue("plan_code");
        header.createCell(10).setCellValue("order_code");
        header.createCell(11).setCellValue("plan_detail_id");

		
		int rowNum=1;
		List<ProductWorking> productWorkings = (List<ProductWorking>)model.get("productWorkingList");
		for(ProductWorking productWorking:productWorkings){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(productWorking.getCode());
			        row.createCell(1).setCellValue(productWorking.getNameCn( ));
        row.createCell(2).setCellValue(productWorking.getNameEn( ));
        row.createCell(3).setCellValue(productWorking.getCreateBy( ));
        row.createCell(4).setCellValue(productWorking.getUpdateBy( ));
        row.createCell(5).setCellValue(StringTool.formateDate(productWorking.getCreateDatetime( )));
        row.createCell(6).setCellValue(StringTool.formateDate(productWorking.getUpdateDatetime( )));
        row.createCell(7).setCellValue(productWorking.getVersion( ));
        row.createCell(8).setCellValue(productWorking.getBreakerCode( ));
        row.createCell(9).setCellValue(productWorking.getPlanCode( ));
        row.createCell(10).setCellValue(productWorking.getOrderCode( ));
        row.createCell(11).setCellValue(productWorking.getPlanDetailId( ));

			}
	}

}
