package com.proiot.switchgear.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.switchgear.domain.ProductPlanSwitchgear;

public class ProductPlanSwitchgearListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=productPlanSwitchgearList.xls");
		Sheet  sheet= workbook.createSheet("开关柜清单");
		Row header = sheet.createRow(0);
		int columnIndex=0;
		header.createCell(columnIndex++).setCellValue("SN");
		
		header.createCell(columnIndex++).setCellValue("wbs");
        header.createCell(columnIndex++).setCellValue("柜号");
        header.createCell(columnIndex++).setCellValue("完成数");
        header.createCell(columnIndex++).setCellValue("在加工数");
        header.createCell(columnIndex++).setCellValue("客户");
        
        header.createCell(columnIndex++).setCellValue("开工时间");
        header.createCell(columnIndex++).setCellValue("完工时间");

		
		int rowNum=1;
		List<ProductPlanSwitchgear> productPlanSwitchgears = (List<ProductPlanSwitchgear>)model.get("productPlanSwitchgearList");
		for(ProductPlanSwitchgear productPlanSwitchgear:productPlanSwitchgears){
			Row row = sheet.createRow(rowNum++);
			columnIndex=0;
		row.createCell(columnIndex++).setCellValue(productPlanSwitchgear.getCode());
        row.createCell(columnIndex++).setCellValue(productPlanSwitchgear.getWbs( ));
        row.createCell(columnIndex++).setCellValue(productPlanSwitchgear.getSwitchNo( ));
        row.createCell(columnIndex++).setCellValue(productPlanSwitchgear.getCompleteQty( ));
        row.createCell(columnIndex++).setCellValue(productPlanSwitchgear.getWorkingQty( ));
        row.createCell(columnIndex++).setCellValue(productPlanSwitchgear.getCustomerNameCn( ));
        
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productPlanSwitchgear.getActualStartDatetime()));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productPlanSwitchgear.getActualEndDatetime()));

			}
	}

}
