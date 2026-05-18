package com.proiot.frame.view;

import java.util.ArrayList;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.ColumnText;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfPageEventHelper;
import com.itextpdf.text.pdf.PdfTemplate;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.draw.LineSeparator;

public class ProiotPdfPageEventHelper extends PdfPageEventHelper {
	public String header = "";
	public int presentFontSize = 12;
	public Rectangle pageSize = PageSize.A4;
	public PdfTemplate total;	
	public ArrayList<PdfTemplate> PdfTemplates;
	public BaseFont baseFont = null;
	public Font fontDetail = null;
    public BaseFont getBaseFont() {
		return baseFont;
	}

	public void setBaseFont(BaseFont bf) {
		this.baseFont = bf;
	}

	public ProiotPdfPageEventHelper(String yeMei, BaseFont baseFont, int presentFontSize,
			Rectangle pageSize) {
		this.header = yeMei;
		this.presentFontSize = presentFontSize;
		this.pageSize = pageSize;
		this.baseFont= baseFont;
		try{
			if(baseFont==null) baseFont=BaseFont.createFont("STSong-Light","UniGB-UCS2-H", false);
			if(fontDetail==null)fontDetail = new Font(baseFont,presentFontSize,Font.NORMAL);			
		}catch(Exception e){
			e.printStackTrace();
		}
		PdfTemplates = new ArrayList<PdfTemplate>();
		
		
	}

	public void onOpenDocument(PdfWriter writer, Document document) {
		System.out.println("proiot start pdf docuemnt");
		
		Phrase headerPhrase = new Phrase("clark page header ", fontDetail);
		ColumnText.showTextAligned(writer.getDirectContent(),
				Element.ALIGN_LEFT, headerPhrase ,
				document.left(), document.top()+ 20, 0);
	}
   /*it seems the method won't be triggered ***/
	public void onStartPage(PdfWriter writer, Document document) {
		System.out.println("proiot start pdf page");		
		Phrase headerPhrase = new Phrase(header, fontDetail);		
		ColumnText.showTextAligned(writer.getDirectContent(),
				Element.ALIGN_LEFT, headerPhrase ,
				document.left(), document.top()+ 20, 0);
		
		
		PdfContentByte linecb = writer.getDirectContent();
		linecb.saveState();
		linecb.setLineWidth(1);
		linecb.setColorStroke(BaseColor.ORANGE) ;
		//linecb.setColorFill(BaseColor.BLUE); 
		linecb.moveTo(document.left(), document.top()+5);
	    linecb.lineTo(document.right(), document.top()+5);
	    linecb.closePathFillStroke();
	    linecb.restoreState();
	    
	}

	public void onEndPage(PdfWriter writer,  Document document){
		System.out.println("proiot end pdf page");
		
		/***drawLine ***/
		PdfContentByte linecb = writer.getDirectContent();
		linecb.saveState();
		linecb.setLineWidth(1);
		linecb.setColorStroke(BaseColor.ORANGE) ;
		//linecb.setColorFill(BaseColor.BLUE); 
		linecb.moveTo(document.left(), document.bottom());
	    linecb.lineTo(document.right(), document.bottom());
	    linecb.closePathFillStroke();
	    linecb.restoreState();
		
		/**end draw line **/	 
		total = writer.getDirectContent().createTemplate(300, 25);// 共 页 的矩形的宽高
		int pageS = writer.getPageNumber();
		String foot1 = "第 " + pageS + " 页 /共";
	    Phrase footer = new Phrase(foot1, fontDetail);
	    float len = baseFont.getWidthPoint(foot1, presentFontSize);
	    PdfContentByte cb = writer.getDirectContent();
	    ColumnText.showTextAligned(cb, Element.ALIGN_CENTER, footer,
	    		(document.rightMargin() + document.right() + document.leftMargin() - document.left() - len) / 2.0F + 20F, 
	    		document.bottom() - 12, 0);		
	    cb.addTemplate(total,
	    		(document.rightMargin() + document.right() + document.leftMargin() - document.left()) / 2.0F +20F, 
	    		document.bottom()-15);
	    PdfTemplates.add(total);
		
	}
	
	public void onCloseDocument(PdfWriter writer,
            Document document){
		  
	        System.out.println("bootom margin" +document.bottomMargin()+ "," + document.bottom());
	        for(PdfTemplate  template:PdfTemplates){
	        	template.setFontAndSize(baseFont, presentFontSize);// 生成的模版的字体、颜色
	        	
	        	template.beginText();		        	
			    String foot2 = " " +(writer.getPageNumber() - 1) + " 页 厦门全向科技公司";			   
			    template.showTextAligned(Element.ALIGN_CENTER, foot2, 50, 3, 0);
			    template.endText();
			    template.closePath();
			    /***下面方法均可以****/
			  /*  
	        	String foot2 = " " +(writer.getPageNumber() - 1) + " 页  厦门全向科技公司";
			    Phrase footer = new Phrase(foot2, fontDetail);
			    float len = baseFont.getWidthPoint(foot2, presentFontSize);			 
			    ColumnText.showTextAligned(template, Element.ALIGN_CENTER, footer,
			    		50, 3, 0);		*/
	        }
	 
		
	}
}
