package com.proiot.swprocess.view;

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
import com.proiot.swprocess.domain.ProductSeqflow;
import com.proiot.utils.network.URLTools;
import com.proiot.utils.pdf.PDFUtil;

public class ProductSeqflowListItext5PDFView extends AbstractItext5PdfView {

	public ProductSeqflowListItext5PDFView(Rectangle rectangle) {
		super(rectangle);
		// TODO Auto-generated constructor stub
	}

	@Override
	protected void buildPdfDocument(Map<String, Object> model,
			Document document, PdfWriter writer, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		System.out.println("OrganizationListPDFView building .....");
		response.setHeader("Content-Disposition",
				"attachment;filename=productSeqflowList.pdf");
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
		List<ProductSeqflow> productSeqflows= (List<ProductSeqflow>) model.get("productSeqflowList");
		Paragraph p1 = new Paragraph();
		p1.add(new Chunk(new LineSeparator()));
		document.add(p1);

		// document.setMargins(3, 3, 3,3);
		document.addAuthor("Clark Rao");
		document.addTitle("proiot report title");
		Font titleFontChinese = new com.itextpdf.text.Font(bfChinese, 14,
				com.itextpdf.text.Font.NORMAL);
		Paragraph title = new Paragraph("ProductSeqflow表", titleFontChinese);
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
        dataTable.addCell(PDFUtil.getColumnHeader("operator_name",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("create_by",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("update_by",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("create_datetime",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("update_datetime",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("version",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("seq_code",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("flow_index",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("product_id",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("seq_mac_addr",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("wk_mac_addr",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("wk_namecn",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("enter_time",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("exit_time",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("plan_exit_time",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("plan_enter_time",FontChinese, 	Element.ALIGN_CENTER));
        dataTable.addCell(PDFUtil.getColumnHeader("operator_id",FontChinese, 	Element.ALIGN_CENTER));
			
		
		int rowNum = 1;
		PdfPCell dataCell = null;
		if (productSeqflows != null)
			for (ProductSeqflow productSeqflow : productSeqflows) {
				dataCell = new PdfPCell(new Paragraph("" + rowNum, FontChinese));

				dataTable.addCell(dataCell);
				
				        dataCell = new PdfPCell(new Paragraph(" "+productSeqflow.getId( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+productSeqflow.getNameCn( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+productSeqflow.getNameEn( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+productSeqflow.getOperatorName( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+productSeqflow.getCreateBy( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+productSeqflow.getUpdateBy( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+productSeqflow.getCreateDatetime( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+productSeqflow.getUpdateDatetime( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+productSeqflow.getVersion( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+productSeqflow.getSeqCode( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+productSeqflow.getFlowIndex( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+productSeqflow.getProductId( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+productSeqflow.getSeqMacAddr( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+productSeqflow.getWkMacAddr( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+productSeqflow.getWkNamecn( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+productSeqflow.getEnterTime( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+productSeqflow.getExitTime( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+productSeqflow.getPlanExitTime( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+productSeqflow.getPlanEnterTime( ),FontChinese));
        dataTable.addCell(dataCell);

        dataCell = new PdfPCell(new Paragraph(" "+productSeqflow.getOperatorId( ),FontChinese));
        dataTable.addCell(dataCell);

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
