package com.proiot.process.dao;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import com.proiot.frame.dao.BaseDao;
import com.proiot.process.domain.FaultRecordMonitor;
import com.proiot.process.domain.OvenRecordMonitor;
import com.proiot.process.domain.ProcessRecord;
import com.proiot.process.domain.ProductRecordMonitor;
import com.proiot.process.domain.StatusRecordMonitor;
import com.proiot.process.domain.WarnRecordMonitor;
import com.proiot.utils.spring.PaginationSupport;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Restrictions;
import org.hibernate.type.StandardBasicTypes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowCallbackHandler;
import org.springframework.stereotype.Repository;
@Repository
public class ProcessRecordDao  extends BaseDao<ProcessRecord> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM ProcessRecord "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public ProcessRecord getById(int id){
		return get(id);
	}
    public ProcessRecord findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateProcessRecord(ProcessRecord processRecord) {
		super.update(processRecord);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProcessRecord.class);

		if (!StringUtils.isBlank(code )) {
			criteria.add(Restrictions.ilike("code", code ,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(nameCn)) {
			criteria.add(Restrictions.ilike("nameCn", nameCn,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(nameEn)) {
			criteria.add(Restrictions.ilike("nameEn", nameEn,
					MatchMode.START));
		}

		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, pageSize, orderProperty, orderDirect);
		return page;
	}
    
    public List findAllDataList(String code ,
			String nameCn, String nameEn, 
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProcessRecord.class);

		if (!StringUtils.isBlank(code )) {
			criteria.add(Restrictions.ilike("code", code ,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(nameCn)) {
			criteria.add(Restrictions.ilike("nameCn", nameCn,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(nameEn)) {
			criteria.add(Restrictions.ilike("nameEn", nameEn,
					MatchMode.START));
		}

		List list = super.findDataListByCriteria(criteria,
				 orderProperty, orderDirect);
		return list;
	}

	public PaginationSupport searchProcessRecordListByDeviceCodeAndParasToPage(String deviceCode, String parameterCode,
			Date fromdate, Date enddate, int startIndex, int rowsPerPage,  String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProcessRecord.class);

		if (!StringUtils.isBlank(deviceCode )) {
			criteria.add(Restrictions.ilike("deviceCode", deviceCode ,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(parameterCode)) {
			criteria.add(Restrictions.ilike("parameterCode", parameterCode,
					MatchMode.START));
		}
		
		if (fromdate!=null) {
			
			
			criteria.add(Restrictions.ge("occurDatetime", fromdate));
			
		}
		if(enddate!=null){
			criteria.add(Restrictions.le("occurDatetime", enddate));
		}
		

		PaginationSupport page = super.findByCriteriaToPage(criteria,
				startIndex, rowsPerPage, orderProperty, orderDirect);
		return page;
	}

	public List getAllProductDataLatest() {
		String queryString= "select DISTINCT on (deviceCode)   *  from (select device_code deviceCode, parameter_code parameterCode,digital_value digitalValue  from process_record where parameter_code like '%OUTPUT' order by id desc) source";
		ArrayList<String> fields= new ArrayList<String>();
		fields.add("deviceCode");
		fields.add("parameterCode");
		fields.add("digitalValue");
		ArrayList<org.hibernate.type.Type> types= new ArrayList<org.hibernate.type.Type>();
 		types.add(StandardBasicTypes.STRING);
 		types.add(StandardBasicTypes.STRING);
 		types.add(StandardBasicTypes.DOUBLE); 
		List<ProductRecordMonitor> retList=super.ExecuteLocalQueryWithMappingResult(queryString, fields, types, ProductRecordMonitor.class);
		System.out.println("getAllProductDataLatest size="+retList.size());
		return retList;
	}

	public List getAllStatusDataLatest() {
		// TODO Auto-generated method stub
		String queryString= "select a.deviceCode, a.parameterCode, a.digitalValue,b.name_cn status from "+
                            "  (select DISTINCT on (deviceCode)   *  from " +
                            " (select device_code deviceCode, parameter_code parameterCode,digital_value digitalValue  "+
                            " from process_record where parameter_code like '%STATUS' order by id desc) source)a " +
                            " left join   device_runparams_bits b on  a.parameterCode =b.code where a.digitalValue=(2^(b.bitpos))";
		ArrayList<String> fields= new ArrayList<String>();
		fields.add("deviceCode");
		fields.add("parameterCode");
		fields.add("digitalValue");
		fields.add("status");
		ArrayList<org.hibernate.type.Type> types= new ArrayList<org.hibernate.type.Type>();
 		types.add(StandardBasicTypes.STRING);
 		types.add(StandardBasicTypes.STRING);
 		types.add(StandardBasicTypes.DOUBLE); 
 		types.add(StandardBasicTypes.STRING);
		List<StatusRecordMonitor> retList=super.ExecuteLocalQueryWithMappingResult(queryString, fields, types, StatusRecordMonitor.class);
		System.out.println("getAllStatusDataLatest size="+retList.size());
		return retList;
	}

	public List getAllWarnDataLatest() {
		/***特别注意：hibernate 支持  cast 语法，不支持:: ****/
		
		String queryString= "select a.deviceCode, a.parameterCode, a.digitalValue,b.name_cn status from "+
                "  (select DISTINCT on (deviceCode)   *  from " +
                " (select device_code deviceCode, parameter_code parameterCode,digital_value digitalValue  "+
                " from process_record where parameter_code like '%WARN' order by id desc) source)a " +
                " left join   device_runparams_bits b on  a.parameterCode =b.code where ( cast(a.digitalValue as integer) & ( cast((2^(b.bitpos)) as integer)))>0 ";
		ArrayList<String> fields= new ArrayList<String>();
		fields.add("deviceCode");
		fields.add("parameterCode");
		fields.add("digitalValue");
		fields.add("status");
		ArrayList<org.hibernate.type.Type> types= new ArrayList<org.hibernate.type.Type>();
 		types.add(StandardBasicTypes.STRING);
 		types.add(StandardBasicTypes.STRING);
 		types.add(StandardBasicTypes.DOUBLE);
 		types.add(StandardBasicTypes.STRING);
		List<WarnRecordMonitor> retList=super.ExecuteLocalQueryWithMappingResult(queryString, fields, types, WarnRecordMonitor.class);
		System.out.println("getAllWarnDataLatest size="+retList.size());
		return retList;
	}

	public List getAllFaultDataLatest() {
		String queryString= "select a.deviceCode, a.parameterCode, a.digitalValue,b.name_cn status from "+
                "  (select DISTINCT on (deviceCode)   *  from " +
                " (select device_code deviceCode, parameter_code parameterCode,digital_value digitalValue  "+
                " from process_record where parameter_code like '%FAULT' order by id desc) source)a " +
                " left join   device_runparams_bits b on  a.parameterCode =b.code where ( cast(a.digitalValue as integer) & ( cast((2^(b.bitpos)) as integer)))>0 ";
		ArrayList<String> fields= new ArrayList<String>();
		fields.add("deviceCode");
		fields.add("parameterCode");
		fields.add("digitalValue");
		fields.add("status");
		ArrayList<org.hibernate.type.Type> types= new ArrayList<org.hibernate.type.Type>();
 		types.add(StandardBasicTypes.STRING);
 		types.add(StandardBasicTypes.STRING);
 		types.add(StandardBasicTypes.DOUBLE);
 		types.add(StandardBasicTypes.STRING);
		List<FaultRecordMonitor> retList=super.ExecuteLocalQueryWithMappingResult(queryString, fields, types, FaultRecordMonitor.class);
		System.out.println("getAllFaultDataLatest size="+retList.size());
		return retList;
	}

	public List getAllOvensLatest() {
		String queryString= "select DISTINCT on (deviceCode,parameterCode)   *  from (select device_code deviceCode, parameter_code parameterCode,digital_value digitalValue  from process_record where device_code in ('G01003','G01007','G09002','G10002','G11001') order by id desc) source";
		ArrayList<String> fields= new ArrayList<String>();
		fields.add("deviceCode");
		fields.add("parameterCode");
		fields.add("digitalValue");
		ArrayList<org.hibernate.type.Type> types= new ArrayList<org.hibernate.type.Type>();
 		types.add(StandardBasicTypes.STRING);
 		types.add(StandardBasicTypes.STRING);
 		types.add(StandardBasicTypes.DOUBLE); 
		List<OvenRecordMonitor> retList=super.ExecuteLocalQueryWithMappingResult(queryString, fields, types, OvenRecordMonitor.class);
		System.out.println("getAllProductDataLatest size="+retList.size());
		return retList;
	}

	public void  clearProcessData() {
		System.out.println("clear workstation status");
		super.executeLocalSQL("truncate table workstation_status");
	}
    
}
