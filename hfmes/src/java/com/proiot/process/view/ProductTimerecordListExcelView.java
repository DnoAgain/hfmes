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

import com.proiot.process.domain.ProductTimerecord;

public class ProductTimerecordListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=productTimerecordList.xls");
		Sheet  sheet= workbook.createSheet("ProductTimerecord List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(1).setCellValue("id");
        header.createCell(2).setCellValue("create_by");
        header.createCell(3).setCellValue("update_by");
        header.createCell(4).setCellValue("create_datetime");
        header.createCell(5).setCellValue("update_datetime");
        header.createCell(6).setCellValue("version");
        header.createCell(7).setCellValue("workstation_code");
        header.createCell(8).setCellValue("arrive_datetime");
        header.createCell(9).setCellValue("exit_datetime");
        header.createCell(10).setCellValue("remark");

		
		int rowNum=1;
		List<ProductTimerecord> productTimerecords = (List<ProductTimerecord>)model.get("productTimerecordList");
		for(ProductTimerecord productTimerecord:productTimerecords){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(productTimerecord.getCode());
			        row.createCell(1).setCellValue(productTimerecord.getId( ));
        row.createCell(2).setCellValue(productTimerecord.getCreateBy( ));
        row.createCell(3).setCellValue(productTimerecord.getUpdateBy( ));
        row.createCell(4).setCellValue(StringTool.formateDate(productTimerecord.getCreateDatetime( )));
        row.createCell(5).setCellValue(StringTool.formateDate(productTimerecord.getUpdateDatetime( )));
        row.createCell(6).setCellValue(productTimerecord.getVersion( ));
        row.createCell(7).setCellValue(productTimerecord.getWorkstationCode( ));
        row.createCell(8).setCellValue(StringTool.formateDate(productTimerecord.getArriveDatetime( )));
        row.createCell(9).setCellValue(StringTool.formateDate(productTimerecord.getExitDatetime( )));
        row.createCell(10).setCellValue(productTimerecord.getRemark( ));

			}
	}

}
