package com.proiot.swprocess.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.swprocess.domain.ProductSeqflow;

public class ProductSeqflowExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=productSeqflowList.xls");
		Sheet  sheet= workbook.createSheet("ProductSeqflow List");
		Row header = sheet.createRow(0);
		
		int columnIndex=0;
		  header.createCell(columnIndex++).setCellValue("WBS");
		        header.createCell(columnIndex++).setCellValue("SN");
        header.createCell(columnIndex++).setCellValue("工位");
        header.createCell(columnIndex++).setCellValue("操作人员");
        header.createCell(columnIndex++).setCellValue("工序编码");
        header.createCell(columnIndex++).setCellValue("顺序");
        header.createCell(columnIndex++).setCellValue("进站时间");
        header.createCell(columnIndex++).setCellValue("出站时间");

		
		int rowNum=1;
		int seqflow=1;
		String sn="";
		List<ProductSeqflow> productSeqflows = (List<ProductSeqflow>)model.get("productSeqflowList");
		for(ProductSeqflow productSeqflow:productSeqflows){
			Row row = sheet.createRow(rowNum++);
			columnIndex=0;
			 row.createCell(columnIndex++).setCellValue(productSeqflow.getWbs());	
	    row.createCell(columnIndex++).setCellValue(productSeqflow.getCode());
	    row.createCell(columnIndex++).setCellValue(productSeqflow.getWkNamecn( ));
        row.createCell(columnIndex++).setCellValue(productSeqflow.getOperatorName( ));
        row.createCell(columnIndex++).setCellValue(productSeqflow.getSeqCode( ));
        if(!sn.equalsIgnoreCase(productSeqflow.getCode())){
        	    seqflow=1;
        	    sn=productSeqflow.getCode();
        }
        row.createCell(columnIndex++).setCellValue(seqflow++);
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productSeqflow.getEnterTime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productSeqflow.getExitTime( )));

			}
	}

}
