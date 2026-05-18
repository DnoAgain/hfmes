package com.proiot.qc.dao;

import java.util.ArrayList;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Vector;

import com.proiot.frame.dao.BaseDao;
import com.proiot.qc.domain.BreakerBreakinTest;
import com.proiot.qc.domain.ProductTestHead;
import com.proiot.stats.viewobject.PlanStatsView;
import com.proiot.stats.viewobject.StaffPerTestView;
import com.proiot.stats.viewobject.StaffTestStatsView;
import com.proiot.stats.viewobject.TempClass;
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
public class ProductTestHeadDao  extends BaseDao<ProductTestHead> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM ProductTestHead "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public ProductTestHead getById(int id){
		return get(id);
	}
    
    public ProductTestHead  getByRecordId(int recordId, int testType){
    	     ArrayList<String> properties= new ArrayList <String>();
    	     properties.add("recordId");
    	     properties.add("testType");
    	     ArrayList<Integer> values= new ArrayList<Integer>();
    	     values.add(new Integer(recordId));
    	     values.add(new Integer(testType));
		return super.getByPropertiesEq(properties,values);
	}
    public ProductTestHead findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public void updateProductTestHead(ProductTestHead productTestHead) {
		super.update(productTestHead);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductTestHead.class);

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
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductTestHead.class);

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

	public PaginationSupport findLikeCombindToPageForStaffTestStats(
			int startIndex, int rowsPerPage, String staffId, String startDate,
			String endDate, String productlineCode) {
		Date date1 = null,date2=null;    	 
        String sqlList="";
        String sqlTotal="";
        startDate=startDate.replaceAll("/", "-");
        endDate=endDate.replaceAll("/", "-");
		 SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");			  
		 try {
			    date1 = format.parse(startDate);
			    date2 = format.parse(endDate);
			    
			    //date2加一天
			    Calendar cld=Calendar.getInstance();
				cld.setTime(date2);
				cld.add(Calendar.DATE, 1);
				date2=cld.getTime();
				
			   } catch (Exception e) {
			    e.printStackTrace();
		  }
		 if(!StringUtils.isBlank(staffId)){
			 sqlList="select update_by updateBy,  sum(case when test_type = 1 then subcount else 0 end) as breakerin,  sum(case when test_type = 2   then subcount else 0 end) as withvoltage ,sum(case when test_type = 3   then subcount else 0 end) as chartest ,sum(case when test_type = 4   then subcount else 0 end) as finaltest from (select update_by, test_type, count(*)  subcount from product_test_head"
					 + " where update_by='"+staffId+"'"
					 +" and workstation_code in (select code from productline_workstation where productline_code='"+productlineCode+"')"
				 	 +" and (start_time between '"+date1+"' and '"+date2+"')"
			 		 + " group by update_by, test_type"
			 		+ ") as sumhead group by  update_by";
			 sqlTotal="select count(*) from(select update_by updateBy,  sum(case when test_type = 1 then subcount else 0 end) as breakerin,  sum(case when test_type = 2   then subcount else 0 end) as withvoltage ,sum(case when test_type = 3   then subcount else 0 end) as chartest ,sum(case when test_type = 4   then subcount else 0 end) as finaltest from (select update_by, test_type, count(*)  subcount from product_test_head"
					 + " where update_by='"+staffId+"'"
					 +" and workstation_code in (select code from productline_workstation where productline_code='"+productlineCode+"')"
				 	 +" and (start_time between '"+date1+"' and '"+date2+"')"
			 		 + " group by update_by, test_type"
			 		+ ") as sumhead group by  update_by) a";
		 }else{
			 sqlList="select update_by updateBy,  sum(case when test_type = 1 then subcount else 0 end) as breakerin,  sum(case when test_type = 2   then subcount else 0 end) as withvoltage ,sum(case when test_type = 3   then subcount else 0 end) as chartest ,sum(case when test_type = 4   then subcount else 0 end) as finaltest from (select update_by, test_type, count(*)  subcount from product_test_head"
					 +" where (start_time between '"+date1+"' and '"+date2+"')"
					  +" and workstation_code in (select code from productline_workstation where productline_code='"+productlineCode+"')"
			 		 + " group by update_by, test_type "
				 	 + ") as sumhead group by  update_by";
			 sqlTotal="select count(*) from(select update_by updateBy,  sum(case when test_type = 1 then subcount else 0 end) as breakerin,  sum(case when test_type = 2   then subcount else 0 end) as withvoltage ,sum(case when test_type = 3   then subcount else 0 end) as chartest ,sum(case when test_type = 4   then subcount else 0 end) as finaltest from (select update_by, test_type, count(*)  subcount from product_test_head"
					 +" where (start_time between '"+date1+"' and '"+date2+"')"
					  +" and workstation_code in (select code from productline_workstation where productline_code='"+productlineCode+"')"
			 		 + " group by update_by, test_type "
				 	 + ") as sumhead group by  update_by) a";
		 }
		 ArrayList<String> fields= new ArrayList<String>();
	 		fields.add("updateBy");
	 		fields.add("breakerin");
	 		fields.add("withvoltage");
	 		fields.add("chartest");
	 		fields.add("finaltest");
	 		ArrayList<org.hibernate.type.Type> types= new ArrayList<org.hibernate.type.Type>();
	 		types.add(StandardBasicTypes.STRING);
	 		types.add(StandardBasicTypes.INTEGER);
	 		types.add(StandardBasicTypes.INTEGER);
	 		types.add(StandardBasicTypes.INTEGER);
	 		types.add(StandardBasicTypes.INTEGER);
	 		PaginationSupport page = getCustomeredPageByLocalSql(sqlList,sqlTotal, startIndex, rowsPerPage,fields,types,StaffTestStatsView.class);
	 		return page;
	}

	@SuppressWarnings("null")
	public PaginationSupport findLikeCombindToPageForStaffPassStats(
			int startIndex, int rowsPerPage, String startDate, String endDate, String productlineCode) {
		Date date1 = null,date2=null;    	 
        String sqlList="";
        String sqlTotal="";
        startDate=startDate.replaceAll("/", "-");
        endDate=endDate.replaceAll("/", "-");
		 SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");			  
		 try {
			    date1 = format.parse(startDate);
			    date2 = format.parse(endDate);
			    
			    //date2加一天
			    Calendar cld=Calendar.getInstance();
				cld.setTime(date2);
				cld.add(Calendar.DATE, 1);
				date2=cld.getTime();
				
			   } catch (Exception e) {
			    e.printStackTrace();
		  }
		 
		 sqlList="select code,test_type testType, count(1)totalNum,sum(result)totalResult from product_test_head"
				 +" where (start_time between '"+date1+"' and '"+date2+"')"
				 +" and workstation_code in (select code from productline_workstation where productline_code='"+productlineCode+"')"
		 		+ " group by code,test_type";
		 ArrayList<String> fields= new ArrayList<String>();
	 		fields.add("code");
	 		fields.add("testType");
	 		fields.add("totalNum");
	 		fields.add("totalResult");
	 		ArrayList<org.hibernate.type.Type> types= new ArrayList<org.hibernate.type.Type>();
	 		types.add(StandardBasicTypes.STRING);
	 		types.add(StandardBasicTypes.INTEGER);
	 		types.add(StandardBasicTypes.INTEGER);
	 		types.add(StandardBasicTypes.INTEGER);
		 List<TempClass> list=super.ExecuteLocalQueryWithMappingResult(sqlList, fields, types, TempClass.class);
		// System.out.println("com="+com.alibaba.fastjson.JSON.toJSONString(list));
		 //计算每个测试类型的总条数
		 int count1=0,count2=0,count3=0,count4=0;
		 
		 for(TempClass tc:list){
			 if(tc.getTotalNum()==1&&tc.totalResult==1)
			 {
				 tc.setOnePass(1);
			 }else{
				 tc.setOnePass(0); 
			 }
			 if(tc.getTotalNum()==2&&tc.totalResult==1){
				 tc.setTwoPass(1); 
			 }else{
				 tc.setTwoPass(0); 
			 }
			 if(tc.getTotalNum()>2&&tc.totalResult==1){
				 tc.setTwoMorePass(1);
			 }else{
				 tc.setTwoMorePass(0);
			 }	
			 System.out.println("tc="+tc.toString());
			 if(tc.getTestType()==1){
				 count1=count1+1;
			 }
			 if(tc.getTestType()==2){
				 count2=count2+1;
			 }
			 if(tc.getTestType()==3){
				 count3=count3+1;
			 }
			 if(tc.getTestType()==4){
				 count4=count4+1;
			 }
		 }
		 Vector<StaffPerTestView> staffPerList=new Vector<StaffPerTestView>();
		 //4个测试类型的一次，二次，二次以上通过的次数
		 int test1Sum1=0,test1Sum2=0,test1Sum3=0,
			 test2Sum1=0,test2Sum2=0,test2Sum3=0,
			 test3Sum1=0,test3Sum2=0,test3Sum3=0,
		     test4Sum1=0,test4Sum2=0,test4Sum3=0;
		 StaffPerTestView staffPer1=new StaffPerTestView(1,0,0,0);		 
		 StaffPerTestView staffPer2=new StaffPerTestView(2,0,0,0);
		 StaffPerTestView staffPer3=new StaffPerTestView(3,0,0,0);
		 StaffPerTestView staffPer4=new StaffPerTestView(4,0,0,0);
		 for(TempClass tc:list){
			 if(tc.getTestType()==1){
			     if(tc.getOnePass()==1){
			    	 test1Sum1=test1Sum1+1;
			      }
			     System.out.println("tc.type="+tc.getTestType()+",tc.gettwopass="+tc.getTwoPass());
			     if(tc.getTwoPass()==1){
			    	 test1Sum2=test1Sum2+1;
			     }
			     if(tc.getTwoMorePass()==1){
			    	 test1Sum3=test1Sum3+1;
			     }
			 }
			 
			 if(tc.getTestType()==2){
			     if(tc.getOnePass()==1){
			    	 test2Sum1=test2Sum1+1;
			      }
			     if(tc.getTwoPass()==1){
			    	 test2Sum2=test2Sum2+1;
			     }
			     if(tc.getTwoMorePass()==1){
			    	 test2Sum3=test2Sum3+1;
			     }
			 }
			 
			 if(tc.getTestType()==3){
			     if(tc.getOnePass()==1){
			    	 test3Sum1=test3Sum1+1;
			      }
			     if(tc.getTwoPass()==1){
			    	 test3Sum2=test3Sum2+1;
			     }
			     if(tc.getTwoMorePass()==1){
			    	 test3Sum3=test3Sum3+1;
			     }
			 }
			 
			 if(tc.getTestType()==4){
			     if(tc.getOnePass()==1){
			    	 test4Sum1=test4Sum1+1;
			      }
			     if(tc.getTwoPass()==1){
			    	 test4Sum2=test4Sum2+1;
			     }
			     if(tc.getTwoMorePass()==1){
			    	 test4Sum3=test4Sum3+1;
			     }
			 }
		 }

		 staffPer1.setOnePassRate(((double)test1Sum1)/count1); 
		 staffPer1.setTwoPassRate(((double)test1Sum2)/count1);
		 System.out.println("2/5="+(double)2/5);
		 System.out.println("test1Sum2="+test1Sum2+",count1="+count1+",(test1Sum2/count1)="+(double)test1Sum2/count1);
		 staffPer1.setTwoMoreRate(((double)test1Sum3)/count1);
		 staffPer2.setOnePassRate(((double)test2Sum1)/count2);
		 staffPer2.setTwoPassRate(((double)test2Sum2)/count2);
		 staffPer2.setTwoMoreRate(((double)test2Sum3)/count2);
		 staffPer3.setOnePassRate(((double)test3Sum1)/count3);
		 staffPer3.setTwoPassRate(((double)test3Sum2)/count3);
		 staffPer3.setTwoMoreRate(((double)test3Sum3)/count3);
		 staffPer4.setOnePassRate(((double)test4Sum1)/count4);
		 staffPer4.setTwoPassRate(((double)test4Sum2)/count4);
		 staffPer4.setTwoMoreRate(((double)test4Sum3)/count4);
		 System.out.println("staffPer1="+staffPer1);
		 System.out.println("staffPer2="+staffPer2);
		 System.out.println("staffPer3="+staffPer3);
		 System.out.println("staffPer4="+staffPer4);
		 staffPerList.add(staffPer1);
		 staffPerList.add(staffPer2);
		 staffPerList.add(staffPer3);
		 staffPerList.add(staffPer4);
		 System.out.println("staffPerList="+staffPerList);
		 PaginationSupport page = new PaginationSupport(staffPerList, 4,
				 rowsPerPage, startIndex);
		return page;
	}

	public void deleteBySrialCode(String serialCode) {
		super.executeLocalSQL("delete from product_test_head  where code='"+serialCode+"'");
	}

	public void updateSerialCode(String oldSerialCode, String serialCode) {
		super.executeLocalSQL("update product_test_head set code='"+serialCode+"' where code='"+oldSerialCode+"'");
		
	}
    
}
