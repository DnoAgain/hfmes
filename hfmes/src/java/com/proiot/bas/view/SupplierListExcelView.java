package com.proiot.bas.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.bas.domain.Supplier;

public class SupplierListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=supplierList.xls");
		Sheet  sheet= workbook.createSheet("Supplier List");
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
        header.createCell(9).setCellValue("country_code");
        header.createCell(10).setCellValue("province_code");
        header.createCell(11).setCellValue("city_code");
        header.createCell(12).setCellValue("address");
        header.createCell(13).setCellValue("telephone");
        header.createCell(14).setCellValue("post_code");
        header.createCell(15).setCellValue("fax");
        header.createCell(16).setCellValue("email");

		
		int rowNum=1;
		List<Supplier> suppliers = (List<Supplier>)model.get("supplierList");
		for(Supplier supplier:suppliers){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(supplier.getCode());
			        row.createCell(1).setCellValue(supplier.getId( ));
        row.createCell(2).setCellValue(supplier.getNameCn( ));
        row.createCell(3).setCellValue(supplier.getNameEn( ));
        row.createCell(4).setCellValue(supplier.getCreateBy( ));
        row.createCell(5).setCellValue(supplier.getUpdateBy( ));
        row.createCell(6).setCellValue(StringTool.formateDate(supplier.getCreateDatetime( )));
        row.createCell(7).setCellValue(StringTool.formateDate(supplier.getUpdateDatetime( )));
        row.createCell(8).setCellValue(supplier.getVersion( ));
        row.createCell(9).setCellValue(supplier.getCountryCode( ));
        row.createCell(10).setCellValue(supplier.getProvinceCode( ));
        row.createCell(11).setCellValue(supplier.getCityCode( ));
        row.createCell(12).setCellValue(supplier.getAddress( ));
        row.createCell(13).setCellValue(supplier.getTelephone( ));
        row.createCell(14).setCellValue(supplier.getPostCode( ));
        row.createCell(15).setCellValue(supplier.getFax( ));
        row.createCell(16).setCellValue(supplier.getEmail( ));

			}
	}

}
