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

import com.proiot.bas.domain.ProductlineSequence;

public class ProductlineSequenceListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=productlineSequenceList.xls");
		Sheet  sheet= workbook.createSheet("ProductlineSequence List");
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
        header.createCell(9).setCellValue("mac_addr");
        header.createCell(10).setCellValue("productline_code");

		
		int rowNum=1;
		List<ProductlineSequence> productlineSequences = (List<ProductlineSequence>)model.get("productlineSequenceList");
		for(ProductlineSequence productlineSequence:productlineSequences){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(productlineSequence.getCode());
			        row.createCell(1).setCellValue(productlineSequence.getId( ));
        row.createCell(2).setCellValue(productlineSequence.getNameCn( ));
        row.createCell(3).setCellValue(productlineSequence.getNameEn( ));
        row.createCell(4).setCellValue(productlineSequence.getCreateBy( ));
        row.createCell(5).setCellValue(productlineSequence.getUpdateBy( ));
        row.createCell(6).setCellValue(StringTool.formateDate(productlineSequence.getCreateDatetime( )));
        row.createCell(7).setCellValue(StringTool.formateDate(productlineSequence.getUpdateDatetime( )));
        row.createCell(8).setCellValue(productlineSequence.getVersion( ));
        row.createCell(9).setCellValue(productlineSequence.getMacAddr( ));
        row.createCell(10).setCellValue(productlineSequence.getProductlineCode( ));

			}
	}

}
