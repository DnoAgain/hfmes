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

import com.proiot.qc.domain.MonthQcdata;

public class MonthQcdataListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=monthQcdataList.xls");
		Sheet sheet= workbook.createSheet("MonthQcdata List");
		Row header = sheet.createRow(0);
		int columnIndex=0;
		header.createCell(0).setCellValue("Code");
		        header.createCell(columnIndex++).setCellValue("id");
        header.createCell(columnIndex++).setCellValue("name_cn");
        header.createCell(columnIndex++).setCellValue("name_en");
        header.createCell(columnIndex++).setCellValue("create_by");
        header.createCell(columnIndex++).setCellValue("update_by");
        header.createCell(columnIndex++).setCellValue("create_datetime");
        header.createCell(columnIndex++).setCellValue("update_datetime");
        header.createCell(columnIndex++).setCellValue("version");
        header.createCell(columnIndex++).setCellValue("mohe_num_ng");
        header.createCell(columnIndex++).setCellValue("mohe_num_passed");
        header.createCell(columnIndex++).setCellValue("mohe_first_ng_product");
        header.createCell(columnIndex++).setCellValue("mohe_first_passed_product");
        header.createCell(columnIndex++).setCellValue("tx_num_ng");
        header.createCell(columnIndex++).setCellValue("tx_num_passed");
        header.createCell(columnIndex++).setCellValue("tx_first_ng_product");
        header.createCell(columnIndex++).setCellValue("tx_first_passed_product");
        header.createCell(columnIndex++).setCellValue("hi_num_ng");
        header.createCell(columnIndex++).setCellValue("hi_num_passed");
        header.createCell(columnIndex++).setCellValue("hi_first_ng_product");
        header.createCell(columnIndex++).setCellValue("hi_first_passed_product");
        header.createCell(columnIndex++).setCellValue("ny_num_ng");
        header.createCell(columnIndex++).setCellValue("ny_num_passed");
        header.createCell(columnIndex++).setCellValue("ny_first_ng_product");
        header.createCell(columnIndex++).setCellValue("ny_first_passed_product");
        header.createCell(columnIndex++).setCellValue("end_num_ng");
        header.createCell(columnIndex++).setCellValue("end_num_passed");
        header.createCell(columnIndex++).setCellValue("end_first_ng_product");
        header.createCell(columnIndex++).setCellValue("end_first_passed_product");

		
		int rowNum=1;
		List<MonthQcdata> monthQcdatas = (List<MonthQcdata>)model.get("monthQcdataList");
		for(MonthQcdata monthQcdata:monthQcdatas){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(monthQcdata.getCode());
			        row.createCell(columnIndex++).setCellValue(monthQcdata.getId( ));
        row.createCell(columnIndex++).setCellValue(monthQcdata.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(monthQcdata.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(monthQcdata.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(monthQcdata.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(monthQcdata.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(monthQcdata.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(monthQcdata.getVersion( ));
        row.createCell(columnIndex++).setCellValue(monthQcdata.getMoheNumNg( ));
        row.createCell(columnIndex++).setCellValue(monthQcdata.getMoheNumPassed( ));
        row.createCell(columnIndex++).setCellValue(monthQcdata.getMoheFirstNgProduct( ));
        row.createCell(columnIndex++).setCellValue(monthQcdata.getMoheFirstPassedProduct( ));
        row.createCell(columnIndex++).setCellValue(monthQcdata.getTxNumNg( ));
        row.createCell(columnIndex++).setCellValue(monthQcdata.getTxNumPassed( ));
        row.createCell(columnIndex++).setCellValue(monthQcdata.getTxFirstNgProduct( ));
        row.createCell(columnIndex++).setCellValue(monthQcdata.getTxFirstPassedProduct( ));
        row.createCell(columnIndex++).setCellValue(monthQcdata.getHiNumNg( ));
        row.createCell(columnIndex++).setCellValue(monthQcdata.getHiNumPassed( ));
        row.createCell(columnIndex++).setCellValue(monthQcdata.getHiFirstNgProduct( ));
        row.createCell(columnIndex++).setCellValue(monthQcdata.getHiFirstPassedProduct( ));
        row.createCell(columnIndex++).setCellValue(monthQcdata.getNyNumNg( ));
        row.createCell(columnIndex++).setCellValue(monthQcdata.getNyNumPassed( ));
        row.createCell(columnIndex++).setCellValue(monthQcdata.getNyFirstNgProduct( ));
        row.createCell(columnIndex++).setCellValue(monthQcdata.getNyFirstPassedProduct( ));
        row.createCell(columnIndex++).setCellValue(monthQcdata.getEndNumNg( ));
        row.createCell(columnIndex++).setCellValue(monthQcdata.getEndNumPassed( ));
        row.createCell(columnIndex++).setCellValue(monthQcdata.getEndFirstNgProduct( ));
        row.createCell(columnIndex++).setCellValue(monthQcdata.getEndFirstPassedProduct( ));

			}
	}

}
