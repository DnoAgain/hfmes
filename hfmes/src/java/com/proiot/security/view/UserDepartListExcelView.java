package com.proiot.security.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.security.domain.UserDepart;

public class UserDepartListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=userDepartList.xls");
		Sheet  sheet= workbook.createSheet("UserDepart List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(1).setCellValue("id");
        header.createCell(2).setCellValue("version");
        header.createCell(3).setCellValue("name_cn");
        header.createCell(4).setCellValue("name_en");
        header.createCell(5).setCellValue("create_datetime");
        header.createCell(6).setCellValue("update_datetime");
        header.createCell(7).setCellValue("depart_id");
        header.createCell(8).setCellValue("user_id");
        header.createCell(9).setCellValue("create_by");
        header.createCell(10).setCellValue("update_by");

		
		int rowNum=1;
		List<UserDepart> userDeparts = (List<UserDepart>)model.get("userDepartList");
		for(UserDepart userDepart:userDeparts){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue("");
			        row.createCell(1).setCellValue(userDepart.getId( ));
        row.createCell(2).setCellValue(userDepart.getVersion( ));
        row.createCell(3).setCellValue(userDepart.getNameCn( ));
        row.createCell(4).setCellValue(userDepart.getNameEn( ));
        row.createCell(5).setCellValue(StringTool.formateDate(userDepart.getCreateDatetime( )));
        row.createCell(6).setCellValue(StringTool.formateDate(userDepart.getUpdateDatetime( )));
        row.createCell(7).setCellValue("");
        row.createCell(8).setCellValue("");
        row.createCell(9).setCellValue(userDepart.getCreateBy( ));
        row.createCell(10).setCellValue(userDepart.getUpdateBy( ));

			}
	}

}
