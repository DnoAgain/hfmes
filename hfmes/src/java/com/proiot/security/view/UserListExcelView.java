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
import com.proiot.security.domain.User;
public class UserListExcelView extends AbstractXlsxView{
	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=userList.xls");
		Sheet  sheet= workbook.createSheet("User List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		header.createCell(1).setCellValue("English Name");
		header.createCell(2).setCellValue("Chinese Name");
		header.createCell(3).setCellValue("Email");
		
		int rowNum=1;
		List<User> users = (List<User>)model.get("userList");
		for(User user:users){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(user.getUserCode());
			row.createCell(1).setCellValue(user.getUserNameEN());
			row.createCell(2).setCellValue(user.getUserNameCN());
			row.createCell(3).setCellValue(user.getEmail());
			}
	}
}
