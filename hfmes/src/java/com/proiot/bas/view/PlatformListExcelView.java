package com.proiot.bas.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.bas.domain.Platform;

public class PlatformListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=platformList.xls");
		Sheet  sheet= workbook.createSheet("Platform List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(1).setCellValue("id");
        header.createCell(2).setCellValue("name_cn");
        header.createCell(3).setCellValue("name_en");
        header.createCell(4).setCellValue("create_by");
        header.createCell(5).setCellValue("update_by");
        header.createCell(6).setCellValue("create_datetime");
        header.createCell(7).setCellValue("update_datetime");
        header.createCell(8).setCellValue("version");
        header.createCell(9).setCellValue("is_active");
        header.createCell(10).setCellValue("productline_code");
        header.createCell(11).setCellValue("factory_code");
        header.createCell(12).setCellValue("platform_length");
        header.createCell(13).setCellValue("platform_type");
        header.createCell(14).setCellValue("platform_width");
        header.createCell(15).setCellValue("serial_num");

		
		int rowNum=1;
		List<Platform> platforms = (List<Platform>)model.get("platformList");
		for(Platform platform:platforms){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(platform.getCode());
			        row.createCell(1).setCellValue(platform.getId( ));
        row.createCell(2).setCellValue(platform.getNameCn( ));
        row.createCell(3).setCellValue(platform.getNameEn( ));
        row.createCell(4).setCellValue(platform.getCreateBy( ));
        row.createCell(5).setCellValue(platform.getUpdateBy( ));
        row.createCell(6).setCellValue(StringTool.formateDate(platform.getCreateDatetime( )));
        row.createCell(7).setCellValue(StringTool.formateDate(platform.getUpdateDatetime( )));
        row.createCell(8).setCellValue(platform.getVersion( ));
        row.createCell(9).setCellValue(platform.getIsActive( ));
        row.createCell(10).setCellValue(platform.getProductlineCode( ));
        row.createCell(11).setCellValue(platform.getFactoryCode( ));
        row.createCell(12).setCellValue(platform.getPlatformLength( ));
        row.createCell(13).setCellValue(platform.getPlatformType( ));
        row.createCell(14).setCellValue(platform.getPlatformWidth( ));
        row.createCell(15).setCellValue(platform.getSerialNum( ));

			}
	}

}
