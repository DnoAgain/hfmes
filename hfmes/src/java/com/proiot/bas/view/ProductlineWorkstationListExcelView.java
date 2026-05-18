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

import com.proiot.bas.domain.ProductlineWorkstation;

public class ProductlineWorkstationListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=productlineWorkstationList.xls");
		Sheet  sheet= workbook.createSheet("ProductlineWorkstation List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(1).setCellValue("id");
        header.createCell(2).setCellValue("name_cn");
        header.createCell(3).setCellValue("name_en");
        header.createCell(4).setCellValue("create_by");
        header.createCell(5).setCellValue("update_by");
        header.createCell(6).setCellValue("create_datetime");
        header.createCell(7).setCellValue("update_datetime");
        header.createCell(8).setCellValue("productlineseq_code");
        header.createCell(9).setCellValue("version");
        header.createCell(10).setCellValue("is_active");
        header.createCell(11).setCellValue("mac_addr");
        header.createCell(12).setCellValue("productline_code");
        header.createCell(13).setCellValue("factory_code");

		
		int rowNum=1;
		List<ProductlineWorkstation> productlineWorkstations = (List<ProductlineWorkstation>)model.get("productlineWorkstationList");
		for(ProductlineWorkstation productlineWorkstation:productlineWorkstations){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(productlineWorkstation.getCode());
			        row.createCell(1).setCellValue(productlineWorkstation.getId( ));
        row.createCell(2).setCellValue(productlineWorkstation.getNameCn( ));
        row.createCell(3).setCellValue(productlineWorkstation.getNameEn( ));
        row.createCell(4).setCellValue(productlineWorkstation.getCreateBy( ));
        row.createCell(5).setCellValue(productlineWorkstation.getUpdateBy( ));
        row.createCell(6).setCellValue(StringTool.formateDate(productlineWorkstation.getCreateDatetime( )));
        row.createCell(7).setCellValue(StringTool.formateDate(productlineWorkstation.getUpdateDatetime( )));
        row.createCell(8).setCellValue(productlineWorkstation.getProductlineseqCode( ));
        row.createCell(9).setCellValue(productlineWorkstation.getVersion( ));
        row.createCell(10).setCellValue(productlineWorkstation.getIsActive( ));
        row.createCell(11).setCellValue(productlineWorkstation.getMacAddr( ));
        row.createCell(12).setCellValue(productlineWorkstation.getProductlineCode( ));
        row.createCell(13).setCellValue(productlineWorkstation.getFactoryCode( ));

			}
	}

}
