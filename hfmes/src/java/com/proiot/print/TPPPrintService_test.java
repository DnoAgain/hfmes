package com.proiot.print;


import org.springframework.stereotype.Service;

import com.sun.jna.Library;
import com.sun.jna.Native;
import java.io.*;
@Service
public class TPPPrintService_test {
	//您可以创建一个接口，继承自 Library 类，并使用 Native.loadLibrary() 方法来加载动态链接库
	//这样使用的原因是因为 TSCLIB.dll 是一个动态链接库，它提供了一些函数来控制打印机。
	//而 Java 本身并不能直接调用动态链接库中的函数，所以我们需要使用 JNA 库来实现这个功能。
	//JNA 库提供了一种简单的方式来访问动态链接库中的函数，只需要定义一个接口并继承自 Library 类，然后使用 Native.loadLibrary() 方法来加载动态链接库即可。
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
   
    	System.setProperty("jna.encoding", "GBK");
       	TscLibDll.INSTANCE.openport("tsc244");                              
       	TscLibDll.INSTANCE.setup("80", "30", "4", "8", "0", "2", "0");                          
       	TscLibDll.INSTANCE.clearbuffer(); 
       	String command = "QRCODE 420,16,Q,8,A,0,M2,S3,\"P00240/01/G01/V/1\"";
       	TscLibDll.INSTANCE.sendcommand(command);
       	TscLibDll.INSTANCE.windowsfont(20, 67, 30, 0, 2, 0, "宋体 常规", "断路器");
       	TscLibDll.INSTANCE.windowsfont(20, 105, 30, 0, 2, 0, "宋体 常规", "合同号:P00240/01.24/DQC-24");
       	TscLibDll.INSTANCE.windowsfont(20, 143, 30, 0, 2, 0, "宋体 常规", "方案:Cpt+V+V");
       	//TscLibDll.INSTANCE.barcode("20", "120", "128", "60", "1", "0", "2.5", "2.5", "P00240/01/G01/V/1");
       	TscLibDll.INSTANCE.printlabel("1", "1");                                                   
       	TscLibDll.INSTANCE.closeport();    
    }
    
 public void printAirboxBarcode(String printerName, String wbs, String category,String combineType, String barcode) {
       	//TscLibDll.INSTANCE.openport("tsc244");        
	    TscLibDll.INSTANCE.openport(printerName);     
       	TscLibDll.INSTANCE.setup("80", "30", "4", "8", "0", "2", "0");                          
       	TscLibDll.INSTANCE.clearbuffer(); 
       	
       	/***/
       	TscLibDll.INSTANCE.windowsfont(50, 10, 30, 0, 0, 0, "宋体", "合同号:"+wbs);
       	TscLibDll.INSTANCE.windowsfont(50, 50, 30, 0, 0, 0, "宋体", "产品大类:"+category);
       	TscLibDll.INSTANCE.windowsfont(50, 90, 30, 0, 0, 0, "宋体", "方案:"+combineType);
       	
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
    	//无法加载到动态链接库文件路径，需要将动态链接库放到项目根目录下，推荐开启 JNA 驱动加载 debug 模式
    	System.setProperty("jna.debug_load", "true");
    	//System.setProperty("jna.libray.path", "D:\\software\\dll64");
    	System.out.println(System.getProperty("jna.libray.path"));
    	TPPPrintService_test service =new TPPPrintService_test();
    	service.printTest();
        
    }

	public void printBreakerCode(String printerName,String wbs, String barcode) {
		 TscLibDll.INSTANCE.openport(printerName);     
		 TscLibDll.INSTANCE.setup("80", "30", "4", "8", "0", "2", "0");                          
		 TscLibDll.INSTANCE.clearbuffer(); 
	       	
		 /***/
		 TscLibDll.INSTANCE.windowsfont(50, 10, 35, 0, 0, 0, "宋体", "断路器");
		 TscLibDll.INSTANCE.windowsfont(50, 50, 35, 0, 0, 0, "宋体", "合同号:"+wbs);
		 TscLibDll.INSTANCE.windowsfont(50, 90, 35, 0, 0, 0, "宋体", "类型："+getCategory(wbs));
		 TscLibDll.INSTANCE.barcode("90", "125", "128", "60", "0", "0", "2.3", "1", barcode);
		 TscLibDll.INSTANCE.windowsfont(150, 185, 35, 0, 0, 0, "ARIAL",barcode);
	       	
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
