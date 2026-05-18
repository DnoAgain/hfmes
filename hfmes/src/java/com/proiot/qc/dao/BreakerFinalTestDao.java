package com.proiot.qc.dao;
import java.util.Date;
import java.util.List;

import com.proiot.frame.dao.BaseDao;
import com.proiot.process.domain.ProductTimerecord;
import com.proiot.qc.domain.BreakerBreakinTest;
import com.proiot.qc.domain.BreakerFinalTest;
import com.proiot.utils.spring.PaginationSupport;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowCallbackHandler;
import org.springframework.stereotype.Repository;
@Repository
public class BreakerFinalTestDao  extends BaseDao<BreakerFinalTest> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM BreakerFinalTest "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public BreakerFinalTest getById(int id){
		return get(id);
	}
    public BreakerFinalTest findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateBreakerFinalTest(BreakerFinalTest breakerFinalTest) {
		super.update(breakerFinalTest);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BreakerFinalTest.class);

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
		DetachedCriteria criteria = DetachedCriteria.forClass(BreakerFinalTest.class);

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

	public PaginationSupport findLikeCombindToPage2(String code, String result,String orderCode,
			int startIndex, int rowsPerPage, String orderProperty,
			String orderDirect) {
		
		
		String sqlTotal = "select count(*) from product_breaker_final_test where 1=1 ";
		String sqlList= "select * from product_breaker_final_test where 1=1 ";
		

		if (!StringUtils.isBlank(code )) {
			sqlTotal = sqlTotal + " and  code like '"+code +"%'";
			sqlList = sqlList+ " and  code like '"+code +"%'";
		}
		if (!StringUtils.isBlank(result)) {
			if(Integer.valueOf(result).intValue()==1){
				sqlTotal = sqlTotal + " and  withstand_voltage_result <>0 and resistance_result <>0 and switchonoff_result <>0 and line_result <>0 ";
				sqlList = sqlList + " and  withstand_voltage_result <>0 and resistance_result  <>0 and switchonoff_result <>0 and line_result<>0 ";
			}else{
				sqlTotal = sqlTotal + " and  withstand_voltage_result =0 and resistance_result =0 and switchonoff_result =0 and line_result =0 ";
				sqlList = sqlList + " and  withstand_voltage_result =0 and resistance_result  =0 and switchonoff_result =0 and line_result=0 ";
			}
		}
		
		
		
		if (!StringUtils.isBlank(orderCode)) {
			sqlTotal = sqlTotal + " and code in  (select serial_no from product_plan_detail_output where  "+
						       "plan_detail_id in ( select id  from product_plan_detail where order_no like '"+orderCode+"%'))";
			sqlList  = sqlList + " and code in  (select serial_no from product_plan_detail_output where  "+
				       "plan_detail_id in ( select id  from product_plan_detail where order_no like '"+orderCode+"%'))";
		}
		if (!StringUtils.isBlank(orderProperty)){
			String pstr=" code ";
			if(orderProperty.equals("code")){
				pstr= "code";
			}
			
			
			if(orderProperty.equals("completeDatetime")){
				pstr="complete_Datetime";
			}
			
			sqlList = sqlList +" order by " + pstr + " " + orderDirect;
		}

		PaginationSupport page = super.findByLocalSQLToPage(sqlTotal, sqlList, BreakerFinalTest.class, startIndex, rowsPerPage);
		return page;
	}

	public List searchUpdateBreakerFinalTest(String code, int id) {
		return super.ExecuteLocalQuery("select * from product_breaker_final_test "
				+ "where code='"+code+"'"
				+" and withstand_voltage_result="+1
				+" and resistance_result="+1
				+" and switchonoff_result="+1
				+" and line_result="+1
				+" and id<>"+id, BreakerFinalTest.class);
	}

	public List searchAddBreakerFinalTest(String code, String workstationCode,
			Date startTime, Date endTime) {
		return super.ExecuteLocalQuery("select * from product_timerecord where code='"+code
				+"' and workstation_code='"+workstationCode
				+"' and arrive_datetime<='"+startTime
				+"' and exit_datetime>='"+endTime+"'", ProductTimerecord.class);
	}

	public List searchAddBreakerFinalTest2(String workstationCode,
			Date startTime, Date endTime) {
		return super.ExecuteLocalQuery("select * from product_breaker_final_test "
				+ "where workstation_code='"+workstationCode
				+"' and ((start_time  between '"+startTime+"' and '"+endTime
				+"' or end_time between '"+startTime+"' and '"+endTime+"') "
				+ "or (start_time < '"+startTime+"' and end_time> '"+endTime+"'))", BreakerFinalTest.class);
	}

	public List searchUpdateBreakerFinalTest2(int id, String workstationCode,
			Date startTime, Date endTime) {
		return super.ExecuteLocalQuery("select * from product_breaker_final_test "
				+ "where workstation_code='"+workstationCode+"' and id <>"+id
				+" and ((start_time  between '"+startTime+"' and '"+endTime
				+"' or end_time between '"+startTime+"' and '"+endTime+"') "
				+ "or (start_time < '"+startTime+"' and end_time> '"+endTime+"'))", BreakerFinalTest.class);
	}

	public void deleteBySerialCode(String serialCode) {
		// TODO Auto-generated method stub
		super.executeLocalSQL("delete from product_breaker_final_test where code='"+ serialCode+"'");
	}

	public void updateSerialCode(String oldSerialCode, String serialCode) {
		
		super.executeLocalSQL("update  product_breaker_final_test set code='"+serialCode+"' where code='"+ oldSerialCode+"'");
	}

	
    
}
