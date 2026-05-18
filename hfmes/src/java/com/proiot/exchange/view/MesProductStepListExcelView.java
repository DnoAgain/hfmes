package com.proiot.exchange.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;
import com.proiot.utils.others.StringTool;

import com.proiot.exchange.domain.MesProductStep;

public class MesProductStepListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=mesProductStepList.xls");
		Sheet sheet= workbook.createSheet("MesProductStep List");
	    Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(1).setCellValue("id");
        header.createCell(2).setCellValue("work_station");
        header.createCell(3).setCellValue("enter_datetime");
        header.createCell(4).setCellValue("exit_datetime");
        header.createCell(5).setCellValue("create_by");
        header.createCell(6).setCellValue("update_by");
        header.createCell(7).setCellValue("create_datetime");
        header.createCell(8).setCellValue("update_datetime");
        header.createCell(9).setCellValue("version");
        header.createCell(10).setCellValue("upload_status");

		
		int rowNum=1;
		List<MesProductStep> mesProductSteps = (List<MesProductStep>)model.get("mesProductStepList");
		for(MesProductStep mesProductStep:mesProductSteps){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(mesProductStep.getCode());
			        row.createCell(1).setCellValue(mesProductStep.getId( ));
        row.createCell(2).setCellValue(mesProductStep.getWorkStation( ));
        row.createCell(3).setCellValue(StringTool.formateDate(mesProductStep.getEnterDatetime( )));
        row.createCell(4).setCellValue(StringTool.formateDate(mesProductStep.getExitDatetime( )));
        row.createCell(5).setCellValue(mesProductStep.getCreateBy( ));
        row.createCell(6).setCellValue(mesProductStep.getUpdateBy( ));
        row.createCell(7).setCellValue(StringTool.formateDate(mesProductStep.getCreateDatetime( )));
        row.createCell(8).setCellValue(StringTool.formateDate(mesProductStep.getUpdateDatetime( )));
        row.createCell(9).setCellValue(mesProductStep.getVersion( ));
        row.createCell(10).setCellValue(mesProductStep.getUploadStatus( ));

			}
	}

}
