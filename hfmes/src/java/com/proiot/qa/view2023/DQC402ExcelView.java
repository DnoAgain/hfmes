package com.proiot.qa.view2023;

import java.io.File;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.jsoup.helper.StringUtil;
import org.springframework.web.servlet.View;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import org.apache.commons.lang3.StringUtils;
import com.proiot.product.domain.ProductPlanBreaker;
import com.proiot.qa.domain.HeJianData;
import com.proiot.qa.domain.JixieCheck;
import com.proiot.qa.domain.NaiyaData;
import com.proiot.qa.domain.QaReportData;
import com.proiot.qa.domain.QaResultItem;
import com.proiot.qa.domain.SangongweiCheck;

public class DQC402ExcelView extends AbstractXlsxView implements View {
	// 重写
	@Override
	protected void buildExcelDocument(Map<String, Object> model, Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		QaReportData qcData = (QaReportData) model.get("qcData");
		String type = (String) model.get("type");
		String type2 = (String) model.get("type2");
		String combineType = (String) model.get("combineType");
		String orginalCombine = combineType;
		combineType = combineType.toUpperCase();
		combineType = combineType.replace("PT", "");
		combineType = combineType.replace("N", "");

		String outputFileName = "qc-" + qcData.getCode() + ".xlsx";
		
		response.setHeader("Content-Disposition", "attachment;filename=" + outputFileName);

		String fpath = (String) model.get("tempplatepath");

		File fi = new File(fpath);

		workbook = WorkbookFactory.create(fi);

		CellStyle centerstyle = workbook.createCellStyle();
		centerstyle.setAlignment(HorizontalAlignment.CENTER);
		centerstyle.setVerticalAlignment(VerticalAlignment.CENTER);

		Sheet detailSheet = workbook.getSheetAt(0);
		
		//获取确实的DQ*
		
		//detailSheet.getRow(1).getCell(1).setCellValue(qcData.getWbs());
		
		detailSheet.getRow(2).getCell(4).setCellValue(type);
		
		detailSheet.getRow(67).getCell(4).setCellValue(type2);

		//detailSheet.getRow(2).getCell(6).setCellValue(orginalCombine);

		detailSheet.getRow(3).getCell(4).setCellValue(qcData.getCustomerName());// 工程名称

		//detailSheet.getRow(3).getCell(7).setCellValue("工程编号Project Number：");// 这边是没数据写进去

		detailSheet.getRow(3).getCell(11).setCellValue(qcData.getWbs());// 工程编号

		detailSheet.getRow(4).getCell(4).setCellValue(qcData.getCode());

		detailSheet.getRow(4).getCell(11).setCellValue(qcData.getBreakersn().trim());// 断路器出场编号

		// 最后一页工程名称等书写
		detailSheet.getRow(77).getCell(4).setCellValue(qcData.getCustomerName());

		detailSheet.getRow(77).getCell(11).setCellValue(qcData.getWbs());

		detailSheet.getRow(78).getCell(11).setCellValue(qcData.getBreakersn().trim());
		setCheckResult(detailSheet, 6, "1.1", qcData, centerstyle);

		setCheckResult(detailSheet, 7, "2.1", qcData, centerstyle);
		//setCheckResult(detailSheet, 8, "6.1", qcData, centerstyle);
		//setCheckResult(detailSheet, 9, "7.1", qcData, centerstyle);
		//setCheckResult(detailSheet, 10, "8.1", qcData, centerstyle);
		setCheckResult(detailSheet, 12, "2.18", qcData, centerstyle);

		//setCheckResult(detailSheet, 13, "7.1", qcData, centerstyle);
		//setCheckResult(detailSheet, 14, "8.1", qcData, centerstyle);
		setCheckResult(detailSheet, 15, "3.1", qcData, centerstyle);
		setCheckResult(detailSheet, 16, "4.1", qcData, centerstyle);
		setCheckResult(detailSheet, 18, "4.5", qcData, centerstyle);
		setCheckResult(detailSheet, 19, "4.8", qcData, centerstyle);

		setCheckResult(detailSheet, 20, "4.20", qcData, centerstyle);
		setCheckResult(detailSheet, 22, "5.1", qcData, centerstyle);
		setCheckResult(detailSheet, 23, "6.1", qcData, centerstyle);
		fillSangongweiCheck(detailSheet, qcData.getSangongweiCheck());
		/*** new add clark 20220730 **/

		setCheckResult2(detailSheet, 29, "9.1", qcData, centerstyle);
		//setCheckResult2(detailSheet, 30, "17.1", qcData, centerstyle);
		setCheckResult2(detailSheet, 34, "11.1", qcData, centerstyle);
		setCheckResult(detailSheet, 24, "6.1", qcData, centerstyle);
		setCheckResult(detailSheet, 25, "8.1", qcData, centerstyle);
		setCheckResult(detailSheet, 27, "8.1", qcData, centerstyle);
		setCheckResult2(detailSheet, 36, "13.1", qcData, centerstyle);
		// 主回路测量电阻
		fillResistant(detailSheet, qcData.getJixieList(), qcData.getJixieCheck());// 主回路电阻测量


		//氦检
		fillHijian(detailSheet, qcData.getHejian());
		setCheckResult2(detailSheet, 35, "12.1", qcData, centerstyle);//氦捡
		fillCheckListTextValue(detailSheet, 36, 8, qcData.getChecklist(), "13.1");
		fillCheckListTextValue(detailSheet, 36, 11, qcData.getChecklist(), "13.2");
		//detailSheet.getRow(97).getCell(10).setCellValue("OK");

		fillNaiya(detailSheet, qcData.getNaiyadata());

		fillJixieUnitV(detailSheet, qcData.getCode(), combineType, qcData.getJixieList(), qcData.getJixieCheck());
		
		//真空检查（火狐编号）
				fillBreakerVacums(detailSheet, combineType, qcData.getBreakerList());
		
		/****** 写到文件 ****/
		// FileOutputStream out = new
		// FileOutputStream("/Users/raohanmin/Documents/quangxiang/taikai/test1.xls");
		/********* 写到网页，提供下载 ****/
		ServletOutputStream out = response.getOutputStream();
		workbook.write(out);

		out.close();
	}

	private void fillCheckListTextValue(Sheet detailSheet, int rowIndex, int colIndex,
			Hashtable<String, QaResultItem> checklist, String seqCode) {
		if (checklist.get(seqCode) == null)
			return;
		detailSheet.getRow(rowIndex).getCell(colIndex).setCellValue(checklist.get(seqCode).getTextvalue());

	}

	private void fillSangongweiCheck(Sheet detailSheet, SangongweiCheck sangongweiCheck) {
		if (sangongweiCheck == null)
			return;

//		detailSheet.getRow(68).getCell(10).setCellValue("OK");
//		detailSheet.getRow(68).getCell(11).setCellValue(sangongweiCheck.getChecker());
//		if(!StringUtil.isBlank(sangongweiCheck.getChecktime())){
//			detailSheet.getRow(68).getCell(12).setCellValue(sangongweiCheck.getChecktime());
//		}
//		detailSheet.getRow(68).getCell(13).setCellValue(sangongweiCheck.getApprover());
//
//		detailSheet.getRow(72).getCell(10).setCellValue("OK");
//		detailSheet.getRow(72).getCell(11).setCellValue(sangongweiCheck.getChecker());
//		if(!StringUtil.isBlank(sangongweiCheck.getChecktime())){
//			detailSheet.getRow(72).getCell(12).setCellValue(sangongweiCheck.getChecktime().toString().substring(0, 10));
//		}
//		detailSheet.getRow(72).getCell(13).setCellValue(sangongweiCheck.getApprover());

		detailSheet.getRow(32).getCell(8).setCellValue(sangongweiCheck.getResistanceA());
		detailSheet.getRow(32).getCell(9).setCellValue(sangongweiCheck.getResistanceB());
		detailSheet.getRow(32).getCell(10).setCellValue(sangongweiCheck.getResistanceC());

//		detailSheet.getRow(76).getCell(10).setCellValue("OK");
//		detailSheet.getRow(76).getCell(11).setCellValue(sangongweiCheck.getChecker());
//		if(!StringUtil.isBlank(sangongweiCheck.getChecktime())){
//			detailSheet.getRow(76).getCell(12).setCellValue(sangongweiCheck.getChecktime().toString().substring(0, 10));
//		}
//		detailSheet.getRow(76).getCell(13).setCellValue(sangongweiCheck.getApprover());

	}

	private void fillHonggan(Sheet detailSheet, QaReportData qcData, CellStyle centerstyle) {
		setCheckResultTextValue(detailSheet, 83, 5, "20.1", qcData, centerstyle);
		setCheckResultTextValue(detailSheet, 84, 7, "20.2", qcData, centerstyle);
		setCheckResultTextValue(detailSheet, 84, 10, "20.3", qcData, centerstyle);

		setCheckResult(detailSheet, 83, "20.1", qcData, centerstyle);

		setCheckResultTextValue(detailSheet, 90, 4, "22.6", qcData, centerstyle);
		setCheckResultTextValue(detailSheet, 90, 9, "22.7", qcData, centerstyle);

		setCheckResult(detailSheet, 90, "22.1", qcData, centerstyle);
		detailSheet.getRow(91).getCell(10).setCellValue("OK");
		detailSheet.getRow(92).getCell(10).setCellValue("OK");
	}

	private void fillNaiya(Sheet detailSheet, NaiyaData naiyaData) {
		if (naiyaData == null)
			return;
		System.out.println("excel naiya input=" + naiyaData.getJufangA() + "," + naiyaData.getJufangB());
		detailSheet.getRow(55).getCell(9).setCellValue(naiyaData.getJufangA());
		detailSheet.getRow(55).getCell(10).setCellValue(naiyaData.getJufangB());
		detailSheet.getRow(55).getCell(11).setCellValue(naiyaData.getJufangC());
		
//		detailSheet.getRow(58).getCell(7).setCellValue(naiyaData.getJufangA());
//		detailSheet.getRow(58).getCell(8).setCellValue(naiyaData.getJufangB());
//		detailSheet.getRow(58).getCell(9).setCellValue(naiyaData.getJufangC());
		//detailSheet.getRow(61).getCell(16).setCellValue("OK");
//		detailSheet.getRow(57).getCell(11).setCellValue(naiyaData.getChecker());
//		detailSheet.getRow(57).getCell(12).setCellValue(naiyaData.getChecktime().toString().substring(0, 10));
//		detailSheet.getRow(57).getCell(13).setCellValue(naiyaData.getApprover());
		
		detailSheet.getRow(39).getCell(11).setCellValue("OK/"+naiyaData.getNaiya1A());
		detailSheet.getRow(40).getCell(11).setCellValue("OK/"+naiyaData.getNaiya1A());
		detailSheet.getRow(41).getCell(11).setCellValue("OK/"+naiyaData.getNaiya1A());
		
		detailSheet.getRow(45).getCell(11).setCellValue("OK/"+naiyaData.getNaiya1A());
		detailSheet.getRow(46).getCell(11).setCellValue("OK/"+naiyaData.getNaiya1A());
		detailSheet.getRow(47).getCell(11).setCellValue("OK/"+naiyaData.getNaiya1A());
		
		detailSheet.getRow(51).getCell(11).setCellValue("OK/"+naiyaData.getNaiya1A());
		detailSheet.getRow(52).getCell(11).setCellValue("OK/"+naiyaData.getNaiya1A());
		detailSheet.getRow(53).getCell(11).setCellValue("OK/"+naiyaData.getNaiya1A());

		detailSheet.getRow(38).getCell(12).setCellValue("OK");
		detailSheet.getRow(38).getCell(13).setCellValue(naiyaData.getChecker());
		detailSheet.getRow(38).getCell(14).setCellValue(naiyaData.getChecktime());
//		detailSheet.getRow(38).getCell(14).setCellValue(naiyaData.getApprover());

	}

	private void setCheckResultTextValue(Sheet detailSheet, int rowIndex, int colIndex, String seqCode,
			QaReportData qcData, CellStyle centerstyle) {
		if (qcData.getChecklist().get(seqCode) == null) {
			System.out.println("check item " + seqCode + " is null");
			return;
		}
		// detailSheet.getRow(rowIndex).getCell(16).setCellStyle(cellStyle);
		if(!StringUtil.isBlank(qcData.getChecklist().get(seqCode).getTextvalue())){
			detailSheet.getRow(rowIndex).getCell(colIndex).setCellValue(qcData.getChecklist().get(seqCode).getTextvalue());
		}

	}

	private void fillHijian(Sheet detailSheet, HeJianData hejian) {
		if (hejian == null)
			return;
		System.err.println("密封试验-氦检" +hejian.getChecktime().toString());
		if(!StringUtil.isBlank(hejian.getRecordv())){
			detailSheet.getRow(35).getCell(10).setCellValue(hejian.getRecordv());
		}
		detailSheet.getRow(35).getCell(12).setCellValue("OK");
		if(!StringUtil.isBlank(hejian.getChecker())){
			detailSheet.getRow(35).getCell(13).setCellValue(hejian.getChecker());
		}
		if(!StringUtil.isBlank(hejian.getChecktime())){
			detailSheet.getRow(35).getCell(14).setCellValue(hejian.getChecktime().toString().substring(0, 10));
		}
		// detailSheet.getRow(35).getCell(14).setCellValue(hejian.getApprover());

	}

	/*
	 * 
	 * B20_015_01 2单元A相 触头开距
	 * 
	 * B20_012_01 2单元A 相 超行程
	 * 
	 * B21_006_01 2 单元A相分闸速度
	 * 
	 * B20_006_01 2 单元A相合闸速度
	 * 
	 * B21_003_01 2单元A相分闸时间 A-B-C** B20_003_01 2单元A相合闸时间
	 *** 
	 * A-B-C*** B21_021_01 2单元A相分闸反弹幅度
	 **** 
	 * A-B-C *** B20_024_01 2单元分闸反弹时间
	 *
	 ***** 三相*** B20_030_01 2单元合闸同期性 三相*** B21_030_01 2单元分闸同期性
	 * 
	 **/
	
	//问题：使用相同的的数据 只是改变不同行号而已
	private void fillJixieUnitV(Sheet detailSheet, String sn, String combineType, Hashtable<String, String> jixieList,
			JixieCheck jixieCheck) {
		/*** A --1 unit B--2 unit 3,4 ***/
		if (jixieList == null)
			return;
		String productCode = sn.substring(9, 11);
		int baseRow=0;
		int flag= 0;//代表不同ABC三组写入不同列
		// 进行不同分组
		if (productCode.equalsIgnoreCase("27")){
			baseRow = 84;
			flag = 27;
		}
		if (productCode.equalsIgnoreCase("28")){
			baseRow = 84;
			flag = 28;
		}
		if (productCode.equalsIgnoreCase("29")){
			baseRow = 84;
			flag = 29;
		}
		System.out.println("fillDQC  jixie V productcode=" + productCode + ",baseRow=" + baseRow);

		setJixieColumnsUnitV(detailSheet, "0", jixieList, jixieCheck, baseRow,flag);
//		detailSheet.getRow(baseRow).getCell(10).setCellValue("OK");
//		if (jixieCheck != null) {
//			detailSheet.getRow(baseRow).getCell(11).setCellValue(jixieCheck.getChecker());
//			if(!StringUtil.isBlank(jixieCheck.getChecktime())){
//				detailSheet.getRow(baseRow).getCell(12).setCellValue(jixieCheck.getChecktime().toString().substring(0, 10));
//			}
//			detailSheet.getRow(baseRow).getCell(13).setCellValue(jixieCheck.getApprover());
//		}

	}

	private void setJixieColumnsUnitV(Sheet detailSheet, String seqInGy, Hashtable<String, String> jixieList,
			JixieCheck jixieCheck, int baseRow,int flag) {
		int fromColumn = 11;
		
		/** A开距 **/
		fillJixieCellUnitV(baseRow + 1, detailSheet, fromColumn, seqInGy, jixieList, "20_015_01");
		fillJixieCellUnitV(baseRow + 1, detailSheet, fromColumn + 1, seqInGy, jixieList, "20_016_01");
		fillJixieCellUnitV(baseRow + 1, detailSheet, fromColumn + 2, seqInGy, jixieList, "20_017_01");
		/** A超行程 **/
		fillJixieCellUnitV(baseRow + 2, detailSheet, fromColumn, seqInGy, jixieList, "20_012_01");
		fillJixieCellUnitV(baseRow + 2, detailSheet, fromColumn + 1, seqInGy, jixieList, "20_013_01");
		fillJixieCellUnitV(baseRow + 2, detailSheet, fromColumn + 2, seqInGy, jixieList, "20_014_01");
		/** A合闸弹跳 **/
		fillJixieCellUnitV(baseRow + 3, detailSheet, fromColumn, seqInGy, jixieList, "20_024_01");
		fillJixieCellUnitV(baseRow + 3, detailSheet, fromColumn + 1, seqInGy, jixieList, "20_025_01");
		fillJixieCellUnitV(baseRow + 3, detailSheet, fromColumn + 2, seqInGy, jixieList, "20_026_01");
		/** 合闸时间 **/
		fillJixieCellUnitV(baseRow + 4, detailSheet, fromColumn, seqInGy, jixieList, "20_003_01");
		fillJixieCellUnitV(baseRow + 4, detailSheet, fromColumn + 1, seqInGy, jixieList, "20_004_01");
		fillJixieCellUnitV(baseRow + 4, detailSheet, fromColumn + 2, seqInGy, jixieList, "20_005_01");

		/*** 分闸时间 **/
		fillJixieCellUnitV(baseRow + 5, detailSheet, fromColumn, seqInGy, jixieList, "21_003_01");
		fillJixieCellUnitV(baseRow + 5, detailSheet, fromColumn + 1, seqInGy, jixieList, "21_004_01");
		fillJixieCellUnitV(baseRow + 5, detailSheet, fromColumn + 2, seqInGy, jixieList, "21_005_01");

		/** A合闸速度 **/
		fillJixieCellUnitV(baseRow + 6, detailSheet, fromColumn, seqInGy, jixieList, "20_006_01");
		fillJixieCellUnitV(baseRow + 6, detailSheet, fromColumn + 1, seqInGy, jixieList, "20_007_01");
		fillJixieCellUnitV(baseRow + 6, detailSheet, fromColumn + 2, seqInGy, jixieList, "20_007_01");
		/** A分闸速度 **/
		fillJixieCellUnitV(baseRow + 7, detailSheet, fromColumn, seqInGy, jixieList, "21_006_01");
		fillJixieCellUnitV(baseRow + 7, detailSheet, fromColumn + 1, seqInGy, jixieList, "21_007_01");
		fillJixieCellUnitV(baseRow + 7, detailSheet, fromColumn + 2, seqInGy, jixieList, "21_007_01");

		/** 分闸 反弹 **/
		fillJixieCellUnitV(baseRow + 8, detailSheet, fromColumn, seqInGy, jixieList, "21_021_01");
		fillJixieCellUnitV(baseRow + 8, detailSheet, fromColumn + 1, seqInGy, jixieList, "21_022_01");
		fillJixieCellUnitV(baseRow + 8, detailSheet, fromColumn + 2, seqInGy, jixieList, "21_023_01");

		/** 合闸同期 **/
		fillJixieCellUnitV(baseRow + 9, detailSheet, fromColumn, seqInGy, jixieList, "20_027_01");
		fillJixieCellUnitV(baseRow + 9, detailSheet, fromColumn + 1, seqInGy, jixieList, "20_027_01");
		fillJixieCellUnitV(baseRow + 9, detailSheet, fromColumn + 2, seqInGy, jixieList, "20_027_01");

		/** 分闸同期 **/
		fillJixieCellUnitV(baseRow + 10, detailSheet, fromColumn, seqInGy, jixieList, "21_027_01");
		fillJixieCellUnitV(baseRow + 10, detailSheet, fromColumn + 1, seqInGy, jixieList, "21_027_01");
		fillJixieCellUnitV(baseRow + 10, detailSheet, fromColumn + 2, seqInGy, jixieList, "21_027_01");

		/** 断路器电阻 */
		fillJixieCellUnitV(baseRow + 11, detailSheet, fromColumn, "", jixieList, "133_302_01");
		fillJixieCellUnitV(baseRow + 11, detailSheet, fromColumn + 1, "", jixieList, "133_303_01");
		fillJixieCellUnitV(baseRow + 11, detailSheet, fromColumn + 2, "", jixieList, "133_304_01");
	}

	private void fillJixieCellUnitV(int rowIndex, Sheet detailSheet, int columnIndex, String seqInGy,
			Hashtable<String, String> jixieList, String recordId) {
		recordId = seqInGy + recordId;
		String v = jixieList.get(recordId);
		System.out.println(recordId + "," + v);
		if (v != null) {
			detailSheet.getRow(rowIndex).getCell(columnIndex).setCellValue(v);

		}

	}

	private void fillJixieUnitC(Sheet detailSheet, String combineType, Hashtable<String, String> jixieList,
			JixieCheck jixieCheck) {
		/*** A --1 unit B--2 unit 3,4 ***/
		if (combineType.length() >= 1 && combineType.charAt(0) == 67) {
			fillJixieCellUnitC(detailSheet, "A", jixieList, 4);
		}
		if (combineType.length() >= 2 && combineType.charAt(1) == 67) {
			fillJixieCellUnitC(detailSheet, "B", jixieList, 7);
		}
		if (combineType.length() >= 3 && combineType.charAt(2) == 67) {
			fillJixieCellUnitC(detailSheet, "C", jixieList, 10);
		}
		if (combineType.length() >= 4 && combineType.charAt(3) == 67) {
			fillJixieCellUnitC(detailSheet, "D", jixieList, 13);
		}

		detailSheet.getRow(47).getCell(16).setCellValue("OK");
		if(!StringUtil.isBlank(jixieCheck.getChecker())){
			detailSheet.getRow(47).getCell(17).setCellValue(jixieCheck.getChecker());
		}
		if(!StringUtil.isBlank(jixieCheck.getChecktime())){
			detailSheet.getRow(47).getCell(18).setCellValue(jixieCheck.getChecktime().toString().substring(0, 10));
		}
		if(!StringUtil.isBlank(jixieCheck.getChecker())){
			detailSheet.getRow(47).getCell(19).setCellValue(jixieCheck.getChecker());
		}
		

	}

	private void fillJixieCellUnitC(Sheet detailSheet, String unitSeqInGY, Hashtable<String, String> jixieList,
			int columnIndex) {
		String recordId = unitSeqInGY + "20_030_01";
		String v = jixieList.get(recordId);
		if (v != null) {
			detailSheet.getRow(49).getCell(columnIndex).setCellValue(v);
		}
		recordId = unitSeqInGY + "21_030_01";
		v = jixieList.get(recordId);
		if (v != null) {
			detailSheet.getRow(50).getCell(columnIndex).setCellValue(v);
		}

	}

	/*** fill main resistent **/
	private void fillResistant(Sheet detailSheet, Hashtable<String, String> jixieList, JixieCheck jixieCheck) {
		
		System.err.println("集合："+jixieList);
		fillResistantsCellUnit(detailSheet, jixieList, "133_302_01", 32, 9);// 空
		fillResistantsCellUnit(detailSheet, jixieList, "133_303_01", 32, 10);// 空
		fillResistantsCellUnit(detailSheet, jixieList, "133_304_01", 32, 11);// 空
		

		detailSheet.getRow(31).getCell(12).setCellValue("OK");
		if(!StringUtil.isBlank(jixieCheck.getChecker())){
			detailSheet.getRow(31).getCell(13).setCellValue(jixieCheck.getChecker());// 空
		}
		if(!StringUtil.isBlank(jixieCheck.getChecktime())){
			detailSheet.getRow(31).getCell(14).setCellValue(jixieCheck.getChecktime().toString().substring(0, 10));
		}
		// detailSheet.getRow(31).getCell(13).setCellValue(jixieCheck.getChecker());

	}

	private void fillResistantsCellUnit(Sheet detailSheet, Hashtable<String, String> jixieList, String recordId,
			int rowIndex, int columnIndex) {

		String v = jixieList.get(recordId);
		if (v != null) {
			detailSheet.getRow(rowIndex).getCell(columnIndex).setCellValue(v);
		}

	}

	private void fillBreakerVacums(Sheet detailSheet, List<ProductPlanBreaker> breakerList) {
		int i = 0;
		int columIndex = 0;
		for (ProductPlanBreaker breaker : breakerList) {
			if (i == 0)
				columIndex = 4;
			if (i == 1)
				columIndex = 7;
			if (i == 2)
				columIndex = 10;
			if (i == 3)
				columIndex = 13;
			detailSheet.getRow(16).getCell(columIndex).setCellValue(breakerList.get(i).getAsn());
			detailSheet.getRow(17).getCell(columIndex).setCellValue(breakerList.get(i).getBsn());
			detailSheet.getRow(18).getCell(columIndex).setCellValue(breakerList.get(i).getCsn());

			detailSheet.getRow(19).getCell(columIndex).setCellValue(breakerList.get(i).getJasn());
			detailSheet.getRow(20).getCell(columIndex).setCellValue(breakerList.get(i).getJbsn());
			detailSheet.getRow(21).getCell(columIndex).setCellValue(breakerList.get(i).getJcsn());

			detailSheet.getRow(16).getCell(16).setCellValue("OK");
			detailSheet.getRow(16).getCell(17).setCellValue(breakerList.get(i).getChecker());
			if(!StringUtil.isBlank(breakerList.get(i).getCheckTime())){
				detailSheet.getRow(16).getCell(18).setCellValue(breakerList.get(i).getCheckTime().toString().substring(0, 10));
			}
			detailSheet.getRow(16).getCell(19).setCellValue("");

			detailSheet.getRow(17).getCell(16).setCellValue("OK");
			detailSheet.getRow(17).getCell(17).setCellValue(breakerList.get(i).getChecker());
			if(!StringUtil.isBlank(breakerList.get(i).getCheckTime())){
				detailSheet.getRow(17).getCell(18).setCellValue(breakerList.get(i).getCheckTime().toString().substring(0, 10));
			}
			detailSheet.getRow(17).getCell(19).setCellValue("");

			detailSheet.getRow(18).getCell(16).setCellValue("OK");
			detailSheet.getRow(18).getCell(17).setCellValue(breakerList.get(i).getChecker());
			if(!StringUtil.isBlank(breakerList.get(i).getCheckTime())){
				detailSheet.getRow(18).getCell(18).setCellValue(breakerList.get(i).getCheckTime().toString().substring(0, 10));
			}
			detailSheet.getRow(18).getCell(19).setCellValue("");

			detailSheet.getRow(19).getCell(16).setCellValue("OK");
			detailSheet.getRow(19).getCell(17).setCellValue(breakerList.get(i).getChecker());
			if(!StringUtil.isBlank(breakerList.get(i).getCheckTime())){
				detailSheet.getRow(19).getCell(18).setCellValue(breakerList.get(i).getCheckTime().toString().substring(0, 10));
			}
			detailSheet.getRow(19).getCell(19).setCellValue("");

			detailSheet.getRow(20).getCell(16).setCellValue("OK");
			detailSheet.getRow(20).getCell(17).setCellValue(breakerList.get(i).getChecker());
			if(!StringUtil.isBlank(breakerList.get(i).getCheckTime())){
				detailSheet.getRow(20).getCell(18).setCellValue(breakerList.get(i).getCheckTime().toString().substring(0, 10));
			}
			
			detailSheet.getRow(20).getCell(19).setCellValue("");

			detailSheet.getRow(21).getCell(16).setCellValue("OK");
			if(!StringUtils.isBlank(breakerList.get(i).getChecker())){
				detailSheet.getRow(21).getCell(17).setCellValue(breakerList.get(i).getChecker());
			}
			if(!StringUtil.isBlank(breakerList.get(i).getCheckTime())){
				detailSheet.getRow(21).getCell(18).setCellValue(breakerList.get(i).getCheckTime().toString().substring(0, 10));
			}
			detailSheet.getRow(21).getCell(19).setCellValue("");

		}

	}
	
	private void fillBreakerVacums(Sheet detailSheet, String combineType, List<ProductPlanBreaker> breakerList) {
		int i = 0;
		int columIndex = 0;

		for (int ci = 0; ci < combineType.length(); ci++) {

			if (combineType.charAt(ci) != 86)
				continue;

			// 真空
			if(!StringUtils.isBlank(breakerList.get(i).getAsn())){
				detailSheet.getRow(82).getCell(6).setCellValue(breakerList.get(i).getAsn());
			}
			if (!StringUtils.isBlank(breakerList.get(i).getBsn())) {
				detailSheet.getRow(82).getCell(9).setCellValue(breakerList.get(i).getBsn());
			}
			if (!StringUtils.isBlank(breakerList.get(i).getCsn())) {
				detailSheet.getRow(82).getCell(12).setCellValue(breakerList.get(i).getCsn());
			}

			/** add vacumm breaker **/
			i = i + 1;

		}

	}

	private void setCheckResult(Sheet detailSheet, int rowIndex, String seqCode, QaReportData qcData,
			CellStyle cellStyle) {
		if (qcData.getChecklist().get(seqCode) == null)
			return;
		System.out.println(" setCheckResult seqcode=" + seqCode + "," + qcData.getChecklist().get(seqCode).getResult());
		if(!StringUtils.isBlank(qcData.getChecklist().get(seqCode).getResult())){
			detailSheet.getRow(rowIndex).getCell(11).setCellValue(qcData.getChecklist().get(seqCode).getResult());
		}
		if(!StringUtils.isBlank(qcData.getChecklist().get(seqCode).getChecker())){
			detailSheet.getRow(rowIndex).getCell(12).setCellValue(qcData.getChecklist().get(seqCode).getChecker());
		}
		if(!StringUtil.isBlank(qcData.getChecklist().get(seqCode).getCheckdate())){
			detailSheet.getRow(rowIndex).getCell(13).setCellValue(qcData.getChecklist().get(seqCode).getCheckdate().toString().substring(0, 10));
		}
		if(!StringUtil.isBlank(qcData.getChecklist().get(seqCode).getApprover())){
			detailSheet.getRow(rowIndex).getCell(14).setCellValue(qcData.getChecklist().get(seqCode).getApprover());
		}

	}

	private void setCheckResult2(Sheet detailSheet, int rowIndex, String seqCode, QaReportData qcData,
			CellStyle cellStyle) {
		if (qcData.getChecklist().get(seqCode) == null)
			return;
		System.out.println(" setCheckResult seqcode=" + seqCode + "," + qcData.getChecklist().get(seqCode).getResult());
		if(!StringUtils.isBlank(qcData.getChecklist().get(seqCode).getResult())){
			detailSheet.getRow(rowIndex).getCell(12).setCellValue(qcData.getChecklist().get(seqCode).getResult());
		}
		if(!StringUtils.isBlank(qcData.getChecklist().get(seqCode).getChecker())){
			detailSheet.getRow(rowIndex).getCell(13).setCellValue(qcData.getChecklist().get(seqCode).getChecker());
		}
		if(!StringUtil.isBlank(qcData.getChecklist().get(seqCode).getCheckdate())){
		detailSheet.getRow(rowIndex).getCell(14).setCellValue(qcData.getChecklist().get(seqCode).getCheckdate().toString().substring(0, 10));
		}

	}

}
