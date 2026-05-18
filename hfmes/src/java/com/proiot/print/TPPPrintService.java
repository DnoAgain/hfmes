package com.proiot.print;


import org.apache.axis2.databinding.types.soapencoding.Array;
import org.springframework.stereotype.Service;

import com.proiot.print.TPPPrintService_test.TscLibDll;
import com.sun.jna.Library;
import com.sun.jna.Native;

import antlr.collections.List;


import java.io.*;
@Service
public class TPPPrintService {
    public interface TscLibDll extends Library {
    	//System.out.println(Sytem.getProterty("jna.libray.path"));
    	
    	
    	TscLibDll INSTANCE = (TscLibDll) Native.loadLibrary ("TSCLIB", TscLibDll.class);
    
        int about ();
        int openport (String pirnterName);
        int closeport ();
        int sendcommand (String printerCommand);
        int setup (String width,String height,String speed,String density,String sensor,String vertical,String offset);
        int downloadpcx (String filename,String image_name);
        int barcode (String x,String y,String type,String height,String readable,String rotation,String narrow,String wide,String code);
        int printerfont (String x,String y,String fonttype,String rotation,String xmul,String ymul,String text);
        int clearbuffer ();
        int printlabel (String set, String copy);
        int formfeed ();
        int nobackfeed ();
        int windowsfont (int x, int y, int fontheight, int rotation, int fontstyle, int fontunderline, String szFaceName, String content);
    }
    
    public void printTest() {
   
    	
       	TscLibDll.INSTANCE.openport("tsc244");                              
       	TscLibDll.INSTANCE.setup("80", "30", "4", "8", "0", "2", "0");                          
       	TscLibDll.INSTANCE.clearbuffer(); 
       	TscLibDll.INSTANCE.windowsfont(50, 30, 30, 0, 2, 0, "宋体", "合同号:P00240/01.24/DQC-24");
       	TscLibDll.INSTANCE.windowsfont(50, 70, 30, 0, 2, 0, "宋体", "方案:Cpt+V+V");
       	TscLibDll.INSTANCE.barcode("20", "120", "128", "60", "1", "0", "2.5", "2.5", "P00240/01/G01/V/1");
       	TscLibDll.INSTANCE.printlabel("1", "1");                                                   
       	TscLibDll.INSTANCE.closeport();    
    }
    
    public void printAirboxBarcode(String printerName, String wbs, String category,String combineType, String barcode) {
       	//TscLibDll.INSTANCE.openport("tsc244");
	 	
	 	
	    TscLibDll.INSTANCE.openport(printerName);     
       	TscLibDll.INSTANCE.setup("80", "30", "4", "8", "0", "2", "0");                          
       	TscLibDll.INSTANCE.clearbuffer(); 
       	
       	
    	TscLibDll.INSTANCE.windowsfont(50, 10, 30, 0, 0, 0, "宋体", "合同号:"+wbs);
       	TscLibDll.INSTANCE.windowsfont(50, 50, 30, 0, 0, 0, "宋体", "产品大类:"+category);
       	TscLibDll.INSTANCE.windowsfont(50, 90, 30, 0, 0, 0, "宋体", "方案:"+combineType);
       	/***/
//       	if (barcode.length()>21) {
//       		TscLibDll.INSTANCE.windowsfont(20, 74, 26, 0, 2, 0, "宋体", "合同号:"+wbs);
//           	TscLibDll.INSTANCE.windowsfont(20, 108, 26, 0, 2, 0, "宋体", "产品大类:"+category);
//           	TscLibDll.INSTANCE.windowsfont(20, 142, 26, 0, 2, 0, "宋体", "方案:"+combineType);
//           	
//           	String command = "QRCODE 420,16,Q,8,A,0,M2,S7,\""+ barcode +"\"";
//           	TscLibDll.INSTANCE.sendcommand(command);
//			
//		}else {
//			TscLibDll.INSTANCE.windowsfont(20, 67, 30, 0, 2, 0, "宋体", "合同号:"+wbs);
//	       	TscLibDll.INSTANCE.windowsfont(20, 105, 30, 0, 2, 0, "宋体", "产品大类:"+category);
//	       	TscLibDll.INSTANCE.windowsfont(20, 143, 30, 0, 2, 0, "宋体", "方案:"+combineType);
//	       	
//	       	String command = "QRCODE 420,16,Q,8,A,0,M2,S7,\""+ barcode +"\"";
//	       	TscLibDll.INSTANCE.sendcommand(command);
//			
//		}

       	
       	if(barcode.length()>21) {
       		//TscLibDll.INSTANCE.barcode("30", "125", "EAN128", "60", "0", "0", "1", "1", barcode);
       		TscLibDll.INSTANCE.barcode("100", "125", "EAN128", "60", "0", "0", "1", "1", barcode);
       	}else {
       		//TscLibDll.INSTANCE.barcode("50", "125", "EAN128", "60", "0", "0", "2.3", "1", barcode);
       		TscLibDll.INSTANCE.barcode("100", "125", "EAN128", "60", "0", "0", "2.3", "1", barcode);
       	}
       	TscLibDll.INSTANCE.windowsfont(150, 185, 35, 0, 0, 0, "ARIAL",barcode);
       	/**end **/
       	
       	TscLibDll.INSTANCE.printlabel("1", "1");                                                   
       	TscLibDll.INSTANCE.closeport();    
    }
    
   
    public static void main(String[] args) {
    	System.setProperty("jna.debug_load", "true");
    	//System.setProperty("jna.libray.path", "D:\\software\\dll64");
    	System.out.println(System.getProperty("jna.libray.path"));
    	TPPPrintService service =new TPPPrintService();
    	service.printTest();
        
    }

	public void printBreakerCode(String printerName,String wbs, String barcode) {
		 TscLibDll.INSTANCE.openport(printerName);     
		 TscLibDll.INSTANCE.setup("80", "30", "4", "8", "0", "2", "0");                          
	       	TscLibDll.INSTANCE.clearbuffer(); 
	       	
	       	/***/
//	       	TscLibDll.INSTANCE.windowsfont(20, 67, 35, 0, 2, 0, "宋体", "断路器");
//	       	TscLibDll.INSTANCE.windowsfont(20, 105, 35, 0, 2, 0, "宋体", "合同号:"+wbs);
//	       	TscLibDll.INSTANCE.windowsfont(20, 143, 35, 0, 2, 0, "宋体", "类型："+getCategory(wbs));
	       	TscLibDll.INSTANCE.windowsfont(50, 10, 35, 0, 0, 0, "宋体", "断路器");
			 TscLibDll.INSTANCE.windowsfont(50, 50, 35, 0, 0, 0, "宋体", "合同号:"+wbs);
			 TscLibDll.INSTANCE.windowsfont(50, 90, 35, 0, 0, 0, "宋体", "类型："+getCategory(wbs));
	       	TscLibDll.INSTANCE.barcode("90", "125", "128", "60", "0", "0", "2.3", "1", barcode);
	       	TscLibDll.INSTANCE.windowsfont(150, 185, 35, 0, 0, 0, "ARIAL",barcode);
//	       	String command = "QRCODE 420,16,Q,8,A,0,M2,S3,\""+ barcode +"\"";
//	       	TscLibDll.INSTANCE.sendcommand(command);
	       	
	       	/**end **/
	       	
	       	TscLibDll.INSTANCE.printlabel("1", "1");                                                   
	       	TscLibDll.INSTANCE.closeport();    
		
	}
	public String getCategory(String wbs) {
		 if(wbs==null) return "";
		 if(wbs.length()<11)return "";
		String s=wbs.substring(9,11);
		 switch(s) {
		 case  "24":
			 return "DQS-12";
		 case "25":
			 return "DQS-24";
		 case "26":
			 return "DQS-40.5";
		 case "27":
			 return "DQC-12";
		 case "28":
			 return "DQC-24";
		 case "29":
			 return "DQC-40.5";
		 case "30":
			 return "DQC-38";
		 case "41":
			 return "DQK-12";
		 case "42":
			 return "DQK-24";
		 case "44":
			 return "DQN-12";
		 }
		 return "";
	}
	
}
