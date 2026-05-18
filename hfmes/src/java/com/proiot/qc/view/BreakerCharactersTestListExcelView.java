package com.proiot.qc.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.qc.domain.BreakerCharactersTest;

public class BreakerCharactersTestListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=breakerCharactersTestList.xls");
		Sheet  sheet= workbook.createSheet("BreakerCharactersTest List");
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
        header.createCell(9).setCellValue("start_time");
        header.createCell(10).setCellValue("end_time");
        header.createCell(11).setCellValue("result");
        header.createCell(12).setCellValue("product_time");
        header.createCell(13).setCellValue("breaker_type_code");
        header.createCell(14).setCellValue("line_name");
        header.createCell(15).setCellValue("operator_name");
        header.createCell(16).setCellValue("num_vacuumroom_a");
        header.createCell(17).setCellValue("num_vacuumroom_b");
        header.createCell(18).setCellValue("num_vacuumroom_c");
        header.createCell(19).setCellValue("action_current");
        header.createCell(20).setCellValue("action_time_a");
        header.createCell(21).setCellValue("action_time_b");
        header.createCell(22).setCellValue("action_time_c");
        header.createCell(23).setCellValue("speed_a");
        header.createCell(24).setCellValue("speed_b");
        header.createCell(25).setCellValue("speed_c");
        header.createCell(26).setCellValue("distance_a");
        header.createCell(27).setCellValue("distance_b");
        header.createCell(28).setCellValue("distance_c");
        header.createCell(29).setCellValue("super_distance_a");
        header.createCell(30).setCellValue("super_distance_b");
        header.createCell(31).setCellValue("super_distance_c");
        header.createCell(32).setCellValue("clearance_a");
        header.createCell(33).setCellValue("clearance_b");
        header.createCell(34).setCellValue("clearance_c");
        header.createCell(35).setCellValue("overshoot_a");
        header.createCell(36).setCellValue("overshoot_b");
        header.createCell(37).setCellValue("overshoot_c");
        header.createCell(38).setCellValue("ricochet_a");
        header.createCell(39).setCellValue("ricochet_b");
        header.createCell(40).setCellValue("ricochet_c");
        header.createCell(41).setCellValue("bound_a");
        header.createCell(42).setCellValue("bound_b");
        header.createCell(43).setCellValue("bound_c");
        header.createCell(44).setCellValue("corresponding_period");
        header.createCell(45).setCellValue("action_current1");
        header.createCell(46).setCellValue("action_time_a1");
        header.createCell(47).setCellValue("action_time_b1");
        header.createCell(48).setCellValue("action_time_c1");
        header.createCell(49).setCellValue("speed_a1");
        header.createCell(50).setCellValue("speed_b1");
        header.createCell(51).setCellValue("speed_c1");
        header.createCell(52).setCellValue("distance_a1");
        header.createCell(53).setCellValue("distance_b1");
        header.createCell(54).setCellValue("distance_c1");
        header.createCell(55).setCellValue("super_distance_a1");
        header.createCell(56).setCellValue("super_distance_b1");
        header.createCell(57).setCellValue("super_distance_c1");
        header.createCell(58).setCellValue("clearance_a1");
        header.createCell(59).setCellValue("clearance_b1");
        header.createCell(60).setCellValue("clearance_c1");
        header.createCell(61).setCellValue("overshoot_a1");
        header.createCell(62).setCellValue("overshoot_b1");
        header.createCell(63).setCellValue("overshoot_c1");
        header.createCell(64).setCellValue("ricochet_a1");
        header.createCell(65).setCellValue("ricochet_b1");
        header.createCell(66).setCellValue("ricochet_c1");
        header.createCell(67).setCellValue("bound_a1");
        header.createCell(68).setCellValue("bound_b1");
        header.createCell(69).setCellValue("bound_c1");
        header.createCell(70).setCellValue("corresponding_period1");
        header.createCell(71).setCellValue("switchon_image");
        header.createCell(72).setCellValue("switchoff_image");
        header.createCell(73).setCellValue("combind_format");
        header.createCell(74).setCellValue("divide_format");

		
		int rowNum=1;
		List<BreakerCharactersTest> breakerCharactersTests = (List<BreakerCharactersTest>)model.get("breakerCharactersTestList");
		for(BreakerCharactersTest breakerCharactersTest:breakerCharactersTests){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(breakerCharactersTest.getCode());
			        row.createCell(1).setCellValue(breakerCharactersTest.getId( ));
        row.createCell(2).setCellValue(breakerCharactersTest.getNameCn( ));
        row.createCell(3).setCellValue(breakerCharactersTest.getNameEn( ));
        row.createCell(4).setCellValue(breakerCharactersTest.getCreateBy( ));
        row.createCell(5).setCellValue(breakerCharactersTest.getUpdateBy( ));
        row.createCell(6).setCellValue(StringTool.formateDate(breakerCharactersTest.getCreateDatetime( )));
        row.createCell(7).setCellValue(StringTool.formateDate(breakerCharactersTest.getUpdateDatetime( )));
        row.createCell(8).setCellValue(breakerCharactersTest.getVersion( ));
        row.createCell(9).setCellValue(StringTool.formateDate(breakerCharactersTest.getStartTime( )));
        row.createCell(10).setCellValue(StringTool.formateDate(breakerCharactersTest.getEndTime( )));
        row.createCell(11).setCellValue(breakerCharactersTest.getResult( ));
        row.createCell(12).setCellValue(StringTool.formateDate(breakerCharactersTest.getProductTime( )));
        row.createCell(13).setCellValue(breakerCharactersTest.getBreakerTypeCode( ));
        row.createCell(14).setCellValue(breakerCharactersTest.getLineName( ));
        row.createCell(15).setCellValue(breakerCharactersTest.getOperatorName( ));
        row.createCell(16).setCellValue(breakerCharactersTest.getNumVacuumroomA( ));
        row.createCell(17).setCellValue(breakerCharactersTest.getNumVacuumroomB( ));
        row.createCell(18).setCellValue(breakerCharactersTest.getNumVacuumroomC( ));
        row.createCell(19).setCellValue(breakerCharactersTest.getActionCurrent( ));
        row.createCell(20).setCellValue(breakerCharactersTest.getActionTimeA( ));
        row.createCell(21).setCellValue(breakerCharactersTest.getActionTimeB( ));
        row.createCell(22).setCellValue(breakerCharactersTest.getActionTimeC( ));
        row.createCell(23).setCellValue(breakerCharactersTest.getSpeedA( ));
        row.createCell(24).setCellValue(breakerCharactersTest.getSpeedB( ));
        row.createCell(25).setCellValue(breakerCharactersTest.getSpeedC( ));
        row.createCell(26).setCellValue(breakerCharactersTest.getDistanceA( ));
        row.createCell(27).setCellValue(breakerCharactersTest.getDistanceB( ));
        row.createCell(28).setCellValue(breakerCharactersTest.getDistanceC( ));
        row.createCell(29).setCellValue(breakerCharactersTest.getSuperDistanceA( ));
        row.createCell(30).setCellValue(breakerCharactersTest.getSuperDistanceB( ));
        row.createCell(31).setCellValue(breakerCharactersTest.getSuperDistanceC( ));
        row.createCell(32).setCellValue(breakerCharactersTest.getClearanceA( ));
        row.createCell(33).setCellValue(breakerCharactersTest.getClearanceB( ));
        row.createCell(34).setCellValue(breakerCharactersTest.getClearanceC( ));
        row.createCell(35).setCellValue(breakerCharactersTest.getOvershootA( ));
        row.createCell(36).setCellValue(breakerCharactersTest.getOvershootB( ));
        row.createCell(37).setCellValue(breakerCharactersTest.getOvershootC( ));
        row.createCell(38).setCellValue(breakerCharactersTest.getRicochetA( ));
        row.createCell(39).setCellValue(breakerCharactersTest.getRicochetB( ));
        row.createCell(40).setCellValue(breakerCharactersTest.getRicochetC( ));
        row.createCell(41).setCellValue(breakerCharactersTest.getBoundA( ));
        row.createCell(42).setCellValue(breakerCharactersTest.getBoundB( ));
        row.createCell(43).setCellValue(breakerCharactersTest.getBoundC( ));
        row.createCell(44).setCellValue(breakerCharactersTest.getCorrespondingPeriod( ));
        row.createCell(45).setCellValue(breakerCharactersTest.getActionCurrent1( ));
        row.createCell(46).setCellValue(breakerCharactersTest.getActionTimeA1( ));
        row.createCell(47).setCellValue(breakerCharactersTest.getActionTimeB1( ));
        row.createCell(48).setCellValue(breakerCharactersTest.getActionTimeC1( ));
        row.createCell(49).setCellValue(breakerCharactersTest.getSpeedA1( ));
        row.createCell(50).setCellValue(breakerCharactersTest.getSpeedB1( ));
        row.createCell(51).setCellValue(breakerCharactersTest.getSpeedC1( ));
        row.createCell(52).setCellValue(breakerCharactersTest.getDistanceA1( ));
        row.createCell(53).setCellValue(breakerCharactersTest.getDistanceB1( ));
        row.createCell(54).setCellValue(breakerCharactersTest.getDistanceC1( ));
        row.createCell(55).setCellValue(breakerCharactersTest.getSuperDistanceA1( ));
        row.createCell(56).setCellValue(breakerCharactersTest.getSuperDistanceB1( ));
        row.createCell(57).setCellValue(breakerCharactersTest.getSuperDistanceC1( ));
        row.createCell(58).setCellValue(breakerCharactersTest.getClearanceA1( ));
        row.createCell(59).setCellValue(breakerCharactersTest.getClearanceB1( ));
        row.createCell(60).setCellValue(breakerCharactersTest.getClearanceC1( ));
        row.createCell(61).setCellValue(breakerCharactersTest.getOvershootA1( ));
        row.createCell(62).setCellValue(breakerCharactersTest.getOvershootB1( ));
        row.createCell(63).setCellValue(breakerCharactersTest.getOvershootC1( ));
        row.createCell(64).setCellValue(breakerCharactersTest.getRicochetA1( ));
        row.createCell(65).setCellValue(breakerCharactersTest.getRicochetB1( ));
        row.createCell(66).setCellValue(breakerCharactersTest.getRicochetC1( ));
        row.createCell(67).setCellValue(breakerCharactersTest.getBoundA1( ));
        row.createCell(68).setCellValue(breakerCharactersTest.getBoundB1( ));
        row.createCell(69).setCellValue(breakerCharactersTest.getBoundC1( ));
        row.createCell(70).setCellValue(breakerCharactersTest.getCorrespondingPeriod1( ));
        row.createCell(71).setCellValue("");
        row.createCell(72).setCellValue("");
        row.createCell(73).setCellValue(breakerCharactersTest.getCombindFormat( ));
        row.createCell(74).setCellValue(breakerCharactersTest.getDivideFormat( ));

			}
	}

}
