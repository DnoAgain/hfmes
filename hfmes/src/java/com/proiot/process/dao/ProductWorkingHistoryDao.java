package com.proiot.process.dao;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import com.proiot.frame.dao.BaseDao;
import com.proiot.process.domain.ProductWorkingHistory;
import com.proiot.stats.viewobject.PartStatsView;
import com.proiot.stats.viewobject.ProductStatsView2;
import com.proiot.stats.viewobject.StaffStatsView;
import com.proiot.stats.viewobject.WorkstationStatsView;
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
public class ProductWorkingHistoryDao  extends BaseDao<ProductWorkingHistory> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM ProductWorkingHistory "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public ProductWorkingHistory getById(int id){
		return get(id);
	}
    public ProductWorkingHistory findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    
    public ProductWorkingHistory getByPartSerialCode(String partSerialCode){
       	DetachedCriteria criteria = DetachedCriteria.forClass(ProductWorkingHistory.class);
       	criteria.add(Restrictions.ilike("barcode", partSerialCode,
				MatchMode.ANYWHERE));
       	List list= super.findByCriteria(criteria);
       	if(list.size()<1) return null;
       	else return (ProductWorkingHistory)list.get(0);
       	
       	
    }
    public void updateProductWorkingHistory(ProductWorkingHistory productWorkingHistory) {
		super.update(productWorkingHistory);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductWorkingHistory.class);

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
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductWorkingHistory.class);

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
    
    public List  getAssembleWokingHistory(String serialCode, String partCode){
    	DetachedCriteria criteria = DetachedCriteria.forClass(ProductWorkingHistory.class);

		if (!StringUtils.isBlank(serialCode )) {
			criteria.add(Restrictions.ilike("code", serialCode ,
					MatchMode.START));
		}
		if (!StringUtils.isBlank(partCode)) {
			criteria.add(Restrictions.ilike("breakerPartCode", partCode,
					MatchMode.START));
		}
		
		

		List list = super.findDataListByCriteria(criteria,
				 null, null);
		return list;
    	
    }

	public PaginationSupport findLikeCombindToPageForStaffStats(int startIndex,
			int rowsPerPage, String staffId, String startDate, String endDate, String productlineCode) {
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
			 sqlList="select create_by createBy,breaker_part_code breakerPartCode,sum(complete_qty) completeQty from product_working_history"
					 +" where create_by='"+staffId+"'"
					 +" and (update_datetime between '"+date1+"' and '"+date2+"')"
					 + " and load_location_code in (select code from productline_workstation where productline_code='"+productlineCode+"')"
			 		 + " group by create_by,breaker_part_code order by create_by";
			 sqlTotal="select count(*) from (select create_by createBy,breaker_part_code breakerPartCode,sum(complete_qty) completeQty from product_working_history"
					 +" where create_by='"+staffId+"'"
					 +" and (update_datetime between '"+date1+"' and '"+date2+"')"
					 + " and load_location_code in (select code from productline_workstation where productline_code='"+productlineCode+"')"
			 		 + " group by create_by,breaker_part_code order by create_by) a";
		 }else{
			 sqlList="select create_by createBy,breaker_part_code breakerPartCode,sum(complete_qty) completeQty from product_working_history"
					 +" where (update_datetime between '"+date1+"' and '"+date2+"')"
					 +" and load_location_code in (select code from productline_workstation where productline_code='"+productlineCode+"')"
			 		 + " group by create_by,breaker_part_code order by create_by";
			 sqlTotal="select count(*) from(select create_by createBy,breaker_part_code breakerPartCode,sum(complete_qty) completeQty from product_working_history"
					 +" where (update_datetime between '"+date1+"' and '"+date2+"')"
					 +" and load_location_code in (select code from productline_workstation where productline_code='"+productlineCode+"')"
			 		 + " group by create_by,breaker_part_code order by create_by) a"; 
		 }
		 ArrayList<String> fields= new ArrayList<String>();
		    fields.add("createBy");
	 		fields.add("breakerPartCode");
	 		fields.add("completeQty");
	 	 ArrayList<org.hibernate.type.Type> types= new ArrayList<org.hibernate.type.Type>();
	 		types.add(StandardBasicTypes.STRING);
	 		types.add(StandardBasicTypes.STRING);
	 		types.add(StandardBasicTypes.INTEGER);
	 		PaginationSupport page = getCustomeredPageByLocalSql(sqlList,sqlTotal, startIndex, rowsPerPage,fields,types,StaffStatsView.class);
	 		return page;
	}

	public PaginationSupport findLikeCombindToPageForPartsStats(int startIndex,
			int rowsPerPage, String workstationCode, String startDate,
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
		 if (!StringUtils.isBlank(workstationCode)) {
			 sqlList="select a.load_location_code workstationCode,d.seqname,a.breaker_part_code breakPartCode,a.qty from"
			 		+ " (select load_location_code ,sum(complete_qty)qty,breaker_part_code  from product_working_history  where "
			 		+ " load_location_code in(select code from productline_workstation where productline_code='"+productlineCode+"')"
					+" and (update_datetime between '"+date1+"' and '"+date2+"')"
					+" and load_location_code='"+workstationCode+"'"
			 		+ " group by load_location_code,breaker_part_code)a left join (select b.code as workstationCode , c.name_cn as seqname,b.mac_addr"
			 		+ " as macaddr  from productline_workstation b left join productline_sequence c on b.productlineseq_code= c.code order by b.mac_addr) d on a.load_location_code=d.workstationCode order by d.macaddr";
		     sqlTotal="select count(*) from(select a.load_location_code workstationCode,d.seqname,a.breaker_part_code breakPartCode,a.qty from"
			 		+ " (select load_location_code ,sum(complete_qty)qty,breaker_part_code  from product_working_history  where "
			 		+ " load_location_code in(select code from productline_workstation where productline_code='"+productlineCode+"')"
					+" and (update_datetime between '"+date1+"' and '"+date2+"')"
					+" and load_location_code='"+workstationCode+"'"
			 		+ " group by load_location_code,breaker_part_code)a left join (select b.code as workstationCode , c.name_cn as seqname,b.mac_addr"
			 		+ " as macaddr  from productline_workstation b left join productline_sequence c on b.productlineseq_code= c.code order by b.mac_addr) d on a.load_location_code=d.workstationCode order by d.macaddr) e";
		 }else{
			 sqlList="select a.load_location_code workstationCode,d.seqname,a.breaker_part_code breakPartCode,a.qty from"
			 		+ " (select load_location_code ,sum(complete_qty)qty,breaker_part_code  from product_working_history  where "
			 		+ " load_location_code in(select code from productline_workstation where productline_code='"+productlineCode+"')"
					+" and (update_datetime between '"+date1+"' and '"+date2+"')"
			 		+ " group by load_location_code,breaker_part_code)a left join (select b.code as workstationCode , c.name_cn as seqname,b.mac_addr"
			 		+ " as macaddr  from productline_workstation b left join productline_sequence c on b.productlineseq_code= c.code order by b.mac_addr) d on a.load_location_code=d.workstationCode order by d.macaddr";
		     sqlTotal="select count(*) from(select a.load_location_code workstationCode,d.seqname,a.breaker_part_code breakPartCode,a.qty from"
			 		+ " (select load_location_code ,sum(complete_qty)qty,breaker_part_code  from product_working_history  where "
			 		+ " load_location_code in(select code from productline_workstation where productline_code='"+productlineCode+"')"
					+" and (update_datetime between '"+date1+"' and '"+date2+"')"
			 		+ " group by load_location_code,breaker_part_code)a left join (select b.code as workstationCode , c.name_cn as seqname,b.mac_addr"
			 		+ " as macaddr  from productline_workstation b left join productline_sequence c on b.productlineseq_code= c.code order by b.mac_addr) d on a.load_location_code=d.workstationCode order by d.macaddr) e";
		 }
		 ArrayList<String> fields= new ArrayList<String>();
	 		fields.add("workstationCode");
	 		fields.add("seqname");
	 		fields.add("breakPartCode");
	 		fields.add("qty");
	 		ArrayList<org.hibernate.type.Type> types= new ArrayList<org.hibernate.type.Type>();
	 		types.add(StandardBasicTypes.STRING);
	 		types.add(StandardBasicTypes.STRING);
	 		types.add(StandardBasicTypes.STRING);
	 		types.add(StandardBasicTypes.INTEGER);
	 		PaginationSupport page = getCustomeredPageByLocalSql(sqlList,sqlTotal, startIndex, rowsPerPage,fields,types,PartStatsView.class);
	 		
        return page;
	}

	public void deleteBySerialCode(String serialCode) {
		// TODO Auto-generated method stub
		super.executeLocalSQL("delete from product_working_history where code='"+serialCode+"'");
	}

	public void updateSerialCode(String oldSerialCode, String serialCode) {
		// TODO Auto-generated method stub
		super.executeLocalSQL("update product_working_history  set code='"+serialCode+"'where code='"+oldSerialCode+"'");
	}

	public void updatePlanDetailId(int newPlanDetailId, String serialCode) {
		super.executeLocalSQL("update product_working_history set plan_detail_id="+ newPlanDetailId +" where code='"+serialCode+"'");
		
		
	}

	public void updateSerialCodeWithPlandetailId(int newPlanDetailId, String oldSerialCode, String serialCode) {
		super.executeLocalSQL("update product_working_history set plan_detail_id="+ newPlanDetailId +",code='"+serialCode +"' where code='"+oldSerialCode+"'");
		
	}
    
}
