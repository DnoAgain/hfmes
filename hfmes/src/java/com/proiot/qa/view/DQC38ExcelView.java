package com.proiot.qa.view;

import java.io.File;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.web.servlet.View;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.product.domain.ProductPlanBreaker;
import com.proiot.qa.domain.QaReportData;
import com.proiot.qa.domain.QaResultItem;
import com.proiot.qa.domain.SangongweiCheck;
import com.proiot.qa.domain.YidunMap;
import com.proiot.qa.domain.HeJianData;
import com.proiot.qa.domain.JixieCheck;
import com.proiot.qa.domain.NaiyaData;
import com.proiot.qc.domain.QCReportData;
import com.proiot.qc.domain.QcRecordItem;

public class DQC38ExcelView extends AbstractXlsxView implements View {

	@Override
	protected void buildExcelDocument(Map<String, Object> model, Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		QaReportData qcData = (QaReportData) model.get("qcData");
		String combineType = (String) model.get("combineType");

		combineType = combineType.toUpperCase();
		combineType = combineType.replace("PT", "");
		combineType = combineType.replace("N", "");

		String outputFileName = "qc-" + qcData.getCode() + ".xlsx";

		response.setHeader("Content-Disposition", "attachment;filename=" + outputFileName);

		String fpath = (String) model.get("tempplatepath");

		File fi = new File(fpath);

		workbook = WorkbookFactory.create(fi);
		;

		CellStyle centerstyle = workbook.createCellStyle();
		centerstyle.setAlignment(HorizontalAlignment.CENTER);
		centerstyle.setVerticalAlignment(VerticalAlignment.CENTER);

		Sheet detailSheet = workbook.getSheetAt(0);

		detailSheet.getRow(3).getCell(1).setCellValue("XpertTM XGIS TNK " + qcData.getSolution());
		detailSheet.getRow(3).getCell(11).setCellValue(qcData.getYidunMap().getPartName());
		detailSheet.getRow(4).getCell(1).setCellValue(qcData.getYidunMap().getNameCn());
		detailSheet.getRow(4).getCell(11).setCellValue(qcData.getWbs());

		detailSheet.getRow(5).getCell(1).setCellValue(qcData.getCustomerOrder());
		if (qcData.getYidunMap().getVcb() > 0) {
			String shortsn = qcData.getCode().substring(0, 14);
			detailSheet.getRow(5).getCell(11).setCellValue(shortsn + "V01");
		}
		detailSheet.getRow(6).getCell(1).setCellValue(qcData.getCode());

		fillRegularStep(detailSheet, qcData);

		// fillResistant(detailSheet, qcData.getJixieList(),qcData.getJixieCheck());

		fillVCBJixieOperation(detailSheet, qcData.getCode(), qcData.getJixieList(), qcData.getJixieCheck());

		fillJixieVCB(detailSheet, qcData.getCode(), combineType, qcData.getJixieList(), qcData.getJixieCheck());

		fillHonggan(detailSheet, qcData, centerstyle);

		fillHijian(detailSheet, qcData.getHejian());

		fillSangongweiCheck(detailSheet, qcData.getSangongweiCheck());

		fillNaiya(detailSheet, qcData.getNaiyadata(), qcData.getYidunMap());

		/*
		 * 
		 * 
		 * fillCheckListTextValue(detailSheet,72,4,qcData.getChecklist(),"16.1");
		 * fillCheckListTextValue(detailSheet,72,10,qcData.getChecklist(),"16.2");
		 * 
		 * 
		 * setCheckResult(detailSheet, 73,"17.1",qcData,centerstyle);
		 * 
		 * setCheckResult(detailSheet, 78,"19.1",qcData,centerstyle);
		 * 
		 * 
		 * 
		 * setCheckResult(detailSheet, 85,"21.1",qcData,centerstyle);
		 * 
		 * 
		 * 
		 * setCheckResult(detailSheet, 96,"24.1",qcData,centerstyle);
		 * fillCheckListTextValue(detailSheet,96,5,qcData.getChecklist(),"24.1");
		 * fillCheckListTextValue(detailSheet,97,5,qcData.getChecklist(),"24.2");
		 * detailSheet.getRow(97).getCell(10).setCellValue("OK");
		 * 
		 * 
		 * fillNaiya(detailSheet,qcData.getNaiyadata());
		 * 
		 * 
		 * 
		 */

		/****** 写到文件 ****/
		// FileOutputStream out = new
		// FileOutputStream("/Users/raohanmin/Documents/quangxiang/taikai/test1.xls");
		/********* 写到网页，提供下载 ****/
		ServletOutputStream out = response.getOutputStream();
		workbook.write(out);

		out.close();
	}

	private void fillVCBJixieOperation(Sheet detailSheet, String code, Hashtable<String, String> jixieList,
			JixieCheck jixieCheck) {
		for (int i = 141; i < 155; i++) {
			detailSheet.getRow(i).getCell(9).setCellValue("OK");

		}
		
		detailSheet.getRow(140).getCell(11).setCellValue(jixieCheck.getChecker());
		detailSheet.getRow(140).getCell(12).setCellValue(jixieCheck.getChecktime());
		detailSheet.getRow(140).getCell(13).setCellValue(jixieCheck.getApprover());

		detailSheet.getRow(144).getCell(11).setCellValue(jixieCheck.getChecker());
		detailSheet.getRow(144).getCell(12).setCellValue(jixieCheck.getChecktime());
		detailSheet.getRow(144).getCell(13).setCellValue(jixieCheck.getApprover());

	}

	private void fillRegularStep(Sheet detailSheet, QaReportData qcData) {
		setCheckResultAndChecker(detailSheet, 8, "1", qcData);
		setCheckResult(detailSheet, 9, "2", qcData);

		setCheckResultAndChecker(detailSheet, 10, "3", qcData);
		setCheckResult(detailSheet, 11, "4", qcData);
		setCheckResult(detailSheet, 12, "5", qcData);
		setCheckResult(detailSheet, 13, "6", qcData);
		setCheckResultAndChecker(detailSheet, 14, "7", qcData);
		setCheckResult(detailSheet, 15, "8", qcData);
		setCheckResult(detailSheet, 16, "9", qcData);
		setCheckResult(detailSheet, 17, "10", qcData);
		setCheckResult(detailSheet, 18, "11", qcData);
		setCheckResultAndChecker(detailSheet, 20, "12", qcData);
		setCheckResult(detailSheet, 21, "13", qcData);
		setCheckResult(detailSheet, 22, "14", qcData);
		setCheckResult(detailSheet, 23, "15", qcData);
		setCheckResultAndChecker(detailSheet, 24, "16", qcData);
		setCheckResult(detailSheet, 23, "15", qcData);
		setCheckResult(detailSheet, 24, "16", qcData);
		setCheckResult(detailSheet, 25, "17", qcData);
		setCheckResult(detailSheet, 26, "18", qcData);
		setCheckResult(detailSheet, 27, "19", qcData);
		setCheckResult(detailSheet, 28, "20", qcData);
		setCheckResult(detailSheet, 29, "21", qcData);
		setCheckResultAndChecker(detailSheet, 30, "22", qcData);
		setCheckResult(detailSheet, 31, "23", qcData);
		setCheckResult(detailSheet, 32, "24", qcData);
		setCheckResult(detailSheet, 33, "25", qcData);
		setCheckResult(detailSheet, 34, "26", qcData);
		setCheckResult(detailSheet, 35, "27", qcData);

		setCheckResultAndChecker(detailSheet, 37, "28", qcData);
		setCheckResult(detailSheet, 38, "29", qcData);
		setCheckResult(detailSheet, 39, "30", qcData);
		setCheckResult(detailSheet, 40, "31", qcData);
		setCheckResult(detailSheet, 41, "32", qcData);
		// detailSheet.getRow(42).getCell(3).setCellValue("N42OK");
		setCheckResult(detailSheet, 42, "33", qcData);

		setCheckResultAndChecker(detailSheet, 43, "34", qcData);
		setCheckResult(detailSheet, 44, "35", qcData);
		setCheckResult(detailSheet, 45, "36", qcData);

		setCheckResultAndChecker(detailSheet, 46, "37", qcData);
		setCheckResult(detailSheet, 47, "38", qcData);
		setCheckResult(detailSheet, 48, "39", qcData);

		setCheckResultAndChecker(detailSheet, 50, "40", qcData);
		setCheckResult(detailSheet, 51, "41", qcData);
		setCheckResult(detailSheet, 52, "42", qcData);
		setCheckResult(detailSheet, 53, "43", qcData);
		setCheckResult(detailSheet, 54, "44", qcData);
		setCheckResult(detailSheet, 55, "45", qcData);
		setCheckResult(detailSheet, 56, "46", qcData);

		setCheckResultAndChecker(detailSheet, 57, "47", qcData);
		setCheckResult(detailSheet, 58, "48", qcData);
		setCheckResult(detailSheet, 59, "49", qcData);
		setCheckResult(detailSheet, 60, "50", qcData);

		setCheckResultAndChecker(detailSheet, 61, "51", qcData);
		setCheckResult(detailSheet, 62, "52", qcData);
		setCheckResult(detailSheet, 63, "53", qcData);

		setCheckResultAndChecker(detailSheet, 65, "54", qcData);
		setCheckResult(detailSheet, 66, "55", qcData);
		setCheckResult(detailSheet, 67, "56", qcData);
		setCheckResult(detailSheet, 68, "57", qcData);
		setCheckResult(detailSheet, 69, "58", qcData);
		setCheckResult(detailSheet, 70, "59", qcData);

		setCheckResult(detailSheet, 72, "61", qcData);
		if (qcData.getChecklist().get("61") != null) {
			detailSheet.getRow(71).getCell(11).setCellValue(qcData.getChecklist().get("61").getChecker());
			detailSheet.getRow(71).getCell(12).setCellValue(qcData.getChecklist().get("61").getCheckdate());
			detailSheet.getRow(71).getCell(13).setCellValue(qcData.getChecklist().get("61").getApprover());
		}
		setCheckResult(detailSheet, 73, "62", qcData);
		setCheckResult(detailSheet, 74, "63", qcData);
		detailSheet.getRow(75).getCell(9).setCellValue("OK");
		detailSheet.getRow(76).getCell(9).setCellValue("OK");
		detailSheet.getRow(77).getCell(9).setCellValue("OK");
		detailSheet.getRow(78).getCell(9).setCellValue("OK");

		fillCheckListTextValue(detailSheet, 79, 4, qcData.getChecklist(), "65.1");
		fillCheckListTextValue(detailSheet, 79, 9, qcData.getChecklist(), "65.2");

		setCheckResultAndChecker(detailSheet, 81, "66", qcData);
		setCheckResultAndChecker(detailSheet, 82, "67", qcData);
		setCheckResult(detailSheet, 83, "68", qcData);
		setCheckResult(detailSheet, 84, "69", qcData);

		setCheckResultAndChecker(detailSheet, 85, "70", qcData);
		setCheckResult(detailSheet, 86, "71", qcData);

		if (qcData.getYidunMap().getVtgeli() == 0) {
			detailSheet.getRow(87).getCell(3).setCellValue("N/A");
			detailSheet.getRow(88).getCell(3).setCellValue("N/A");
			detailSheet.getRow(89).getCell(3).setCellValue("N/A");
			detailSheet.getRow(90).getCell(3).setCellValue("N/A");
			detailSheet.getRow(91).getCell(3).setCellValue("N/A");
			detailSheet.getRow(92).getCell(3).setCellValue("N/A");
			detailSheet.getRow(94).getCell(3).setCellValue("N/A");
			detailSheet.getRow(95).getCell(3).setCellValue("N/A");
			detailSheet.getRow(96).getCell(9).setCellValue("N/A");

		} else {
			setCheckResultAndChecker(detailSheet, 87, "72", qcData);
			setCheckResult(detailSheet, 88, "73", qcData);
			setCheckResult(detailSheet, 89, "74", qcData);
			setCheckResult(detailSheet, 90, "75", qcData);
			setCheckResult(detailSheet, 91, "76", qcData);
			setCheckResult(detailSheet, 92, "77", qcData);

			setCheckResultAndChecker(detailSheet, 94, "78", qcData);
			setCheckResult(detailSheet, 95, "79", qcData);
			detailSheet.getRow(96).getCell(9).setCellValue("OK");
		}

		setCheckResultAndChecker(detailSheet, 101, "83", qcData);
		setCheckResult(detailSheet, 102, "84", qcData);
		setCheckResult(detailSheet, 103, "85", qcData);
		setCheckResult(detailSheet, 104, "86", qcData);
		fillCheckListTextValue(detailSheet, 106, 4, qcData.getChecklist(), "87.1");
		fillCheckListTextValue(detailSheet, 106, 9, qcData.getChecklist(), "87.2");
		// detailSheet.getRow(106).getCell(4).setCellValue(qcData.getChecklist().get("87.1").getTextvalue());
		// detailSheet.getRow(106).getCell(9).setCellValue(qcData.getChecklist().get("87.2").getTextvalue());
		detailSheet.getRow(107).getCell(9).setCellValue("OK");
		setCheckResult(detailSheet, 108, "89", qcData);
		setCheckResult(detailSheet, 109, "90", qcData);
		setCheckResult(detailSheet, 110, "91", qcData);
		if (qcData.getChecklist().get("87.1") != null) {
			detailSheet.getRow(106).getCell(11).setCellValue(qcData.getChecklist().get("87.1").getChecker());
			detailSheet.getRow(106).getCell(12).setCellValue(qcData.getChecklist().get("87.1").getCheckdate());
			detailSheet.getRow(106).getCell(13).setCellValue(qcData.getChecklist().get("87.1").getApprover());
		}
		fillCheckListTextValue(detailSheet, 112, 5, qcData.getChecklist(), "93.1");
		if (qcData.getChecklist().get("93.1") != null) {
			detailSheet.getRow(112).getCell(11).setCellValue(qcData.getChecklist().get("93.1").getChecker());
			detailSheet.getRow(112).getCell(12).setCellValue(qcData.getChecklist().get("93.1").getCheckdate());
			detailSheet.getRow(112).getCell(13).setCellValue(qcData.getChecklist().get("93.1").getApprover());
		}
		fillCheckListTextValue(detailSheet, 113, 5, qcData.getChecklist(), "93.2");

		fillCheckListTextValue(detailSheet, 114, 5, qcData.getChecklist(), "94.1");
		if (qcData.getChecklist().get("94.1") != null) {
			detailSheet.getRow(114).getCell(11).setCellValue(qcData.getChecklist().get("94.1").getChecker());
			detailSheet.getRow(114).getCell(12).setCellValue(qcData.getChecklist().get("94.1").getCheckdate());
			detailSheet.getRow(114).getCell(13).setCellValue(qcData.getChecklist().get("94.1").getApprover());
		}
		fillCheckListTextValue(detailSheet, 115, 5, qcData.getChecklist(), "95");
		if(qcData.getChecklist().get("95")!=null) {
			detailSheet.getRow(115).getCell(11).setCellValue(qcData.getChecklist().get("95").getChecker());
			detailSheet.getRow(115).getCell(12).setCellValue(qcData.getChecklist().get("95").getCheckdate());
			detailSheet.getRow(115).getCell(13).setCellValue(qcData.getChecklist().get("95").getApprover());
		}
		fillCheckListTextValue(detailSheet, 116, 5, qcData.getChecklist(), "96.1");
		if(qcData.getChecklist().get("96.1")!=null) {
		detailSheet.getRow(116).getCell(11).setCellValue(qcData.getChecklist().get("96.1").getChecker());
		detailSheet.getRow(116).getCell(12).setCellValue(qcData.getChecklist().get("96.1").getCheckdate());
		detailSheet.getRow(116).getCell(13).setCellValue(qcData.getChecklist().get("96.1").getApprover());
		}
		setCheckResultAndChecker(detailSheet, 117, "97", qcData);

		setCheckResultAndChecker(detailSheet, 156, "106", qcData);
		setCheckResult(detailSheet, 157, "107", qcData);
		setCheckResult(detailSheet, 158, "108", qcData);

		setCheckResultAndChecker(detailSheet, 159, "109", qcData);
		setCheckResult(detailSheet, 160, "110", qcData);
		setCheckResult(detailSheet, 161, "111", qcData);
		setCheckResult(detailSheet, 162, "112", qcData);
		setCheckResult(detailSheet, 163, "113", qcData);
		setCheckResult(detailSheet, 164, "114", qcData);
		setCheckResult(detailSheet, 165, "115", qcData);
		setCheckResult(detailSheet, 166, "116", qcData);

		/** following is package **/
		setCheckResultAndChecker(detailSheet, 187, "135.1", qcData);
		detailSheet.getRow(188).getCell(3).setCellValue(qcData.getChecklist().get("135.2").getResult());
		detailSheet.getRow(189).getCell(5).setCellValue(qcData.getChecklist().get("136.1").getResult());
		detailSheet.getRow(190).getCell(5).setCellValue(qcData.getChecklist().get("136.2").getTextvalue());
		detailSheet.getRow(191).getCell(5).setCellValue(qcData.getChecklist().get("136.3").getResult());
		detailSheet.getRow(192).getCell(5).setCellValue(qcData.getChecklist().get("136.4").getResult());
		detailSheet.getRow(193).getCell(5).setCellValue(qcData.getChecklist().get("136.5").getResult());
		detailSheet.getRow(194).getCell(5).setCellValue(qcData.getChecklist().get("136.6").getResult());
		detailSheet.getRow(195).getCell(5).setCellValue(qcData.getChecklist().get("136.7").getResult());

		fillDateRecordTandP(detailSheet, qcData, "137.1", 197);
		fillDateRecordTandP(detailSheet, qcData, "137.2", 198);
		fillDateRecordTandP(detailSheet, qcData, "137.3", 199);
		fillDateRecordTandP(detailSheet, qcData, "137.4", 200);
		fillDateRecordTandP(detailSheet, qcData, "137.5", 201);
		fillDateRecordTandP(detailSheet, qcData, "137.6", 202);

		setCheckResultAndChecker(detailSheet, 204, "138", qcData);
		setCheckResultAndChecker(detailSheet, 205, "139", qcData);
		setCheckResultAndChecker(detailSheet, 206, "140", qcData);
		setCheckResultAndChecker(detailSheet, 207, "141", qcData);
		setCheckResultAndChecker(detailSheet, 208, "142", qcData);
		setCheckResultAndChecker(detailSheet, 209, "143", qcData);
		setCheckResultAndChecker(detailSheet, 210, "144", qcData);
		setCheckResultAndChecker(detailSheet, 211, "145", qcData);
		setCheckResultAndChecker(detailSheet, 212, "146", qcData);

	}

	private void fillDateRecordTandP(Sheet detailSheet, QaReportData qcData, String seqCode, int rowIndex) {
		if (qcData.getChecklist().get(seqCode) == null)
			return;
		String datestr = qcData.getChecklist().get(seqCode).getTextvalue();
		if (StringUtils.isBlank(datestr))
			return;
		detailSheet.getRow(rowIndex).getCell(3).setCellValue(qcData.getChecklist().get(seqCode).getTextvalue());
		detailSheet.getRow(rowIndex).getCell(5).setCellValue(qcData.getChecklist().get(seqCode + "P").getTextvalue());
		detailSheet.getRow(rowIndex).getCell(8).setCellValue(qcData.getChecklist().get(seqCode + "T").getTextvalue());
		detailSheet.getRow(rowIndex).getCell(11).setCellValue(qcData.getChecklist().get(seqCode + "T").getChecker());
		detailSheet.getRow(rowIndex).getCell(12).setCellValue(qcData.getChecklist().get(seqCode + "T").getCheckdate());
		detailSheet.getRow(rowIndex).getCell(13).setCellValue(qcData.getChecklist().get(seqCode + "T").getApprover());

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

		detailSheet.getRow(183).getCell(5).setCellValue("OK");
		detailSheet.getRow(184).getCell(5).setCellValue("OK");
		detailSheet.getRow(185).getCell(5).setCellValue("OK");

		detailSheet.getRow(183).getCell(11).setCellValue(sangongweiCheck.getChecker());
		detailSheet.getRow(183).getCell(12).setCellValue(sangongweiCheck.getChecktime());
		detailSheet.getRow(183).getCell(13).setCellValue(sangongweiCheck.getApprover());

		detailSheet.getRow(98).getCell(5).setCellValue(sangongweiCheck.getResistanceA());
		detailSheet.getRow(98).getCell(7).setCellValue(sangongweiCheck.getResistanceB());
		detailSheet.getRow(98).getCell(9).setCellValue(sangongweiCheck.getResistanceC());

		detailSheet.getRow(97).getCell(11).setCellValue(sangongweiCheck.getChecker());
		detailSheet.getRow(97).getCell(12).setCellValue(sangongweiCheck.getChecktime());
		detailSheet.getRow(97).getCell(13).setCellValue(sangongweiCheck.getApprover());

	}

	private void fillHonggan(Sheet detailSheet, QaReportData qcData, CellStyle centerstyle) {
		setCheckResultTextValue(detailSheet, 99, 5, "82.1", qcData, centerstyle);
		setCheckResultTextValue(detailSheet, 100, 7, "82.2", qcData, centerstyle);
		setCheckResultTextValue(detailSheet, 100, 10, "82.3", qcData, centerstyle);
		detailSheet.getRow(99).getCell(11).setCellValue(qcData.getChecklist().get("82.1").getChecker());
		detailSheet.getRow(99).getCell(12).setCellValue(qcData.getChecklist().get("82.1").getCheckdate());
		detailSheet.getRow(99).getCell(13).setCellValue(qcData.getChecklist().get("82.1").getApprover());

	}

	private void fillNaiya(Sheet detailSheet, NaiyaData naiyaData, YidunMap yidunMap) {
		if (naiyaData == null)
			return;
		System.out.println("excel naiya input=" + naiyaData.getJufangA() + "," + naiyaData.getJufangB());
		detailSheet.getRow(138).getCell(8).setCellValue(naiyaData.getJufangA());
		detailSheet.getRow(138).getCell(9).setCellValue(naiyaData.getJufangB());
		detailSheet.getRow(138).getCell(10).setCellValue(naiyaData.getJufangC());

		detailSheet.getRow(138).getCell(11).setCellValue(naiyaData.getChecker());
		detailSheet.getRow(138).getCell(12).setCellValue(naiyaData.getChecktime());
		detailSheet.getRow(138).getCell(13).setCellValue(naiyaData.getApprover());

		detailSheet.getRow(119).getCell(11).setCellValue(naiyaData.getChecker());
		detailSheet.getRow(119).getCell(12).setCellValue(naiyaData.getChecktime());
		detailSheet.getRow(119).getCell(13).setCellValue(naiyaData.getApprover());
		/*** the first line **/
		if (yidunMap.getVcb() > 0) {
			detailSheet.getRow(120).getCell(5).setCellValue("C");
		} else {
			detailSheet.getRow(120).getCell(5).setCellValue("N/A");
		}
		if (yidunMap.getPs3() > 0) {
			detailSheet.getRow(120).getCell(6).setCellValue("C");
		} else {
			detailSheet.getRow(120).getCell(6).setCellValue("N/A");
		}
		if (yidunMap.getVtgeli() > 0) {

			detailSheet.getRow(120).getCell(7).setCellValue("C");
			detailSheet.getRow(123).getCell(7).setCellValue("G");
			detailSheet.getRow(120).getCell(10).setCellValue("OK");
			detailSheet.getRow(121).getCell(10).setCellValue("OK");
			detailSheet.getRow(122).getCell(10).setCellValue("OK");
			if (yidunMap.getVcb() > 0) {
				detailSheet.getRow(123).getCell(10).setCellValue("OK");
				detailSheet.getRow(124).getCell(10).setCellValue("OK");
				detailSheet.getRow(125).getCell(10).setCellValue("OK");
			} else {
				detailSheet.getRow(123).getCell(10).setCellValue("N/A");
				detailSheet.getRow(124).getCell(10).setCellValue("N/A");
				detailSheet.getRow(125).getCell(10).setCellValue("N/A");
			}

		} else {
			detailSheet.getRow(120).getCell(7).setCellValue("N/A");
			detailSheet.getRow(123).getCell(7).setCellValue("N/A");
			detailSheet.getRow(120).getCell(10).setCellValue("OK");
			detailSheet.getRow(121).getCell(10).setCellValue("OK");
			detailSheet.getRow(122).getCell(10).setCellValue("OK");
			detailSheet.getRow(123).getCell(10).setCellValue("N/A");
			detailSheet.getRow(124).getCell(10).setCellValue("N/A");
			detailSheet.getRow(125).getCell(10).setCellValue("N/A");
		}
		/*** second line **/
		if (yidunMap.getVcb() > 0) {
			detailSheet.getRow(126).getCell(5).setCellValue("O");
		} else {
			detailSheet.getRow(126).getCell(5).setCellValue("N/A");
		}
		if (yidunMap.getPs3() > 0) {
			detailSheet.getRow(126).getCell(6).setCellValue("C");
		} else {
			detailSheet.getRow(126).getCell(6).setCellValue("N/A");
		}
		if (yidunMap.getVtgeli() > 0) {
			if (yidunMap.getVcb() > 0) {
				detailSheet.getRow(126).getCell(7).setCellValue("G");
				detailSheet.getRow(126).getCell(10).setCellValue("OK");
				detailSheet.getRow(127).getCell(10).setCellValue("OK");
				detailSheet.getRow(128).getCell(10).setCellValue("OK");
				detailSheet.getRow(129).getCell(10).setCellValue("OK");
				detailSheet.getRow(130).getCell(10).setCellValue("OK");
				detailSheet.getRow(131).getCell(10).setCellValue("OK");
			} else {
				detailSheet.getRow(126).getCell(7).setCellValue("N/A");
				detailSheet.getRow(126).getCell(10).setCellValue("N/A");
				detailSheet.getRow(127).getCell(10).setCellValue("N/A");
				detailSheet.getRow(128).getCell(10).setCellValue("N/A");
				detailSheet.getRow(129).getCell(10).setCellValue("N/A");
				detailSheet.getRow(130).getCell(10).setCellValue("N/A");
				detailSheet.getRow(131).getCell(10).setCellValue("N/A");
			}
		} else {
			if (yidunMap.getVcb() > 0) {
				detailSheet.getRow(126).getCell(7).setCellValue("N/A");
				detailSheet.getRow(126).getCell(10).setCellValue("OK");
				detailSheet.getRow(127).getCell(10).setCellValue("OK");
				detailSheet.getRow(128).getCell(10).setCellValue("OK");
				detailSheet.getRow(129).getCell(10).setCellValue("OK");
				detailSheet.getRow(130).getCell(10).setCellValue("OK");
				detailSheet.getRow(131).getCell(10).setCellValue("OK");
			} else {
				detailSheet.getRow(132).getCell(7).setCellValue("N/A");
				detailSheet.getRow(132).getCell(10).setCellValue("N/A");
				detailSheet.getRow(133).getCell(10).setCellValue("N/A");
				detailSheet.getRow(134).getCell(10).setCellValue("N/A");
				detailSheet.getRow(135).getCell(10).setCellValue("N/A");
				detailSheet.getRow(136).getCell(10).setCellValue("N/A");
				detailSheet.getRow(137).getCell(10).setCellValue("N/A");
			}
		}
		/** the third line **/

		if (yidunMap.getVcb() > 0) {
			detailSheet.getRow(132).getCell(5).setCellValue("C");
		} else {
			detailSheet.getRow(132).getCell(5).setCellValue("N/A");
		}
		if (yidunMap.getPs3() > 0) {
			detailSheet.getRow(132).getCell(6).setCellValue("O");
		} else {
			detailSheet.getRow(132).getCell(6).setCellValue("N/A");
		}
		if (yidunMap.getVtgeli() > 0) {
			if (yidunMap.getVcb() > 0) {
				detailSheet.getRow(132).getCell(7).setCellValue("G");
				detailSheet.getRow(132).getCell(10).setCellValue("OK");
				detailSheet.getRow(133).getCell(10).setCellValue("OK");
				detailSheet.getRow(134).getCell(10).setCellValue("OK");
				detailSheet.getRow(135).getCell(10).setCellValue("OK");
				detailSheet.getRow(136).getCell(10).setCellValue("OK");
				detailSheet.getRow(137).getCell(10).setCellValue("OK");
			} else {
				detailSheet.getRow(132).getCell(7).setCellValue("N/A");
				detailSheet.getRow(132).getCell(10).setCellValue("N/A");
				detailSheet.getRow(133).getCell(10).setCellValue("N/A");
				detailSheet.getRow(134).getCell(10).setCellValue("N/A");
				detailSheet.getRow(135).getCell(10).setCellValue("N/A");
				detailSheet.getRow(136).getCell(10).setCellValue("N/A");
				detailSheet.getRow(137).getCell(10).setCellValue("N/A");
			}

			detailSheet.getRow(138).getCell(7).setCellValue("C");
		} else {
			if (yidunMap.getVcb() > 0) {
				detailSheet.getRow(132).getCell(7).setCellValue("N/A");
				detailSheet.getRow(132).getCell(10).setCellValue("OK");
				detailSheet.getRow(133).getCell(10).setCellValue("OK");
				detailSheet.getRow(134).getCell(10).setCellValue("OK");
				detailSheet.getRow(135).getCell(10).setCellValue("OK");
				detailSheet.getRow(136).getCell(10).setCellValue("OK");
				detailSheet.getRow(137).getCell(10).setCellValue("OK");
			} else {
				detailSheet.getRow(132).getCell(7).setCellValue("N/A");
				detailSheet.getRow(132).getCell(10).setCellValue("N/A");
				detailSheet.getRow(133).getCell(10).setCellValue("N/A");
				detailSheet.getRow(134).getCell(10).setCellValue("N/A");
				detailSheet.getRow(135).getCell(10).setCellValue("N/A");
				detailSheet.getRow(136).getCell(10).setCellValue("N/A");
				detailSheet.getRow(137).getCell(10).setCellValue("N/A");
			}

			detailSheet.getRow(138).getCell(7).setCellValue("N/A");
		}
		/*
		 * detailSheet.getRow(99).getCell(10).setCellValue("OK/"+naiyaData.getNaiya1A())
		 * ;
		 * detailSheet.getRow(100).getCell(10).setCellValue("OK/"+naiyaData.getNaiya1A()
		 * );
		 * detailSheet.getRow(101).getCell(10).setCellValue("OK/"+naiyaData.getNaiya1A()
		 * );
		 * 
		 * detailSheet.getRow(105).getCell(10).setCellValue("OK/"+naiyaData.getNaiya1A()
		 * );
		 * detailSheet.getRow(106).getCell(10).setCellValue("OK/"+naiyaData.getNaiya1A()
		 * );
		 * detailSheet.getRow(107).getCell(10).setCellValue("OK/"+naiyaData.getNaiya1A()
		 * );
		 * 
		 * detailSheet.getRow(111).getCell(10).setCellValue("OK/"+naiyaData.getNaiya1A()
		 * );
		 * detailSheet.getRow(112).getCell(10).setCellValue("OK/"+naiyaData.getNaiya1A()
		 * );
		 * detailSheet.getRow(113).getCell(10).setCellValue("OK/"+naiyaData.getNaiya1A()
		 * );
		 * 
		 * 
		 * detailSheet.getRow(98).getCell(11).setCellValue(naiyaData.getChecker());
		 * detailSheet.getRow(98).getCell(12).setCellValue(naiyaData.getChecktime());
		 * detailSheet.getRow(98).getCell(13).setCellValue(naiyaData.getApprover());
		 */

	}

	private void setCheckResultTextValue(Sheet detailSheet, int rowIndex, int colIndex, String seqCode,
			QaReportData qcData, CellStyle centerstyle) {
		if (qcData.getChecklist().get(seqCode) == null) {
			System.out.println("check item " + seqCode + " is null");
			return;
		}
		// detailSheet.getRow(rowIndex).getCell(16).setCellStyle(cellStyle);
		detailSheet.getRow(rowIndex).getCell(colIndex).setCellValue(qcData.getChecklist().get(seqCode).getTextvalue());

	}

	private void fillHijian(Sheet detailSheet, HeJianData hejian) {
		if (hejian == null)
			return;
		System.out.println("fillHijian hejian.getRecordv()=" + hejian.getRecordv());
		detailSheet.getRow(111).getCell(5).setCellValue(hejian.getRecordv());
		detailSheet.getRow(111).getCell(11).setCellValue(hejian.getChecker());
		detailSheet.getRow(111).getCell(12).setCellValue(hejian.getChecktime());
		detailSheet.getRow(111).getCell(13).setCellValue(hejian.getApprover());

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
	private void fillJixieVCB(Sheet detailSheet, String sn, String combineType, Hashtable<String, String> jixieList,
			JixieCheck jixieCheck) {

		if (jixieList == null)
			return;
		String productCode = sn.substring(9, 11);
		int baseRow = 168;

		setJixieColumnsVCB(detailSheet, "0", jixieList, jixieCheck, baseRow);

		/*
		 * if(jixieCheck!=null) {
		 * detailSheet.getRow(baseRow).getCell(11).setCellValue(jixieCheck.getChecker())
		 * ;
		 * detailSheet.getRow(baseRow).getCell(12).setCellValue(jixieCheck.getChecktime(
		 * ));
		 * detailSheet.getRow(baseRow).getCell(13).setCellValue(jixieCheck.getApprover()
		 * ); }
		 */

	}

	private void setJixieColumnsVCB(Sheet detailSheet, String seqInGy, Hashtable<String, String> jixieList,
			JixieCheck jixieCheck, int baseRow) {
		int fromColumn = 4;
		/** A开距 **/
		fillJixieCellUnitV(169, detailSheet, 5, seqInGy, jixieList, "20_015_01");
		fillJixieCellUnitV(169, detailSheet, 7, seqInGy, jixieList, "20_016_01");
		fillJixieCellUnitV(169, detailSheet, 9, seqInGy, jixieList, "20_017_01");
		/** A超行程 **/
		fillJixieCellUnitV(170, detailSheet, 5, seqInGy, jixieList, "20_012_01");
		fillJixieCellUnitV(170, detailSheet, 7, seqInGy, jixieList, "20_013_01");
		fillJixieCellUnitV(170, detailSheet, 9, seqInGy, jixieList, "20_014_01");
		/** A合闸弹跳 **/
		fillJixieCellUnitV(171, detailSheet, 5, seqInGy, jixieList, "20_024_01");
		fillJixieCellUnitV(171, detailSheet, 7, seqInGy, jixieList, "20_025_01");
		fillJixieCellUnitV(171, detailSheet, 9, seqInGy, jixieList, "20_026_01");
		/** 合闸时间 **/
		/*
		 * fillJixieCellUnitV(baseRow+4,detailSheet,fromColumn,seqInGy,jixieList,
		 * "20_003_01");
		 * fillJixieCellUnitV(baseRow+4,detailSheet,fromColumn+3,seqInGy,jixieList,
		 * "20_004_01");
		 * fillJixieCellUnitV(baseRow+4,detailSheet,fromColumn+5,seqInGy,jixieList,
		 * "20_005_01");
		 * 
		 *//*** 分闸时间 **/
		/*
		 * 
		 * fillJixieCellUnitV(baseRow+5,detailSheet,fromColumn,seqInGy,jixieList,
		 * "21_003_01");
		 * fillJixieCellUnitV(baseRow+5,detailSheet,fromColumn+3,seqInGy,jixieList,
		 * "21_004_01");
		 * fillJixieCellUnitV(baseRow+5,detailSheet,fromColumn+5,seqInGy,jixieList,
		 * "21_005_01");
		 * 
		 *//** A合闸速度 **/
		fillJixieCellUnitV(178, detailSheet, 5, seqInGy, jixieList, "20_006_01");
		// fillJixieCellUnitV(178,detailSheet,7,seqInGy,jixieList,"20_007_01");
		// fillJixieCellUnitV(178,detailSheet,9,seqInGy,jixieList,"20_007_01");
		/** A分闸速度 **/
		fillJixieCellUnitV(179, detailSheet, 5, seqInGy, jixieList, "21_006_01");
		// fillJixieCellUnitV(179,detailSheet,7,seqInGy,jixieList,"21_007_01");
		// fillJixieCellUnitV(179,detailSheet,9,seqInGy,jixieList,"21_007_01");

		/** 分闸 反弹 **/
		fillJixieCellUnitV(180, detailSheet, 5, seqInGy, jixieList, "21_021_01");
		// fillJixieCellUnitV(180,detailSheet,7,seqInGy,jixieList,"21_022_01");
		// fillJixieCellUnitV(180,detailSheet,9,seqInGy,jixieList,"21_023_01");

		/** 合闸同期 **/
		fillJixieCellUnitV(181, detailSheet, 5, seqInGy, jixieList, "20_027_01");
		// fillJixieCellUnitV(181,detailSheet,7,seqInGy,jixieList,"20_027_01");
		// fillJixieCellUnitV(181,detailSheet,9,seqInGy,jixieList,"20_027_01");

		/** 分闸同期 **/
		fillJixieCellUnitV(182, detailSheet, 5, seqInGy, jixieList, "21_027_01");
		// fillJixieCellUnitV(182,detailSheet,7,seqInGy,jixieList,"21_027_01");
		// fillJixieCellUnitV(182,detailSheet,9,seqInGy,jixieList,"21_027_01");

		/** 断路器电阻 *//*
					 * fillJixieCellUnitV(baseRow+11,detailSheet,fromColumn,"",jixieList,
					 * "133_302_01");
					 * fillJixieCellUnitV(baseRow+11,detailSheet,fromColumn+3,"",jixieList,
					 * "133_303_01");
					 * fillJixieCellUnitV(baseRow+11,detailSheet,fromColumn+5,"",jixieList,
					 * "133_304_01");
					 */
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
		detailSheet.getRow(47).getCell(17).setCellValue(jixieCheck.getChecker());
		detailSheet.getRow(47).getCell(18).setCellValue(jixieCheck.getChecktime());
		detailSheet.getRow(47).getCell(19).setCellValue(jixieCheck.getChecker());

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

		/** wait for confirm resistant code ,20220803 ,clark **/
		fillResistantsCellUnit(detailSheet, jixieList, "033_302_01", 98, 5);
		fillResistantsCellUnit(detailSheet, jixieList, "033_303_01", 98, 7);
		fillResistantsCellUnit(detailSheet, jixieList, "033_304_01", 98, 9);

		detailSheet.getRow(97).getCell(11).setCellValue(jixieCheck.getChecker());
		detailSheet.getRow(97).getCell(12).setCellValue(jixieCheck.getChecktime());
		detailSheet.getRow(97).getCell(13).setCellValue(jixieCheck.getChecker());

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
			detailSheet.getRow(16).getCell(18).setCellValue(breakerList.get(i).getCheckTime());
			detailSheet.getRow(16).getCell(19).setCellValue("");

			detailSheet.getRow(17).getCell(16).setCellValue("OK");
			detailSheet.getRow(17).getCell(17).setCellValue(breakerList.get(i).getChecker());
			detailSheet.getRow(17).getCell(18).setCellValue(breakerList.get(i).getCheckTime());
			detailSheet.getRow(17).getCell(19).setCellValue("");

			detailSheet.getRow(18).getCell(16).setCellValue("OK");
			detailSheet.getRow(18).getCell(17).setCellValue(breakerList.get(i).getChecker());
			detailSheet.getRow(18).getCell(18).setCellValue(breakerList.get(i).getCheckTime());
			detailSheet.getRow(18).getCell(19).setCellValue("");

			detailSheet.getRow(19).getCell(16).setCellValue("OK");
			detailSheet.getRow(19).getCell(17).setCellValue(breakerList.get(i).getChecker());
			detailSheet.getRow(19).getCell(18).setCellValue(breakerList.get(i).getCheckTime());
			detailSheet.getRow(19).getCell(19).setCellValue("");

			detailSheet.getRow(20).getCell(16).setCellValue("OK");
			detailSheet.getRow(20).getCell(17).setCellValue(breakerList.get(i).getChecker());
			detailSheet.getRow(20).getCell(18).setCellValue(breakerList.get(i).getCheckTime());
			detailSheet.getRow(20).getCell(19).setCellValue("");

			detailSheet.getRow(21).getCell(16).setCellValue("OK");
			detailSheet.getRow(21).getCell(17).setCellValue(breakerList.get(i).getChecker());
			detailSheet.getRow(21).getCell(18).setCellValue(breakerList.get(i).getCheckTime());
			detailSheet.getRow(21).getCell(19).setCellValue("");

		}

	}

	private void setCheckResultAndChecker(Sheet detailSheet, int rowIndex, String seqCode, QaReportData qcData) {
		if (qcData.getChecklist().get(seqCode) == null)
			return;
		// detailSheet.getRow(rowIndex).getCell(3).getCellStyle().setAlignment(HorizontalAlignment.CENTER);
		// detailSheet.getRow(rowIndex).getCell(3).getCellStyle().setVerticalAlignment(VerticalAlignment.CENTER);

		System.out.println(" setCheckResult seqcode=" + seqCode + "," + qcData.getChecklist().get(seqCode).getResult());

		detailSheet.getRow(rowIndex).getCell(3).setCellValue(qcData.getChecklist().get(seqCode).getResult());

		detailSheet.getRow(rowIndex).getCell(11).setCellValue(qcData.getChecklist().get(seqCode).getChecker());

		detailSheet.getRow(rowIndex).getCell(12).setCellValue(qcData.getChecklist().get(seqCode).getCheckdate());

		detailSheet.getRow(rowIndex).getCell(13).setCellValue(qcData.getChecklist().get(seqCode).getApprover());

	}

	private void setCheckResult(Sheet detailSheet, int rowIndex, String seqCode, QaReportData qcData) {
		if (qcData.getChecklist().get(seqCode) == null)
			return;

		detailSheet.getRow(rowIndex).getCell(3).setCellValue(qcData.getChecklist().get(seqCode).getResult());

	}

}
