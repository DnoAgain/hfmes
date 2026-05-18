package com.proiot.process.dao;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import com.proiot.frame.dao.BaseDao;
import com.proiot.process.domain.ProductTimerecord;
import com.proiot.stats.viewobject.PlanStatsView;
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
public class ProductTimerecordDao  extends BaseDao<ProductTimerecord> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM ProductTimerecord "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public ProductTimerecord getById(int id){
		return get(id);
	}
    public List<ProductTimerecord> findByCode(String code){
    	return super.ExecuteLocalQuery("select * from product_timerecord where code='"+code+"' order by code", ProductTimerecord.class);
    }
    public void updateProductTimerecord(ProductTimerecord productTimerecord) {
		super.update(productTimerecord);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductTimerecord.class);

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
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductTimerecord.class);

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

	public List findAllProducttimerecord() {
		return super.ExecuteLocalQuery("select *  from product_timerecord order by workstation_code", ProductTimerecord.class);
	}


	public List searchProducttimerecordList(String code,Date arriveDatetime,
			Date exitDatetime) {
//		return super.ExecuteLocalQuery("select * from product_timerecord where code='"+code+"' and (arrive_datetime  between '"+arriveDatetime+
//				"' and '"+exitDatetime+"' or exit_datetime between '"+arriveDatetime+"' and '"+exitDatetime+"')", ProductTimerecord.class);
		return super.ExecuteLocalQuery("select * from product_timerecord "
				+ "where code='"+code
				+"' and ((arrive_datetime  between '"+arriveDatetime+"' and '"+exitDatetime
				+"' or exit_datetime between '"+arriveDatetime+"' and '"+exitDatetime+"') "
				+ "or (arrive_datetime < '"+arriveDatetime+"' and exit_datetime> '"+exitDatetime+"'))", ProductTimerecord.class);
	}

	public List searchProducttimerecordList2(String workstationcode,
			Date arriveDatetime, Date exitDatetime) {
		return super.ExecuteLocalQuery("select * from product_timerecord "
		+ "where workstation_code='"+workstationcode
		+"' and ((arrive_datetime  between '"+arriveDatetime+"' and '"+exitDatetime
		+"' or exit_datetime between '"+arriveDatetime+"' and '"+exitDatetime+"') "
		+ "or (arrive_datetime < '"+arriveDatetime+"' and exit_datetime> '"+exitDatetime+"'))", ProductTimerecord.class);
	}

	public List searchUpdateProducttimerecordList(int id,String code,
			Date arriveDatetime, Date exitDatetime) {
		return super.ExecuteLocalQuery("select * from product_timerecord "
				+ "where code='"+code+"' and id <>"+id
				+"and ((arrive_datetime  between '"+arriveDatetime+"' and '"+exitDatetime
				+"' or exit_datetime between '"+arriveDatetime+"' and '"+exitDatetime+"') "
				+ "or (arrive_datetime < '"+arriveDatetime+"' and exit_datetime> '"+exitDatetime+"'))", ProductTimerecord.class);
	}

	public List searchUpdateProducttimerecordList2(int id,String workstationcode,
			Date arriveDatetime, Date exitDatetime) {
		return super.ExecuteLocalQuery("select * from product_timerecord "
				+ "where workstation_code='"+workstationcode+"' and id <>"+id
				+" and ((arrive_datetime  between '"+arriveDatetime+"' and '"+exitDatetime
				+"' or exit_datetime between '"+arriveDatetime+"' and '"+exitDatetime+"') "
				+ "or (arrive_datetime < '"+arriveDatetime+"' and exit_datetime> '"+exitDatetime+"'))", ProductTimerecord.class);
	}

	public List searchUpdateProducttimerecordList3(int id, String code,
			String workstationcode) {
		return super.ExecuteLocalQuery("select * from product_timerecord"
				+" where code='"+code
				+"' and workstation_code='"+workstationcode
				+"' and id <> "+id, ProductTimerecord.class);
	}

	public PaginationSupport findLikeCombindToPageForWorkstationStats(
			int startIndex, int rowsPerPage, String workstationCode,
			String startDate, String endDate, String productlineCode) {
		 String sqlList="";    
		 String sqlTotal="";
         Date date1 = null,date2=null;    	 
         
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
		 if (!StringUtils.isBlank(workstationCode )) {
			 sqlList="select a.workstation_code workstationCode,d.seqname,a.qty,d.macaddr from(select workstation_code ,count(*) qty from product_timerecord "
			 		+ "where workstation_code='"+workstationCode+"'"
			 		+" and productline_code='"+productlineCode+"'"
			 		+" and (arrive_datetime between '"+date1+"' and '"+date2+"')"
			 		+ " group by workstation_code) a left join (select b.code as workstationCode , c.name_cn as seqname,b.mac_addr  as macaddr  from productline_workstation b left join productline_sequence c on b.productlineseq_code= c.code order by b.mac_addr) d on a.workstation_code = d.workstationCode order by d.macaddr";    
			 sqlTotal="select count(*) from(select a.workstation_code workstationCode,d.seqname,a.qty,d.macaddr from(select workstation_code ,count(*) qty from product_timerecord "
			 		+ "where workstation_code='"+workstationCode+"'"
			 		+" and productline_code='"+productlineCode+"'"
			 		+" and (arrive_datetime between '"+date1+"' and '"+date2+"')"
			 		+ " group by workstation_code) a left join (select b.code as workstationCode , c.name_cn as seqname,b.mac_addr  as macaddr  from productline_workstation b left join productline_sequence c on b.productlineseq_code= c.code order by b.mac_addr) d on a.workstation_code = d.workstationCode order by d.macaddr) e";
			}else{
				sqlList="select a.workstation_code workstationCode,d.seqname,a.qty,d.macaddr from(select workstation_code ,count(*) qty from product_timerecord "
			 		+ "where  (arrive_datetime between '"+date1+"' and '"+date2+"')"
			 		+" and productline_code='"+productlineCode+"'"
			 		+ " group by workstation_code) a left join (select b.code as workstationCode , c.name_cn as seqname,b.mac_addr  as macaddr  from productline_workstation b left join productline_sequence c on b.productlineseq_code= c.code order by b.mac_addr) d on a.workstation_code = d.workstationCode order by d.macaddr";    
				sqlTotal="select count(*) from(select a.workstation_code workstationCode,d.seqname,a.qty,d.macaddr from(select workstation_code ,count(*) qty from product_timerecord "
			 		+ "where  (arrive_datetime between '"+date1+"' and '"+date2+"')"
			 		+" and productline_code='"+productlineCode+"'"
			 		+ " group by workstation_code) a left join (select b.code as workstationCode , c.name_cn as seqname,b.mac_addr  as macaddr  from productline_workstation b left join productline_sequence c on b.productlineseq_code= c.code order by b.mac_addr) d on a.workstation_code = d.workstationCode order by d.macaddr) e";
			}
		 ArrayList<String> fields= new ArrayList<String>();
	 		fields.add("workstationCode");
	 		fields.add("seqname");
	 		fields.add("qty");
	 		ArrayList<org.hibernate.type.Type> types= new ArrayList<org.hibernate.type.Type>();
	 		types.add(StandardBasicTypes.STRING);
	 		types.add(StandardBasicTypes.STRING);
	 		types.add(StandardBasicTypes.INTEGER);
	 		PaginationSupport page = getCustomeredPageByLocalSql(sqlList,sqlTotal, startIndex, rowsPerPage,fields,types,WorkstationStatsView.class);
	 		
         return page;
	}

	public void updateSrialCode(String oldSerialCode, String serialCode) {
		super.executeLocalSQL("update product_timerecord set code='"+serialCode+"' where code='"+oldSerialCode+"'");
		
	}
    
}
