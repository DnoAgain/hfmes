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

import com.proiot.qc.domain.QcDefectCode;

public class QcDefectCodeListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=qcDefectCodeList.xls");
		Sheet sheet= workbook.createSheet("QcDefectCode List");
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
        header.createCell(columnIndex++).setCellValue("group_code");
        header.createCell(columnIndex++).setCellValue("group_name");
        header.createCell(columnIndex++).setCellValue("defect_type");
        header.createCell(columnIndex++).setCellValue("deletemask");
        header.createCell(columnIndex++).setCellValue("enablemask");

		
		int rowNum=1;
		List<QcDefectCode> qcDefectCodes = (List<QcDefectCode>)model.get("qcDefectCodeList");
		for(QcDefectCode qcDefectCode:qcDefectCodes){
			Row row = sheet.createRow(rowNum++);
			columnIndex=0;
			row.createCell(0).setCellValue(qcDefectCode.getCode());
			        row.createCell(columnIndex++).setCellValue(qcDefectCode.getId( ));
        row.createCell(columnIndex++).setCellValue(qcDefectCode.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(qcDefectCode.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(qcDefectCode.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(qcDefectCode.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(qcDefectCode.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(qcDefectCode.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(qcDefectCode.getVersion( ));
        row.createCell(columnIndex++).setCellValue(qcDefectCode.getClassCode( ));
        row.createCell(columnIndex++).setCellValue(qcDefectCode.getClassName( ));
        row.createCell(columnIndex++).setCellValue(qcDefectCode.getDefectType( ));
        row.createCell(columnIndex++).setCellValue(qcDefectCode.getDeletemask( ));
        row.createCell(columnIndex++).setCellValue(qcDefectCode.getEnablemask( ));

			}
	}

}
