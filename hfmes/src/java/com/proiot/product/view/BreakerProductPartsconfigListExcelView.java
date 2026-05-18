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

import com.proiot.product.domain.BreakerProductPartsconfig;

public class BreakerProductPartsconfigListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=breakerProductPartsconfigList.xls");
		Sheet  sheet= workbook.createSheet("BreakerProductPartsconfig List");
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
        header.createCell(9).setCellValue("devicepart_code");
        header.createCell(10).setCellValue("qty");
        header.createCell(11).setCellValue("unit");

		
		int rowNum=1;
		List<BreakerProductPartsconfig> breakerProductPartsconfigs = (List<BreakerProductPartsconfig>)model.get("breakerProductPartsconfigList");
		for(BreakerProductPartsconfig breakerProductPartsconfig:breakerProductPartsconfigs){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(breakerProductPartsconfig.getCode());
			        row.createCell(1).setCellValue(breakerProductPartsconfig.getId( ));
        row.createCell(2).setCellValue(breakerProductPartsconfig.getNameCn( ));
        row.createCell(3).setCellValue(breakerProductPartsconfig.getNameEn( ));
        row.createCell(4).setCellValue(breakerProductPartsconfig.getCreateBy( ));
        row.createCell(5).setCellValue(breakerProductPartsconfig.getUpdateBy( ));
        row.createCell(6).setCellValue(StringTool.formateDate(breakerProductPartsconfig.getCreateDatetime( )));
        row.createCell(7).setCellValue(StringTool.formateDate(breakerProductPartsconfig.getUpdateDatetime( )));
        row.createCell(8).setCellValue(breakerProductPartsconfig.getVersion( ));
        row.createCell(9).setCellValue(breakerProductPartsconfig.getDevicepartCode( ));
        row.createCell(10).setCellValue(breakerProductPartsconfig.getQty( ));
        row.createCell(11).setCellValue(breakerProductPartsconfig.getUnit( ));

			}
	}

}
