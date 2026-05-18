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

public class DQS12ExcelView extends AbstractXlsxView implements View {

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
        
        setCheckResult(detailSheet, 22,"4.1",qcData,centerstyle);
        setCheckResult(detailSheet, 23,"4.2",qcData,centerstyle);
        setCheckResult(detailSheet, 24,"4.3",qcData,centerstyle);
        setCheckResult(detailSheet, 25,"4.4",qcData,centerstyle);
        
        setCheckResult(detailSheet, 26,"5.1",qcData,centerstyle);
        setCheckResult(detailSheet, 27,"5.2",qcData,centerstyle);
       // setCheckResult(detailSheet, 28,"5.3",qcData,centerstyle);
       
        
        
        setCheckResult(detailSheet, 29,"6.1",qcData,centerstyle);
        setCheckResult(detailSheet, 30,"7.1",qcData,centerstyle);
        
        fillBreakerVacums(detailSheet,combineType,qcData.getBreakerList());
        fillJixieUnitV(detailSheet,combineType,qcData.getJixieList(),qcData.getJixieCheck());
        
        setCheckResult(detailSheet, 43,"8.2.1",qcData,centerstyle);
        setCheckResult(detailSheet, 44,"8.2.2",qcData,centerstyle);
        setCheckResult(detailSheet, 45,"8.2.3",qcData,centerstyle);
        
        fillJixieUnitC(detailSheet,combineType,qcData.getJixieList(),qcData.getJixieCheck());
        
        fillResistant(detailSheet,  qcData.getJixieList(),qcData.getJixieCheck());
        
        setCheckResult(detailSheet, 56,"12.1",qcData,centerstyle);
        setCheckResultTextValue(detailSheet, 56,4,"12.1",qcData,centerstyle);
        setCheckResultTextValue(detailSheet, 56,10,"12.2",qcData,centerstyle);
        fillHijian(detailSheet,qcData.getHejian());
        
        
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
		detailSheet.getRow(61).getCell(7).setCellValue(naiyaData.getJufangA());
		detailSheet.getRow(61).getCell(10).setCellValue(naiyaData.getJufangB());
		detailSheet.getRow(61).getCell(13).setCellValue(naiyaData.getJufangC());
		
		detailSheet.getRow(60).getCell(16).setCellValue("OK");
		detailSheet.getRow(60).getCell(17).setCellValue(naiyaData.getChecker());
		detailSheet.getRow(60).getCell(18).setCellValue(naiyaData.getChecktime());
		detailSheet.getRow(60).getCell(19).setCellValue(naiyaData.getChecker());
		
		CellStyle cellStyle=detailSheet.getRow(59).getCell(4).getCellStyle();
		cellStyle.setAlignment(HorizontalAlignment.CENTER);
		cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
	    
		System.out.println("excel naiya input="+naiyaData.getJufangA()+ ","+naiyaData.getJufangB());
		detailSheet.getRow(59).getCell(4).setCellStyle(cellStyle);
		detailSheet.getRow(59).getCell(4).setCellValue(naiyaData.getNaiya1A());
		detailSheet.getRow(59).getCell(5).setCellStyle(cellStyle);
		detailSheet.getRow(59).getCell(5).setCellValue(naiyaData.getNaiya1C());
		detailSheet.getRow(59).getCell(6).setCellStyle(cellStyle);
		detailSheet.getRow(59).getCell(6).setCellValue(naiyaData.getNaiya1B());
		detailSheet.getRow(59).getCell(7).setCellStyle(cellStyle);
		detailSheet.getRow(59).getCell(7).setCellValue(naiyaData.getNaiya2A());
		detailSheet.getRow(59).getCell(8).setCellStyle(cellStyle);
		detailSheet.getRow(59).getCell(8).setCellValue(naiyaData.getNaiya2B());
		detailSheet.getRow(59).getCell(9).setCellStyle(cellStyle);
		detailSheet.getRow(59).getCell(9).setCellValue(naiyaData.getNaiya2C());
		detailSheet.getRow(59).getCell(10).setCellStyle(cellStyle);
		detailSheet.getRow(59).getCell(10).setCellValue(naiyaData.getNaiya3A());
		detailSheet.getRow(59).getCell(11).setCellStyle(cellStyle);
		detailSheet.getRow(59).getCell(11).setCellValue(naiyaData.getNaiya3B());
		detailSheet.getRow(59).getCell(12).setCellStyle(cellStyle);
		detailSheet.getRow(59).getCell(12).setCellValue(naiyaData.getNaiya3C());
		detailSheet.getRow(59).getCell(13).setCellStyle(cellStyle);
		detailSheet.getRow(59).getCell(13).setCellValue(naiyaData.getNaiya4A());
		detailSheet.getRow(59).getCell(14).setCellStyle(cellStyle);
		detailSheet.getRow(59).getCell(14).setCellValue(naiyaData.getNaiya4B());
		detailSheet.getRow(59).getCell(15).setCellStyle(cellStyle);
		detailSheet.getRow(59).getCell(15).setCellValue(naiyaData.getNaiya4C());
		
		detailSheet.getRow(57).getCell(16).setCellValue("OK");
		detailSheet.getRow(57).getCell(17).setCellValue(naiyaData.getChecker());
		detailSheet.getRow(57).getCell(18).setCellValue(naiyaData.getChecktime());
		detailSheet.getRow(57).getCell(19).setCellValue(naiyaData.getChecker());
		
		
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
		detailSheet.getRow(55).getCell(4).setCellValue(hejian.getRecordv());
		detailSheet.getRow(55).getCell(16).setCellValue("OK");
		detailSheet.getRow(55).getCell(17).setCellValue(hejian.getChecker());
		detailSheet.getRow(55).getCell(18).setCellValue(hejian.getChecktime());
		detailSheet.getRow(55).getCell(19).setCellValue(hejian.getApprover());
		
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
		detailSheet.getRow(31).getCell(19).setCellValue(jixieCheck.getApprover());
		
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
		
		detailSheet.getRow(46).getCell(16).setCellValue("OK");
		detailSheet.getRow(46).getCell(17).setCellValue(jixieCheck.getChecker());
		detailSheet.getRow(46).getCell(18).setCellValue(jixieCheck.getChecktime());
		detailSheet.getRow(46).getCell(19).setCellValue(jixieCheck.getApprover());
		
	}
	
	private void fillJixieCellUnitC(Sheet detailSheet, String unitSeqInGY, Hashtable<String, String> jixieList, int columnIndex) {
		String recordId= unitSeqInGY+"20_030_01";
		String v=jixieList.get(recordId);
		if(v!=null) {
			detailSheet.getRow(47).getCell(columnIndex).setCellValue(v);
		}
		recordId= unitSeqInGY+"21_030_01";
		v=jixieList.get(recordId);
		if(v!=null) {
			detailSheet.getRow(48).getCell(columnIndex).setCellValue(v);
		}
		
	}
	/***fill main resistent **/
	private void fillResistant(Sheet detailSheet, Hashtable<String,String> jixieList, JixieCheck jixieCheck) {
		
		fillResistantsCellUnit(detailSheet,jixieList,"A33_002_01",50,4);
		fillResistantsCellUnit(detailSheet,jixieList,"A33_003_01",50,7);
		fillResistantsCellUnit(detailSheet,jixieList,"A33_004_01",50,10);
		
		fillResistantsCellUnit(detailSheet,jixieList,"B33_002_01",51,4);
		fillResistantsCellUnit(detailSheet,jixieList,"B33_003_01",51,7);
		fillResistantsCellUnit(detailSheet,jixieList,"B33_004_01",51,10);
		
		fillResistantsCellUnit(detailSheet,jixieList,"C33_002_01",52,4);
		fillResistantsCellUnit(detailSheet,jixieList,"C33_003_01",52,7);
		fillResistantsCellUnit(detailSheet,jixieList,"C33_004_01",52,10);
		
		fillResistantsCellUnit(detailSheet,jixieList,"D33_002_01",53,4);
		fillResistantsCellUnit(detailSheet,jixieList,"D33_003_01",53,7);
		fillResistantsCellUnit(detailSheet,jixieList,"D33_004_01",53,10);
		
		detailSheet.getRow(49).getCell(16).setCellValue("OK");
		detailSheet.getRow(49).getCell(17).setCellValue(jixieCheck.getChecker());
		detailSheet.getRow(49).getCell(18).setCellValue(jixieCheck.getChecktime());
		detailSheet.getRow(49).getCell(19).setCellValue(jixieCheck.getChecker());
		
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
		if(breakerList.size()==0)return;
		for( int ci=0;ci<combineType.length();ci++ ) {
			if(combineType.charAt(ci)!=86)continue;
		    
		    
			if(ci==0)columIndex=4;
			if(ci==1)columIndex=7;
			if(ci==2)columIndex=10;
			if(ci==3)columIndex=13;
			
			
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
			/**add vacumm breaker **/
			i=i+1;
			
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
