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

import com.proiot.product.domain.ProductPlan;

public class ProductPlanListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=productPlanList.xls");
		Sheet  sheet= workbook.createSheet("ProductPlan List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(1).setCellValue("id");
        header.createCell(2).setCellValue("name_cn");
        header.createCell(3).setCellValue("name_en");
        header.createCell(4).setCellValue("create_by");
        header.createCell(5).setCellValue("update_by");
        header.createCell(6).setCellValue("create_datetime");
        header.createCell(7).setCellValue("update_datetime");
        header.createCell(8).setCellValue("version");
        header.createCell(9).setCellValue("actual_start_time");
        header.createCell(10).setCellValue("actual_end_end");
        header.createCell(11).setCellValue("status");
        header.createCell(12).setCellValue("factory_code");
        header.createCell(13).setCellValue("productline_code");
        header.createCell(14).setCellValue("plan_start_time");
        header.createCell(15).setCellValue("plan_end_time");

		
		int rowNum=1;
		List<ProductPlan> productPlans = (List<ProductPlan>)model.get("productPlanList");
		for(ProductPlan productPlan:productPlans){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(productPlan.getCode());
			        row.createCell(1).setCellValue(productPlan.getId( ));
        row.createCell(2).setCellValue(productPlan.getNameCn( ));
        row.createCell(3).setCellValue(productPlan.getNameEn( ));
        row.createCell(4).setCellValue(productPlan.getCreateBy( ));
        row.createCell(5).setCellValue(productPlan.getUpdateBy( ));
        row.createCell(6).setCellValue(StringTool.formateDate(productPlan.getCreateDatetime( )));
        row.createCell(7).setCellValue(StringTool.formateDate(productPlan.getUpdateDatetime( )));
        row.createCell(8).setCellValue(productPlan.getVersion( ));
        row.createCell(9).setCellValue(StringTool.formateDate(productPlan.getActualStartTime( )));
        row.createCell(10).setCellValue(StringTool.formateDate(productPlan.getActualEndTime( )));
        row.createCell(11).setCellValue(productPlan.getStatus( ));
        row.createCell(12).setCellValue(productPlan.getFactoryCode( ));
        row.createCell(13).setCellValue(productPlan.getProductlineCode( ));
        row.createCell(14).setCellValue(StringTool.formateDate(productPlan.getPlanStartTime( )));
        row.createCell(15).setCellValue(StringTool.formateDate(productPlan.getPlanEndTime( )));

			}
	}

}
