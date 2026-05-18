package com.proiot.qc.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.qc.domain.ProductTestHead;

public class ProductTestHeadListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=productTestHeadList.xls");
		Sheet  sheet= workbook.createSheet("ProductTestHead List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(1).setCellValue("name_cn");
        header.createCell(2).setCellValue("name_en");
        header.createCell(3).setCellValue("create_by");
        header.createCell(4).setCellValue("update_by");
        header.createCell(5).setCellValue("create_datetime");
        header.createCell(6).setCellValue("update_datetime");
        header.createCell(7).setCellValue("version");
        header.createCell(8).setCellValue("test_type");
        header.createCell(9).setCellValue("start_time");
        header.createCell(10).setCellValue("end_time");
        header.createCell(11).setCellValue("result");
        header.createCell(12).setCellValue("id");
        header.createCell(13).setCellValue("workstation_code");
        header.createCell(14).setCellValue("record_id");

		
		int rowNum=1;
		List<ProductTestHead> productTestHeads = (List<ProductTestHead>)model.get("productTestHeadList");
		for(ProductTestHead productTestHead:productTestHeads){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(productTestHead.getCode());
			        row.createCell(1).setCellValue(productTestHead.getNameCn( ));
        row.createCell(2).setCellValue(productTestHead.getNameEn( ));
        row.createCell(3).setCellValue(productTestHead.getCreateBy( ));
        row.createCell(4).setCellValue(productTestHead.getUpdateBy( ));
        row.createCell(5).setCellValue(StringTool.formateDate(productTestHead.getCreateDatetime( )));
        row.createCell(6).setCellValue(StringTool.formateDate(productTestHead.getUpdateDatetime( )));
        row.createCell(7).setCellValue(productTestHead.getVersion( ));
        row.createCell(8).setCellValue(productTestHead.getTestType( ));
        row.createCell(9).setCellValue(StringTool.formateDate(productTestHead.getStartTime( )));
        row.createCell(10).setCellValue(StringTool.formateDate(productTestHead.getEndTime( )));
        row.createCell(11).setCellValue(productTestHead.getResult( ));
        row.createCell(12).setCellValue(productTestHead.getId( ));
        row.createCell(13).setCellValue(productTestHead.getWorkstationCode( ));
        row.createCell(14).setCellValue(productTestHead.getRecordId( ));

			}
	}

}
