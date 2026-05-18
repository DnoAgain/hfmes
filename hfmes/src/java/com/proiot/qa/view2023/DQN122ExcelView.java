package com.proiot.qa.view2023;

import java.io.File;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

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
import com.proiot.qa.domain.HeJianData;
import com.proiot.qa.domain.JixieCheck;
import com.proiot.qa.domain.NaiyaData;
import com.proiot.qc.domain.QCReportData;
import com.proiot.qc.domain.QcRecordItem;
import org.apache.commons.lang3.StringUtils;

public class DQN122ExcelView extends AbstractXlsxView implements View {

	@Override
	protected void buildExcelDocument(Map<String, Object> model, Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		QaReportData qcData = (QaReportData) model.get("qcData");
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
		
		//这里是获取WBS数据

		detailSheet.getRow(1).getCell(1).setCellValue(qcData.getWbs());

		// detailSheet.getRow(2).getCell(0).setCellValue("型号Type:"+qcData.getCode());

		detailSheet.getRow(2).getCell(6).setCellValue(orginalCombine);

		detailSheet.getRow(3).getCell(3).setCellValue(qcData.getCustomerName());
		
		//这里的值是和上面相同 但打印的东西确实放在正中央
		detailSheet.getRow(3).getCell(10).setCellValue(qcData.getWbs());

		detailSheet.getRow(4).getCell(3).setCellValue(qcData.getCode());

		detailSheet.getRow(4).getCell(10).setCellValue(qcData.getBreakersn().trim());// 断路器出场编号

		setCheckResult(detailSheet, 6, "1.1", qcData, centerstyle);
		setCheckResult(detailSheet, 7, "2.1", qcData, centerstyle);
		setCheckResult(detailSheet, 8, "3.1", qcData, centerstyle);
		setCheckResult(detailSheet, 9, "3.4", qcData, centerstyle);

		setCheckResult(detailSheet, 11, "4.1", qcData, centerstyle);
		setCheckResult(detailSheet, 12, "5.1", qcData, centerstyle);
		setCheckResult(detailSheet, 13, "13.1", qcData, centerstyle);
		setCheckResult(detailSheet, 15,"6.1",qcData,centerstyle);
		fillBreakerVacums(detailSheet,combineType,qcData.getBreakerList());
        fillJixieUnitV(detailSheet,combineType,qcData.getJixieList(),qcData.getJixieCheck());

//        
        fillJixieUnitC(detailSheet,combineType,qcData.getJixieList(),qcData.getJixieCheck());
//        
        fillResistant(detailSheet,  qcData.getJixieList(),qcData.getJixieCheck());//主回路电阻测量
//        
//        setCheckResult2(detailSheet, 27,"12.1",qcData,centerstyle);
        setCheckResult2(detailSheet, 21,"14.1",qcData,centerstyle);
        setCheckResult2(detailSheet, 27,"10.1",qcData,centerstyle);
        setCheckResultTextValue(detailSheet, 27,7,"10.1",qcData,centerstyle);
        setCheckResultTextValue(detailSheet, 27,10,"10.2",qcData,centerstyle);
        //这里是没有数据的 将需要每个数据进行对应 关于相关经验设计
        //让自己冷静下来 保持专注
        fillHijian(detailSheet,qcData.getHejian());
//        
//        
        fillNaiya(detailSheet,qcData.getNaiyadata());
        
        detailSheet.getRow(45).getCell(3).setCellValue(qcData.getCustomerName());//工程名称
        detailSheet.getRow(45).getCell(10).setCellValue(qcData.getWbs());//工程编号
        detailSheet.getRow(46).getCell(10).setCellValue(qcData.getBreakersn().trim());//断路器出场编号
        
		/********* 写到网页，提供下载 ****/
		ServletOutputStream out = response.getOutputStream();
		workbook.write(out);

		out.close();
	}

	private void fillNaiya(Sheet detailSheet, NaiyaData naiyaData) {
		if(naiyaData==null)return;
		System.out.println("excel naiya input="+naiyaData.getJufangA()+ ","+naiyaData.getJufangB());
		CellStyle cellStyle=detailSheet.getRow(29).getCell(6).getCellStyle();
		cellStyle.setAlignment(HorizontalAlignment.CENTER);
		cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
		detailSheet.getRow(29).getCell(8).setCellStyle(cellStyle);
		detailSheet.getRow(29).getCell(8).setCellValue(naiyaData.getNaiya1A()+"kV");
		detailSheet.getRow(29).getCell(9).setCellStyle(cellStyle);
		detailSheet.getRow(29).getCell(9).setCellValue(naiyaData.getNaiya1B()+"kV");
		detailSheet.getRow(29).getCell(10).setCellStyle(cellStyle);
		detailSheet.getRow(29).getCell(10).setCellValue(naiyaData.getNaiya1C()+"kV");
		detailSheet.getRow(30).getCell(8).setCellStyle(cellStyle);
		detailSheet.getRow(30).getCell(8).setCellValue(naiyaData.getNaiya2A()+"kV");
		detailSheet.getRow(30).getCell(9).setCellStyle(cellStyle);
		detailSheet.getRow(30).getCell(9).setCellValue(naiyaData.getNaiya2B()+"kV");
		detailSheet.getRow(30).getCell(10).setCellStyle(cellStyle);
		detailSheet.getRow(30).getCell(10).setCellValue(naiyaData.getNaiya2C()+"kV");
		detailSheet.getRow(31).getCell(8).setCellStyle(cellStyle);
		detailSheet.getRow(31).getCell(8).setCellValue(naiyaData.getNaiya3A()+"kV");
		detailSheet.getRow(31).getCell(9).setCellStyle(cellStyle);
		detailSheet.getRow(31).getCell(9).setCellValue(naiyaData.getNaiya3B()+"kV");
		detailSheet.getRow(31).getCell(10).setCellStyle(cellStyle);
		detailSheet.getRow(31).getCell(10).setCellValue(naiyaData.getNaiya3C()+"kV");
		detailSheet.getRow(32).getCell(8).setCellStyle(cellStyle);
		detailSheet.getRow(32).getCell(8).setCellValue(naiyaData.getNaiya4A()+"kV");
		detailSheet.getRow(32).getCell(9).setCellStyle(cellStyle);
		detailSheet.getRow(32).getCell(9).setCellValue(naiyaData.getNaiya4B()+"kV");
		detailSheet.getRow(32).getCell(10).setCellStyle(cellStyle);
		detailSheet.getRow(32).getCell(10).setCellValue(naiyaData.getNaiya4C()+"kV");
//		
		detailSheet.getRow(28).getCell(11).setCellValue("OK");
		detailSheet.getRow(28).getCell(12).setCellValue(naiyaData.getChecker());
		if(!StringUtils.isBlank(naiyaData.getChecktime())){
			detailSheet.getRow(28).getCell(13).setCellValue(naiyaData.getChecktime().toString().substring(0,10));
		}
//		detailSheet.getRow(28).getCell(19).setCellValue(naiyaData.getApprover());
//		
		
		
		detailSheet.getRow(33).getCell(11).setCellValue("OK");
		detailSheet.getRow(33).getCell(12).setCellValue(naiyaData.getChecker());
		if(!StringUtils.isBlank(naiyaData.getChecktime())){
			detailSheet.getRow(33).getCell(13).setCellValue(naiyaData.getChecktime().toString().substring(0,10));
		}
//		detailSheet.getRow(33).getCell(19).setCellValue(naiyaData.getApprover());
		
		detailSheet.getRow(34).getCell(8).setCellValue(naiyaData.getJufangA());
		detailSheet.getRow(34).getCell(9).setCellValue(naiyaData.getJufangB());
		detailSheet.getRow(34).getCell(10).setCellValue(naiyaData.getJufangC());
		
		
		
		
	}
	private void setCheckResultTextValue(Sheet detailSheet, int rowIndex, int colIndex, String seqCode, QaReportData qcData,
			CellStyle centerstyle) {
		if(qcData.getChecklist().get(seqCode)==null) {
			System.out.println("check item "+seqCode + " is null");
			return;
		}
	    //detailSheet.getRow(rowIndex).getCell(16).setCellStyle(cellStyle);
	    detailSheet.getRow(rowIndex).getCell(colIndex).setCellValue(qcData.getChecklist().get(seqCode).getTextvalue());
	    
		
	}
	private void fillHijian(Sheet detailSheet, HeJianData hejian) {
		if(hejian==null)return;
//		System.err.println("密封试验-氦检："+hejian.getRecordv());
		detailSheet.getRow(26).getCell(9).setCellValue(hejian.getRecordv());
		detailSheet.getRow(26).getCell(11).setCellValue("OK");
		detailSheet.getRow(26).getCell(12).setCellValue(hejian.getChecker());
		if(!StringUtils.isBlank(hejian.getChecktime())){
			detailSheet.getRow(26).getCell(13).setCellValue(hejian.getChecktime().toString().substring(0, 10));
		}
//		detailSheet.getRow(26).getCell(14).setCellValue(hejian.getApprover());
		
	}
	/*
	 
	B20_015_01  2单元A相 触头开距
	
	B20_012_01  2单元A 相 超行程
	
   B21_006_01  2 单元A相分闸速度
   
   	B20_006_01  2 单元A相合闸速度
   
   	B21_003_01   2单元A相分闸时间
   	***A-B-C**
	B20_003_01  2单元A相合闸时间
	
	***A-B-C***
	B21_021_01  2单元A相分闸反弹幅度
	
	****A-B-C ***
	*B20_024_01 2单元分闸反弹时间
	*
	*****三相***
	B20_030_01 2单元合闸同期性
	***三相***
	B21_030_01 2单元分闸同期性
	
	**/
	private void fillJixieUnitV(Sheet detailSheet, String combineType ,Hashtable<String,String> jixieList, JixieCheck jixieCheck) {
		/***A --1 unit B--2 unit 3,4 ***/
		if(jixieList==null)return;
		if(combineType.length()>=1 && combineType.charAt(0)==86)
		setJixieColumnsUnitV(detailSheet,"A",jixieList,11);
		if(combineType.length()>=2 && combineType.charAt(1)==86)
		setJixieColumnsUnitV(detailSheet,"B",jixieList,11);
		if(combineType.length()>=3 && combineType.charAt(2)==86)
		setJixieColumnsUnitV(detailSheet,"C",jixieList,11);
		if(combineType.length()>=4 &&  combineType.charAt(3)==86)
		setJixieColumnsUnitV(detailSheet,"D",jixieList,11);

		
	}
	//主回路电阻测量
	private void setJixieColumnsUnitV(Sheet detailSheet, String seqInGy, Hashtable<String, String> jixieList, int fromColumn) {
		fillJixieCellUnitV(54,detailSheet,fromColumn,seqInGy,jixieList,"20_015_01");
		fillJixieCellUnitV(54,detailSheet,fromColumn+1,seqInGy,jixieList,"20_016_01");
		fillJixieCellUnitV(54,detailSheet,fromColumn+2,seqInGy,jixieList,"20_017_01");
		
		fillJixieCellUnitV(55,detailSheet,fromColumn,seqInGy,jixieList,"20_012_01");
		fillJixieCellUnitV(55,detailSheet,fromColumn+1,seqInGy,jixieList,"20_013_01");
		fillJixieCellUnitV(55,detailSheet,fromColumn+2,seqInGy,jixieList,"20_014_01");
		
		fillJixieCellUnitV(56,detailSheet,fromColumn,seqInGy,jixieList,"20_024_01");
		fillJixieCellUnitV(56,detailSheet,fromColumn+1,seqInGy,jixieList,"20_025_01");
		fillJixieCellUnitV(56,detailSheet,fromColumn+2,seqInGy,jixieList,"20_026_01");
		
		fillJixieCellUnitV(57,detailSheet,fromColumn,seqInGy,jixieList,"20_003_01");
		fillJixieCellUnitV(57,detailSheet,fromColumn+1,seqInGy,jixieList,"20_004_01");
		fillJixieCellUnitV(57,detailSheet,fromColumn+2,seqInGy,jixieList,"20_005_01");
		
		fillJixieCellUnitV(58,detailSheet,fromColumn,seqInGy,jixieList,"21_003_01");
		fillJixieCellUnitV(58,detailSheet,fromColumn+1,seqInGy,jixieList,"21_004_01");
		fillJixieCellUnitV(58,detailSheet,fromColumn+2,seqInGy,jixieList,"21_005_01");
		
		
		fillJixieCellUnitV(59,detailSheet,fromColumn,seqInGy,jixieList,"20_006_01");
		fillJixieCellUnitV(59,detailSheet,fromColumn+1,seqInGy,jixieList,"20_007_01");
		fillJixieCellUnitV(59,detailSheet,fromColumn+2,seqInGy,jixieList,"20_008_01");
		
		fillJixieCellUnitV(60,detailSheet,fromColumn,seqInGy,jixieList,"21_006_01");
		fillJixieCellUnitV(60,detailSheet,fromColumn+1,seqInGy,jixieList,"21_007_01");
		fillJixieCellUnitV(60,detailSheet,fromColumn+2,seqInGy,jixieList,"21_008_01");
		
		fillJixieCellUnitV(61,detailSheet,fromColumn,seqInGy,jixieList,"21_021_01");
		fillJixieCellUnitV(61,detailSheet,fromColumn+1,seqInGy,jixieList,"21_022_01");
		fillJixieCellUnitV(61,detailSheet,fromColumn+2,seqInGy,jixieList,"21_023_01");
		
		fillJixieCellUnitV(62,detailSheet,fromColumn,seqInGy,jixieList,"20_030_01");
		fillJixieCellUnitV(62,detailSheet,fromColumn+1,seqInGy,jixieList,"20_030_01");
		fillJixieCellUnitV(62,detailSheet,fromColumn+2,seqInGy,jixieList,"20_030_01");
		
		fillJixieCellUnitV(63,detailSheet,fromColumn,seqInGy,jixieList,"21_030_01");
		fillJixieCellUnitV(63,detailSheet,fromColumn+1,seqInGy,jixieList,"21_030_01");
		fillJixieCellUnitV(63,detailSheet,fromColumn+2,seqInGy,jixieList,"21_030_01");
		
	}
	private void fillJixieCellUnitV(int rowIndex, Sheet detailSheet, int columnIndex, String seqInGy,
			Hashtable<String, String> jixieList, String recordId) {
		recordId=seqInGy+recordId;
		String v= jixieList.get(recordId);
		System.out.println(recordId + ","+v);
		if(v!=null) {
			detailSheet.getRow(rowIndex).getCell(columnIndex).setCellValue(v);
			
		}
		
	}
	
	private void fillJixieUnitC(Sheet detailSheet, String combineType ,Hashtable<String,String> jixieList, JixieCheck jixieCheck) {
		/***A --1 unit B--2 unit 3,4 ***/
		System.err.println("0001:"+combineType);
		if(combineType.length()>=1 && combineType.charAt(0)==67) {
			fillJixieCellUnitC(detailSheet,"A",jixieList,7);
		}
		if(combineType.length()>=2 && combineType.charAt(1)==67) {
			fillJixieCellUnitC(detailSheet,"B",jixieList,8);
		}
		if(combineType.length()>=3 && combineType.charAt(2)==67) {
			fillJixieCellUnitC(detailSheet,"C",jixieList,9);
		}
		if(combineType.length()>=4 && combineType.charAt(3)==67) {
			fillJixieCellUnitC(detailSheet,"D",jixieList,10);
		}
		
		detailSheet.getRow(23).getCell(11).setCellValue("OK");
		if(!StringUtils.isBlank(jixieCheck.getChecker())){
			detailSheet.getRow(23).getCell(12).setCellValue(jixieCheck.getChecker());
		}
		if(!StringUtils.isBlank(jixieCheck.getChecktime())){
			detailSheet.getRow(23).getCell(13).setCellValue(jixieCheck.getChecktime().toString().substring(0, 10));
		}
//		detailSheet.getRow(25).getCell(19).setCellValue(jixieCheck.getApprover());
		
	}
	
	private void fillJixieCellUnitC(Sheet detailSheet, String unitSeqInGY, Hashtable<String, String> jixieList, int columnIndex) {
		String recordId= unitSeqInGY+"20_030_01";
		String v=jixieList.get(recordId);
		if(v!=null) {
			detailSheet.getRow(24).getCell(columnIndex).setCellValue(v);
		}
		recordId= unitSeqInGY+"21_030_01";
		v=jixieList.get(recordId);
		if(v!=null) {
			detailSheet.getRow(25).getCell(columnIndex).setCellValue(v);
		}
		
	}
	/***fill main resistent **/
	private void fillResistant(Sheet detailSheet, Hashtable<String,String> jixieList, JixieCheck jixieCheck) {
		fillResistantsCellUnit(detailSheet,jixieList,"A33_002_01",17,8);
		fillResistantsCellUnit(detailSheet,jixieList,"A33_003_01",17,9);
		fillResistantsCellUnit(detailSheet,jixieList,"A33_004_01",17,10);
//		
		fillResistantsCellUnit(detailSheet,jixieList,"B33_002_01",18,8);
		fillResistantsCellUnit(detailSheet,jixieList,"B33_003_01",18,9);
		fillResistantsCellUnit(detailSheet,jixieList,"B33_004_01",18,10);
		
		fillResistantsCellUnit(detailSheet,jixieList,"C33_002_01",19,8);
		fillResistantsCellUnit(detailSheet,jixieList,"C33_003_01",19,9);
		fillResistantsCellUnit(detailSheet,jixieList,"C33_004_01",19,10);
		
		fillResistantsCellUnit(detailSheet,jixieList,"D33_002_01",20,8);
		fillResistantsCellUnit(detailSheet,jixieList,"D33_003_01",20,9);
		fillResistantsCellUnit(detailSheet,jixieList,"D33_004_01",20,10);
		
		detailSheet.getRow(16).getCell(11).setCellValue("OK");
		if(!StringUtils.isBlank(jixieCheck.getChecker())){
			detailSheet.getRow(16).getCell(12).setCellValue(jixieCheck.getChecker());//这个一直没数据
		}
		if(!StringUtils.isBlank(jixieCheck.getChecktime())){
			detailSheet.getRow(16).getCell(13).setCellValue(jixieCheck.getChecktime().toString().substring(0, 10));
		}	
//		detailSheet.getRow(16).getCell(14).setCellValue(jixieCheck.getApprover());
		
	}
	
	private void fillResistantsCellUnit(Sheet detailSheet,  Hashtable<String, String> jixieList,String recordId,int rowIndex, int columnIndex) {
		
		String v=jixieList.get(recordId);
		if(v!=null) {
			detailSheet.getRow(rowIndex).getCell(columnIndex).setCellValue(v);
		}
		
		
	}
	/*** 
	 * 
	 * @param detailSheet
	 * @param combineType :D C V 
	 * @param breakerList
	 */
	
	
	private void fillBreakerVacums(Sheet detailSheet,String combineType, List<ProductPlanBreaker> breakerList) {
		int i=0;
		int columIndex=0;
		
		
		for( int ci=0;ci<combineType.length();ci++ ) {
			
			if(combineType.charAt(ci)!=86)continue;
			
			//真空
			if(StringUtils.isNotBlank(breakerList.get(i).getAsn())){
				detailSheet.getRow(50).getCell(5).setCellValue(breakerList.get(i).getAsn());
			}
			if(StringUtils.isNotBlank(breakerList.get(i).getBsn())){
				detailSheet.getRow(50).getCell(8).setCellValue(breakerList.get(i).getBsn());
			}
			if(StringUtils.isNotBlank(breakerList.get(i).getCsn())){
				detailSheet.getRow(50).getCell(11).setCellValue(breakerList.get(i).getCsn());
			}
			
			/**add vacumm breaker **/
			i=i+1;
			
		}
		
	}
	
	private void setCheckResult(Sheet detailSheet, int rowIndex,String seqCode,QaReportData qcData,CellStyle cellStyle) {
		if(qcData.getChecklist().get(seqCode)==null)return;
			if(!StringUtils.isBlank(qcData.getChecklist().get(seqCode).getResult())){
				detailSheet.getRow(rowIndex).getCell(10).setCellValue(qcData.getChecklist().get(seqCode).getResult());
			}
		    if (!StringUtils.isBlank(qcData.getChecklist().get(seqCode).getChecker())) {
		    	detailSheet.getRow(rowIndex).getCell(11).setCellValue(qcData.getChecklist().get(seqCode).getChecker());
		    }
		    if(!StringUtils.isBlank(qcData.getChecklist().get(seqCode).getCheckdate())){
		    	detailSheet.getRow(rowIndex).getCell(12).setCellValue(qcData.getChecklist().get(seqCode).getCheckdate().toString().substring(0, 10));
		    }
		    if (!StringUtils.isBlank(qcData.getChecklist().get(seqCode).getApprover())) {
		    	detailSheet.getRow(rowIndex).getCell(13).setCellValue(qcData.getChecklist().get(seqCode).getApprover());
		    }
	}
	
	private void setCheckResult2(Sheet detailSheet, int rowIndex,String seqCode,QaReportData qcData,CellStyle cellStyle) {
		if (qcData.getChecklist().get(seqCode) == null)
			return;
		if (!StringUtils.isBlank(qcData.getChecklist().get(seqCode).getResult())) {
			detailSheet.getRow(rowIndex).getCell(11).setCellValue(qcData.getChecklist().get(seqCode).getResult());
		}
		if (!StringUtils.isBlank(qcData.getChecklist().get(seqCode).getChecker())) {
			detailSheet.getRow(rowIndex).getCell(12).setCellValue(qcData.getChecklist().get(seqCode).getChecker());
		}
		if (!StringUtils.isBlank(qcData.getChecklist().get(seqCode).getCheckdate())) {
			detailSheet.getRow(rowIndex).getCell(13).setCellValue(qcData.getChecklist().get(seqCode).getCheckdate().toString().substring(0, 10));
		}
//		    detailSheet.getRow(rowIndex).getCell(13).setCellValue(qcData.getChecklist().get(seqCode).getApprover());
	}

}
