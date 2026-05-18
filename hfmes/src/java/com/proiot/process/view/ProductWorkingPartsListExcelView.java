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

import com.proiot.process.domain.ProductWorkingParts;

public class ProductWorkingPartsListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=productWorkingPartsList.xls");
		Sheet  sheet= workbook.createSheet("ProductWorkingParts List");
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
        header.createCell(10).setCellValue("plan_detail_id");
        header.createCell(11).setCellValue("order_code");
        header.createCell(12).setCellValue("barcode");
        header.createCell(13).setCellValue("need_barcodescan");
        header.createCell(14).setCellValue("qty");
        header.createCell(15).setCellValue("complete_qty");
        header.createCell(16).setCellValue("load_location_code");

		
		int rowNum=1;
		List<ProductWorkingParts> productWorkingPartss = (List<ProductWorkingParts>)model.get("productWorkingPartsList");
		for(ProductWorkingParts productWorkingParts:productWorkingPartss){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(productWorkingParts.getCode());
			        row.createCell(1).setCellValue(productWorkingParts.getNameCn( ));
        row.createCell(2).setCellValue(productWorkingParts.getNameEn( ));
        row.createCell(3).setCellValue(productWorkingParts.getCreateBy( ));
        row.createCell(4).setCellValue(productWorkingParts.getUpdateBy( ));
        row.createCell(5).setCellValue(StringTool.formateDate(productWorkingParts.getCreateDatetime( )));
        row.createCell(6).setCellValue(StringTool.formateDate(productWorkingParts.getUpdateDatetime( )));
        row.createCell(7).setCellValue(productWorkingParts.getVersion( ));
        row.createCell(8).setCellValue(productWorkingParts.getBreakerPartCode( ));
        row.createCell(9).setCellValue(productWorkingParts.getPlanCode( ));
        row.createCell(10).setCellValue(productWorkingParts.getPlanDetailId( ));
        row.createCell(11).setCellValue(productWorkingParts.getOrderCode( ));
        row.createCell(12).setCellValue(productWorkingParts.getBarcode( ));
        row.createCell(13).setCellValue(productWorkingParts.getNeedBarcodescan( ));
        row.createCell(14).setCellValue(productWorkingParts.getQty( ));
        row.createCell(15).setCellValue(productWorkingParts.getCompleteQty( ));
        row.createCell(16).setCellValue(productWorkingParts.getLoadLocationCode( ));

			}
	}

}
