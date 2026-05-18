package com.proiot.qa.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.qa.domain.YidunMap;

public class YidunMapListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=yidunMapList.xls");
		Sheet sheet= workbook.createSheet("YidunMap List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		int columnIndex=0;
		        header.createCell(columnIndex++).setCellValue("id");
        header.createCell(columnIndex++).setCellValue("name_cn");
        header.createCell(columnIndex++).setCellValue("name_en");
        header.createCell(columnIndex++).setCellValue("create_by");
        header.createCell(columnIndex++).setCellValue("update_by");
        header.createCell(columnIndex++).setCellValue("create_datetime");
        header.createCell(columnIndex++).setCellValue("update_datetime");
        header.createCell(columnIndex++).setCellValue("version");
        header.createCell(columnIndex++).setCellValue("part_name");
        header.createCell(columnIndex++).setCellValue("neizhui");
        header.createCell(columnIndex++).setCellValue("vtgeli");
        header.createCell(columnIndex++).setCellValue("naiya_vtds");
        header.createCell(columnIndex++).setCellValue("jufang_vtds");

		
		int rowNum=1;
		List<YidunMap> yidunMaps = (List<YidunMap>)model.get("yidunMapList");
		for(YidunMap yidunMap:yidunMaps){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(yidunMap.getCode());
			        row.createCell(columnIndex++).setCellValue(yidunMap.getId( ));
        row.createCell(columnIndex++).setCellValue(yidunMap.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(yidunMap.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(yidunMap.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(yidunMap.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(yidunMap.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(yidunMap.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(yidunMap.getVersion( ));
        row.createCell(columnIndex++).setCellValue(yidunMap.getPartName( ));
        row.createCell(columnIndex++).setCellValue(yidunMap.getNeizhui( ));
        row.createCell(columnIndex++).setCellValue(yidunMap.getVtgeli( ));
       
			}
	}

}
