package com.proiot.qc.dao;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Date;
import java.util.List;

import com.proiot.bas.domain.BasDictType;
import com.proiot.frame.dao.BaseDao;
import com.proiot.process.domain.ProductTimerecord;
import com.proiot.qc.domain.BreakerBreakinTest;
import com.proiot.qc.domain.BreakerCharactersTest;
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
public class BreakerCharactersTestDao  extends BaseDao<BreakerCharactersTest> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM BreakerCharactersTest "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public BreakerCharactersTest getById(int id){
		//return get(id);
    	BreakerCharactersTest test= get(id);
    	if(test!=null){
    		System.out.println("reakerCharactersTest getById ready to save image file");
    		/*****已经直接存放在文件目录*****/
    		//saveByteToFile(test.getSwitchonImage(),test.getCode()+"on");
    	}
    	return test;
	}
    public BreakerCharactersTest findByCode(String code){
    	BreakerCharactersTest test= super.getByPropertyEq("code",code);
    	if(test!=null){
    		/****已经直接存放在文件目录****/
    		//saveByteToFile(test.getSwitchonImage(),test.getCode()+"_on");
    		//saveByteToFile(test.getSwitchoffImage(),test.getCode()+"_off");
    	}
    	return test;
    	//return super.getByPropertyEq("code",code);
    }
    public void updateBreakerCharactersTest(BreakerCharactersTest breakerCharactersTest) {
		super.update(breakerCharactersTest);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BreakerCharactersTest.class);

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
		DetachedCriteria criteria = DetachedCriteria.forClass(BreakerCharactersTest.class);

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

	public PaginationSupport findLikeCombindToPage2(String code, String result,String ordercode,
			int startIndex, int pageSize, String orderProperty,String orderDirect) {
		
		
		
		String sqlTotal = "select count(*) from product_breaker_characters_test  where 1=1 ";
		String sqlList= "select * from product_breaker_characters_test  where 1=1 ";
		

		if (!StringUtils.isBlank(code )) {
			sqlTotal = sqlTotal + " and  code like '"+code +"%'";
			sqlList = sqlList+ " and  code like '"+code +"%'";
		}
		if (!StringUtils.isBlank(result)) {
			
			sqlTotal = sqlTotal + " and  result="+Integer.valueOf(result).intValue();
			sqlList = sqlList+ " and  result="+Integer.valueOf(result).intValue();
		}
		
		
		
		if (!StringUtils.isBlank(ordercode)) {
			sqlTotal = sqlTotal + " and code in  (select serial_no from product_plan_detail_output where  "+
						       "plan_detail_id in ( select id  from product_plan_detail where order_no like '"+ordercode+"%'))";
			sqlList  = sqlList + " and code in  (select serial_no from product_plan_detail_output where  "+
				       "plan_detail_id in ( select id  from product_plan_detail where order_no like '"+ordercode+"%'))";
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

		PaginationSupport page = super.findByLocalSQLToPage(sqlTotal, sqlList,BreakerCharactersTest.class, startIndex, pageSize);
		return page;
	}

	public List searchUpdateBreakerCharactersTest(String code, int id) {
		return super.ExecuteLocalQuery("select * from product_breaker_characters_test "
				+ "where code='"+code+"'"
				+" and result="+1
				+" and id<>"+id, BreakerCharactersTest.class);
	}

	public List searchAddBreakerCharactersTest(String code,
			String workstationCode, Date startTime, Date endTime) {
		return super.ExecuteLocalQuery("select * from product_timerecord where code='"+code
				+"' and workstation_code='"+workstationCode
				+"' and arrive_datetime<='"+startTime
				+"' and exit_datetime>='"+endTime+"'", ProductTimerecord.class);
	}

	public List searchAddBreakerCharactersTest2(String workstationCode,
			Date startTime, Date endTime) {
		return super.ExecuteLocalQuery("select * from product_breaker_characters_test "
				+ "where workstation_code='"+workstationCode
				+"' and ((start_time  between '"+startTime+"' and '"+endTime
				+"' or end_time between '"+startTime+"' and '"+endTime+"') "
				+ "or (start_time < '"+startTime+"' and end_time> '"+endTime+"'))", BreakerCharactersTest.class);
	}

	public List searchUpdateBreakerCharactersTest2(int id,
			String workstationCode, Date startTime, Date endTime) {
		return super.ExecuteLocalQuery("select * from product_breaker_characters_test "
				+ "where workstation_code='"+workstationCode+"' and id <>"+id
				+" and ((start_time  between '"+startTime+"' and '"+endTime
				+"' or end_time between '"+startTime+"' and '"+endTime+"') "
				+ "or (start_time < '"+startTime+"' and end_time> '"+endTime+"'))", BreakerCharactersTest.class);
	}
	
	private void saveByteToFile(byte bytes[],String taskcode)
	{       if(bytes==null) return;
	        if(bytes.length<1) return;
	        try
	        {
	           
	            
	                
	                OutputStream ops = null;
	                InputStream ips = null;
	                
	                String fpath="/Users/raohanmin/Documents/qc/"+ ""+taskcode+".jpg";
	                File file = new File(fpath);
	                
	                try
	                {
	                   
	                   byte[] buffer = new byte[1024];//or other value like 1024
	                   int total= bytes.length;
	                   ops = new FileOutputStream(file);
	                   /****以1024长度写入****/
	                   int i=0;
	                   for ( i=0; i+1024<total;i=i+1024)
	                   {    
	                        ops.write(bytes, i, 1024);
	                        ops.flush();
	                   }
	                   /***写入剩余字节 ***/
	                   ops.write(bytes, i, total-i);
	                   ops.flush();
	                   
	                }
	                catch (Exception ex)
	                {
	                    ex.printStackTrace(System.out);
	                }
	                finally
	                {
	                    
	                    ops.close();
	                }
	            
	        }
	        catch (Exception ex)
	        {
	            ex.printStackTrace(System.out);
	        }
	        
	    }

	public void deleteBySerialCode(String serialCode) {
		super.executeLocalSQL("delete from product_breaker_characters_test where code='"+serialCode+"'");
		
	}

	public void updateSerialCode(String oldSerialCode, String serialCode) {
		super.executeLocalSQL("update product_breaker_characters_test set code='"+serialCode+"' where code='"+oldSerialCode+"'");
		
		
	}
    
}
