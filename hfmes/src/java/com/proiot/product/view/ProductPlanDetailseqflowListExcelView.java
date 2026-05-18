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

import com.proiot.product.domain.ProductPlanDetailseqflow;

public class ProductPlanDetailseqflowListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=productPlanDetailseqflowList.xls");
		Sheet  sheet= workbook.createSheet("ProductPlanDetailseqflow List");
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
        header.createCell(9).setCellValue("seq_code");
        header.createCell(10).setCellValue("seq_index");
        header.createCell(11).setCellValue("breaker_code");
        header.createCell(12).setCellValue("workstation_code");
        header.createCell(13).setCellValue("node_type");
        header.createCell(14).setCellValue("plandetail_id");

		
		int rowNum=1;
		List<ProductPlanDetailseqflow> productPlanDetailseqflows = (List<ProductPlanDetailseqflow>)model.get("productPlanDetailseqflowList");
		for(ProductPlanDetailseqflow productPlanDetailseqflow:productPlanDetailseqflows){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(productPlanDetailseqflow.getProductCode());
			        row.createCell(1).setCellValue(productPlanDetailseqflow.getId( ));
        row.createCell(2).setCellValue(productPlanDetailseqflow.getNameCn( ));
        row.createCell(3).setCellValue(productPlanDetailseqflow.getNameEn( ));
        row.createCell(4).setCellValue(productPlanDetailseqflow.getCreateBy( ));
        row.createCell(5).setCellValue(productPlanDetailseqflow.getUpdateBy( ));
        row.createCell(6).setCellValue(StringTool.formateDate(productPlanDetailseqflow.getCreateDatetime( )));
        row.createCell(7).setCellValue(StringTool.formateDate(productPlanDetailseqflow.getUpdateDatetime( )));
        row.createCell(8).setCellValue(productPlanDetailseqflow.getVersion( ));
        row.createCell(9).setCellValue(productPlanDetailseqflow.getSeqCode( ));
        row.createCell(10).setCellValue(productPlanDetailseqflow.getSeqIndex( ));
        row.createCell(11).setCellValue(productPlanDetailseqflow.getProductCode( ));
        row.createCell(12).setCellValue(productPlanDetailseqflow.getWorkstationCode( ));
        row.createCell(13).setCellValue(productPlanDetailseqflow.getNodeType( ));
        row.createCell(14).setCellValue(productPlanDetailseqflow.getPlandetailId( ));

			}
	}

}
