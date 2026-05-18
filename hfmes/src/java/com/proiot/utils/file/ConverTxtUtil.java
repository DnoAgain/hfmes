package com.proiot.utils.file;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.zip.GZIPInputStream;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;

public class ConverTxtUtil {
	
	public ArrayList<String>   stream(String path) throws FileNotFoundException, IOException {  
        Long startTime = System.currentTimeMillis();  
        ArrayList<String> lines= new ArrayList<String>();
        BufferedReader reader = getReader(new File(path));  
  
        String line;  
        while ((line = reader.readLine()) != null) {  
           lines.add(line) ;  
        }  
        Long estimatedTime = System.currentTimeMillis() - startTime;  
        System.out.printf("stream Diff: %d ms\n", estimatedTime); 
        return lines;
  
    }  
	public void WriteToExcel(String path, ArrayList<String> lines){
		File inputFile = new File(path);
		
		//POIFSFileSystem fs = new POIFSFileSystem(inputFile.getInputStream());
	}
	 public  BufferedReader getReader(File f) throws FileNotFoundException, IOException {  
	        BufferedReader reader = null;  
	        if (f.getName().endsWith(".gz")) {  
	            reader = new BufferedReader(new InputStreamReader(new GZIPInputStream(new FileInputStream(f))));  
	        } else {  
	            reader = new BufferedReader(new InputStreamReader(new FileInputStream(f)));  
	        }  
	        return reader;  
	    } 
	 public static void main(String args[]){
		 
	 }
}
