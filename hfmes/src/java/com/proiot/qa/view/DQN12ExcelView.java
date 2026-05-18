package com.proiot.qa.view;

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

public class DQN12ExcelView extends AbstractXlsxView implements View {

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		QaReportData qcData= (QaReportData)model.get("qcData");
		String combineType=(String)model.get("combineType");
		String orginalCombine=combineType;
		combineType=combineType.toUpperCase();
		combineType=combineType.replace("PT", "");
		combineType=combineType.replace("N", "");
		
		String outputFileName="qc-"+qcData.getCode()+".xlsx";
		
		response.setHeader("Content-Disposition","attachment;filename="+outputFileName);
		
		
		
        
		String fpath=(String) model.get("tempplatepath");
		
		 
		File fi=new File(fpath);  
       
        
        
        workbook =WorkbookFactory.create(fi); ;  
        
        CellStyle centerstyle = workbook.createCellStyle();
        centerstyle.setAlignment(HorizontalAlignment.CENTER  );
        centerstyle.setVerticalAlignment(VerticalAlignment.CENTER);
       
        Sheet  detailSheet = workbook.getSheetAt(0);
       
        
        detailSheet.getRow(1).getCell(1).setCellValue(qcData.getWbs());
       
        detailSheet.getRow(2).getCell(1).setCellValue(qcData.getCustomerName());
        detailSheet.getRow(2).getCell(16).setCellValue("组合方案 Combination scheme:"+orginalCombine);
        
        detailSheet.getRow(3).getCell(1).setCellValue(qcData.getCode());
        
        detailSheet.getRow(3).getCell(4).setCellValue("断路器出厂编号(VCB serial Number):"+qcData.getBreakersn());
        
       setCheckResult(detailSheet, 5,"1.1",qcData,centerstyle);
        
        setCheckResult(detailSheet, 6,"2.1",qcData,centerstyle);
        setCheckResult(detailSheet, 7,"2.2",qcData,centerstyle);
        setCheckResult(detailSheet, 8,"2.3",qcData,centerstyle);
        
        setCheckResult(detailSheet, 9,"3.1",qcData,centerstyle);
        setCheckResult(detailSheet, 10,"3.2",qcData,centerstyle);
        setCheckResult(detailSheet, 11,"3.3",qcData,centerstyle);
        setCheckResult(detailSheet, 12,"3.4",qcData,centerstyle);
        setCheckResult(detailSheet, 13,"3.5",qcData,centerstyle);
        setCheckResult(detailSheet, 14,"3.6",qcData,centerstyle);
        
        setCheckResult(detailSheet, 15,"4.1",qcData,centerstyle);
        setCheckResult(detailSheet, 16,"4.2",qcData,centerstyle);
        setCheckResult(detailSheet, 17,"4.3",qcData,centerstyle);
        setCheckResult(detailSheet, 18,"4.4",qcData,centerstyle);
        
        setCheckResult(detailSheet, 19,"5.1",qcData,centerstyle);
        setCheckResult(detailSheet, 20,"5.2",qcData,centerstyle);
    
        
        setCheckResult(detailSheet, 22,"6.1",qcData,centerstyle);
        
        fillJixieUnitC(detailSheet,combineType,qcData.getJixieList(),qcData.getJixieCheck());
        
       
        
       // fillBreakerVacums(detailSheet,qcData.getBreakerList());
      // fillJixieUnitV(detailSheet,combineType,qcData.getJixieList(),qcData.getJixieCheck());
        
    
        
        fillJixieUnitC(detailSheet,combineType,qcData.getJixieList(),qcData.getJixieCheck());
        
        fillResistant(detailSheet,  qcData.getJixieList(),qcData.getJixieCheck());
        
        fillHijian(detailSheet,qcData.getHejian());
        setCheckResult(detailSheet, 32,"10.1",qcData,centerstyle);
        setCheckResultTextValue(detailSheet, 32,4,"10.1",qcData,centerstyle);
        setCheckResultTextValue(detailSheet, 32,10,"10.2",qcData,centerstyle);
        
        
        
        fillNaiya(detailSheet,qcData.getNaiyadata());
        
        /******写到文件****/
       // FileOutputStream out = new FileOutputStream("/Users/raohanmin/Documents/quangxiang/taikai/test1.xls");  
        /*********写到网页，提供下载****/
       ServletOutputStream out=  response.getOutputStream() ;
        workbook.write(out);  
        
        out.close();  
	}
	private void fillNaiya(Sheet detailSheet, NaiyaData naiyaData) {
		if(naiyaData==null)return;
		System.out.println("excel naiya input="+naiyaData.getJufangA()+ ","+naiyaData.getJufangB());
		detailSheet.getRow(37).getCell(7).setCellValue(naiyaData.getJufangA());
		detailSheet.getRow(37).getCell(10).setCellValue(naiyaData.getJufangB());
		detailSheet.getRow(37).getCell(13).setCellValue(naiyaData.getJufangC());
		
		detailSheet.getRow(36).getCell(16).setCellValue("OK");
		detailSheet.getRow(36).getCell(17).setCellValue(naiyaData.getChecker());
		detailSheet.getRow(36).getCell(18).setCellValue(naiyaData.getChecktime());
		detailSheet.getRow(36).getCell(19).setCellValue(naiyaData.getApprover());
		
		
		
		
		
		CellStyle cellStyle=detailSheet.getRow(35).getCell(4).getCellStyle();
		cellStyle.setAlignment(HorizontalAlignment.CENTER);
		cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
	    
		System.out.println("excel naiya input="+naiyaData.getJufangA()+ ","+naiyaData.getJufangB());
		detailSheet.getRow(35).getCell(4).setCellStyle(cellStyle);
		detailSheet.getRow(35).getCell(4).setCellValue(naiyaData.getNaiya1A());
		detailSheet.getRow(35).getCell(5).setCellStyle(cellStyle);
		detailSheet.getRow(35).getCell(5).setCellValue(naiyaData.getNaiya1C());
		detailSheet.getRow(35).getCell(6).setCellStyle(cellStyle);
		detailSheet.getRow(35).getCell(6).setCellValue(naiyaData.getNaiya1B());
		detailSheet.getRow(35).getCell(7).setCellStyle(cellStyle);
		detailSheet.getRow(35).getCell(7).setCellValue(naiyaData.getNaiya2A());
		detailSheet.getRow(35).getCell(8).setCellStyle(cellStyle);
		detailSheet.getRow(35).getCell(8).setCellValue(naiyaData.getNaiya2B());
		detailSheet.getRow(35).getCell(9).setCellStyle(cellStyle);
		detailSheet.getRow(35).getCell(9).setCellValue(naiyaData.getNaiya2C());
		detailSheet.getRow(35).getCell(10).setCellStyle(cellStyle);
		detailSheet.getRow(35).getCell(10).setCellValue(naiyaData.getNaiya3A());
		detailSheet.getRow(35).getCell(11).setCellStyle(cellStyle);
		detailSheet.getRow(35).getCell(11).setCellValue(naiyaData.getNaiya3B());
		detailSheet.getRow(35).getCell(12).setCellStyle(cellStyle);
		detailSheet.getRow(35).getCell(12).setCellValue(naiyaData.getNaiya3C());
		detailSheet.getRow(35).getCell(13).setCellStyle(cellStyle);
		detailSheet.getRow(35).getCell(13).setCellValue(naiyaData.getNaiya4A());
		detailSheet.getRow(35).getCell(14).setCellStyle(cellStyle);
		detailSheet.getRow(35).getCell(14).setCellValue(naiyaData.getNaiya4B());
		detailSheet.getRow(35).getCell(15).setCellStyle(cellStyle);
		detailSheet.getRow(35).getCell(15).setCellValue(naiyaData.getNaiya4C());
		
		
		detailSheet.getRow(33).getCell(16).setCellValue("OK");
		detailSheet.getRow(33).getCell(17).setCellValue(naiyaData.getChecker());
		detailSheet.getRow(33).getCell(18).setCellValue(naiyaData.getChecktime());
		detailSheet.getRow(33).getCell(19).setCellValue(naiyaData.getApprover());
		
		
		
		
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
		detailSheet.getRow(31).getCell(4).setCellValue(hejian.getRecordv());
		detailSheet.getRow(31).getCell(16).setCellValue("OK");
		detailSheet.getRow(31).getCell(17).setCellValue(hejian.getChecker());
		detailSheet.getRow(31).getCell(18).setCellValue(hejian.getChecktime());
		detailSheet.getRow(31).getCell(19).setCellValue(hejian.getApprover());
		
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
		setJixieColumnsUnitV(detailSheet,"A",jixieList,4);
		if(combineType.length()>=2 && combineType.charAt(1)==86)
		setJixieColumnsUnitV(detailSheet,"B",jixieList,7);
		if(combineType.length()>=3 && combineType.charAt(2)==86)
		setJixieColumnsUnitV(detailSheet,"C",jixieList,10);
		if(combineType.length()>=4 &&  combineType.charAt(3)==86)
		setJixieColumnsUnitV(detailSheet,"D",jixieList,13);
		
		detailSheet.getRow(31).getCell(16).setCellValue("OK");
		detailSheet.getRow(31).getCell(17).setCellValue(jixieCheck.getChecker());
		detailSheet.getRow(31).getCell(18).setCellValue(jixieCheck.getChecktime());
		detailSheet.getRow(31).getCell(19).setCellValue(jixieCheck.getChecker());
		
	}

	private void setJixieColumnsUnitV(Sheet detailSheet, String seqInGy, Hashtable<String, String> jixieList, int fromColumn) {
		fillJixieCellUnitV(33,detailSheet,fromColumn,seqInGy,jixieList,"20_015_01");
		fillJixieCellUnitV(33,detailSheet,fromColumn+1,seqInGy,jixieList,"20_016_01");
		fillJixieCellUnitV(33,detailSheet,fromColumn+2,seqInGy,jixieList,"20_017_01");
		
		fillJixieCellUnitV(34,detailSheet,fromColumn,seqInGy,jixieList,"20_012_01");
		fillJixieCellUnitV(34,detailSheet,fromColumn+1,seqInGy,jixieList,"20_013_01");
		fillJixieCellUnitV(34,detailSheet,fromColumn+2,seqInGy,jixieList,"20_014_01");
		
		fillJixieCellUnitV(35,detailSheet,fromColumn,seqInGy,jixieList,"21_006_01");
		fillJixieCellUnitV(35,detailSheet,fromColumn+1,seqInGy,jixieList,"21_007_01");
		fillJixieCellUnitV(35,detailSheet,fromColumn+2,seqInGy,jixieList,"21_008_01");
		
		fillJixieCellUnitV(36,detailSheet,fromColumn,seqInGy,jixieList,"20_006_01");
		fillJixieCellUnitV(36,detailSheet,fromColumn+1,seqInGy,jixieList,"20_007_01");
		fillJixieCellUnitV(36,detailSheet,fromColumn+2,seqInGy,jixieList,"20_008_01");
		
		fillJixieCellUnitV(37,detailSheet,fromColumn,seqInGy,jixieList,"21_003_01");
		fillJixieCellUnitV(37,detailSheet,fromColumn+1,seqInGy,jixieList,"21_004_01");
		fillJixieCellUnitV(37,detailSheet,fromColumn+2,seqInGy,jixieList,"21_005_01");
		
		fillJixieCellUnitV(38,detailSheet,fromColumn,seqInGy,jixieList,"20_003_01");
		fillJixieCellUnitV(38,detailSheet,fromColumn+1,seqInGy,jixieList,"20_004_01");
		fillJixieCellUnitV(38,detailSheet,fromColumn+2,seqInGy,jixieList,"20_005_01");
		
		fillJixieCellUnitV(39,detailSheet,fromColumn,seqInGy,jixieList,"21_030_01");
		fillJixieCellUnitV(39,detailSheet,fromColumn+1,seqInGy,jixieList,"21_030_01");
		fillJixieCellUnitV(39,detailSheet,fromColumn+2,seqInGy,jixieList,"21_030_01");
		
		fillJixieCellUnitV(40,detailSheet,fromColumn,seqInGy,jixieList,"20_030_01");
		fillJixieCellUnitV(40,detailSheet,fromColumn+1,seqInGy,jixieList,"20_030_01");
		fillJixieCellUnitV(40,detailSheet,fromColumn+2,seqInGy,jixieList,"20_030_01");
		
		fillJixieCellUnitV(41,detailSheet,fromColumn,seqInGy,jixieList,"21_021_01");
		fillJixieCellUnitV(41,detailSheet,fromColumn+1,seqInGy,jixieList,"21_022_01");
		fillJixieCellUnitV(41,detailSheet,fromColumn+2,seqInGy,jixieList,"21_023_01");
		
		fillJixieCellUnitV(42,detailSheet,fromColumn,seqInGy,jixieList,"20_024_01");
		fillJixieCellUnitV(42,detailSheet,fromColumn+1,seqInGy,jixieList,"20_025_01");
		fillJixieCellUnitV(42,detailSheet,fromColumn+2,seqInGy,jixieList,"20_026_01");
		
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
		if(combineType.length()>=1 && combineType.charAt(0)==67) {
			fillJixieCellUnitC(detailSheet,"A",jixieList,4);
		}
		if(combineType.length()>=2 && combineType.charAt(1)==67) {
			fillJixieCellUnitC(detailSheet,"B",jixieList,7);
		}
		if(combineType.length()>=3 && combineType.charAt(2)==67) {
			fillJixieCellUnitC(detailSheet,"C",jixieList,10);
		}
		if(combineType.length()>=4 && combineType.charAt(3)==67) {
			fillJixieCellUnitC(detailSheet,"D",jixieList,13);
		}
		
		detailSheet.getRow(23).getCell(16).setCellValue("OK");
		detailSheet.getRow(23).getCell(17).setCellValue(jixieCheck.getChecker());
		detailSheet.getRow(23).getCell(18).setCellValue(jixieCheck.getChecktime());
		detailSheet.getRow(23).getCell(19).setCellValue(jixieCheck.getChecker());
		
	}
	
	private void fillJixieCellUnitC(Sheet detailSheet, String unitSeqInGY, Hashtable<String, String> jixieList, int columnIndex) {
		String recordId= unitSeqInGY+"20_030_01";
		String v=jixieList.get(recordId);
		if(v!=null) {
			detailSheet.getRow(25).getCell(columnIndex).setCellValue(v);
		}
		recordId= unitSeqInGY+"21_030_01";
		v=jixieList.get(recordId);
		if(v!=null) {
			detailSheet.getRow(26).getCell(columnIndex).setCellValue(v);
		}
		
	}
	/***fill main resistent **/
	private void fillResistant(Sheet detailSheet, Hashtable<String,String> jixieList, JixieCheck jixieCheck) {
		
		fillResistantsCellUnit(detailSheet,jixieList,"A33_002_01",28,4);
		fillResistantsCellUnit(detailSheet,jixieList,"A33_003_01",28,7);
		fillResistantsCellUnit(detailSheet,jixieList,"A33_004_01",28,10);
		
		fillResistantsCellUnit(detailSheet,jixieList,"B33_002_01",29,4);
		fillResistantsCellUnit(detailSheet,jixieList,"B33_003_01",29,7);
		fillResistantsCellUnit(detailSheet,jixieList,"B33_004_01",29,10);
		
		
		fillResistantsCellUnit(detailSheet,jixieList,"C33_002_01",30,4);
		fillResistantsCellUnit(detailSheet,jixieList,"C33_003_01",30,7);
		fillResistantsCellUnit(detailSheet,jixieList,"C33_004_01",30,10);
		
		fillResistantsCellUnit(detailSheet,jixieList,"D33_002_01",31,4);
		fillResistantsCellUnit(detailSheet,jixieList,"D33_003_01",31,7);
		fillResistantsCellUnit(detailSheet,jixieList,"D33_004_01",31,10);
		
		detailSheet.getRow(26).getCell(16).setCellValue("OK");
		detailSheet.getRow(26).getCell(17).setCellValue(jixieCheck.getChecker());
		detailSheet.getRow(26).getCell(18).setCellValue(jixieCheck.getChecktime());
		detailSheet.getRow(26).getCell(19).setCellValue(jixieCheck.getApprover());
		
	}
	
	private void fillResistantsCellUnit(Sheet detailSheet,  Hashtable<String, String> jixieList,String recordId,int rowIndex, int columnIndex) {
		
		String v=jixieList.get(recordId);
		if(v!=null) {
			detailSheet.getRow(rowIndex).getCell(columnIndex).setCellValue(v);
		}
		
		
	}
	private void fillBreakerVacums(Sheet detailSheet, List<ProductPlanBreaker> breakerList) {
		int i=0;
		int columIndex=0;
		for(ProductPlanBreaker breaker:breakerList) {
			if(i==0)columIndex=4;
			if(i==1)columIndex=7;
			if(i==2)columIndex=10;
			if(i==3)columIndex=13;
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

	private void setCheckResult(Sheet detailSheet, int rowIndex,String seqCode,QaReportData qcData,CellStyle cellStyle) {
		    if(qcData.getChecklist().get(seqCode)==null)return;
		    //detailSheet.getRow(rowIndex).getCell(16).setCellStyle(cellStyle);
		    detailSheet.getRow(rowIndex).getCell(16).setCellValue(qcData.getChecklist().get(seqCode).getResult());
		    //detailSheet.getRow(rowIndex).getCell(17).setCellStyle(cellStyle);
		    detailSheet.getRow(rowIndex).getCell(17).setCellValue(qcData.getChecklist().get(seqCode).getChecker());
		    //detailSheet.getRow(rowIndex).getCell(18).setCellStyle(cellStyle);
		    detailSheet.getRow(rowIndex).getCell(18).setCellValue(qcData.getChecklist().get(seqCode).getCheckdate());
		    //detailSheet.getRow(rowIndex).getCell(19).setCellStyle(cellStyle);
		    detailSheet.getRow(rowIndex).getCell(19).setCellValue(qcData.getChecklist().get(seqCode).getApprover());
	        
	}

}
