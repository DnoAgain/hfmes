package com.proiot.torque.view;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.web.servlet.view.document.AbstractXlsxView;

import com.proiot.utils.others.StringTool;

import com.proiot.torque.domain.TorqueGun;

public class TorqueGunListExcelView extends AbstractXlsxView{

	@Override
	protected void buildExcelDocument(Map<String, Object> model,
			Workbook workbook , HttpServletRequest request,
			HttpServletResponse response) throws Exception{
		response.setHeader("Content-Disposition","attachment;filename=torqueGunList.xls");
		Sheet sheet= workbook.createSheet("TorqueGun List");
		Row header = sheet.createRow(0);
		int columnIndex=0;
		header.createCell(0).setCellValue("Code");
		        header.createCell(columnIndex++).setCellValue("mac_addr");
        header.createCell(columnIndex++).setCellValue("type");
        header.createCell(columnIndex++).setCellValue("create_datetime");
        header.createCell(columnIndex++).setCellValue("update_datetime");
        header.createCell(columnIndex++).setCellValue("version");
        header.createCell(columnIndex++).setCellValue("id");
        header.createCell(columnIndex++).setCellValue("create_by");
        header.createCell(columnIndex++).setCellValue("update_by");
        header.createCell(columnIndex++).setCellValue("control_code");
        header.createCell(columnIndex++).setCellValue("gun_ip");
        header.createCell(columnIndex++).setCellValue("gun_port");
        header.createCell(columnIndex++).setCellValue("gun_pset");
        header.createCell(columnIndex++).setCellValue("gun_jobnum");
        header.createCell(columnIndex++).setCellValue("current_job");
        header.createCell(columnIndex++).setCellValue("job_srewnum");
        header.createCell(columnIndex++).setCellValue("gun_status");

		
		int rowNum=1;
		List<TorqueGun> torqueGuns = (List<TorqueGun>)model.get("torqueGunList");
		for(TorqueGun torqueGun:torqueGuns){
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(torqueGun.getCode());
			        row.createCell(columnIndex++).setCellValue(torqueGun.getMacAddr( ));
        row.createCell(columnIndex++).setCellValue(torqueGun.getType( ));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(torqueGun.getCreateDatetime( )));
        row.createCell(columnIndex++).setCellValue(StringTool.formateDate(torqueGun.getUpdateDatetime( )));
        row.createCell(columnIndex++).setCellValue(torqueGun.getVersion( ));
        row.createCell(columnIndex++).setCellValue(torqueGun.getId( ));
        row.createCell(columnIndex++).setCellValue(torqueGun.getCreateBy( ));
        row.createCell(columnIndex++).setCellValue(torqueGun.getUpdateBy( ));
        row.createCell(columnIndex++).setCellValue(torqueGun.getControlCode( ));
        row.createCell(columnIndex++).setCellValue(torqueGun.getGunIp( ));
        row.createCell(columnIndex++).setCellValue(torqueGun.getGunPort( ));
        row.createCell(columnIndex++).setCellValue(torqueGun.getGunPset( ));
        row.createCell(columnIndex++).setCellValue(torqueGun.getGunJobnum( ));
        row.createCell(columnIndex++).setCellValue(torqueGun.getCurrentJob( ));
        row.createCell(columnIndex++).setCellValue(torqueGun.getJobSrewnum( ));
        row.createCell(columnIndex++).setCellValue(torqueGun.getGunStatus( ));

			}
	}

}
