package com.proiot.product.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.product.domain.ProductPlanRouter;

public class ProductPlanRouterListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=productPlanRouterList.xls");
		Sheet sheet= workbook.createSheet("ProductPlanRouter List");
		Row header = sheet.createRow(0);
		int columnIndex=0;
		header.createCell(0).setCellValue("Code");
		        header.createCell(columnIndex++).setCellValue("id");
        header.createCell(columnIndex++).setCellValue("name_cn");
        header.createCell(columnIndex++).setCellValue("name_en");
        header.createCell(columnIndex++).setCellValue("create_by");
        header.createCell(columnIndex++).setCellValue("update_by");
        header.createCell(columnIndex++).setCellValue("create_datetime");
        header.createCell(columnIndex++).setCellValue("update_datetime");
        header.createCell(columnIndex++).setCellValue("version");
        header.createCell(columnIndex++).setCellValue("qty");
        header.createCell(columnIndex++).setCellValue("wbs");
        header.createCell(columnIndex++).setCellValue("router_no");
        header.createCell(columnIndex++).setCellValue("order_no");
        header.createCell(columnIndex++).setCellValue("complete_qty");
        header.createCell(columnIndex++).setCellValue("working_qty");
        header.createCell(columnIndex++).setCellValue("customer_name_cn");
        header.createCell(columnIndex++).setCellValue("height");
        header.createCell(columnIndex++).setCellValue("depth");
        header.createCell(columnIndex++).setCellValue("weight");
        header.createCell(columnIndex++).setCellValue("width");
        header.createCell(columnIndex++).setCellValue("serial_type");
        header.createCell(columnIndex++).setCellValue("rated_voltage");
        header.createCell(columnIndex++).setCellValue("rated_current");
        header.createCell(columnIndex++).setCellValue("rate_frquency");
        header.createCell(columnIndex++).setCellValue("rated_shortcircuit_breaking_current");
        header.createCell(columnIndex++).setCellValue("rated_shortcircuit_making_peak_current");
        header.createCell(columnIndex++).setCellValue("rated_peak_withstand_peak_current");
        header.createCell(columnIndex++).setCellValue("rated_shorttime_withstand_current");
        header.createCell(columnIndex++).setCellValue("rated_short_duration");
        header.createCell(columnIndex++).setCellValue("rated_lightning_impulse_withstand_phase_voltage");
        header.createCell(columnIndex++).setCellValue("rated_lightning_impulse_withstand_across_voltage");
        header.createCell(columnIndex++).setCellValue("rated_powerfrequency_withstand_phase_voltage");
        header.createCell(columnIndex++).setCellValue("rated_powerfrequency_withstand_across_voltage");
        header.createCell(columnIndex++).setCellValue("rated_powerfrequency_withstand_voltage");
        header.createCell(columnIndex++).setCellValue("rated_voltage_auxiliary");
        header.createCell(columnIndex++).setCellValue("remark1");
        header.createCell(columnIndex++).setCellValue("remark2");
        header.createCell(columnIndex++).setCellValue("seq");
        header.createCell(columnIndex++).setCellValue("actual_start_datetime");
        header.createCell(columnIndex++).setCellValue("actual_end_datetime");
        header.createCell(columnIndex++).setCellValue("plan_start_datetime");
        header.createCell(columnIndex++).setCellValue("plan_end_datetime");
        header.createCell(columnIndex++).setCellValue("status");
        header.createCell(columnIndex++).setCellValue("wo");
        header.createCell(columnIndex++).setCellValue("mo");
        header.createCell(columnIndex++).setCellValue("sort_no");
        header.createCell(columnIndex++).setCellValue("category");
        header.createCell(columnIndex++).setCellValue("gasbox_num");
        header.createCell(columnIndex++).setCellValue("combine_type");
        header.createCell(columnIndex++).setCellValue("product_code");
        header.createCell(columnIndex++).setCellValue("switch_gear_sns");
        header.createCell(columnIndex++).setCellValue("solution_code");
        header.createCell(columnIndex++).setCellValue("serial_code");
        header.createCell(columnIndex++).setCellValue("qc_passed");
        header.createCell(columnIndex++).setCellValue("qc_times");

		
		int rowNum=1;
		List<ProductPlanRouter> productPlanRouters = (List<ProductPlanRouter>)model.get("productPlanRouterList");
		for(ProductPlanRouter productPlanRouter:productPlanRouters){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(productPlanRouter.getCode());
			        row.createCell(columnIndex++).setCellValue(productPlanRouter.getId( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getNameCn( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getNameEn( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productPlanRouter.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productPlanRouter.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getVersion( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getQty( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getWbs( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getRouterNo( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getOrderNo( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getCompleteQty( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getWorkingQty( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getCustomerNameCn( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getHeight( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getDepth( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getWeight( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getWidth( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getSerialType( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getRatedVoltage( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getRatedCurrent( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getRateFrquency( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getRatedShortcircuitBreakingCurrent( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getRatedShortcircuitMakingPeakCurrent( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getRatedPeakWithstandPeakCurrent( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getRatedShorttimeWithstandCurrent( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getRatedShortDuration( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getRatedLightningImpulseWithstandPhaseVoltage( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getRatedLightningImpulseWithstandAcrossVoltage( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getRatedPowerfrequencyWithstandPhaseVoltage( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getRatedPowerfrequencyWithstandAcrossVoltage( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getRatedPowerfrequencyWithstandVoltage( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getRatedVoltageAuxiliary( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getRemark1( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getRemark2( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getSeq( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productPlanRouter.getActualStartDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productPlanRouter.getActualEndDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productPlanRouter.getPlanStartDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(productPlanRouter.getPlanEndDatetime( )));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getStatus( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getWo( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getMo( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getSortNo( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getCategory( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getGasboxNum( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getCombineType( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getProductCode( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getSwitchGearSns( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getSolutionCode( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getSerialCode( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getQcPassed( ));
        row.createCell(columnIndex++).setCellValue(productPlanRouter.getQcTimes( ));

			}
	}

}
