
package com.proiot.print;

import java.io.File;
import java.util.HashMap;

import com.proiot.utils.database.FreeMarkers;
import com.proiot.utils.file.FileUtils;
import com.zebra.sdk.comm.ConnectionException;
import com.zebra.sdk.comm.TcpConnection;
import com.zebra.sdk.printer.PrinterLanguage;
import com.zebra.sdk.printer.ZebraPrinter;
import com.zebra.sdk.printer.ZebraPrinterFactory;

import freemarker.template.Configuration;
import freemarker.template.Template;

public class PrintZPL {

    private void sendFileToPrinter() throws ConnectionException {

        // DriverPrinterConnection printerConnection = new DriverPrinterConnection("ZDesigner ZT230-300dpi ZPL");
       // TcpConnection printerConnection = new TcpConnection("192.168.10.201", 9100);
    	 //TcpConnection printerConnection = new TcpConnection("192.168.68.98", 9100);
    	 TcpConnection printerConnection = new TcpConnection("192.168.204.206", 9100);
        try {

            System.out.println("step 1");
            printerConnection.open();
            System.out.println("step 2");
            // ZebraPrinter printer = ZebraPrinterFactory.getInstance(printerConnection);
            ZebraPrinter printer = ZebraPrinterFactory.getInstance(PrinterLanguage.ZPL, printerConnection);
            System.out.println("step 3");

            String filePath = getFilePath();
            printer.sendFileContents(filePath);
        } catch (ConnectionException e) {
            System.out.println("error 1");
            e.printStackTrace();

        } finally {
            try {
                if (printerConnection != null)
                    printerConnection.close();
            } catch (ConnectionException e) {
            }
        }
    }
  //simsun.ttc
    public String getFilePath() {
        
    	String s = "/Users/raohanmin/Documents/temp/zebraprint/t15.prn";
        return s;
    }
    
    
    public void printZPLPrint(String printerIp,String printfile) throws ConnectionException {

        // DriverPrinterConnection printerConnection = new DriverPrinterConnection("ZDesigner ZT230-300dpi ZPL");
        TcpConnection printerConnection = new TcpConnection(printerIp, 9100);
        try {

            System.out.println("step 1");
            printerConnection.open();
            System.out.println("step 2");
            // ZebraPrinter printer = ZebraPrinterFactory.getInstance(printerConnection);
            ZebraPrinter printer = ZebraPrinterFactory.getInstance(PrinterLanguage.ZPL, printerConnection);
            System.out.println("step 3");

            
            printer.sendFileContents(printfile);
        } catch (ConnectionException e) {
            System.out.println("error 1");
            e.printStackTrace();

        } finally {
            try {
                if (printerConnection != null)
                    printerConnection.close();
            } catch (ConnectionException e) {
            }
        }
    }

    public static void main(String args[]) {
        PrintZPL service = new PrintZPL();
        try {
           // service.sendFileToPrinter();
        	Configuration cfg = new Configuration();
//    		cfg.setDirectoryForTemplateLoading(new File("D:\\print_information\\ZEBRA\\test1.prn"));
//    		
//    		HashMap<String, Object> model = new HashMap<String,Object>();
//    		String platformcode[]=[1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20];
//    		String exportfile="D:\\print_information\\ZEBRA\\"+platformcode[i]+".prn";
//    		model.put("platformcode", platformcode);
//    		Template template = cfg.getTemplate(exportfile);
//    		
//    		String content = FreeMarkers.renderTemplate(template, model);
//    		//FileUtils.writeWithFileChannerDMA(content, exportfile,true);
//    		FileUtils.writeWithFile(content, exportfile,true);
//        	service.printZPLPrint("192.168.1.249", exportfile);
	    	
	    	 cfg.setDirectoryForTemplateLoading(new File("D:\\print_information\\ZEBRA\\"));
	         
	         HashMap<String, Object> model = new HashMap<>();
	         String[] platformcode = {"21"};
	         
	         for (int i = 0; i < platformcode.length; i++) {
	             model.put("platformcode", platformcode[i]);
	             
	             Template template = cfg.getTemplate("test1.prn");
	             String exportfile = "D:\\print_information\\ZEBRA\\" + platformcode[i] + ".prn";
	             
	             String content = FreeMarkers.renderTemplate(template, model);
	             FileUtils.writeWithFile(content, exportfile, true);
	             
	             service.printZPLPrint("192.168.1.249", exportfile);
	         }
	         
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
}
