package com.proiot.qc.dao;
import java.util.List;
import com.proiot.frame.dao.BaseDao;
import com.proiot.qc.domain.QcRecord;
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
public class QcRecordDao  extends BaseDao<QcRecord> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM QcRecord "
				+ " WHERE code =?0  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public QcRecord getById(int id){
		return get(id);
	}
    public QcRecord findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateQcRecord(QcRecord qcRecord) {
		super.update(qcRecord);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(QcRecord.class);

		if (!StringUtils.isBlank(code )) {
			criteria.add(Restrictions.ilike("productId", code ,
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
    
    
    public PaginationSupport findLikeCombindToPage2(String sn ,
			String wbs, String testType, String startDate, String endDate, String result ,int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
    	
    	    String condictionSql=" where 1=1 ";
    	    String getSql=" select * from qc_record ";
    	    String getTotalSql= " select count(*) from qc_record  ";
		DetachedCriteria criteria = DetachedCriteria.forClass(QcRecord.class);

		if (!StringUtils.isBlank(sn)) {
			 condictionSql=condictionSql + " and product_id like '"+sn+"%'";
		}
		if (!StringUtils.isBlank(wbs)) {
			 condictionSql=condictionSql + " and product_id  like'"+wbs+"%' ";
		}
		if (!StringUtils.isBlank(testType)) {
			 if(testType.equalsIgnoreCase("MH")) {
				  condictionSql = condictionSql +" and station_code in ('ST4','ST5','ST6')";
			 }
			 if(testType.equalsIgnoreCase("JX")) {
				  condictionSql = condictionSql +" and station_code in ('ST28')";
			 }
//			 if(testType.equalsIgnoreCase("DQCMH")) {
//				  condictionSql = condictionSql +" and station_code in ('111')";
//			 }
//			 
//			 if(testType.equalsIgnoreCase("DQCJX")) {
//				  condictionSql = condictionSql +" and station_code in ('115')";
//			 }
			 if(testType.equalsIgnoreCase("HLDZ")) {
				  condictionSql = condictionSql +" and station_code in ('ST29')";
			 }
			 if(testType.equalsIgnoreCase("HJ")) {
				  condictionSql = condictionSql +" and station_code in ('ST7')";
			 }
		    if(testType.equalsIgnoreCase("NY")) {
			  condictionSql = condictionSql +" and station_code in ('ST11')";
		    }
         }
		if(StringUtils.isNotBlank(result)) {
			if(result.equalsIgnoreCase("1")) {
				condictionSql = condictionSql +" and result=1 ";
			}
			if(result.equalsIgnoreCase("2")) {
				condictionSql = condictionSql +" and result=2 ";
			}
		}
		if(StringUtils.isNotBlank(startDate)) {
			condictionSql = condictionSql +" and begin_time>='"+startDate+"' ";
		}
       if(StringUtils.isNotBlank(endDate)) {
    	   condictionSql = condictionSql +" and begin_time<='"+endDate+" 23:59 ' ";
		}
		getTotalSql= getTotalSql + condictionSql;
		
		if(StringUtils.isNotBlank(orderProperty)) {
			if(orderProperty.equalsIgnoreCase("beginTime")) {
				orderProperty="begin_time";
			}
			if(orderProperty.equalsIgnoreCase("endTime")) {
				orderProperty="end_time";
			}
			if(orderProperty.equalsIgnoreCase("productId")) {
				orderProperty="product_id";
			}
			
			
			condictionSql = condictionSql +" order by "+ orderProperty   ;
			if(StringUtils.isNotBlank(orderDirect ))
				condictionSql = condictionSql  + "  " + orderDirect ;
		}
        
        getSql= getSql+ condictionSql;
        
		PaginationSupport page = super.findByLocalSQLToPage(getTotalSql,getSql,QcRecord.class,
				startIndex, pageSize);
		return page;
	}
    
    public List findAllDataList(String code ,
			String nameCn, String nameEn, 
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(QcRecord.class);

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
    public List<QcRecord> findByProductId(String productId){
    	String sql = "select * from qc_record where product_id = '"+productId+"'";
    	return super.ExecuteLocalQuery(sql, QcRecord.class);
    }
    
    public List<QcRecord> findDQSRunTestByProperty(String pruductId,String str1,String str2,String str3,String str4){
    	String sql = "select * from qc_record where product_id = '"+pruductId+"' and station_code in ('"+str1+"','"+str2+"','"+str3+"','"+str4+"')";
    	return super.ExecuteLocalQuery(sql, QcRecord.class);
	}
    public List<QcRecord> findDQSMechanicalTestByProperty(String pruductId, String str1, String str2) {
    	String sql = "select * from qc_record where product_id = '"+pruductId+"' and station_code in ('"+str1+"','"+str2+"')";
    	return super.ExecuteLocalQuery(sql, QcRecord.class);
	}
    public List<QcRecord> findDQCMechanicalTestByProperty(String pruductId, String str1) {
    	String sql = "select * from qc_record where product_id = '"+pruductId+"' and station_code in ('"+str1+"')";
    	return super.ExecuteLocalQuery(sql, QcRecord.class);
	}
    public List<QcRecord> findDQCBreakerMechanicalByProperty(String pruductId, String str1) {
    	String sql = "select * from qc_record where product_id = '"+pruductId+"' and station_code in ('"+str1+"')";
    	return super.ExecuteLocalQuery(sql, QcRecord.class);
	}
    public List<QcRecord> findDSCThreeStationTest(String pruductId,String str1,String str2,String str3,String str4){
    	String sql = "select * from qc_record where product_id = '"+pruductId+"' and station_code in ('"+str1+"','"+str2+"','"+str3+"','"+str4+"')";
    	return super.ExecuteLocalQuery(sql, QcRecord.class);
	}
    public List<QcRecord> findDQCBreakerStationTestByProperty(String pruductId, String str1) {
    	String sql = "select * from qc_record where product_id = '"+pruductId+"' and station_code in ('"+str1+"')";
    	return super.ExecuteLocalQuery(sql, QcRecord.class);
	}
    public List<QcRecord> findHeliumTestByProperty(String pruductId, String str1, String str2) {
    	String sql = "select * from qc_record where product_id = '"+pruductId+"' and station_code in ('"+str1+"','"+str2+"')";
    	return super.ExecuteLocalQuery(sql, QcRecord.class);
	}
    public List<QcRecord> findWithstandTestByProperty(String pruductId, String str1, String str2) {
    	String sql = "select * from qc_record where product_id = '"+pruductId+"' and station_code in ('"+str1+"','"+str2+"')";
    	return super.ExecuteLocalQuery(sql, QcRecord.class);
	}
    
}
