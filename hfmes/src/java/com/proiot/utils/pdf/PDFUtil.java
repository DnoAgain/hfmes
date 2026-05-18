package com.proiot.utils.pdf;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Element;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Font;
import com.itextpdf.text.pdf.PdfPCell;

public interface PDFUtil {
      public static  PdfPCell getColumnHeader(String headerText, Font  font, int align){
    	 Paragraph columnHeader= new Paragraph(headerText,font); 
  		columnHeader.setAlignment(align);
  		PdfPCell headCell = new PdfPCell(columnHeader);
  		headCell.setVerticalAlignment(align);
  		headCell.setHorizontalAlignment(align);
  		headCell.setBackgroundColor(BaseColor.LIGHT_GRAY);
  		return headCell;
      }
}
