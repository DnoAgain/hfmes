package com.proiot.torque.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.torque.domain.NiujuCompleterecord;

public class NiujuCompleterecordListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=niujuCompleterecordList.xls");
		Sheet sheet= workbook.createSheet("NiujuCompleterecord List");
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
        header.createCell(columnIndex++).setCellValue("sn");
        header.createCell(columnIndex++).setCellValue("seqcode");
        header.createCell(columnIndex++).setCellValue("niujutask");
        header.createCell(columnIndex++).setCellValue("task_complete");
        header.createCell(columnIndex++).setCellValue("task_user");

		
		int rowNum=1;
		List<NiujuCompleterecord> niujuCompleterecords = (List<NiujuCompleterecord>)model.get("niujuCompleterecordList");
		for(NiujuCompleterecord niujuCompleterecord:niujuCompleterecords){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(niujuCompleterecord.getCode());
			        row.createCell(columnIndex++).setCellValue(niujuCompleterecord.getId( ));
        row.createCell(columnIndex++).setCellValue(niujuCompleterecord.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(niujuCompleterecord.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(niujuCompleterecord.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(niujuCompleterecord.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(niujuCompleterecord.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(niujuCompleterecord.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(niujuCompleterecord.getVersion( ));
        row.createCell(columnIndex++).setCellValue(niujuCompleterecord.getSn( ));
        row.createCell(columnIndex++).setCellValue(niujuCompleterecord.getSeqcode( ));
        row.createCell(columnIndex++).setCellValue(niujuCompleterecord.getNiujutask( ));
        row.createCell(columnIndex++).setCellValue(niujuCompleterecord.getTaskComplete( ));
        row.createCell(columnIndex++).setCellValue(niujuCompleterecord.getTaskUser( ));

			}
	}

}
