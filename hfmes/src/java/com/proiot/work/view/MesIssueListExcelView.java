package com.proiot.work.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.work.domain.MesIssue;

public class MesIssueListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=mesIssueList.xls");
	    Sheet sheet= workbook.createSheet("MesIssue List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(1).setCellValue("id");
        header.createCell(2).setCellValue("name_cn");
        header.createCell(3).setCellValue("name_en");
        header.createCell(4).setCellValue("sn");
        header.createCell(5).setCellValue("wbs");
        header.createCell(6).setCellValue("issue_code");
        header.createCell(7).setCellValue("create_by");
        header.createCell(8).setCellValue("update_by");
        header.createCell(9).setCellValue("create_datetime");
        header.createCell(10).setCellValue("update_datetime");
        header.createCell(11).setCellValue("version");
        header.createCell(12).setCellValue("category");

		
		int rowNum=1;
		List<MesIssue> mesIssues = (List<MesIssue>)model.get("mesIssueList");
		for(MesIssue mesIssue:mesIssues){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(mesIssue.getCode());
			        row.createCell(1).setCellValue(mesIssue.getId( ));
        row.createCell(2).setCellValue(mesIssue.getNameCn( ));
        row.createCell(3).setCellValue(mesIssue.getNameEn( ));
        row.createCell(4).setCellValue(mesIssue.getSn( ));
        row.createCell(5).setCellValue(mesIssue.getWbs( ));
        row.createCell(6).setCellValue(mesIssue.getIssueCode( ));
        row.createCell(7).setCellValue(mesIssue.getCreateBy( ));
        row.createCell(8).setCellValue(mesIssue.getUpdateBy( ));
        row.createCell(9).setCellValue(StringTool.formateDate(mesIssue.getCreateDatetime( )));
        row.createCell(10).setCellValue(StringTool.formateDate(mesIssue.getUpdateDatetime( )));
        row.createCell(11).setCellValue(mesIssue.getVersion( ));
        row.createCell(12).setCellValue(mesIssue.getCategory( ));

			}
	}

}
