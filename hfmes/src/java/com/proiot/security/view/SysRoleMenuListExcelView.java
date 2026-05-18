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

import com.proiot.security.domain.SysRoleMenu;

public class SysRoleMenuListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=sysRoleMenuList.xls");
		Sheet  sheet= workbook.createSheet("SysRoleMenu List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(1).setCellValue("role_code");
        header.createCell(2).setCellValue("menu_code");
        header.createCell(3).setCellValue("menu_namecn");
        header.createCell(4).setCellValue("menu_nameen");
        header.createCell(5).setCellValue("create_datetime");
        header.createCell(6).setCellValue("update_datetime");
        header.createCell(7).setCellValue("version");
        header.createCell(8).setCellValue("create_by");
        header.createCell(9).setCellValue("update_by");

		
		int rowNum=1;
		List<SysRoleMenu> sysRoleMenus = (List<SysRoleMenu>)model.get("sysRoleMenuList");
		for(SysRoleMenu sysRoleMenu:sysRoleMenus){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue("");
			        row.createCell(1).setCellValue(sysRoleMenu.getRoleCode( ));
        row.createCell(2).setCellValue(sysRoleMenu.getMenuCode( ));
        row.createCell(3).setCellValue(sysRoleMenu.getMenuNamecn( ));
        row.createCell(4).setCellValue(sysRoleMenu.getMenuNameen( ));
        row.createCell(5).setCellValue(StringTool.formateDate(sysRoleMenu.getCreateDatetime( )));
        row.createCell(6).setCellValue(StringTool.formateDate(sysRoleMenu.getUpdateDatetime( )));
        row.createCell(7).setCellValue(sysRoleMenu.getVersion( ));
        row.createCell(8).setCellValue(sysRoleMenu.getCreateBy( ));
        row.createCell(9).setCellValue(sysRoleMenu.getUpdateBy( ));

			}
	}

}
