package com.proiot.security.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;


import com.proiot.security.domain.Organization;
import com.proiot.security.domain.Role;

public class RoleListExcelView   extends AbstractXlsxView {

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=roleList.xls");
		Sheet  sheet= workbook.createSheet("Role List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		header.createCell(1).setCellValue("English Name");
		header.createCell(2).setCellValue("Chinese Name");
		
		int rowNum=1;
		List<Role> roles = (List<Role>)model.get("roleList");
		for(Role role:roles){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(role.getRoleCode());
			row.createCell(1).setCellValue(role.getRoleNameEn());
			row.createCell(2).setCellValue(role.getRoleNameCn());
			}
		
	}

}
