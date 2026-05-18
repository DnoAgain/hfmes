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

import com.proiot.process.domain.WorkstationProduct;

public class WorkstationProductListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=workstationProductList.xls");
		Sheet  sheet= workbook.createSheet("WorkstationProduct List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(1).setCellValue("id");
        header.createCell(2).setCellValue("create_by");
        header.createCell(3).setCellValue("update_by");
        header.createCell(4).setCellValue("create_datetime");
        header.createCell(5).setCellValue("update_datetime");
        header.createCell(6).setCellValue("version");
        header.createCell(7).setCellValue("workstation_code");
        
        header.createCell(9).setCellValue("arrive_datetime");

		
		int rowNum=1;
		List<WorkstationProduct> workstationProducts = (List<WorkstationProduct>)model.get("workstationProductList");
		for(WorkstationProduct workstationProduct:workstationProducts){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(workstationProduct.getCode());
			        row.createCell(1).setCellValue(workstationProduct.getId( ));
        row.createCell(2).setCellValue(workstationProduct.getCreateBy( ));
        row.createCell(3).setCellValue(workstationProduct.getUpdateBy( ));
        row.createCell(4).setCellValue(StringTool.formateDate(workstationProduct.getCreateDatetime( )));
        row.createCell(5).setCellValue(StringTool.formateDate(workstationProduct.getUpdateDatetime( )));
        row.createCell(6).setCellValue(workstationProduct.getVersion( ));
        row.createCell(7).setCellValue(workstationProduct.getWorkstationCode( ));
       
        row.createCell(9).setCellValue(StringTool.formateDate(workstationProduct.getArriveDatetime( )));

			}
	}

}
