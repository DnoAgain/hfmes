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

import com.proiot.qc.domain.Qcdevice;

public class QcdeviceListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=qcdeviceList.xls");
		Sheet sheet= workbook.createSheet("Qcdevice List");
		Row header = sheet.createRow(0);
		int columnIndex=0;
		header.createCell(0).setCellValue("Code");
		        header.createCell(columnIndex++).setCellValue("id");
        header.createCell(columnIndex++).setCellValue("name_en");
        header.createCell(columnIndex++).setCellValue("name_cn");
        header.createCell(columnIndex++).setCellValue("version");
        header.createCell(columnIndex++).setCellValue("create_datetime");
        header.createCell(columnIndex++).setCellValue("update_datetime");
        header.createCell(columnIndex++).setCellValue("create_by");
        header.createCell(columnIndex++).setCellValue("update_by");
        header.createCell(columnIndex++).setCellValue("status");
        header.createCell(columnIndex++).setCellValue("fault_id");
        header.createCell(columnIndex++).setCellValue("mac_addr");
        header.createCell(columnIndex++).setCellValue("product_id");

		
		int rowNum=1;
		List<Qcdevice> qcdevices = (List<Qcdevice>)model.get("qcdeviceList");
		for(Qcdevice qcdevice:qcdevices){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(qcdevice.getCode());
			        row.createCell(columnIndex++).setCellValue(qcdevice.getId( ));
        row.createCell(columnIndex++).setCellValue(qcdevice.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(qcdevice.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(qcdevice.getVersion( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(qcdevice.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(qcdevice.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(qcdevice.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(qcdevice.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(qcdevice.getStatus( ));
        row.createCell(columnIndex++).setCellValue(qcdevice.getFaultId( ));
        row.createCell(columnIndex++).setCellValue(qcdevice.getMacAddr( ));
        row.createCell(columnIndex++).setCellValue(qcdevice.getProductId( ));

			}
	}

}
