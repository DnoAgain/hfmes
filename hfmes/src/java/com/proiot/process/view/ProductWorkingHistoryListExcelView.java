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

import com.proiot.process.domain.ProductWorkingHistory;

public class ProductWorkingHistoryListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=productWorkingHistoryList.xls");
		Sheet  sheet= workbook.createSheet("ProductWorkingHistory List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(1).setCellValue("create_by");
        header.createCell(2).setCellValue("update_by");
        header.createCell(3).setCellValue("create_datetime");
        header.createCell(4).setCellValue("update_datetime");
        header.createCell(5).setCellValue("version");
        header.createCell(6).setCellValue("breaker_part_code");
        header.createCell(7).setCellValue("plan_detail_id");
        header.createCell(8).setCellValue("barcode");
        header.createCell(9).setCellValue("complete_qty");
        header.createCell(10).setCellValue("load_location_code");
        header.createCell(11).setCellValue("id");

		
		int rowNum=1;
		List<ProductWorkingHistory> productWorkingHistorys = (List<ProductWorkingHistory>)model.get("productWorkingHistoryList");
		for(ProductWorkingHistory productWorkingHistory:productWorkingHistorys){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(productWorkingHistory.getCode());
			        row.createCell(1).setCellValue(productWorkingHistory.getCreateBy( ));
        row.createCell(2).setCellValue(productWorkingHistory.getUpdateBy( ));
        row.createCell(3).setCellValue(StringTool.formateDate(productWorkingHistory.getCreateDatetime( )));
        row.createCell(4).setCellValue(StringTool.formateDate(productWorkingHistory.getUpdateDatetime( )));
        row.createCell(5).setCellValue(productWorkingHistory.getVersion( ));
        row.createCell(6).setCellValue(productWorkingHistory.getBreakerPartCode( ));
        row.createCell(7).setCellValue(productWorkingHistory.getPlanDetailId( ));
        row.createCell(8).setCellValue(productWorkingHistory.getBarcode( ));
        row.createCell(9).setCellValue(productWorkingHistory.getCompleteQty( ));
        row.createCell(10).setCellValue(productWorkingHistory.getOperationLocationCode( ));
        row.createCell(11).setCellValue(productWorkingHistory.getId( ));

			}
	}

}
