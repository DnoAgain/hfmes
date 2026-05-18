package com.proiot.qc.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;
import com.proiot.utils.others.StringTool;

import com.proiot.qc.domain.ProductQcRemark;

public class ProductQcRemarkListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		response.setHeader("Content-Disposition","attachment;filename=productQcRemarkList.xls");
		Sheet sheet= workbook.createSheet("ProductQcRemark List");
		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("Code");
		        header.createCell(1).setCellValue("id");
        header.createCell(2).setCellValue("wbs");
        header.createCell(3).setCellValue("product_plan_cabinet_id");
        header.createCell(4).setCellValue("plan_id");
        header.createCell(5).setCellValue("product_plan_cabinet_output_id");
        header.createCell(6).setCellValue("create_by");
        header.createCell(7).setCellValue("create_datetime");
        header.createCell(8).setCellValue("update_datetime");
        header.createCell(9).setCellValue("update_by");
        header.createCell(10).setCellValue("version");
        header.createCell(11).setCellValue("name_cn");
        header.createCell(12).setCellValue("name_en");
        header.createCell(13).setCellValue("q01001");
        header.createCell(14).setCellValue("q01002");
        header.createCell(15).setCellValue("q01003");
        header.createCell(16).setCellValue("q01004");
        header.createCell(17).setCellValue("q01005");
        header.createCell(18).setCellValue("q01006");
        header.createCell(19).setCellValue("q01007");
        header.createCell(20).setCellValue("q01008");
        header.createCell(21).setCellValue("q01009");
        header.createCell(22).setCellValue("q01010");
        header.createCell(23).setCellValue("q01011");
        header.createCell(24).setCellValue("q01012");
        header.createCell(25).setCellValue("q01013");
        header.createCell(26).setCellValue("q01014");
        header.createCell(27).setCellValue("q01015");
        header.createCell(28).setCellValue("q01016");
        header.createCell(29).setCellValue("q04001");
        header.createCell(30).setCellValue("q04002");
        header.createCell(31).setCellValue("q04003");
        header.createCell(32).setCellValue("q04004");
        header.createCell(33).setCellValue("q04005");
        header.createCell(34).setCellValue("q04006");
        header.createCell(35).setCellValue("q04007");
        header.createCell(36).setCellValue("q04008");
        header.createCell(37).setCellValue("q03001");
        header.createCell(38).setCellValue("q03002");
        header.createCell(39).setCellValue("q03003");
        header.createCell(40).setCellValue("q03004");
        header.createCell(41).setCellValue("q03005");
        header.createCell(42).setCellValue("q03006");
        header.createCell(43).setCellValue("q03007");
        header.createCell(44).setCellValue("q02001");
        header.createCell(45).setCellValue("q02002");
        header.createCell(46).setCellValue("q02003");
        header.createCell(47).setCellValue("q02004");
        header.createCell(48).setCellValue("q02005");
        header.createCell(49).setCellValue("q02006");
        header.createCell(50).setCellValue("q02007");
        header.createCell(51).setCellValue("q02008");
        header.createCell(52).setCellValue("q02009");
        header.createCell(53).setCellValue("q02010");
        header.createCell(54).setCellValue("q04009");

		
		int rowNum=1;
		List<ProductQcRemark> productQcRemarks = (List<ProductQcRemark>)model.get("productQcRemarkList");
		for(ProductQcRemark productQcRemark:productQcRemarks){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(productQcRemark.getCode());
			        row.createCell(1).setCellValue(productQcRemark.getId( ));
        row.createCell(2).setCellValue(productQcRemark.getWbs( ));
        row.createCell(3).setCellValue(productQcRemark.getProductPlanCabinetId( ));
        row.createCell(4).setCellValue(productQcRemark.getPlanId( ));
        row.createCell(5).setCellValue(productQcRemark.getProductPlanCabinetOutputId( ));
        row.createCell(6).setCellValue(productQcRemark.getCreateBy( ));
        row.createCell(7).setCellValue(StringTool.formateDate(productQcRemark.getCreateDatetime( )));
        row.createCell(8).setCellValue(StringTool.formateDate(productQcRemark.getUpdateDatetime( )));
        row.createCell(9).setCellValue(productQcRemark.getUpdateBy( ));
        row.createCell(10).setCellValue(productQcRemark.getVersion( ));
        row.createCell(11).setCellValue(productQcRemark.getNameCn( ));
        row.createCell(12).setCellValue(productQcRemark.getNameEn( ));
        row.createCell(13).setCellValue(productQcRemark.getQ01001( ));
        row.createCell(14).setCellValue(productQcRemark.getQ01002( ));
        row.createCell(15).setCellValue(productQcRemark.getQ01003( ));
        row.createCell(16).setCellValue(productQcRemark.getQ01004( ));
        row.createCell(17).setCellValue(productQcRemark.getQ01005( ));
        row.createCell(18).setCellValue(productQcRemark.getQ01006( ));
        row.createCell(19).setCellValue(productQcRemark.getQ01007( ));
        row.createCell(20).setCellValue(productQcRemark.getQ01008( ));
        row.createCell(21).setCellValue(productQcRemark.getQ01009( ));
        row.createCell(22).setCellValue(productQcRemark.getQ01010( ));
        row.createCell(23).setCellValue(productQcRemark.getQ01011( ));
        row.createCell(24).setCellValue(productQcRemark.getQ01012( ));
        row.createCell(25).setCellValue(productQcRemark.getQ01013( ));
        row.createCell(26).setCellValue(productQcRemark.getQ01014( ));
        row.createCell(27).setCellValue(productQcRemark.getQ01015( ));
        row.createCell(28).setCellValue(productQcRemark.getQ01016( ));
        row.createCell(29).setCellValue(productQcRemark.getQ04001( ));
        row.createCell(30).setCellValue(productQcRemark.getQ04002( ));
        row.createCell(31).setCellValue(productQcRemark.getQ04003( ));
        row.createCell(32).setCellValue(productQcRemark.getQ04004( ));
        row.createCell(33).setCellValue(productQcRemark.getQ04005( ));
        row.createCell(34).setCellValue(productQcRemark.getQ04006( ));
        row.createCell(35).setCellValue(productQcRemark.getQ04007( ));
        row.createCell(36).setCellValue(productQcRemark.getQ04008( ));
        row.createCell(37).setCellValue(productQcRemark.getQ03001( ));
        row.createCell(38).setCellValue(productQcRemark.getQ03002( ));
        row.createCell(39).setCellValue(productQcRemark.getQ03003( ));
        row.createCell(40).setCellValue(productQcRemark.getQ03004( ));
        row.createCell(41).setCellValue(productQcRemark.getQ03005( ));
        row.createCell(42).setCellValue(productQcRemark.getQ03006( ));
        row.createCell(43).setCellValue(productQcRemark.getQ03007( ));
        row.createCell(44).setCellValue(productQcRemark.getQ02001( ));
        row.createCell(45).setCellValue(productQcRemark.getQ02002( ));
        row.createCell(46).setCellValue(productQcRemark.getQ02003( ));
        row.createCell(47).setCellValue(productQcRemark.getQ02004( ));
        row.createCell(48).setCellValue(productQcRemark.getQ02005( ));
        row.createCell(49).setCellValue(productQcRemark.getQ02006( ));
        row.createCell(50).setCellValue(productQcRemark.getQ02007( ));
        row.createCell(51).setCellValue(productQcRemark.getQ02008( ));
        row.createCell(52).setCellValue(productQcRemark.getQ02009( ));
        row.createCell(53).setCellValue(productQcRemark.getQ02010( ));
        row.createCell(54).setCellValue(productQcRemark.getQ04009( ));

			}
	}

}
