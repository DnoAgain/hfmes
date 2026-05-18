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

import com.proiot.product.domain.LoadProduct;

public class LoadProductListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=loadProductList.xls");
		Sheet  sheet= workbook.createSheet("LoadProduct List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(1).setCellValue("id");
        header.createCell(2).setCellValue("container_code");
        header.createCell(3).setCellValue("create_by");
        header.createCell(4).setCellValue("update_by");
        header.createCell(5).setCellValue("create_datetime");
        header.createCell(6).setCellValue("update_datetime");
        header.createCell(7).setCellValue("version");
        header.createCell(8).setCellValue("productline_code");
        header.createCell(9).setCellValue("serial_code");
        header.createCell(10).setCellValue("product_type");
        header.createCell(11).setCellValue("workstation_flow");
        header.createCell(12).setCellValue("turnon_voltage");
        header.createCell(13).setCellValue("turnoff_voltage");
        header.createCell(14).setCellValue("storage_voltage");
        header.createCell(15).setCellValue("lock");
        header.createCell(16).setCellValue("read");
        header.createCell(17).setCellValue("phrasewithstand_voltage");
        header.createCell(18).setCellValue("groundwithstand_voltage");
        header.createCell(19).setCellValue("phrase_distance");
        header.createCell(20).setCellValue("updown_distance");
        header.createCell(21).setCellValue("downshell_distance");
        header.createCell(22).setCellValue("arm_length");

		
		int rowNum=1;
		List<LoadProduct> loadProducts = (List<LoadProduct>)model.get("loadProductList");
		for(LoadProduct loadProduct:loadProducts){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(loadProduct.getProductType());
			        row.createCell(1).setCellValue(loadProduct.getId( ));
        row.createCell(2).setCellValue(loadProduct.getContainerCode( ));
        row.createCell(3).setCellValue(loadProduct.getCreateBy( ));
        row.createCell(4).setCellValue(loadProduct.getUpdateBy( ));
        row.createCell(5).setCellValue(StringTool.formateDate(loadProduct.getCreateDatetime( )));
        row.createCell(6).setCellValue(StringTool.formateDate(loadProduct.getUpdateDatetime( )));
        row.createCell(7).setCellValue(loadProduct.getVersion( ));
        row.createCell(8).setCellValue(loadProduct.getProductlineCode( ));
        row.createCell(9).setCellValue(loadProduct.getSerialCode( ));
        row.createCell(10).setCellValue(loadProduct.getProductType( ));
        row.createCell(11).setCellValue(loadProduct.getWorkstationFlow( ));
        row.createCell(12).setCellValue(loadProduct.getTurnonSafeVoltage( ));
        row.createCell(13).setCellValue(loadProduct.getTurnoffSafeVoltage( ));
        row.createCell(14).setCellValue(loadProduct.getStorageVoltage( ));
        row.createCell(15).setCellValue(loadProduct.getLock( ));
        row.createCell(16).setCellValue(loadProduct.getRead( ));
        row.createCell(17).setCellValue(loadProduct.getPhrasewithstandVoltage( ));
        row.createCell(18).setCellValue(loadProduct.getGroundwithstandVoltage( ));
        row.createCell(19).setCellValue(loadProduct.getPhraseDistance( ));
        row.createCell(20).setCellValue(loadProduct.getUpdownDistance( ));
        row.createCell(21).setCellValue(loadProduct.getDownshellDistance( ));
        row.createCell(22).setCellValue(loadProduct.getArmLength( ));

			}
	}

}
