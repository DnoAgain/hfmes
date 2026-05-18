package com.proiot.qa.view2023;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class CreateRowTest {
    
    private String excelPath = "d:/qc/template2/DQS-12N.xlsx";
    private String outexcelPath = "d:/qc/template2/DQS-12N-out.xlsx";
    
    private int insertStartPointer = 13;
   
    private String sheetName = "Sheet2";

    
    public static void main(String[] args) {
        CreateRowTest crt = new CreateRowTest();
        crt.insertRows();
    }
    
    public void insertRows() {
        XSSFWorkbook wb = returnWorkBookGivenFileHandle();
        XSSFSheet sheet1 = wb.getSheet(sheetName);
        XSSFRow row = createRow(sheet1, insertStartPointer);
        createCell(row,sheet1,wb);
        saveExcel(wb);

    }
   
    private void saveExcel(XSSFWorkbook wb) {
        FileOutputStream fileOut;
        try {
            fileOut = new FileOutputStream(outexcelPath);
            wb.write(fileOut);
            fileOut.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
    
    private void createCell(XSSFRow row, XSSFSheet sheet,XSSFWorkbook workbook) {        
        removeMergedRegion( sheet, workbook, 12, 0);
        CellRangeAddress region = new CellRangeAddress(12, 13, 0, 1);
		sheet.addMergedRegion(region);
		setBordersForMergedCell(sheet, region, workbook);
		CellRangeAddress region1 = new CellRangeAddress(13, 13, 3, 5);
		sheet.addMergedRegion(region1);
		setBordersForMergedCell(sheet, region1, workbook);
		CellRangeAddress region2 = new CellRangeAddress(13, 13, 7, 9);
		sheet.addMergedRegion(region2);
		setBordersForMergedCell(sheet, region2, workbook);
        row.createCell(2).setCellValue("C1:(N.m)");
        
    }
   
    private XSSFWorkbook returnWorkBookGivenFileHandle() {
        XSSFWorkbook wb = null;
        FileInputStream fis = null;
        File f = new File(excelPath);
        try {
            if (f != null) {
                fis = new FileInputStream(f);
                wb = new XSSFWorkbook(fis);
            }
        } catch (Exception e) {
            return null;
        } finally {
            if (fis != null) {
                try {
                    fis.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return wb;
    }
   
    private XSSFRow createRow(XSSFSheet sheet, Integer rowIndex) {
        XSSFRow row = null;
        if (sheet.getRow(rowIndex) != null) {
            int lastRowNo = sheet.getLastRowNum();
            // 在指定的索引处插入一行
            sheet.shiftRows(rowIndex, sheet.getLastRowNum(), 1, true, false);
        }
        row = sheet.createRow(rowIndex);
        return row;
    }
    
    private void removeMergedRegion(XSSFSheet sheet, XSSFWorkbook workbook, int row, int column) {
    	
    	int sheetMergeCount = ((XSSFSheet) sheet).getNumMergedRegions();//获取所有的单元格
    	
    	int index = 0;
    	// 获取所有合并区域
    	sheet =  workbook.getSheetAt(0);
    	
    	// 遍历合并区域
    	for (int i = 0; i < sheetMergeCount; i++) {
    	    // 获取当前合并区域
    	    CellRangeAddress region = ((XSSFSheet) sheet).getMergedRegion(i);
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
    	((XSSFSheet) sheet).removeMergedRegion(index);
    }
    
    private static void setBordersForMergedCell(XSSFSheet sheet, CellRangeAddress region, XSSFWorkbook workbook) {
        int firstRow = region.getFirstRow();
        int lastRow = region.getLastRow();
        int firstCol = region.getFirstColumn();
        int lastCol = region.getLastColumn();

        for (int rowIndex = firstRow; rowIndex <= lastRow; rowIndex++) {
            for (int colIndex = firstCol; colIndex <= lastCol; colIndex++) {
            	 XSSFRow row = sheet.getRow(rowIndex);
                 if (row == null) {
                     row = sheet.createRow(rowIndex);
                 }
                 XSSFCell cell = row.getCell(colIndex);
                 if (cell == null) {
                     cell = row.createCell(colIndex);
                 }

                 // 保留原有文本内容
                 String originalContent = "";
                 if (cell.getCellType() == CellType.STRING) {
                     originalContent = cell.getStringCellValue();
                 }
                XSSFCellStyle originalStyle = cell.getCellStyle();
                // 设置边框样式
                XSSFCellStyle newStyle = workbook.createCellStyle();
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


}