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

import com.proiot.qc.domain.QcMesItem;

public class QcMesItemListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=qcMesItemList.xls");
		Sheet sheet= workbook.createSheet("QcMesItem List");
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
        header.createCell(columnIndex++).setCellValue("sn");
        header.createCell(columnIndex++).setCellValue("item_id");
        header.createCell(columnIndex++).setCellValue("item_name");
        header.createCell(columnIndex++).setCellValue("process_code");
        header.createCell(columnIndex++).setCellValue("group_id");
        header.createCell(columnIndex++).setCellValue("maxvalue");
        header.createCell(columnIndex++).setCellValue("minvalue");
        header.createCell(columnIndex++).setCellValue("operater_user_name");
        header.createCell(columnIndex++).setCellValue("qc_method");
        header.createCell(columnIndex++).setCellValue("group_name");

		
		int rowNum=1;
		List<QcMesItem> qcMesItems = (List<QcMesItem>)model.get("qcMesItemList");
		for(QcMesItem qcMesItem:qcMesItems){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(qcMesItem.getCode());
			columnIndex=0;
			        row.createCell(columnIndex++).setCellValue(qcMesItem.getId( ));
        row.createCell(columnIndex++).setCellValue(qcMesItem.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(qcMesItem.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(qcMesItem.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(qcMesItem.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(qcMesItem.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(qcMesItem.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(qcMesItem.getVersion( ));
        row.createCell(columnIndex++).setCellValue(qcMesItem.getSn( ));
        row.createCell(columnIndex++).setCellValue(qcMesItem.getItemId( ));
        row.createCell(columnIndex++).setCellValue(qcMesItem.getItemName( ));
        row.createCell(columnIndex++).setCellValue(qcMesItem.getProcessCode( ));
        row.createCell(columnIndex++).setCellValue(qcMesItem.getGroupId( ));
        row.createCell(columnIndex++).setCellValue(qcMesItem.getMaxvalue( ));
        row.createCell(columnIndex++).setCellValue(qcMesItem.getMinvalue( ));
        row.createCell(columnIndex++).setCellValue(qcMesItem.getOperaterUserName( ));
        row.createCell(columnIndex++).setCellValue(qcMesItem.getQcMethod( ));
        row.createCell(columnIndex++).setCellValue(qcMesItem.getGroupName( ));

			}
	}

}
