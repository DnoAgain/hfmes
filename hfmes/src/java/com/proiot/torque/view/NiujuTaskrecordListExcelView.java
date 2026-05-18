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

import com.proiot.torque.domain.NiujuTaskrecord;

public class NiujuTaskrecordListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=niujuTaskrecordList.xls");
		Sheet sheet= workbook.createSheet("NiujuTaskrecord List");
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
        header.createCell(columnIndex++).setCellValue("wbs");
        header.createCell(columnIndex++).setCellValue("seqcode");
        header.createCell(columnIndex++).setCellValue("niujutask");

		
		int rowNum=1;
		List<NiujuTaskrecord> niujuTaskrecords = (List<NiujuTaskrecord>)model.get("niujuTaskrecordList");
		for(NiujuTaskrecord niujuTaskrecord:niujuTaskrecords){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(niujuTaskrecord.getCode());
			        row.createCell(columnIndex++).setCellValue(niujuTaskrecord.getId( ));
        row.createCell(columnIndex++).setCellValue(niujuTaskrecord.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(niujuTaskrecord.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(niujuTaskrecord.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(niujuTaskrecord.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(niujuTaskrecord.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(niujuTaskrecord.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(niujuTaskrecord.getVersion( ));
        row.createCell(columnIndex++).setCellValue(niujuTaskrecord.getWbs( ));
        row.createCell(columnIndex++).setCellValue(niujuTaskrecord.getSeqcode( ));
        row.createCell(columnIndex++).setCellValue(niujuTaskrecord.getNiujutask( ));

			}
	}

}
