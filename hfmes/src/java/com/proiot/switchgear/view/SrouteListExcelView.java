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

import com.proiot.switchgear.domain.Sroute;

public class SrouteListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=srouteList.xls");
		Sheet  sheet= workbook.createSheet("Sroute List");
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
        header.createCell(columnIndex++).setCellValue("is_active");
        header.createCell(columnIndex++).setCellValue("productline_code");
        header.createCell(columnIndex++).setCellValue("factory_code");
        header.createCell(columnIndex++).setCellValue("wkip_1");
        header.createCell(columnIndex++).setCellValue("wkip_2");
        header.createCell(columnIndex++).setCellValue("wkip_3");
        header.createCell(columnIndex++).setCellValue("wkip_4");
        header.createCell(columnIndex++).setCellValue("wkip_5");
        header.createCell(columnIndex++).setCellValue("wkip_6");
        header.createCell(columnIndex++).setCellValue("wkip_7");
        header.createCell(columnIndex++).setCellValue("wkip_8");
        header.createCell(columnIndex++).setCellValue("wkip_9");
        header.createCell(columnIndex++).setCellValue("wkip_10");
        header.createCell(columnIndex++).setCellValue("wkip_11");
        header.createCell(columnIndex++).setCellValue("wkip_12");
        header.createCell(columnIndex++).setCellValue("wkip_13");
        header.createCell(columnIndex++).setCellValue("wkip_14");
        header.createCell(columnIndex++).setCellValue("wkip_15");
        header.createCell(columnIndex++).setCellValue("wkip_16");
        header.createCell(columnIndex++).setCellValue("wkip_17");
        header.createCell(columnIndex++).setCellValue("wkip_18");
        header.createCell(columnIndex++).setCellValue("wkip_19");
        header.createCell(columnIndex++).setCellValue("wkip_20");
        header.createCell(columnIndex++).setCellValue("wkip_21");
        header.createCell(columnIndex++).setCellValue("wkip_22");
        header.createCell(columnIndex++).setCellValue("wkip_23");
        header.createCell(columnIndex++).setCellValue("wkip_24");
        header.createCell(columnIndex++).setCellValue("wkip_25");
        header.createCell(columnIndex++).setCellValue("wkip_26");
        header.createCell(columnIndex++).setCellValue("wkip_27");
        header.createCell(columnIndex++).setCellValue("wkip_28");
        header.createCell(columnIndex++).setCellValue("wkip_29");
        header.createCell(columnIndex++).setCellValue("wkip_30");
        header.createCell(columnIndex++).setCellValue("wkip_31");
        header.createCell(columnIndex++).setCellValue("wkip_32");
        header.createCell(columnIndex++).setCellValue("wkip_33");
        header.createCell(columnIndex++).setCellValue("wkip_34");
        header.createCell(columnIndex++).setCellValue("wkip_35");
        header.createCell(columnIndex++).setCellValue("wkip_36");
        header.createCell(columnIndex++).setCellValue("wkip_37");
        header.createCell(columnIndex++).setCellValue("wkip_38");
        header.createCell(columnIndex++).setCellValue("wkip_39");
        header.createCell(columnIndex++).setCellValue("wkip_40");
        header.createCell(columnIndex++).setCellValue("wkip_41");
        header.createCell(columnIndex++).setCellValue("wkip_42");
        header.createCell(columnIndex++).setCellValue("wkip_43");
        header.createCell(columnIndex++).setCellValue("wkip_44");
        header.createCell(columnIndex++).setCellValue("wkip_45");
        header.createCell(columnIndex++).setCellValue("wkip_46");
        header.createCell(columnIndex++).setCellValue("wkip_47");
        header.createCell(columnIndex++).setCellValue("wkip_48");
        header.createCell(columnIndex++).setCellValue("wkip_49");
        header.createCell(columnIndex++).setCellValue("wkip_50");
        header.createCell(columnIndex++).setCellValue("route_num");
        header.createCell(columnIndex++).setCellValue("serial_type");

		
		int rowNum=1;
		List<Sroute> sroutes = (List<Sroute>)model.get("srouteList");
		for(Sroute sroute:sroutes){
			Row row = sheet.createRow(rowNum++);
			columnIndex=0;
			row.createCell(0).setCellValue(sroute.getCode());
			        row.createCell(columnIndex++).setCellValue(sroute.getId( ));
        row.createCell(columnIndex++).setCellValue(sroute.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(sroute.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(sroute.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(sroute.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(sroute.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(sroute.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(sroute.getVersion( ));
        row.createCell(columnIndex++).setCellValue(sroute.getIsActive( ));
        row.createCell(columnIndex++).setCellValue(sroute.getProductlineCode( ));
        row.createCell(columnIndex++).setCellValue(sroute.getFactoryCode( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip1( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip2( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip3( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip4( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip5( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip6( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip7( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip8( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip9( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip10( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip11( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip12( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip13( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip14( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip15( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip16( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip17( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip18( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip19( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip20( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip21( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip22( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip23( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip24( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip25( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip26( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip27( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip28( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip29( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip30( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip31( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip32( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip33( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip34( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip35( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip36( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip37( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip38( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip39( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip40( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip41( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip42( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip43( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip44( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip45( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip46( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip47( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip48( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip49( ));
        row.createCell(columnIndex++).setCellValue(sroute.getWkip50( ));
        row.createCell(columnIndex++).setCellValue(sroute.getRouteNum( ));
        row.createCell(columnIndex++).setCellValue(sroute.getSerialType( ));

			}
	}

}
