package com.proiot.qa.view2023;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

import java.io.OutputStream;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.CellRangeAddress;//3/4/2023
import org.apache.poi.xssf.usermodel.XSSFRow;//
import org.apache.poi.xssf.usermodel.XSSFSheet;//
import org.apache.poi.xssf.usermodel.XSSFCell;//
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;//
import org.springframework.web.servlet.View;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.ctc.wstx.util.StringUtil;
import com.proiot.product.domain.ProductPlanBreaker;
import com.proiot.qa.domain.QaReportData;
import com.proiot.qa.view.ExcelUtil;
import com.proiot.qa.domain.HeJianData;
import com.proiot.qa.domain.JixieCheck;
import com.proiot.qa.domain.NaiyaData;
import com.proiot.qc.domain.QCReportData;
import com.proiot.qc.domain.QcRecordItem;
import org.apache.commons.lang3.StringUtils;

	public class DQSExcelView extends AbstractXlsxView implements View {

		@Override
		protected void buildExcelDocument(Map<String, Object> model,
		Workbook workbook, HttpServletRequest request,
		HttpServletResponse response) throws Exception {
		QaReportData qcData= (QaReportData)model.get("qcData");
		
		String combineType=(String)model.get("combineType");
		System.out.println("combineType:"+combineType);
		String orginalCombine=combineType;
		combineType=combineType.toUpperCase();
		combineType=combineType.replace("PT", "");
		combineType=combineType.replace("N", "");
		
		String outputFileName="qc-"+qcData.getCode()+".xlsx";
		
		response.setHeader("Content-Disposition","attachment;filename="+outputFileName);
		response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
		String fpath=(String) model.get("tempplatepath");		 
		//File fi=new File(fpath);       
        //workbook =WorkbookFactory.create(fi); 
	try (InputStream templateStream = new FileInputStream(fpath)) {
		workbook = WorkbookFactory.create(templateStream);
        CellStyle centerstyle = workbook.createCellStyle();
        centerstyle.setAlignment(HorizontalAlignment.CENTER  );
        centerstyle.setVerticalAlignment(VerticalAlignment.CENTER);
       
        Sheet  detailSheet = workbook.getSheetAt(0);
       
        int shiftIndex = 13;
        
        detailSheet.getRow(1).getCell(1).setCellValue(qcData.getWbs()); 
    
        
        System.out.println("qcData.getWbs():" + qcData.getWbs());
        detailSheet.getRow(6).getCell(1).setCellValue(qcData.getCustomerName()); //项目名称
        detailSheet.getRow(6).getCell(5).setCellValue(qcData.getWbs()); 
        detailSheet.getRow(7).getCell(1).setCellValue(combineType);  //产品类型
        detailSheet.getRow(7).getCell(3).setCellValue(qcData.getCode()); //柜号

        
        System.err.println("JixieList:"+qcData.getJixieList());
        int vcount= getVacummCount(combineType);
        
        ArrayList<String> vcategoryList=getCategoryListCombine(combineType);
        
        System.out.println("vcategoryList="+vcategoryList);
        
        setJixieColumnsUnitV(detailSheet,"ABC",qcData.getJixieList(),4,1);     
        
        System.err.println("vcount"+vcount);

               
	  fillJixieUnitC(detailSheet,"ABC",qcData.getJixieList(),qcData.getJixieCheck());    
	  fillResistant(detailSheet,  qcData.getJixieList(),qcData.getJixieCheck());
		   
	  setHuiluColumnsUnitV(detailSheet,"A",qcData.getHuiluList(),5,1);
	 
	  //jufang and naiya 
	  setJufangColumnsUnitV(detailSheet,"A",qcData.getJufangList(),4,1);
	  
	  setMoHeConclusionUnitV(detailSheet,"A",qcData.getMoheList(),7,1);
	  
	  fillHijian(detailSheet,qcData.getHejian());
	    
	  fillNaiya(detailSheet,qcData.getNaiyadata());



	}
        
		
        
        //指定删除行，依据VVVV断路器型号     
        
        /******写到文件****/
       // FileOutputStream out = new FileOutputStream("/Users/raohanmin/Documents/quangxiang/taikai/test1.xls");  
        /*********写到网页，提供下载****/
       //ServletOutputStream out =  response.getOutputStream() ;
       //workbook.write(out);  
       //out.close();
	try (ServletOutputStream servletOutputStream = response.getOutputStream()) {
	    workbook.write(servletOutputStream);
	    servletOutputStream.flush();
	}
	
	
        
	}
	

	/**
	 * 取消合并单元格
	 * @param sheet
	 * @param workbook
	 * @param row
	 * @param column
	 */
    private void removeMergedRegion(Sheet sheet, Workbook workbook, int row, int column) {
	    	
    	int sheetMergeCount = sheet.getNumMergedRegions();//获取所有的单元格
    	
    	int index = 0;
    	// 获取所有合并区域
    	sheet = workbook.getSheetAt(0);
    	
    	// 遍历合并区域
    	for (int i = 0; i < sheetMergeCount; i++) {
    	    // 获取当前合并区域
    	    CellRangeAddress region = sheet.getMergedRegion(i);
    	    // 获取合并区域的起始行、结束行、起始列和结束列
    	    int firstRow = region.getFirstRow();
    	    int lastRow = region.getLastRow();
    	    int firstColumn = region.getFirstColumn();
    	    int lastColumn = region.getLastColumn();
    	    
    	    // 判断是否是要取消合并的区域
    	    if (row >= firstRow && row <= lastRow) {
				if (column >= firstColumn && column <= lastColumn) {
					index = i;
				}
			}    	    
    	}
    	sheet.removeMergedRegion(index);
    }	
    
    private static void setBordersForMergedCell(Sheet sheet, CellRangeAddress region, Workbook workbook) {
        int firstRow = region.getFirstRow();
        int lastRow = region.getLastRow();
        int firstCol = region.getFirstColumn();
        int lastCol = region.getLastColumn();

        for (int rowIndex = firstRow; rowIndex <= lastRow; rowIndex++) {
            for (int colIndex = firstCol; colIndex <= lastCol; colIndex++) {
            	 Row row = sheet.getRow(rowIndex);
                 if (row == null) {
                     row = sheet.createRow(rowIndex);
                 }
                 Cell cell = row.getCell(colIndex);
                 if (cell == null) {
                     cell = row.createCell(colIndex);
                 }

                 // 保留原有文本内容
                 String originalContent = "";
                 if (cell.getCellType() == CellType.STRING) {
                     originalContent = cell.getStringCellValue();
                 }
                CellStyle originalStyle = cell.getCellStyle();
                // 设置边框样式
                CellStyle newStyle = workbook.createCellStyle();
                newStyle.cloneStyleFrom(originalStyle);
                newStyle.setBorderTop(BorderStyle.THIN);
                newStyle.setBorderBottom(BorderStyle.THIN);
                newStyle.setBorderLeft(BorderStyle.THIN);
                newStyle.setBorderRight(BorderStyle.THIN);

                // 应用样式到单元格
                cell.setCellStyle(newStyle);
                //cell.setCellValue(originalContent);
            }
        }
    }
    
    
		
	public static  ArrayList<String> getCategoryListCombine(String combineType) {
		
		String s= combineType.trim().toUpperCase();
		s=s.replaceAll("PT", "");
		s=s.replace("N", "");
		s=s.replace("D", "");
		s=s.replace("F", "C");
		ArrayList<String> list=new ArrayList<String>();
		int m=0;
		Queue queue=new ArrayBlockingQueue(4);
		queue.add("A");
		queue.add("B");
		queue.add("C");
		queue.add("D");
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)==67) {
				//System.out.println("C="+s.charAt(i));
				String pm=(String)queue.remove();
				System.out.println("C="+s.charAt(i) +","+pm);
				queue.remove();
			}
			if(s.charAt(i)==86) {
				String pm=(String)queue.remove();
				System.out.println("V="+s.charAt(i) +","+pm);
				list.add(pm);
			}
		}
		 
		System.err.println("list:"+list);
		
		return list;
	}
	
	public static int getVacummCount(String combineType) {
		if(StringUtils.isBlank(combineType))return 0;
		String s=combineType.toUpperCase().trim();
		int numCount=0;
		System.out.println("getVacummCount:" + s);
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)==86) numCount++;
		}
		return numCount;
	}
	
	private void fillNaiya(Sheet detailSheet, NaiyaData naiyaData) {
		
		if(naiyaData==null)return;
		System.out.println("excel naiya input="+naiyaData.getJufangA()+ ","+naiyaData.getJufangB());
		CellStyle cellStyle=detailSheet.getRow(29).getCell(6).getCellStyle();
		cellStyle.setAlignment(HorizontalAlignment.CENTER);
		cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
		detailSheet.getRow(30).getCell(8).setCellStyle(cellStyle);
		detailSheet.getRow(30).getCell(8).setCellValue(naiyaData.getNaiya1A()+"kV");
		detailSheet.getRow(30).getCell(9).setCellStyle(cellStyle);
		detailSheet.getRow(30).getCell(9).setCellValue(naiyaData.getNaiya1B()+"kV");
		detailSheet.getRow(30).getCell(10).setCellStyle(cellStyle);
		detailSheet.getRow(30).getCell(10).setCellValue(naiyaData.getNaiya1C()+"kV");
		detailSheet.getRow(31).getCell(8).setCellStyle(cellStyle);
		detailSheet.getRow(31).getCell(8).setCellValue(naiyaData.getNaiya2A()+"kV");
		detailSheet.getRow(31).getCell(9).setCellStyle(cellStyle);
		detailSheet.getRow(31).getCell(9).setCellValue(naiyaData.getNaiya2B()+"kV");
		detailSheet.getRow(31).getCell(10).setCellStyle(cellStyle);
		detailSheet.getRow(31).getCell(10).setCellValue(naiyaData.getNaiya2C()+"kV");
		detailSheet.getRow(32).getCell(8).setCellStyle(cellStyle);
		detailSheet.getRow(32).getCell(8).setCellValue(naiyaData.getNaiya3A()+"kV");
		detailSheet.getRow(32).getCell(9).setCellStyle(cellStyle);
		detailSheet.getRow(32).getCell(9).setCellValue(naiyaData.getNaiya3B()+"kV");
		detailSheet.getRow(32).getCell(10).setCellStyle(cellStyle);
		detailSheet.getRow(32).getCell(10).setCellValue(naiyaData.getNaiya3C()+"kV");
		detailSheet.getRow(33).getCell(8).setCellStyle(cellStyle);
		detailSheet.getRow(33).getCell(8).setCellValue(naiyaData.getNaiya4A()+"kV");
		detailSheet.getRow(33).getCell(9).setCellStyle(cellStyle);
		detailSheet.getRow(33).getCell(9).setCellValue(naiyaData.getNaiya4B()+"kV");
		detailSheet.getRow(33).getCell(10).setCellStyle(cellStyle);
		detailSheet.getRow(33).getCell(10).setCellValue(naiyaData.getNaiya4C()+"kV");
	
		//detailSheet.getRow(29).getCell(11).setCellValue("OK");
		if(!StringUtils.isBlank(naiyaData.getChecker())){
			detailSheet.getRow(29).getCell(12).setCellValue(naiyaData.getChecker());
		}
		if(!StringUtils.isBlank(naiyaData.getChecktime())){
			detailSheet.getRow(29).getCell(13).setCellValue(naiyaData.getChecktime().toString().substring(0, 10).toString().substring(0, 10));
		}
		
		
		
		//detailSheet.getRow(35).getCell(11).setCellValue("OK");
		if(!StringUtils.isBlank(naiyaData.getChecker())){
			detailSheet.getRow(35).getCell(12).setCellValue(naiyaData.getChecker());
		}
		if(!StringUtils.isBlank(naiyaData.getChecktime())){
			detailSheet.getRow(35).getCell(13).setCellValue(naiyaData.getChecktime().toString().substring(0, 10));
		}
	
		if(!StringUtils.isBlank(naiyaData.getJufangA())){
			detailSheet.getRow(36).getCell(8).setCellValue(naiyaData.getJufangA());
		}
		if (!StringUtils.isBlank(naiyaData.getJufangB())) {
			detailSheet.getRow(36).getCell(9).setCellValue(naiyaData.getJufangB());
		}
		if (!StringUtils.isBlank(naiyaData.getJufangC())) {
			detailSheet.getRow(36).getCell(10).setCellValue(naiyaData.getJufangC());
		}
		
		
		
		System.out.println("fill naya finish");
	}
	private void setCheckResultTextValue(Sheet detailSheet, int rowIndex, int colIndex, String seqCode, QaReportData qcData,
			CellStyle centerstyle) {
		if(qcData.getChecklist().get(seqCode)==null) {
			System.out.println("check item "+seqCode + " is null");
			return;
		}
	    if(detailSheet.getRow(rowIndex).getCell(colIndex)==null) {
	    	System.out.println("detailSheet.getRow(rowIndex).getCell(colIndex) row="+rowIndex+","+colIndex + " cell is null");
	    }
	    detailSheet.getRow(rowIndex).getCell(colIndex).setCellValue(qcData.getChecklist().get(seqCode).getTextvalue());
	    
		
	}
	private void fillHijian(Sheet detailSheet, HeJianData hejian) {
		if(hejian==null)return;
		
		if(!StringUtils.isBlank(hejian.getRecordv())){
			detailSheet.getRow(27).getCell(9).setCellValue(hejian.getRecordv());
		}
		if(!StringUtils.isBlank(hejian.getChecker())){
		//	detailSheet.getRow(27).getCell(12).setCellValue(hejian.getChecker());
		}
		if(!StringUtils.isBlank(hejian.getChecktime())){
			detailSheet.getRow(27).getCell(13).setCellValue(hejian.getChecktime().toString().substring(0, 10));
		}
		
	}
//	/*
//	 
//	B20_015_01  2单元A相 触头开距
//	
//	B20_012_01  2单元A 相 超行程
//	
//   B21_006_01  2 单元A相分闸速度
//   
//   	B20_006_01  2 单元A相合闸速度
//   
//   	B21_003_01   2单元A相分闸时间
//   	***A-B-C**
//	B20_003_01  2单元A相合闸时间
//	
//	***A-B-C***
//	B21_021_01  2单元A相分闸反弹幅度
//	
//	****A-B-C ***
//	*B20_024_01 2单元分闸反弹时间
//	*
//	*****三相***
//	B20_030_01 2单元合闸同期性
//	***三相***
//	B21_030_01 2单元分闸同期性
//	
//	**/
	
	
	private void setJixieColumnsUnitV(Sheet detailSheet, String seqInGy, Hashtable<String, String> jixieList, int fromColumn,int vacummIndex) {
		System.out.println("setJixieColumnsUnitV seqInGy="+seqInGy);
		System.out.println("vacummIndex-1="+vacummIndex);
		System.out.println("fromColumn"+fromColumn);
		
		fillJixieCellUnitV(10,detailSheet,fromColumn,"A",jixieList,"20_015_01");
		fillJixieCellUnitV(10,detailSheet,fromColumn+1,"B",jixieList,"20_016_01");
		fillJixieCellUnitV(10,detailSheet,fromColumn+2,"C",jixieList,"20_017_01");
		fillconclusionUnitV(10,detailSheet,fromColumn+3,seqInGy,jixieList,"20_015_00","20_016_00","20_017_00");
		
		
		fillJixieCellUnitV(11,detailSheet,fromColumn,"A",jixieList,"20_012_01");
		fillJixieCellUnitV(11,detailSheet,fromColumn+1,"B",jixieList,"20_013_01");
		fillJixieCellUnitV(11,detailSheet,fromColumn+2,"C",jixieList,"20_014_01");
		fillconclusionUnitV(11,detailSheet,fromColumn+3,seqInGy,jixieList,"20_012_00","20_013_00","20_014_00");
		
		
		
		fillJixieCellUnitV(12,detailSheet,fromColumn,"A",jixieList,"20_006_01");
		fillJixieCellUnitV(12,detailSheet,fromColumn+1,"B",jixieList,"20_007_01");
		fillJixieCellUnitV(12,detailSheet,fromColumn+2,"C",jixieList,"20_008_01");
		fillconclusionUnitV(12,detailSheet,fromColumn+3,seqInGy,jixieList,"20_006_00","20_007_00","20_008_00");
		
		
		
		fillJixieCellUnitV(13,detailSheet,fromColumn,"A",jixieList,"21_006_01");
		fillJixieCellUnitV(13,detailSheet,fromColumn+1,"B",jixieList,"21_007_01");
		fillJixieCellUnitV(13,detailSheet,fromColumn+2,"C",jixieList,"21_008_01");
		fillconclusionUnitV(13,detailSheet,fromColumn+3,seqInGy,jixieList,"21_006_00","21_007_00","21_008_00");
		
		
	
		
		fillJixieCellUnitV(14,detailSheet,fromColumn,"A",jixieList,"20_034_01"); 
		fillJixieCellUnitV(14,detailSheet,fromColumn+1,"B",jixieList,"20_035_01");
		fillJixieCellUnitV(14,detailSheet,fromColumn+2,"C",jixieList,"20_036_01");
		fillconclusionUnitV(14,detailSheet,fromColumn+3,seqInGy,jixieList,"21_034_00","21_035_00","21_036_00");
		
		
		
		fillJixieCellUnitV(15,detailSheet,fromColumn,"",jixieList,"20_027_01");
		fillconclusionUnitV(15,detailSheet,fromColumn+3,seqInGy,jixieList,"20_030_00","null","null");
//		fillJixieCellUnitV(15,detailSheet,fromColumn+1,seqInGy,jixieList,"20_004_01");
//		fillJixieCellUnitV(15,detailSheet,fromColumn+2,seqInGy,jixieList,"20_005_01");
		
		fillJixieCellUnitV(16,detailSheet,fromColumn,"A",jixieList,"21_021_01");
		fillJixieCellUnitV(16,detailSheet,fromColumn+1,"B",jixieList,"21_022_01");
		fillJixieCellUnitV(16,detailSheet,fromColumn+2,"C",jixieList,"21_023_01");
		fillconclusionUnitV(16,detailSheet,fromColumn+3,seqInGy,jixieList,"21_021_00","21_022_00","21_023_00");
		
		fillJixieCellUnitV(17,detailSheet,fromColumn,"A",jixieList,"21_003_01");
		fillJixieCellUnitV(17,detailSheet,fromColumn+1,"B",jixieList,"21_004_01");
		fillJixieCellUnitV(17,detailSheet,fromColumn+2,"C",jixieList,"21_005_01");
		fillconclusionUnitV(17,detailSheet,fromColumn+3,seqInGy,jixieList,"21_003_00","21_004_00","21_005_00");
		
		
		fillJixieCellUnitV(18,detailSheet,fromColumn,"A",jixieList,"20_003_01");
		fillJixieCellUnitV(18,detailSheet,fromColumn+1,"B",jixieList,"20_004_01");
		fillJixieCellUnitV(18,detailSheet,fromColumn+2,"C",jixieList,"20_005_01");
		fillconclusionUnitV(18,detailSheet,fromColumn+3,seqInGy,jixieList,"20_003_00","20_004_00","20_005_00");
		
		
		
		
//		fillJixieCellUnitV(19,detailSheet,fromColumn,seqInGy,jixieList,"20_024_01");
//		fillJixieCellUnitV(74+(vacummIndex-1)*32,detailSheet,fromColumn+1,seqInGy,jixieList,"20_025_01");
//		fillJixieCellUnitV(74+(vacummIndex-1)*32,detailSheet,fromColumn+2,seqInGy,jixieList,"20_026_01");		
		
	}
	
	
	private void setJufangColumnsUnitV(Sheet detailSheet, String seqInGy, Hashtable<String, String> JufangList, int fromColumn,int vacummIndex) {
		System.out.println("setHuiluColumnsUnitV seqInGy="+seqInGy);
		System.out.println("vacummIndex-1="+vacummIndex);
		System.out.println("fromColumn"+fromColumn);
		System.out.println("JufangList"+JufangList);	
		fillJufangCellUnitV(39,detailSheet,fromColumn,seqInGy,JufangList,"50_102_02");
		fillconclusionUnitV(39,detailSheet,fromColumn+3,seqInGy,JufangList,"50_003_00","50_003_00","50_003_00");
			
		
		fillconclusionUnitV(30,detailSheet,fromColumn+3,seqInGy,JufangList,"51_001_00","51_001_00","51_001_00");
		fillconclusionUnitV(31,detailSheet,fromColumn+3,seqInGy,JufangList,"51_001_00","51_001_00","51_001_00");
			
	}
	
	private void setMoHeConclusionUnitV(Sheet detailSheet, String seqInGy, Hashtable<String, String> MoHeList, int fromColumn,int vacummIndex) {
		System.out.println("setMoHeConclusionUnitV seqInGy="+seqInGy);
		System.out.println("vacummIndex-1="+vacummIndex);
		System.out.println("fromColumn"+fromColumn);
		System.out.println("MoHeList"+MoHeList);	
		fillconclusionUnitV(59,detailSheet,7,seqInGy,MoHeList,"10_104_00","10_104_00","10_104_00");
		fillconclusionUnitV(60,detailSheet,7,seqInGy,MoHeList,"10_103_00","10_103_00","10_103_00");
		fillconclusionUnitV(61,detailSheet,7,seqInGy,MoHeList,"10_102_00","10_102_00","10_102_00");	
	}
	
	private void fillJufangCellUnitV(int rowIndex, Sheet detailSheet, int columnIndex, String seqInGy,
			Hashtable<String, String> jixieList, String recordId) {
		recordId="0"+recordId;
		String v= jixieList.get(recordId);
		System.out.println("jixieList="+jixieList);
		System.out.println("局放检测结果:" + v);
		System.out.println(recordId + ","+v);
		System.out.println(rowIndex + ","+rowIndex);
		System.out.println(columnIndex + ","+columnIndex);
		if(v!=null) {
			
			detailSheet.getRow(rowIndex).getCell(columnIndex).setCellValue(v+"Pc");
			
		}
		
		
	}
	
	private void setHuiluColumnsUnitV(Sheet detailSheet, String seqInGy, Hashtable<String, String> HuiluList, int fromColumn,int vacummIndex) {
		System.out.println("setHuiluColumnsUnitV seqInGy="+seqInGy);
		System.out.println("vacummIndex-1="+vacummIndex);
		System.out.println("fromColumn"+fromColumn);
		System.out.println("HuiluList"+HuiluList);
		fillHuiluCellUnitV(25,detailSheet,fromColumn,seqInGy,HuiluList,"01_002_01");
		fillconclusionUnitV(25,detailSheet,7,seqInGy,HuiluList,"01_000_00","01_000_00","01_000_00");
		
		fillHuiluCellUnitV(26,detailSheet,fromColumn,seqInGy,HuiluList,"01_003_01");
		fillconclusionUnitV(26,detailSheet,7,seqInGy,HuiluList,"01_000_00","01_000_00","01_000_00");
		
			
		fillHuiluCellUnitV(27,detailSheet,fromColumn,seqInGy,HuiluList,"01_004_01");
		fillconclusionUnitV(27,detailSheet,7,seqInGy,HuiluList,"01_000_00","01_000_00","01_000_00");
		
	
	}
	
	
	
	
	private void fillHuiluCellUnitV(int rowIndex, Sheet detailSheet, int columnIndex, String seqInGy,
			Hashtable<String, String> jixieList, String recordId) {
		recordId="0"+recordId;
		String v= jixieList.get(recordId);
		System.out.println("jixieList="+jixieList);
		System.out.println("回路电阻结果:" + v);
		System.out.println(recordId + ","+v);
		System.out.println(rowIndex + ","+rowIndex);
		System.out.println(columnIndex + ","+columnIndex);
		if(v!=null) {
			
			detailSheet.getRow(rowIndex).getCell(columnIndex).setCellValue(v);
			
		}
		
		
	}
	
	private void fillJixieCellUnitV(int rowIndex, Sheet detailSheet, int columnIndex, String seqInGy,
			Hashtable<String, String> jixieList, String recordId) {
		recordId="0"+recordId;
		String v= jixieList.get(recordId);
		System.out.println("jixieList="+jixieList);
		System.out.println("机械特性结果:" + v);
		System.out.println(recordId + ","+v);
		System.out.println(rowIndex + ","+rowIndex);
		System.out.println(columnIndex + ","+columnIndex);
		if(v!=null) {
			
			if(rowIndex==12 ||rowIndex==13) {		
				detailSheet.getRow(rowIndex).getCell(columnIndex).setCellValue(seqInGy+" : "+v+" m/s");
				return;
			}
			
			if(rowIndex==14 || rowIndex==17 || rowIndex==18) {		
				detailSheet.getRow(rowIndex).getCell(columnIndex).setCellValue(seqInGy+" : "+v+" ms");
				return;
			}
			
			if(rowIndex==15) {		
				detailSheet.getRow(rowIndex).getCell(columnIndex).setCellValue(seqInGy+" : "+v+" mm");
				return;
			}
			
			detailSheet.getRow(rowIndex).getCell(columnIndex).setCellValue(seqInGy+" : "+v+"mm");
			
		}
		
		
	}
	
	
	private void fillconclusionUnitV(int rowIndex, Sheet detailSheet, int columnIndex, String seqInGy,
			Hashtable<String, String> List, String recordId1, String recordId2, String recordId3) {
		recordId1="0"+recordId1;
		recordId2="0"+recordId2;
		recordId3="0"+recordId3;
		
		String v1= List.get(recordId1);
		String v2= List.get(recordId2);
		String v3= List.get(recordId3);
		
		if(recordId1=="0null") {
			v1="1";
		}
		if(recordId2=="0null") {
			v2="1";
		}
		if(recordId3=="0null") {
			v3="1";
		}
		
		System.out.println("List="+List);
		System.out.println("结论1:" + v1);
		System.out.println("结论2:" + v2);
		System.out.println("结论3:" + v3);
		System.out.println(recordId1 + ","+v1);
		System.out.println(rowIndex + ","+rowIndex);
		System.out.println(columnIndex + ","+columnIndex);
		
		if ("1".equals(v1) && "1".equals(v2) && "1".equals(v3)) {
		    System.out.println("结论通过:" + v1);
		    detailSheet.getRow(rowIndex).getCell(7).setCellValue("OK");
		}
		else {
			System.out.println("结论不通过:" + v1);
			detailSheet.getRow(rowIndex).getCell(columnIndex).setCellValue("NG");
		}
		
	}
	
	
	
	private void fillJixieUnitC(Sheet detailSheet, String combineType ,Hashtable<String,String> jixieList, JixieCheck jixieCheck) {
		/***A --1 unit B--2 unit 3,4 ***/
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
//	/***fill main resistent **/
	private void fillResistant(Sheet detailSheet, Hashtable<String,String> jixieList, JixieCheck jixieCheck) {
		
		fillResistantsCellUnit(detailSheet,jixieList,"A33_002_01",19,8);
		fillResistantsCellUnit(detailSheet,jixieList,"A33_003_01",19,9);
		fillResistantsCellUnit(detailSheet,jixieList,"A33_004_01",19,10);
		
		fillResistantsCellUnit(detailSheet,jixieList,"B33_002_01",20,8);
		fillResistantsCellUnit(detailSheet,jixieList,"B33_003_01",20,9);
		fillResistantsCellUnit(detailSheet,jixieList,"B33_004_01",20,10);
		
		fillResistantsCellUnit(detailSheet,jixieList,"C33_002_01",21,8);
		fillResistantsCellUnit(detailSheet,jixieList,"C33_003_01",21,9);
		fillResistantsCellUnit(detailSheet,jixieList,"C33_004_01",21,10);
		
		fillResistantsCellUnit(detailSheet,jixieList,"D33_002_01",22,8);
		fillResistantsCellUnit(detailSheet,jixieList,"D33_003_01",22,9);
		fillResistantsCellUnit(detailSheet,jixieList,"D33_004_01",22,10);
		
	//	detailSheet.getRow(18).getCell(11).setCellValue("OK");
		if(!StringUtils.isBlank(jixieCheck.getChecker())){
	//		detailSheet.getRow(18).getCell(12).setCellValue(jixieCheck.getChecker());
		}
		if(!StringUtils.isBlank(jixieCheck.getChecktime())){
		//	detailSheet.getRow(18).getCell(13).setCellValue(jixieCheck.getChecktime().toString().substring(0, 10));
		}
//		detailSheet.getRow(17).getCell(19).setCellValue(jixieCheck.getApprover());
		
	}
//	
	private void fillResistantsCellUnit(Sheet detailSheet,  Hashtable<String, String> jixieList,String recordId,int rowIndex, int columnIndex) {
		
		String v=jixieList.get(recordId);
		if(v!=null) {
			//设置写入第几行 并传入值
			detailSheet.getRow(rowIndex).getCell(columnIndex).setCellValue(v);
		}
//		
//		
	}
	/*** 
	 * 
	 * @param detailSheet
	 * @param combineType :D C V 
	 * @param breakerList
	 */
	
	
	private void fillBreakerVacums(Sheet detailSheet, ProductPlanBreaker breaker, int rowNum) {
		
	
		/*** rowNum=49 ***/
		
		    System.out.println("fillBreakerVacums="+rowNum);
			detailSheet.getRow(rowNum).getCell(5).setCellValue(breaker.getAsn());
			detailSheet.getRow(rowNum).getCell(8).setCellValue(breaker.getBsn());
			if(detailSheet.getRow(rowNum).getCell(11)==null)System.out.println("row cell11 is null");
			detailSheet.getRow(rowNum).getCell(11).setCellValue(breaker.getCsn());
		
		
	}
	
	private void setCheckResult(Sheet detailSheet, int rowIndex,String seqCode,QaReportData qcData,CellStyle cellStyle) {
		   if(qcData.getChecklist().get(seqCode)==null) {
			  System.out.println("Sequence code " + seqCode + " is null");
			  return;

			}
			//前后值是没问题的 找出问题的关键
			if(!StringUtils.isBlank(qcData.getChecklist().get(seqCode).getResult())){
				detailSheet.getRow(rowIndex).getCell(10).setCellValue(qcData.getChecklist().get(seqCode).getResult());
			}else {
				 System.out.println("Result is blank for sequence code " + seqCode);
			}
			if(!StringUtils.isBlank(qcData.getChecklist().get(seqCode).getChecker())){
				detailSheet.getRow(rowIndex).getCell(11).setCellValue(qcData.getChecklist().get(seqCode).getChecker());
			}else {
				 System.out.println("Checker is blank for sequence code " + seqCode);
			}
		    if(!StringUtils.isBlank(qcData.getChecklist().get(seqCode).getCheckdate())){
		    	detailSheet.getRow(rowIndex).getCell(12).setCellValue(qcData.getChecklist().get(seqCode).getCheckdate().toString().substring(0, 10));
		    }else {
				 System.out.println("CheckerDate is blank for sequence code " + seqCode);
			}
		    if(!StringUtils.isBlank(qcData.getChecklist().get(seqCode).getApprover())){
		    	detailSheet.getRow(rowIndex).getCell(13).setCellValue(qcData.getChecklist().get(seqCode).getApprover());
		    }else {
				 System.out.println("Approver is blank for sequence code " + seqCode);
			}
	}
	
	private void setCheckResult2(Sheet detailSheet, int rowIndex,String seqCode,QaReportData qcData,CellStyle cellStyle) {
		if(qcData.getChecklist().get(seqCode)==null)return;
			if(!StringUtils.isBlank(qcData.getChecklist().get(seqCode).getResult())){
				detailSheet.getRow(rowIndex).getCell(11).setCellValue(qcData.getChecklist().get(seqCode).getResult());
			}
			if(!StringUtils.isBlank(qcData.getChecklist().get(seqCode).getChecker())){
				detailSheet.getRow(rowIndex).getCell(12).setCellValue(qcData.getChecklist().get(seqCode).getChecker());
			}
		    if(!StringUtils.isBlank(qcData.getChecklist().get(seqCode).getCheckdate())){
		    	detailSheet.getRow(rowIndex).getCell(13).setCellValue(qcData.getChecklist().get(seqCode).getCheckdate().toString().substring(0, 10));
		    }
//		    detailSheet.getRow(rowIndex).getCell(13).setCellValue(qcData.getChecklist().get(seqCode).getApprover());
	}
	
	
	public void addVUnit(Workbook workbook,Sheet sheet, int copyFromRowNum,int toRowNum,int rowCount, int cellCountEachRow, boolean insertable){
		
		
			/*ExcelUtil.copyRow(workbook, sheet, 43, 171, 1, true, 1);
			ExcelUtil.copyRow(workbook, sheet, 71, 198, 1, true, 14);
		    ExcelUtil.copyRow(workbook, sheet, 43, 171, 32, true, 14);
		  */
		 ExcelUtil.copyRow(workbook, sheet, copyFromRowNum, toRowNum, rowCount, insertable, cellCountEachRow);
			
		
	}
	public static void main(String args[]) {
		
		ArrayList<String> arr=DQSExcelView.getCategoryListCombine("V");
		int vcount=DQSExcelView.getVacummCount("V");
		System.out.println("vcount="+vcount);
		for(String s:arr) {
			System.out.println(s);
		}
		
	}

}
