package com.proiot.plc.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.plc.domain.PlcStatus;

public class PlcStatusListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=plcStatusList.xls");
		Sheet sheet= workbook.createSheet("PlcStatus List");
		Row header = sheet.createRow(0);
		int columnIndex=0;
		header.createCell(0).setCellValue("Code");
		        header.createCell(columnIndex++).setCellValue("mac_addr");
        header.createCell(columnIndex++).setCellValue("platform_code");
        header.createCell(columnIndex++).setCellValue("target_addr");
        header.createCell(columnIndex++).setCellValue("full_indiction");
        header.createCell(columnIndex++).setCellValue("work_ready");
        header.createCell(columnIndex++).setCellValue("work_complete");
        header.createCell(columnIndex++).setCellValue("enterable");
        header.createCell(columnIndex++).setCellValue("entering");
        header.createCell(columnIndex++).setCellValue("exitable");
        header.createCell(columnIndex++).setCellValue("exiting");
        header.createCell(columnIndex++).setCellValue("int1");
        header.createCell(columnIndex++).setCellValue("int2");
        header.createCell(columnIndex++).setCellValue("mes_control");
        header.createCell(columnIndex++).setCellValue("plc_start");
        header.createCell(columnIndex++).setCellValue("plc_ask_stop");
        header.createCell(columnIndex++).setCellValue("create_datetime");
        header.createCell(columnIndex++).setCellValue("update_datetime");
        header.createCell(columnIndex++).setCellValue("version");
        header.createCell(columnIndex++).setCellValue("boolean2");
        header.createCell(columnIndex++).setCellValue("boolean1");
        header.createCell(columnIndex++).setCellValue("id");

		
		int rowNum=1;
		List<PlcStatus> plcStatuss = (List<PlcStatus>)model.get("plcStatusList");
		for(PlcStatus plcStatus:plcStatuss){
			Row row = sheet.createRow(rowNum++);
			columnIndex=0;
			row.createCell(0).setCellValue(plcStatus.getCode());
			        row.createCell(columnIndex++).setCellValue(plcStatus.getMacAddr( ));
        row.createCell(columnIndex++).setCellValue(plcStatus.getPlatformCode( ));
        row.createCell(columnIndex++).setCellValue(plcStatus.getTargetAddr( ));
        row.createCell(columnIndex++).setCellValue(plcStatus.getFullIndication( ));
        row.createCell(columnIndex++).setCellValue(plcStatus.getWorkReady( ));
        row.createCell(columnIndex++).setCellValue(plcStatus.getWorkComplete( ));
        row.createCell(columnIndex++).setCellValue(plcStatus.getEnterable( ));
        row.createCell(columnIndex++).setCellValue(plcStatus.getEntering( ));
        row.createCell(columnIndex++).setCellValue(plcStatus.getExitable( ));
        row.createCell(columnIndex++).setCellValue(plcStatus.getExiting( ));
        row.createCell(columnIndex++).setCellValue(plcStatus.getInt1( ));
        row.createCell(columnIndex++).setCellValue(plcStatus.getInt2( ));
        row.createCell(columnIndex++).setCellValue(plcStatus.getMesControl( ));
        row.createCell(columnIndex++).setCellValue(plcStatus.getPlcStart( ));
        row.createCell(columnIndex++).setCellValue(plcStatus.getPlcAskStop( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(plcStatus.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(plcStatus.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(plcStatus.getVersion( ));
        row.createCell(columnIndex++).setCellValue(plcStatus.getBoolean2( ));
        row.createCell(columnIndex++).setCellValue(plcStatus.getBoolean1( ));
        row.createCell(columnIndex++).setCellValue(plcStatus.getId( ));

			}
	}

}
