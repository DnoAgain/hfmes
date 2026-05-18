package com.proiot.test;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.Date;

import com.itextpdf.text.Document;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;


 
public class PdfTest  {
    public static void main(String[] args) {   
       Document doc = null;  
       String USER_PASS="clark";
       String OWNER_PASS ="rao";
       
       try {   
    	   OutputStream file = new FileOutputStream(new File("g:\\temp\\temp4.pdf"));

           Document document = new Document();
           PdfWriter writer = PdfWriter.getInstance(document, file);

           writer.setEncryption(USER_PASS.getBytes(), OWNER_PASS.getBytes(),
                   PdfWriter.ALLOW_PRINTING, PdfWriter.DO_NOT_ENCRYPT_METADATA);

           document.open();
           document.add(new Paragraph("Hello World, iText"));
           document.add(new Paragraph(new Date().toString()));

           document.close();
           file.close();

        } catch (Exception e) {   
            e.printStackTrace();   
        } finally {   
            doc.close();   
        }   
    }  
}
