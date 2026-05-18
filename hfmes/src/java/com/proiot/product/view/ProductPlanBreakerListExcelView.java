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

import com.proiot.product.domain.ProductPlanBreaker;

public class ProductPlanBreakerListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=productPlanBreakerList.xls");
		Sheet sheet= workbook.createSheet("ProductPlanBreaker List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		int columnIndex=0;
		        header.createCell(columnIndex++).setCellValue("id");
        header.createCell(columnIndex++).setCellValue("name_cn");
        header.createCell(columnIndex++).setCellValue("name_en");
        header.createCell(columnIndex++).setCellValue("create_by");
        header.createCell(columnIndex++).setCellValue("update_by");
        header.createCell(columnIndex++).setCellValue("create_datetime");
        header.createCell(columnIndex++).setCellValue("update_datetime");
        header.createCell(columnIndex++).setCellValue("version");
        header.createCell(columnIndex++).setCellValue("qty");
        header.createCell(columnIndex++).setCellValue("wbs");
        header.createCell(columnIndex++).setCellValue("order_no");
        header.createCell(columnIndex++).setCellValue("complete_qty");
        header.createCell(columnIndex++).setCellValue("working_qty");
        header.createCell(columnIndex++).setCellValue("customer_name_cn");
        header.createCell(columnIndex++).setCellValue("asn");
        header.createCell(columnIndex++).setCellValue("bsn");
        header.createCell(columnIndex++).setCellValue("csn");
        header.createCell(columnIndex++).setCellValue("jasn");
        header.createCell(columnIndex++).setCellValue("jbsn");
        header.createCell(columnIndex++).setCellValue("jcsn");
        header.createCell(columnIndex++).setCellValue("depth");
        header.createCell(columnIndex++).setCellValue("sort_no");

		
		int rowNum=1;
		List<ProductPlanBreaker> productPlanBreakers = (List<ProductPlanBreaker>)model.get("productPlanBreakerList");
		for(ProductPlanBreaker productPlanBreaker:productPlanBreakers){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(productPlanBreaker.getCode());
			        row.createCell(columnIndex++).setCellValue(productPlanBreaker.getId( ));
        row.createCell(columnIndex++).setCellValue(productPlanBreaker.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(productPlanBreaker.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(productPlanBreaker.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(productPlanBreaker.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productPlanBreaker.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productPlanBreaker.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(productPlanBreaker.getVersion( ));
        row.createCell(columnIndex++).setCellValue(productPlanBreaker.getQty( ));
        row.createCell(columnIndex++).setCellValue(productPlanBreaker.getWbs( ));
        row.createCell(columnIndex++).setCellValue(productPlanBreaker.getOrderNo( ));
        row.createCell(columnIndex++).setCellValue(productPlanBreaker.getCompleteQty( ));
        row.createCell(columnIndex++).setCellValue(productPlanBreaker.getWorkingQty( ));
        row.createCell(columnIndex++).setCellValue(productPlanBreaker.getCustomerNameCn( ));
        row.createCell(columnIndex++).setCellValue(productPlanBreaker.getAsn( ));
        row.createCell(columnIndex++).setCellValue(productPlanBreaker.getBsn( ));
        row.createCell(columnIndex++).setCellValue(productPlanBreaker.getCsn( ));
        row.createCell(columnIndex++).setCellValue(productPlanBreaker.getJasn( ));
        row.createCell(columnIndex++).setCellValue(productPlanBreaker.getJbsn( ));
        row.createCell(columnIndex++).setCellValue(productPlanBreaker.getJcsn( ));
       
			}
	}

}
