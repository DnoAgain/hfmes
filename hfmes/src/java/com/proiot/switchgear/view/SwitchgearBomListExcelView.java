package com.proiot.switchgear.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.switchgear.domain.SwitchgearBom;

public class SwitchgearBomListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=switchgearBomList.xls");
		Sheet  sheet= workbook.createSheet("SwitchgearBom List");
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
        header.createCell(columnIndex++).setCellValue("cabinet_serial");
        header.createCell(columnIndex++).setCellValue("cabinet_id");
        header.createCell(columnIndex++).setCellValue("wbs");
        header.createCell(columnIndex++).setCellValue("root_material_no");
        header.createCell(columnIndex++).setCellValue("root_material_name");
        header.createCell(columnIndex++).setCellValue("count");
        header.createCell(columnIndex++).setCellValue("root_schematic_no");
        header.createCell(columnIndex++).setCellValue("material_coding");
        header.createCell(columnIndex++).setCellValue("material_name");
        header.createCell(columnIndex++).setCellValue("consum_quato");
        header.createCell(columnIndex++).setCellValue("drawer_cab_no");
        header.createCell(columnIndex++).setCellValue("material_model");
        header.createCell(columnIndex++).setCellValue("blueprint");
        header.createCell(columnIndex++).setCellValue("remarks");
        header.createCell(columnIndex++).setCellValue("plan_cabinet_id");
        header.createCell(columnIndex++).setCellValue("material_unit");
        header.createCell(columnIndex++).setCellValue("inshort");
        header.createCell(columnIndex++).setCellValue("seq_index");
        header.createCell(columnIndex++).setCellValue("bom_level");

		
		int rowNum=1;
		List<SwitchgearBom> switchgearBoms = (List<SwitchgearBom>)model.get("switchgearBomList");
		for(SwitchgearBom switchgearBom:switchgearBoms){
			Row row = sheet.createRow(rowNum++);
			columnIndex=0;
			row.createCell(0).setCellValue(switchgearBom.getCode());
			        row.createCell(columnIndex++).setCellValue(switchgearBom.getId( ));
        row.createCell(columnIndex++).setCellValue(switchgearBom.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(switchgearBom.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(switchgearBom.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(switchgearBom.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(switchgearBom.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(switchgearBom.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(switchgearBom.getVersion( ));
        row.createCell(columnIndex++).setCellValue(switchgearBom.getCabinetSerial( ));
        row.createCell(columnIndex++).setCellValue(switchgearBom.getCabinetId( ));
        row.createCell(columnIndex++).setCellValue(switchgearBom.getWbs( ));
        row.createCell(columnIndex++).setCellValue(switchgearBom.getRootMaterialNo( ));
        row.createCell(columnIndex++).setCellValue(switchgearBom.getRootMaterialName( ));
        row.createCell(columnIndex++).setCellValue(switchgearBom.getCount( ));
        row.createCell(columnIndex++).setCellValue(switchgearBom.getRootSchematicNo( ));
        row.createCell(columnIndex++).setCellValue(switchgearBom.getMaterialCoding( ));
        row.createCell(columnIndex++).setCellValue(switchgearBom.getMaterialName( ));
        row.createCell(columnIndex++).setCellValue(switchgearBom.getConsumQuato( ));
        row.createCell(columnIndex++).setCellValue(switchgearBom.getDrawerCabNo( ));
        row.createCell(columnIndex++).setCellValue(switchgearBom.getMaterialModel( ));
        row.createCell(columnIndex++).setCellValue(switchgearBom.getBlueprint( ));
        row.createCell(columnIndex++).setCellValue(switchgearBom.getRemarks( ));
        row.createCell(columnIndex++).setCellValue(switchgearBom.getProductId( ));
        row.createCell(columnIndex++).setCellValue(switchgearBom.getMaterialUnit( ));
        row.createCell(columnIndex++).setCellValue(switchgearBom.getInshort( ));
        row.createCell(columnIndex++).setCellValue(switchgearBom.getSeqIndex( ));
        row.createCell(columnIndex++).setCellValue(switchgearBom.getBomLevel( ));

			}
	}

}
