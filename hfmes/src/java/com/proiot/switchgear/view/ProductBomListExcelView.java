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

import com.proiot.switchgear.domain.ProductBom;

public class ProductBomListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=productBomList.xls");
		Sheet sheet= workbook.createSheet("ProductBom List");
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
        header.createCell(columnIndex++).setCellValue("product_sn");
        header.createCell(columnIndex++).setCellValue("material_no");
        header.createCell(columnIndex++).setCellValue("material_description");
        header.createCell(columnIndex++).setCellValue("required_qty");
        header.createCell(columnIndex++).setCellValue("bom_unit");
        header.createCell(columnIndex++).setCellValue("keyed");
        header.createCell(columnIndex++).setCellValue("controlled");
        header.createCell(columnIndex++).setCellValue("inshort");
        header.createCell(columnIndex++).setCellValue("process_code");
        header.createCell(columnIndex++).setCellValue("pick_macaddr");
        header.createCell(columnIndex++).setCellValue("serial_sns");
        header.createCell(columnIndex++).setCellValue("wo");

		
		int rowNum=1;
		List<ProductBom> productBoms = (List<ProductBom>)model.get("productBomList");
		for(ProductBom productBom:productBoms){
			Row row = sheet.createRow(rowNum++);
			columnIndex=0;
			row.createCell(0).setCellValue(productBom.getCode());
			        row.createCell(columnIndex++).setCellValue(productBom.getId( ));
        row.createCell(columnIndex++).setCellValue(productBom.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(productBom.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(productBom.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(productBom.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productBom.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productBom.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(productBom.getVersion( ));
        row.createCell(columnIndex++).setCellValue(productBom.getProductSn( ));
        row.createCell(columnIndex++).setCellValue(productBom.getMaterialNo( ));
        row.createCell(columnIndex++).setCellValue(productBom.getMaterialDescription( ));
        row.createCell(columnIndex++).setCellValue(productBom.getRequiredQty( ));
        row.createCell(columnIndex++).setCellValue(productBom.getBomUnit( ));
        row.createCell(columnIndex++).setCellValue(productBom.getKeyed( ));
        row.createCell(columnIndex++).setCellValue(productBom.getControlled( ));
        row.createCell(columnIndex++).setCellValue(productBom.getInshort( ));
        row.createCell(columnIndex++).setCellValue(productBom.getProcessCode( ));
        row.createCell(columnIndex++).setCellValue(productBom.getPickMacaddr( ));
        row.createCell(columnIndex++).setCellValue(productBom.getSerialSns( ));
        row.createCell(columnIndex++).setCellValue(productBom.getWo( ));

			}
	}

}
