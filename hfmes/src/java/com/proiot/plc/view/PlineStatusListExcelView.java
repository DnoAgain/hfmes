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

import com.proiot.plc.domain.PlineStatus;

public class PlineStatusListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=plineStatusList.xls");
		Sheet sheet= workbook.createSheet("PlineStatus List");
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
        header.createCell(columnIndex++).setCellValue("agv1_currentpos");
        header.createCell(columnIndex++).setCellValue("agv1_target");
        header.createCell(columnIndex++).setCellValue("agv1_tasknum");
        header.createCell(columnIndex++).setCellValue("agv1_from");
        header.createCell(columnIndex++).setCellValue("agv1_to");
        header.createCell(columnIndex++).setCellValue("agv1_platform");
        header.createCell(columnIndex++).setCellValue("agv2_currentpos");
        header.createCell(columnIndex++).setCellValue("agv2_target");
        header.createCell(columnIndex++).setCellValue("agv2_tasknum");
        header.createCell(columnIndex++).setCellValue("agv2_from");
        header.createCell(columnIndex++).setCellValue("agv2_to");
        header.createCell(columnIndex++).setCellValue("agv2_platform");
        header.createCell(columnIndex++).setCellValue("platform_long_num");
        header.createCell(columnIndex++).setCellValue("platform_short_num");

		
		int rowNum=1;
		List<PlineStatus> plineStatuss = (List<PlineStatus>)model.get("plineStatusList");
		for(PlineStatus plineStatus:plineStatuss){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(plineStatus.getCode());
			        row.createCell(columnIndex++).setCellValue(plineStatus.getId( ));
        row.createCell(columnIndex++).setCellValue(plineStatus.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(plineStatus.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(plineStatus.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(plineStatus.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(plineStatus.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(plineStatus.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(plineStatus.getVersion( ));
        row.createCell(columnIndex++).setCellValue(plineStatus.getAgv1Currentpos( ));
        row.createCell(columnIndex++).setCellValue(plineStatus.getAgv1Target( ));
        row.createCell(columnIndex++).setCellValue(plineStatus.getAgv1Tasknum( ));
        row.createCell(columnIndex++).setCellValue(plineStatus.getAgv1From( ));
        row.createCell(columnIndex++).setCellValue(plineStatus.getAgv1To( ));
        row.createCell(columnIndex++).setCellValue(plineStatus.getAgv1Platform( ));
        row.createCell(columnIndex++).setCellValue(plineStatus.getAgv2Currentpos( ));
        row.createCell(columnIndex++).setCellValue(plineStatus.getAgv2Target( ));
        row.createCell(columnIndex++).setCellValue(plineStatus.getAgv2Tasknum( ));
        row.createCell(columnIndex++).setCellValue(plineStatus.getAgv2From( ));
        row.createCell(columnIndex++).setCellValue(plineStatus.getAgv2To( ));
        row.createCell(columnIndex++).setCellValue(plineStatus.getAgv2Platform( ));
        row.createCell(columnIndex++).setCellValue(plineStatus.getPlatformLongNum( ));
        row.createCell(columnIndex++).setCellValue(plineStatus.getPlatformShortNum( ));

			}
	}

}
