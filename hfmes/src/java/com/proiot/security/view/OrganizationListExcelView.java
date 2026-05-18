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

import com.proiot.security.domain.Organization;

public class OrganizationListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=organizationList.xls");
		Sheet  sheet= workbook.createSheet("Organization List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(1).setCellValue("id");
        header.createCell(2).setCellValue("super_code");
        header.createCell(3).setCellValue("create_datetime");
        header.createCell(4).setCellValue("update_datetime");
        header.createCell(5).setCellValue("version");
        header.createCell(6).setCellValue("contact");
        header.createCell(7).setCellValue("telephone");
        header.createCell(8).setCellValue("fax");
        header.createCell(9).setCellValue("address");
        header.createCell(10).setCellValue("name_cn");
        header.createCell(11).setCellValue("weixin_no");
        header.createCell(12).setCellValue("email");
        header.createCell(13).setCellValue("name_en");
        header.createCell(14).setCellValue("country_code");
        header.createCell(15).setCellValue("province_code");
        header.createCell(16).setCellValue("city_code");
        header.createCell(17).setCellValue("zone_code");
        header.createCell(18).setCellValue("stree_code");
        header.createCell(19).setCellValue("create_by");
        header.createCell(20).setCellValue("update_by");

		
		int rowNum=1;
		List<Organization> organizations = (List<Organization>)model.get("organizationList");
		for(Organization organization:organizations){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(organization.getCode());
			        row.createCell(1).setCellValue(organization.getId( ));
        row.createCell(2).setCellValue(organization.getSuperCode( ));
        row.createCell(3).setCellValue(StringTool.formateDate(organization.getCreateDatetime( )));
        row.createCell(4).setCellValue(StringTool.formateDate(organization.getUpdateDatetime( )));
        row.createCell(5).setCellValue(organization.getVersion( ));
        row.createCell(6).setCellValue(organization.getContact( ));
        row.createCell(7).setCellValue(organization.getTelephone( ));
        row.createCell(8).setCellValue(organization.getFax( ));
        row.createCell(9).setCellValue(organization.getAddress( ));
        row.createCell(10).setCellValue(organization.getNameCn( ));
        row.createCell(11).setCellValue(organization.getWeixinNo( ));
        row.createCell(12).setCellValue(organization.getEmail( ));
        row.createCell(13).setCellValue(organization.getNameEn( ));
        row.createCell(14).setCellValue(organization.getCountryCode( ));
        row.createCell(15).setCellValue(organization.getProvinceCode( ));
        row.createCell(16).setCellValue(organization.getCityCode( ));
        row.createCell(17).setCellValue(organization.getZoneCode( ));
        row.createCell(18).setCellValue(organization.getStreeCode( ));
        row.createCell(19).setCellValue(organization.getCreateBy( ));
        row.createCell(20).setCellValue(organization.getUpdateBy( ));

			}
	}

}
