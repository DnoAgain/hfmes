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

import com.proiot.product.domain.ProductPlanDetailOutput;

public class ProductPlanDetailOutputListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		String searchDate=request.getParameter("searchDateId");
		searchDate=searchDate.replace("/", "-");
		//System.out.println("ProductPlanDetailOutputListExcelView search product date="+searchDate);
		
		response.setHeader("Content-Disposition","attachment;filename=productDayReport-"+searchDate+".xls");
		Sheet  sheet= workbook.createSheet("Product Day Report ");
	    sheet.createRow(0).createCell(0).setCellValue("生产日期:"+searchDate);
		Row header = sheet.createRow(1);
		header.createCell(0).setCellValue("产品编码");
		header.createCell(1).setCellValue("合同号");
		header.createCell(2).setCellValue("客户");
		header.createCell(3).setCellValue("型号");
		header.createCell(4).setCellValue("老炼");
		header.createCell(5).setCellValue("下线时间");
		
		
		
		

		
		int rowNum=2;
		List<ProductPlanDetailOutput> productPlanDetailOutputs = (List<ProductPlanDetailOutput>)model.get("productPlanDetailOutputList");
		for(ProductPlanDetailOutput productPlanDetailOutput:productPlanDetailOutputs){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(productPlanDetailOutput.getCode());
			row.createCell(1).setCellValue(productPlanDetailOutput.getPlanDetail().getOrderNo());
			row.createCell(2).setCellValue(productPlanDetailOutput.getPlanDetail().getCustomerNameCn());
			row.createCell(3).setCellValue(productPlanDetailOutput.getPlanDetail().getProductCode());
			        
			row.createCell(4).setCellValue("");
			row.createCell(5).setCellValue((productPlanDetailOutput.getCompleteDatetime().getYear()+1900)+"-"
			        +(productPlanDetailOutput.getCompleteDatetime().getMonth()+1)+"-"
					+productPlanDetailOutput.getCompleteDatetime().getDate() +" " 
					+ productPlanDetailOutput.getCompleteDatetime().getHours() +":"
					+productPlanDetailOutput.getCompleteDatetime().getMinutes());

			}
	}

}
