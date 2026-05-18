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
import com.proiot.qa.domain.QaResultItem;
import com.proiot.qa.domain.SangongweiCheck;
import com.proiot.qa.domain.HeJianData;
import com.proiot.qa.domain.JixieCheck;
import com.proiot.qa.domain.NaiyaData;
import com.proiot.qc.domain.QCReportData;
import com.proiot.qc.domain.QcRecordItem;

public class DQCExcelView extends AbstractXlsxView implements View {

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		QaReportData qcData= (QaReportData)model.get("qcData");
		String combineType=(String)model.get("combineType");
		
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
       
        
        detailSheet.getRow(2).getCell(1).setCellValue(qcData.getWbs());
       
        detailSheet.getRow(3).getCell(1).setCellValue(qcData.getCustomerName());
        
        detailSheet.getRow(4).getCell(1).setCellValue(qcData.getCode());
        
        detailSheet.getRow(4).getCell(3).setCellValue("断路器出厂编号(VCB serial Number):"+qcData.getBreakersn());
        
        setCheckResult(detailSheet, 6,"1.1",qcData,centerstyle);
        
        setCheckResult(detailSheet, 7,"2.1",qcData,centerstyle);
        setCheckResult(detailSheet, 19,"5.1",qcData,centerstyle);
        setCheckResult(detailSheet, 24,"6.1",qcData,centerstyle);
        
        setCheckResult(detailSheet, 29,"7.1",qcData,centerstyle);
        setCheckResult(detailSheet, 32,"8.1",qcData,centerstyle);
        setCheckResult(detailSheet, 35,"9.1",qcData,centerstyle);
        setCheckResult(detailSheet, 42,"10.1",qcData,centerstyle);
        setCheckResult(detailSheet, 46,"11.1",qcData,centerstyle);
        setCheckResult(detailSheet, 49,"12.1",qcData,centerstyle);
        
        setCheckResult(detailSheet, 55,"13.1",qcData,centerstyle);
        setCheckResult(detailSheet, 60,"14.1",qcData,centerstyle);
        setCheckResult(detailSheet, 64,"15.1",qcData,centerstyle);
        fillSangongweiCheck(detailSheet,  qcData.getSangongweiCheck());
        /***new add clark 20220730 **/
        fillCheckListTextValue(detailSheet,72,4,qcData.getChecklist(),"16.1");
        fillCheckListTextValue(detailSheet,72,10,qcData.getChecklist(),"16.2");
       
        
        setCheckResult(detailSheet, 73,"17.1",qcData,centerstyle);
       // fillResistant(detailSheet,  qcData.getJixieList(),qcData.getJixieCheck());
        setCheckResult(detailSheet, 78,"19.1",qcData,centerstyle);
        
        fillHonggan(detailSheet,qcData,centerstyle);
        
        setCheckResult(detailSheet, 85,"21.1",qcData,centerstyle);
        
        
        fillHijian(detailSheet,qcData.getHejian());
        setCheckResult(detailSheet, 96,"24.1",qcData,centerstyle);
        fillCheckListTextValue(detailSheet,96,5,qcData.getChecklist(),"24.1");
        fillCheckListTextValue(detailSheet,97,5,qcData.getChecklist(),"24.2");
        //detailSheet.getRow(96).getCell(5).setCellValue(qcData.getChecklist().get("24.1").getTextvalue());
        //detailSheet.getRow(97).getCell(5).setCellValue(qcData.getChecklist().get("24.2").getTextvalue());
        detailSheet.getRow(97).getCell(10).setCellValue("OK");
                
        
        fillNaiya(detailSheet,qcData.getNaiyadata());
        
        fillJixieUnitV(detailSheet,qcData.getCode(),combineType,qcData.getJixieList(),qcData.getJixieCheck());
        
        
      
        
        /******写到文件****/
       // FileOutputStream out = new FileOutputStream("/Users/raohanmin/Documents/quangxiang/taikai/test1.xls");  
        /*********写到网页，提供下载****/
       ServletOutputStream out=  response.getOutputStream() ;
        workbook.write(out);  
        
        out.close();  
	}
	private void fillCheckListTextValue(Sheet detailSheet, int rowIndex, int colIndex, Hashtable<String, QaResultItem> checklist,
			String seqCode) {
		if(checklist.get(seqCode)==null)return;
		detailSheet.getRow(rowIndex).getCell(colIndex).setCellValue(checklist.get(seqCode).getTextvalue());
		
	}
	private void fillSangongweiCheck(Sheet detailSheet, SangongweiCheck sangongweiCheck) {
		 if(sangongweiCheck==null)return;
		    

		    detailSheet.getRow(68).getCell(10).setCellValue("OK");
		    detailSheet.getRow(68).getCell(11).setCellValue(sangongweiCheck.getChecker());
		    detailSheet.getRow(68).getCell(12).setCellValue(sangongweiCheck.getChecktime());
		    detailSheet.getRow(68).getCell(13).setCellValue(sangongweiCheck.getApprover());
		    
		    
		    detailSheet.getRow(72).getCell(10).setCellValue("OK");
			detailSheet.getRow(72).getCell(11).setCellValue(sangongweiCheck.getChecker());
			detailSheet.getRow(72).getCell(12).setCellValue(sangongweiCheck.getChecktime());
			detailSheet.getRow(72).getCell(13).setCellValue(sangongweiCheck.getApprover());
		   
		 detailSheet.getRow(77).getCell(5).setCellValue(sangongweiCheck.getResistanceA());
		 detailSheet.getRow(77).getCell(7).setCellValue(sangongweiCheck.getResistanceB());
		 detailSheet.getRow(77).getCell(9).setCellValue(sangongweiCheck.getResistanceC());
		 
		 detailSheet.getRow(76).getCell(10).setCellValue("OK");
		 detailSheet.getRow(76).getCell(11).setCellValue(sangongweiCheck.getChecker());
		 detailSheet.getRow(76).getCell(12).setCellValue(sangongweiCheck.getChecktime());
		 detailSheet.getRow(76).getCell(13).setCellValue(sangongweiCheck.getApprover());
		 
		 
		    
		
	        
		
	}
	private void fillHonggan(Sheet detailSheet, QaReportData qcData,CellStyle centerstyle) {
		setCheckResultTextValue(detailSheet, 83,5,"20.1",qcData,centerstyle);
		setCheckResultTextValue(detailSheet, 84,7,"20.2",qcData,centerstyle);
        setCheckResultTextValue(detailSheet, 84,10,"20.3",qcData,centerstyle);
        
		setCheckResult(detailSheet, 83,"20.1",qcData,centerstyle);
		
		setCheckResultTextValue(detailSheet, 90,4,"22.6",qcData,centerstyle);
		setCheckResultTextValue(detailSheet, 90,9,"22.7",qcData,centerstyle);
       
		setCheckResult(detailSheet, 90,"22.1",qcData,centerstyle);
		detailSheet.getRow(91).getCell(10).setCellValue("OK");
		detailSheet.getRow(92).getCell(10).setCellValue("OK");
	}
	private void fillNaiya(Sheet detailSheet, NaiyaData naiyaData) {
		if(naiyaData==null)return;
		System.out.println("excel naiya input="+naiyaData.getJufangA()+ ","+naiyaData.getJufangB());
		detailSheet.getRow(118).getCell(7).setCellValue(naiyaData.getJufangA());
		detailSheet.getRow(118).getCell(8).setCellValue(naiyaData.getJufangB());
		detailSheet.getRow(118).getCell(9).setCellValue(naiyaData.getJufangC());
		//detailSheet.getRow(61).getCell(16).setCellValue("OK");
		detailSheet.getRow(117).getCell(11).setCellValue(naiyaData.getChecker());
		detailSheet.getRow(117).getCell(12).setCellValue(naiyaData.getChecktime());
		detailSheet.getRow(117).getCell(13).setCellValue(naiyaData.getApprover());
		
		detailSheet.getRow(99).getCell(10).setCellValue("OK/"+naiyaData.getNaiya1A());
		detailSheet.getRow(100).getCell(10).setCellValue("OK/"+naiyaData.getNaiya1A());
		detailSheet.getRow(101).getCell(10).setCellValue("OK/"+naiyaData.getNaiya1A());
		
		detailSheet.getRow(105).getCell(10).setCellValue("OK/"+naiyaData.getNaiya1A());
		detailSheet.getRow(106).getCell(10).setCellValue("OK/"+naiyaData.getNaiya1A());
		detailSheet.getRow(107).getCell(10).setCellValue("OK/"+naiyaData.getNaiya1A());
		
		detailSheet.getRow(111).getCell(10).setCellValue("OK/"+naiyaData.getNaiya1A());
		detailSheet.getRow(112).getCell(10).setCellValue("OK/"+naiyaData.getNaiya1A());
		detailSheet.getRow(113).getCell(10).setCellValue("OK/"+naiyaData.getNaiya1A());
		
		
		detailSheet.getRow(98).getCell(11).setCellValue(naiyaData.getChecker());
		detailSheet.getRow(98).getCell(12).setCellValue(naiyaData.getChecktime());
		detailSheet.getRow(98).getCell(13).setCellValue(naiyaData.getApprover());
		
		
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
		System.out.println("fillHijian hejian.getRecordv()="+hejian.getRecordv());
		detailSheet.getRow(95).getCell(5).setCellValue(hejian.getRecordv());
		detailSheet.getRow(95).getCell(10).setCellValue("OK");
		detailSheet.getRow(95).getCell(11).setCellValue(hejian.getChecker());
		detailSheet.getRow(95).getCell(12).setCellValue(hejian.getChecktime());
		detailSheet.getRow(95).getCell(13).setCellValue(hejian.getApprover());
		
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
	private void fillJixieUnitV(Sheet detailSheet, String sn,String combineType ,Hashtable<String,String> jixieList, JixieCheck jixieCheck) {
		/***A --1 unit B--2 unit 3,4 ***/
		if(jixieList==null)return;
		String productCode=sn.substring(9,11);
		int baseRow=0;
		
		if(productCode.equalsIgnoreCase("27")) baseRow=124;
		if(productCode.equalsIgnoreCase("28")) baseRow=136;
		if(productCode.equalsIgnoreCase("29")) baseRow=149;
		
		System.out.println("fillDQC  jixie V productcode="+productCode+",baseRow="+baseRow);
		
		 setJixieColumnsUnitV(detailSheet, "0",  jixieList, jixieCheck,baseRow) ;
		detailSheet.getRow(baseRow).getCell(10).setCellValue("OK");
		if(jixieCheck!=null) {
		detailSheet.getRow(baseRow).getCell(11).setCellValue(jixieCheck.getChecker());
		detailSheet.getRow(baseRow).getCell(12).setCellValue(jixieCheck.getChecktime());
		detailSheet.getRow(baseRow).getCell(13).setCellValue(jixieCheck.getApprover());
		}
		
	}

	private void setJixieColumnsUnitV(Sheet detailSheet, String seqInGy, Hashtable<String, String> jixieList, JixieCheck jixieCheck,int baseRow) {
		int fromColumn=4;
		/**A开距**/
		fillJixieCellUnitV(baseRow+1,detailSheet,fromColumn,seqInGy,jixieList,"20_015_01");
		fillJixieCellUnitV(baseRow+1,detailSheet,fromColumn+3,seqInGy,jixieList,"20_016_01");
		fillJixieCellUnitV(baseRow+1,detailSheet,fromColumn+5,seqInGy,jixieList,"20_017_01");
		/**A超行程**/
		fillJixieCellUnitV(baseRow+2,detailSheet,fromColumn,seqInGy,jixieList,"20_012_01");
		fillJixieCellUnitV(baseRow+2,detailSheet,fromColumn+3,seqInGy,jixieList,"20_013_01");
		fillJixieCellUnitV(baseRow+2,detailSheet,fromColumn+5,seqInGy,jixieList,"20_014_01");
		/**A合闸弹跳**/
		fillJixieCellUnitV(baseRow+3,detailSheet,fromColumn,seqInGy,jixieList,"20_024_01");
		fillJixieCellUnitV(baseRow+3,detailSheet,fromColumn+3,seqInGy,jixieList,"20_025_01");
		fillJixieCellUnitV(baseRow+3,detailSheet,fromColumn+5,seqInGy,jixieList,"20_026_01");
		/**合闸时间**/
		fillJixieCellUnitV(baseRow+4,detailSheet,fromColumn,seqInGy,jixieList,"20_003_01");
		fillJixieCellUnitV(baseRow+4,detailSheet,fromColumn+3,seqInGy,jixieList,"20_004_01");
		fillJixieCellUnitV(baseRow+4,detailSheet,fromColumn+5,seqInGy,jixieList,"20_005_01");
		
		/***分闸时间**/
		
		fillJixieCellUnitV(baseRow+5,detailSheet,fromColumn,seqInGy,jixieList,"21_003_01");
		fillJixieCellUnitV(baseRow+5,detailSheet,fromColumn+3,seqInGy,jixieList,"21_004_01");
		fillJixieCellUnitV(baseRow+5,detailSheet,fromColumn+5,seqInGy,jixieList,"21_005_01");
		
		/**A合闸速度**/
		fillJixieCellUnitV(baseRow+6,detailSheet,fromColumn,seqInGy,jixieList,"20_006_01");
		fillJixieCellUnitV(baseRow+6,detailSheet,fromColumn+3,seqInGy,jixieList,"20_007_01");
		fillJixieCellUnitV(baseRow+6,detailSheet,fromColumn+5,seqInGy,jixieList,"20_007_01");
		/**A分闸速度**/
		fillJixieCellUnitV(baseRow+7,detailSheet,fromColumn,seqInGy,jixieList,"21_006_01");
		fillJixieCellUnitV(baseRow+7,detailSheet,fromColumn+3,seqInGy,jixieList,"21_007_01");
		fillJixieCellUnitV(baseRow+7,detailSheet,fromColumn+5,seqInGy,jixieList,"21_007_01");
		
		
		
		
		/**分闸 反弹 **/
		fillJixieCellUnitV(baseRow+8,detailSheet,fromColumn,seqInGy,jixieList,"21_021_01");
		fillJixieCellUnitV(baseRow+8,detailSheet,fromColumn+3,seqInGy,jixieList,"21_022_01");
		fillJixieCellUnitV(baseRow+8,detailSheet,fromColumn+5,seqInGy,jixieList,"21_023_01");
		
		/**合闸同期**/
		fillJixieCellUnitV(baseRow+9,detailSheet,fromColumn,seqInGy,jixieList,"20_027_01");
		fillJixieCellUnitV(baseRow+9,detailSheet,fromColumn+3,seqInGy,jixieList,"20_027_01");
		fillJixieCellUnitV(baseRow+9,detailSheet,fromColumn+5,seqInGy,jixieList,"20_027_01");
		
		/**分闸同期**/
		fillJixieCellUnitV(baseRow+10,detailSheet,fromColumn,seqInGy,jixieList,"21_027_01");
		fillJixieCellUnitV(baseRow+10,detailSheet,fromColumn+3,seqInGy,jixieList,"21_027_01");
		fillJixieCellUnitV(baseRow+10,detailSheet,fromColumn+5,seqInGy,jixieList,"21_027_01");
		
		/**断路器电阻*/
		fillJixieCellUnitV(baseRow+11,detailSheet,fromColumn,"",jixieList,"133_302_01");
		fillJixieCellUnitV(baseRow+11,detailSheet,fromColumn+3,"",jixieList,"133_303_01");
		fillJixieCellUnitV(baseRow+11,detailSheet,fromColumn+5,"",jixieList,"133_304_01");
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
		
		detailSheet.getRow(47).getCell(16).setCellValue("OK");
		detailSheet.getRow(47).getCell(17).setCellValue(jixieCheck.getChecker());
		detailSheet.getRow(47).getCell(18).setCellValue(jixieCheck.getChecktime());
		detailSheet.getRow(47).getCell(19).setCellValue(jixieCheck.getChecker());
		
	}
	
	private void fillJixieCellUnitC(Sheet detailSheet, String unitSeqInGY, Hashtable<String, String> jixieList, int columnIndex) {
		String recordId= unitSeqInGY+"20_030_01";
		String v=jixieList.get(recordId);
		if(v!=null) {
			detailSheet.getRow(49).getCell(columnIndex).setCellValue(v);
		}
		recordId= unitSeqInGY+"21_030_01";
		v=jixieList.get(recordId);
		if(v!=null) {
			detailSheet.getRow(50).getCell(columnIndex).setCellValue(v);
		}
		
	}
	/***fill main resistent **/
	private void fillResistant(Sheet detailSheet, Hashtable<String,String> jixieList, JixieCheck jixieCheck) {
		
		fillResistantsCellUnit(detailSheet,jixieList,"133_302_01",77,5);
		fillResistantsCellUnit(detailSheet,jixieList,"133_303_01",77,7);
		fillResistantsCellUnit(detailSheet,jixieList,"133_304_01",77,9);
		
		
		detailSheet.getRow(76).getCell(10).setCellValue("OK");
		detailSheet.getRow(76).getCell(11).setCellValue(jixieCheck.getChecker());
		detailSheet.getRow(76).getCell(12).setCellValue(jixieCheck.getChecktime());
		detailSheet.getRow(76).getCell(13).setCellValue(jixieCheck.getChecker());
		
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
		    System.out.println(" setCheckResult seqcode="+seqCode +","+qcData.getChecklist().get(seqCode).getResult());
		    //detailSheet.getRow(rowIndex).getCell(16).setCellStyle(cellStyle);
		    detailSheet.getRow(rowIndex).getCell(10).setCellValue(qcData.getChecklist().get(seqCode).getResult());
		    //detailSheet.getRow(rowIndex).getCell(17).setCellStyle(cellStyle);
		    detailSheet.getRow(rowIndex).getCell(11).setCellValue(qcData.getChecklist().get(seqCode).getChecker());
		    //detailSheet.getRow(rowIndex).getCell(18).setCellStyle(cellStyle);
		    detailSheet.getRow(rowIndex).getCell(12).setCellValue(qcData.getChecklist().get(seqCode).getCheckdate());
		    //detailSheet.getRow(rowIndex).getCell(19).setCellStyle(cellStyle);
		    detailSheet.getRow(rowIndex).getCell(13).setCellValue(qcData.getChecklist().get(seqCode).getApprover());
	        
	}

}
