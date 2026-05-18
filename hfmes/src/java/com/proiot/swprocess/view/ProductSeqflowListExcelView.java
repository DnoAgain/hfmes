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

public class ProductSeqflowListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=productSeqflowList.xls");
		Sheet  sheet= workbook.createSheet("ProductSeqflow List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		int columnIndex=0;
		        header.createCell(columnIndex++).setCellValue("id");
        header.createCell(columnIndex++).setCellValue("name_cn");
        header.createCell(columnIndex++).setCellValue("name_en");
        header.createCell(columnIndex++).setCellValue("operator_name");
        header.createCell(columnIndex++).setCellValue("create_by");
        header.createCell(columnIndex++).setCellValue("update_by");
        header.createCell(columnIndex++).setCellValue("create_datetime");
        header.createCell(columnIndex++).setCellValue("update_datetime");
        header.createCell(columnIndex++).setCellValue("version");
        header.createCell(columnIndex++).setCellValue("seq_code");
        header.createCell(columnIndex++).setCellValue("flow_index");
        header.createCell(columnIndex++).setCellValue("product_id");
        header.createCell(columnIndex++).setCellValue("seq_mac_addr");
        header.createCell(columnIndex++).setCellValue("wk_mac_addr");
        header.createCell(columnIndex++).setCellValue("wk_namecn");
        header.createCell(columnIndex++).setCellValue("enter_time");
        header.createCell(columnIndex++).setCellValue("exit_time");
        header.createCell(columnIndex++).setCellValue("plan_exit_time");
        header.createCell(columnIndex++).setCellValue("plan_enter_time");
        header.createCell(columnIndex++).setCellValue("operator_id");

		
		int rowNum=1;
		List<ProductSeqflow> productSeqflows = (List<ProductSeqflow>)model.get("productSeqflowList");
		for(ProductSeqflow productSeqflow:productSeqflows){
			Row row = sheet.createRow(rowNum++);
			columnIndex=0;
			row.createCell(0).setCellValue(productSeqflow.getCode());
			        row.createCell(columnIndex++).setCellValue(productSeqflow.getId( ));
        row.createCell(columnIndex++).setCellValue(productSeqflow.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(productSeqflow.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(productSeqflow.getOperatorName( ));
        row.createCell(columnIndex++).setCellValue(productSeqflow.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(productSeqflow.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productSeqflow.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productSeqflow.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(productSeqflow.getVersion( ));
        row.createCell(columnIndex++).setCellValue(productSeqflow.getSeqCode( ));
        row.createCell(columnIndex++).setCellValue(productSeqflow.getFlowIndex( ));
        row.createCell(columnIndex++).setCellValue(productSeqflow.getProductId( ));
        row.createCell(columnIndex++).setCellValue(productSeqflow.getSeqMacAddr( ));
        row.createCell(columnIndex++).setCellValue(productSeqflow.getWkMacAddr( ));
        row.createCell(columnIndex++).setCellValue(productSeqflow.getWkNamecn( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productSeqflow.getEnterTime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productSeqflow.getExitTime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productSeqflow.getPlanExitTime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productSeqflow.getPlanEnterTime( )));
        row.createCell(columnIndex++).setCellValue(productSeqflow.getOperatorId( ));

			}
	}

}
