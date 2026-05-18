package com.proiot.process.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.process.domain.Vstation;

public class VstationListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=vstationList.xls");
		Sheet sheet= workbook.createSheet("Vstation List");
		int columnIndex=0;
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(columnIndex++).setCellValue("mac_addr");
        header.createCell(columnIndex++).setCellValue("platform_code");
        header.createCell(columnIndex++).setCellValue("target_addr");
        header.createCell(columnIndex++).setCellValue("full_indication");
        header.createCell(columnIndex++).setCellValue("work_ready");
        header.createCell(columnIndex++).setCellValue("work_complete");
        header.createCell(columnIndex++).setCellValue("enterable");
        header.createCell(columnIndex++).setCellValue("entering");
        header.createCell(columnIndex++).setCellValue("exitable");
        header.createCell(columnIndex++).setCellValue("exiting");
        header.createCell(columnIndex++).setCellValue("int1");
        header.createCell(columnIndex++).setCellValue("int2");
        header.createCell(columnIndex++).setCellValue("create_datetime");
        header.createCell(columnIndex++).setCellValue("update_datetime");
        header.createCell(columnIndex++).setCellValue("version");
        header.createCell(columnIndex++).setCellValue("boolean2");
        header.createCell(columnIndex++).setCellValue("boolean1");
        header.createCell(columnIndex++).setCellValue("id");
        header.createCell(columnIndex++).setCellValue("create_by");
        header.createCell(columnIndex++).setCellValue("update_by");
        header.createCell(columnIndex++).setCellValue("wk_namecn");
        header.createCell(columnIndex++).setCellValue("mes_code");
        header.createCell(columnIndex++).setCellValue("askdata");
        header.createCell(columnIndex++).setCellValue("askremove");
        header.createCell(columnIndex++).setCellValue("product_sn");
        header.createCell(columnIndex++).setCellValue("enter_time");
        header.createCell(columnIndex++).setCellValue("staff_code");
        header.createCell(columnIndex++).setCellValue("staff_name");
        header.createCell(columnIndex++).setCellValue("qc_status");
        header.createCell(columnIndex++).setCellValue("askhelp");
        header.createCell(columnIndex++).setCellValue("askleak");
        header.createCell(columnIndex++).setCellValue("name_cn");
        header.createCell(columnIndex++).setCellValue("name_en");

		
		int rowNum=1;
		List<Vstation> vstations = (List<Vstation>)model.get("vstationList");
		for(Vstation vstation:vstations){
			Row row = sheet.createRow(rowNum++);
			columnIndex=0;
			row.createCell(0).setCellValue(vstation.getCode());
			        row.createCell(columnIndex++).setCellValue(vstation.getMacAddr( ));
        row.createCell(columnIndex++).setCellValue(vstation.getPlatformCode( ));
        row.createCell(columnIndex++).setCellValue(vstation.getTargetAddr( ));
        row.createCell(columnIndex++).setCellValue(vstation.getFullIndication( ));
        row.createCell(columnIndex++).setCellValue(vstation.getWorkReady( ));
        row.createCell(columnIndex++).setCellValue(vstation.getWorkComplete( ));
        row.createCell(columnIndex++).setCellValue(vstation.getEnterable( ));
        row.createCell(columnIndex++).setCellValue(vstation.getEntering( ));
        row.createCell(columnIndex++).setCellValue(vstation.getExitable( ));
        row.createCell(columnIndex++).setCellValue(vstation.getExiting( ));
        row.createCell(columnIndex++).setCellValue(vstation.getInt1( ));
        row.createCell(columnIndex++).setCellValue(vstation.getInt2( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(vstation.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(vstation.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(vstation.getVersion( ));
        row.createCell(columnIndex++).setCellValue(vstation.getBoolean2( ));
        row.createCell(columnIndex++).setCellValue(vstation.getBoolean1( ));
        row.createCell(columnIndex++).setCellValue(vstation.getId( ));
        row.createCell(columnIndex++).setCellValue(vstation.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(vstation.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(vstation.getWkNamecn( ));
        row.createCell(columnIndex++).setCellValue(vstation.getMesCode( ));
        row.createCell(columnIndex++).setCellValue(vstation.getAskdata( ));
        row.createCell(columnIndex++).setCellValue(vstation.getAskremove( ));
        row.createCell(columnIndex++).setCellValue(vstation.getProductSn( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(vstation.getEnterTime( )));
        row.createCell(columnIndex++).setCellValue(vstation.getStaffCode( ));
        row.createCell(columnIndex++).setCellValue(vstation.getStaffName( ));
        row.createCell(columnIndex++).setCellValue(vstation.getQcStatus( ));
        row.createCell(columnIndex++).setCellValue(vstation.getAskhelp( ));
        row.createCell(columnIndex++).setCellValue(vstation.getAskleak( ));
        row.createCell(columnIndex++).setCellValue(vstation.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(vstation.getNameEn( ));

			}
	}

}
