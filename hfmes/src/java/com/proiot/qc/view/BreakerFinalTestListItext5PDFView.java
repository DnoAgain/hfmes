package com.proiot.qc.view;

import java.awt.Color;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.itextpdf.text.Anchor;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.draw.DottedLineSeparator;
import com.itextpdf.text.pdf.draw.LineSeparator;
import com.proiot.frame.view.AbstractItext5PdfView;
import com.proiot.frame.view.ProiotPdfPageEventHelper;
import com.proiot.qc.domain.BreakerFinalTest;
import com.proiot.utils.network.URLTools;
import com.proiot.utils.pdf.PDFUtil;

public class BreakerFinalTestListItext5PDFView extends AbstractItext5PdfView {

	public BreakerFinalTestListItext5PDFView(Rectangle rectangle) {
		super(rectangle);
		// TODO Auto-generated constructor stub
	}

	@Override
	protected void buildPdfDocument(Map<String, Object> model,
			Document document, PdfWriter writer, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		System.out.println("OrganizationListPDFView building .....");
		response.setHeader("Content-Disposition",
				"attachment;filename=breakerFinalTestList.pdf");
		/*
		 * BaseFont bfChinese = BaseFont.createFont("STSong-Light",
		 * "UniGB-UCS2-H", BaseFont.NOT_EMBEDDED); Font FontChinese = new
		 * com.itextpdf.text.Font(bfChinese, 12, com.itextpdf.text.Font.NORMAL);
		 */
		/*
		 * BaseFont bfChinese =
		 * BaseFont.createFont("c:\\windows\\fonts\\simhei.ttf",
		 * BaseFont.IDENTITY_H, BaseFont.NOT_EMBEDDED); Font FontChinese = new
		 * com.itextpdf.text.Font(bfChinese, 12, com.itextpdf.text.Font.NORMAL);
		 */
		/*
		 * BaseFont bfChinese =
		 * BaseFont.createFont("c:\\windows\\fonts\\stxihei.ttf",
		 * BaseFont.IDENTITY_H, BaseFont.NOT_EMBEDDED); Font FontChinese = new
		 * com.itextpdf.text.Font(bfChinese, 12, com.itextpdf.text.Font.NORMAL);
		 */
		String fonturl = URLTools.getContextFullURL(request)
				+ "/assets/font/STXIHEI.TTF";
		BaseFont bfChinese = BaseFont.createFont(fonturl, BaseFont.IDENTITY_H,
				BaseFont.NOT_EMBEDDED);
		Font FontChinese = new com.itextpdf.text.Font(bfChinese, 12,
				com.itextpdf.text.Font.NORMAL);
		writer.setPageEvent(new ProiotPdfPageEventHelper("Proiot", bfChinese,
				9, PageSize.A4));
		List<BreakerFinalTest> breakerFinalTests= (List<BreakerFinalTest>) model.get("breakerFinalTestList");
		Paragraph p1 = new Paragraph();
		p1.add(new Chunk(new LineSeparator()));
		document.add(p1);

		// document.setMargins(3, 3, 3,3);
		document.addAuthor("Clark Rao");
		document.addTitle("proiot report title");
		Font titleFontChinese = new com.itextpdf.text.Font(bfChinese, 14,
				com.itextpdf.text.Font.NORMAL);
		Paragraph title = new Paragraph("BreakerFinalTest表", titleFontChinese);
		title.setAlignment(Element.ALIGN_CENTER);
		document.add(title);
		float[] widths = { 10f, 20f, 35f, 35f };
		PdfPTable dataTable = new PdfPTable(widths);
		dataTable.setWidthPercentage(98);
		dataTable.setSpacingBefore(5);

		Paragraph columnHeader = null;

		dataTable.addCell(PDFUtil.getColumnHeader("序号", FontChinese,
				Element.ALIGN_CENTER));
	            dataTable.addCell(PDFUtil.getColumnHeader("id",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("name_cn",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("name_en",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("create_by",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("update_by",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("create_datetime",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("update_datetime",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("version",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("start_time",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("end_time",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("withstand_voltage_result",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("resistance_result",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("switchonoff_result",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("line_result",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("resistance_a",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("resistance_b",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("resistance_c",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("inspector_code",FontChinese, 	Element.ALIGN_CENTER));
			
		
		int rowNum = 1;
		PdfPCell dataCell = null;
		if (breakerFinalTests != null)
			for (BreakerFinalTest breakerFinalTest : breakerFinalTests) {
				dataCell = new PdfPCell(new Paragraph("" + rowNum, FontChinese));

				dataTable.addCell(dataCell);
				
				        dataCell = new PdfPCell(new Paragraph(" "+breakerFinalTest.getId( ),FontChinese));
        dataTable.addCell(dataCell);

        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+breakerFinalTest.getNameCn( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+breakerFinalTest.getNameEn( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+breakerFinalTest.getCreateBy( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+breakerFinalTest.getUpdateBy( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+breakerFinalTest.getCreateDatetime( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+breakerFinalTest.getUpdateDatetime( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+breakerFinalTest.getVersion( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+breakerFinalTest.getStartTime( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+breakerFinalTest.getEndTime( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+breakerFinalTest.getWithstandVoltageResult( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+breakerFinalTest.getResistanceResult( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+breakerFinalTest.getSwitchonoffResult( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+breakerFinalTest.getLineResult( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+breakerFinalTest.getResistanceA( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+breakerFinalTest.getResistanceB( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+breakerFinalTest.getResistanceC( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+breakerFinalTest.getInspectorCode( ),FontChinese));
        dataTable.addCell(dataCell);



				
				dataTable.addCell(dataCell);
				rowNum++;
				// if(rowNum%10==0)document.newPage();

			}

		document.add(dataTable);

		Paragraph p2 = new Paragraph();
		p2.add(new Chunk(new DottedLineSeparator()));
		document.add(p2);

		FontChinese.setColor(0, 0, 200);
		FontChinese.setSize(10);
		Anchor anchor = new Anchor("厦门全向物联网科技", FontChinese);
		anchor.setReference("http://www.gov.cn");
		document.add(anchor);
	}

}
