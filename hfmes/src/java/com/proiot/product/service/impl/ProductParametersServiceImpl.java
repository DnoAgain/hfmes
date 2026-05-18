package com.proiot.product.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.proiot.bas.service.impl.BasDictTypeServiceImpl;
import com.proiot.frame.domain.BaseError;
import com.proiot.frame.domain.Result;
import com.proiot.product.dao.ProductParametersDao;
import com.proiot.product.domain.ProductParameters;

import com.proiot.product.service.ProductParametersService;
import com.proiot.qc.domain.ParaItem;
import com.proiot.qc.domain.QcProductInfo;
import com.proiot.switchgear.domain.ProductPlanSwitchgear;
import com.proiot.utils.spring.PaginationSupport;


@Service
public class ProductParametersServiceImpl implements ProductParametersService{
	@Autowired
	private ProductParametersDao dao;

	

	public boolean hasMatchEms(String code) {
		
		int matchCount = dao.getMatchCount(code);
		return matchCount > 0;
	}

	public ProductParameters  findByCode(String code) {
		return dao.findByCode(code);
	}

	
	
	public ProductParameters getById(int id){
		return dao.get(id);
	}

		
	public Result updateProductParameters(ProductParameters productParameters){
		dao.update(productParameters);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
		
	}
	
	public Result addProductParameters(ProductParameters productParameters){
		ArrayList<String> propertyNames=new ArrayList<String>();
		ArrayList<String> values=new ArrayList<String>();
		propertyNames.add("code");
		values.add(productParameters.getCode());
		propertyNames.add("planCode");
		values.add(productParameters.getPlanCode());
		
		if(dao.getByPropertiesEq(propertyNames, values)!=null){
		//if(dao.getByPropertyEq("code",productParameters.getCode())!=null){
			Result result = new Result();
			result.setResultCode("productParameters.exists");
			return result;
		}
		dao.add(productParameters);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public Result deleteProductParameters(int id){
		ProductParameters productParameters = dao.get(id);
		dao.delete(productParameters);
		Result result = new Result();
		result.setResultCode(Result.Success);
		return result;
	}
	
	
	public PaginationSupport findLikeCombindToPage(String planCode, String code, String nameCn, int startIndex, int pageSize,String orderProperty, String orderDirect) {
		 PaginationSupport page= dao.findLikeCombindToPage(planCode,code,nameCn,startIndex, pageSize, orderProperty, orderDirect);
		 return page;
	}
	public List findAllData(String code, String nameCn, String nameEn, String orderProperty, String orderDirect) {
		 List list= dao.findAllDataList(code,nameCn,nameEn, orderProperty, orderDirect);
		 return list;
	}
	
	public List findAllDataByProductCode(String productCode, String orderProperty, String orderDirect) {
		 List list= dao.findAllDataByProductCode(productCode, orderProperty, orderDirect);
		 return list;
	}
	
	public Result validateUpdate(ProductParameters productParameters) {
		
		 ArrayList<String> properties= new ArrayList <String>();
	     properties.add("code");
	     properties.add("planCode");
	     ArrayList<String> values= new ArrayList<String>();
	     values.add(productParameters.getCode());
	     values.add(productParameters.getPlanCode());
	     ProductParameters searchObj=dao.getByPropertiesEq(properties,values);
	
	
		
		if(searchObj!=null && searchObj.getId()!=productParameters.getId()){
			Result result = new Result();
			result.setResultCode("CodeAlreadyExists");
			return result;
		}
		Result result= new Result();
		result.setResultCode(Result.Success);
		return result;
	}

	public ProductParameters getByPlanCodeAndFeatureCode(String planCode, String featureCode) {
		ProductParameters para= dao.getByPlanCodeAndFeatureCode(planCode, featureCode);
		 return para;
	}
	

	public List<ProductParameters> getParametersListByMaterialNo(String productCode) {
	     String sql="select * from product_parameters where product_code='"+productCode+"'";
	     return dao.ExecuteLocalQuery(sql, ProductParameters.class);
	}
	
//	@Autowired
//	BasDictTypeServiceImpl basDictTypeService;
//	public QcProductInfo getQcProductInfoYi(ProductPlanSwitchgear product) {
//		QcProductInfo qcProductinfo=new QcProductInfo();
//		qcProductinfo.setProductId(product.getCode());
//		qcProductinfo.setProductType(product.getNameEn());
//		
//		ArrayList<ParaItem> items=new ArrayList<ParaItem>();
//		String planCode=product.getp;
//		ProductParameters pp=getByPlanCodeAndFeatureCode(planCode, "ZRM203");
//		
//		ParaItem paraItem11= new ParaItem();
//		paraItem11.setParaId("11");
//		paraItem11.setParaName("额定电压");
//		paraItem11.setParaValue(product.getRatedVoltage()+"kV");
//		items.add(paraItem11);
//		
//		ParaItem paraItem12= new ParaItem();
//		paraItem12.setParaId("12");
//		paraItem12.setParaName("额定电流");
//		paraItem12.setParaValue(product.getRatedCurrent()+"A");
//		items.add(paraItem12);
//		
//		ParaItem paraItem13= new ParaItem();
//		paraItem13.setParaId("13");
//		paraItem13.setParaName("开断电流");
//		paraItem13.setParaValue(product.getRatedShortcutSwcurrent()+"kA");
//		items.add(paraItem13);
//		
//		
//		ParaItem paraItem14= new ParaItem();
//		paraItem14.setParaId("14");
//		paraItem14.setParaName("合闸电压");
//		paraItem14.setParaValue(product.getSwitchonRatedVoltage());
//		items.add(paraItem14);
//		
//		ParaItem paraItem15= new ParaItem();
//		paraItem15.setParaId("15");
//		paraItem15.setParaName("分闸电压");
//		paraItem15.setParaValue(product.getSwitchoffRatedVoltage());
//		items.add(paraItem15);
//		
//		
//		ParaItem paraItem16= new ParaItem();
//		paraItem16.setParaId("16");
//		paraItem16.setParaName("储能电压");
//		paraItem16.setParaValue(product.getStorageRatedVoltage());
//		items.add(paraItem16);
//		
//		ParaItem paraItem17= new ParaItem();
//		paraItem17.setParaId("17");
//		paraItem17.setParaName("接线图号");
//		paraItem17.setParaValue(product.getSecondCircuit());
//		items.add(paraItem17);
//		
//		
//		ParaItem paraItem20= new ParaItem();
//		paraItem20.setParaId("20");
//		paraItem20.setParaName("合闸闭锁电压");
//		paraItem20.setParaValue(product.getBisuoType());
//		
//		items.add(paraItem20);
//		
//		
//		
//		ParaItem paraItem21= new ParaItem();
//		paraItem21.setParaId("21");
//		paraItem21.setParaName("手车闭锁电压");
//		paraItem21.setParaValue(product.getDipanchebisuoType());
//		items.add(paraItem21);
//		
//		/**wait check  zrm071**/
//		
//		ParaItem paraItem22= new ParaItem();
//		paraItem22.setParaId("22");
//		paraItem22.setParaName("防跳继电器");
//		if(product.getSkipEnable()>0) {
//			paraItem22.setParaValue("是");
//		}else {
//			paraItem22.setParaValue("否");
//		}
//		
//		items.add(paraItem22);
//		
//		
//		
//		ParaItem paraItem23= new ParaItem();
//		paraItem23.setParaId("23");
//		paraItem23.setParaName("过流脱扣器");
//		paraItem23.setParaValue(product.getTuokou1());
//		items.add(paraItem23);
//		
//		
//		
//		
//		ParaItem paraItem24= new ParaItem();
//		paraItem24.setParaId("24");
//		paraItem24.setParaName("欠压脱扣器电压");
//		paraItem24.setParaValue(product.getQianyaTuokou1());
//		items.add(paraItem24);
//		
//		ParaItem paraItem25= new ParaItem();
//		paraItem25.setParaId("25");
//		paraItem25.setParaName("第二分闸脱扣器(F12)");
//		paraItem25.setParaValue(product.getSecSwitchoffVoltage());
//		items.add(paraItem25);
//		
//		/*pp=getByPlanCodeAndFeatureCode(planCode, "ZRM206");
//		ParaItem paraItem26= new ParaItem();
//		paraItem26.setParaId("26");
//		paraItem26.setParaName(pp.getNameCn());
//		paraItem26.setParaValue(pp.getTextValue());
//		items.add(paraItem26);*/
//		
//		//pp=getByPlanCodeAndFeatureCode(planCode, "ZRM207");
//		ParaItem paraItem27= new ParaItem();
//		paraItem27.setParaId("27");
//		paraItem27.setParaName("第二过流脱扣器");
//		paraItem27.setParaValue(product.getTuokou2());
//		items.add(paraItem27);
//		
//		
//		ParaItem paraItem29= new ParaItem();
//		paraItem29.setParaId("29");
//		paraItem29.setParaName("断路器连接方式");
//		if(product.getConnectType()==1) {
//			paraItem29.setParaValue("手车式");
//		}else {
//			paraItem29.setParaValue("固定式");
//		}
//		
//		items.add(paraItem29);
//		
//		Short heightShort =product.getMaxHighland();
//		String height = Short.toString(heightShort);
//		ParaItem paraItem31= new ParaItem();
//		paraItem31.setParaId("31");
//		paraItem31.setParaName("海拔高度");
//		paraItem31.setParaValue(height);
//		items.add(paraItem31);
//		
//		
//		ParaItem paraItem33= new ParaItem();
//		paraItem33.setParaId("33");
//		paraItem33.setParaName("相间耐压");
//		paraItem33.setParaValue(product.getPhraseWithstandVoltage()+"kV");
//		items.add(paraItem33);
//		
//		ParaItem paraItem34= new ParaItem();
//		paraItem34.setParaId("34");
//		paraItem34.setParaName("断口耐压");
//		paraItem34.setParaValue(product.getImpulseWithstandVoltage()+"kV");
//		items.add(paraItem34);
//		
//		
//		ParaItem paraItem7= new ParaItem();
//		paraItem7.setParaId("7");
//		paraItem7.setParaName("产品类型");
//		paraItem7.setParaValue("2");
//		items.add(paraItem7);
//		
//		String moHeNumber = basDictTypeService.findByCode("MAGNET_RUNING_NUMBER").getSingleValue();
//		ParaItem paraItem53= new ParaItem();
//		paraItem53.setParaId("53");
//		paraItem53.setParaName("永磁磨合次数");
//		paraItem53.setParaValue(moHeNumber);
//		items.add(paraItem53);
//		
//		String ratedVoltageNumber = basDictTypeService.findByCode("RATED_VOLTAGE_MAGNET_NUMBER").getSingleValue();
//		ParaItem paraItem54= new ParaItem();
//		paraItem54.setParaId("54");
//		paraItem54.setParaName("额定电压磨合次数");
//		paraItem54.setParaValue(ratedVoltageNumber);
//		items.add(paraItem54);
//		
//		String lowVoltageNumber = basDictTypeService.findByCode("LOW_VOLTAGE_MAGNET_NUMBER").getSingleValue();
//		ParaItem paraItem55= new ParaItem();
//		paraItem55.setParaId("55");
//		paraItem55.setParaName("低电压磨合次数");
//		paraItem55.setParaValue(lowVoltageNumber);
//		items.add(paraItem55);
//		
//		String highVoltageNumber = basDictTypeService.findByCode("HIGH_VOLTAGE_MAGNET_NUMBER").getSingleValue();
//		ParaItem paraItem56= new ParaItem();
//		paraItem56.setParaId("56");
//		paraItem56.setParaName("高电压磨合次数");
//		paraItem56.setParaValue(highVoltageNumber);
//		items.add(paraItem56);
//		
//		String recloseNumber = basDictTypeService.findByCode("RECLOSE_MAGNET_NUMBER").getSingleValue();
//		ParaItem paraItem57= new ParaItem();
//		paraItem57.setParaId("57");
//		paraItem57.setParaName("自动重合闸磨合次数");
//		paraItem57.setParaValue(recloseNumber);
//		items.add(paraItem57);
//		
//		String circulateNumber = basDictTypeService.findByCode("CIRCULATE_MAGNET_NUMBER").getSingleValue();
//		ParaItem paraItem58= new ParaItem();
//		paraItem58.setParaId("58");
//		paraItem58.setParaName("磨合循环次数");
//		paraItem58.setParaValue(circulateNumber);
//		items.add(paraItem58);
//		
//		
//		qcProductinfo.setList(items);
//		return qcProductinfo;
//	}
	
	@Autowired
	BasDictTypeServiceImpl basDictTypeService;
	public QcProductInfo getQcProductInfoYiTest(String product) {
		QcProductInfo qcProductinfo=new QcProductInfo();
		qcProductinfo.setProductId(product);
		qcProductinfo.setProductType("HWF");
		
		ArrayList<ParaItem> items=new ArrayList<ParaItem>();
		
		
		
		ParaItem paraItem11= new ParaItem();
		paraItem11.setParaId("11");
		paraItem11.setParaName("额定电压");
		paraItem11.setParaValue("DC220"+"V");
		items.add(paraItem11);
		
//		ParaItem paraItem12= new ParaItem();
//		paraItem12.setParaId("12");
//		paraItem12.setParaName("额定电流");
//		paraItem12.setParaValue(""+"A");
//		items.add(paraItem12);
//		
//		ParaItem paraItem13= new ParaItem();
//		paraItem13.setParaId("13");
//		paraItem13.setParaName("开断电流");
//		paraItem13.setParaValue(""+"kA");
//		items.add(paraItem13);
		
		
		ParaItem paraItem14= new ParaItem();
		paraItem14.setParaId("14");
		paraItem14.setParaName("合分电压");
		paraItem14.setParaValue("DC220V");
		items.add(paraItem14);
		
//		ParaItem paraItem15= new ParaItem();
//		paraItem15.setParaId("15");
//		paraItem15.setParaName("分闸电压");
//		paraItem15.setParaValue("");
//		items.add(paraItem15);
		
		
		ParaItem paraItem16= new ParaItem();
		paraItem16.setParaId("16");
		paraItem16.setParaName("储能电压");
		paraItem16.setParaValue("DC220V");
		items.add(paraItem16);
		
//		ParaItem paraItem17= new ParaItem();
//		paraItem17.setParaId("17");
//		paraItem17.setParaName("接线图号");
//		paraItem17.setParaValue("");
//		items.add(paraItem17);
//		
//		
//		ParaItem paraItem20= new ParaItem();
//		paraItem20.setParaId("20");
//		paraItem20.setParaName("合闸闭锁电压");
//		paraItem20.setParaValue("");
//		
//		items.add(paraItem20);
//		
//		
//		
//		ParaItem paraItem21= new ParaItem();
//		paraItem21.setParaId("21");
//		paraItem21.setParaName("手车闭锁电压");
//		paraItem21.setParaValue("");
//		items.add(paraItem21);
//		
//		/**wait check  zrm071**/
//		
//		ParaItem paraItem22= new ParaItem();
//		paraItem22.setParaId("22");
//		paraItem22.setParaName("防跳继电器");	
//		paraItem22.setParaValue("是");		
//		items.add(paraItem22);
//		
//		
//		
//		ParaItem paraItem23= new ParaItem();
//		paraItem23.setParaId("23");
//		paraItem23.setParaName("过流脱扣器");
//		paraItem23.setParaValue("");
//		items.add(paraItem23);
//		
//		
//		
//		
//		ParaItem paraItem24= new ParaItem();
//		paraItem24.setParaId("24");
//		paraItem24.setParaName("欠压脱扣器电压");
//		paraItem24.setParaValue("");
//		items.add(paraItem24);
//		
//		ParaItem paraItem25= new ParaItem();
//		paraItem25.setParaId("25");
//		paraItem25.setParaName("第二分闸脱扣器(F12)");
//		paraItem25.setParaValue("");
//		items.add(paraItem25);
//		
//
//		
//		//pp=getByPlanCodeAndFeatureCode(planCode, "ZRM207");
//		ParaItem paraItem27= new ParaItem();
//		paraItem27.setParaId("27");
//		paraItem27.setParaName("第二过流脱扣器");
//		paraItem27.setParaValue("");
//		items.add(paraItem27);
//		
//		
//		ParaItem paraItem29= new ParaItem();
//		paraItem29.setParaId("29");
//		paraItem29.setParaName("断路器连接方式");		
//		paraItem29.setParaValue("手车式");
//		items.add(paraItem29);
//		
//		
//		
//		
//		ParaItem paraItem7= new ParaItem();
//		paraItem7.setParaId("7");
//		paraItem7.setParaName("产品类型");
//		paraItem7.setParaValue("2");
//		items.add(paraItem7);
//		
//		String moHeNumber = basDictTypeService.findByCode("MAGNET_RUNING_NUMBER").getSingleValue();
//		ParaItem paraItem53= new ParaItem();
//		paraItem53.setParaId("53");
//		paraItem53.setParaName("永磁磨合次数");
//		paraItem53.setParaValue(moHeNumber);
//		items.add(paraItem53);
//		
//		String ratedVoltageNumber = basDictTypeService.findByCode("RATED_VOLTAGE_MAGNET_NUMBER").getSingleValue();
//		ParaItem paraItem54= new ParaItem();
//		paraItem54.setParaId("54");
//		paraItem54.setParaName("额定电压磨合次数");
//		paraItem54.setParaValue(ratedVoltageNumber);
//		items.add(paraItem54);
//		
//		String lowVoltageNumber = basDictTypeService.findByCode("LOW_VOLTAGE_MAGNET_NUMBER").getSingleValue();
//		ParaItem paraItem55= new ParaItem();
//		paraItem55.setParaId("55");
//		paraItem55.setParaName("低电压磨合次数");
//		paraItem55.setParaValue(lowVoltageNumber);
//		items.add(paraItem55);
//		
//		String highVoltageNumber = basDictTypeService.findByCode("HIGH_VOLTAGE_MAGNET_NUMBER").getSingleValue();
//		ParaItem paraItem56= new ParaItem();
//		paraItem56.setParaId("56");
//		paraItem56.setParaName("高电压磨合次数");
//		paraItem56.setParaValue(highVoltageNumber);
//		items.add(paraItem56);
//		
//		String recloseNumber = basDictTypeService.findByCode("RECLOSE_MAGNET_NUMBER").getSingleValue();
//		ParaItem paraItem57= new ParaItem();
//		paraItem57.setParaId("57");
//		paraItem57.setParaName("自动重合闸磨合次数");
//		paraItem57.setParaValue(recloseNumber);
//		items.add(paraItem57);
//		
//		String circulateNumber = basDictTypeService.findByCode("CIRCULATE_MAGNET_NUMBER").getSingleValue();
//		ParaItem paraItem58= new ParaItem();
//		paraItem58.setParaId("58");
//		paraItem58.setParaName("磨合循环次数");
//		paraItem58.setParaValue(circulateNumber);
//		items.add(paraItem58);
		
		
		qcProductinfo.setList(items);
		return qcProductinfo;
	}
}
