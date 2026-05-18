package com.proiot.product.dao;
import java.util.ArrayList;
import java.util.List;
import com.proiot.frame.dao.BaseDao;
import com.proiot.product.domain.ProductSerialcode;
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
public class ProductSerialcodeDao  extends BaseDao<ProductSerialcode> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM ProductSerialcode "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
    
    public ProductSerialcode getById(int id){
		return get(id);
	}
    public ProductSerialcode findByCode(String code){
    	return super.getByPropertyEq("serialCode",code);
    }
    public void updateProductSerialcode(ProductSerialcode productSerialcode) {
		super.update(productSerialcode);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductSerialcode.class);

		if (!StringUtils.isBlank(code )) {
			criteria.add(Restrictions.ilike("serialCode", code ,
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
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductSerialcode.class);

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
    
    
    public ProductSerialcode getLatestProductSerialCode() {
		List list=super.ExecuteLocalQuery("select * from  product_serialcode where number_code= (select  min(number_code) from product_serialcode where in_used=false) and in_used=false",ProductSerialcode.class);
		if(list!=null && list.size()>0)
		return (ProductSerialcode)list.get(0);
		return null;
	}
	public void setSerialCodeInUsed(String serialCode, boolean inUsed) {
		// TODO Auto-generated method stub
		super.executeLocalSQL("update product_serialcode set in_used="+ inUsed +" where serial_code='"+serialCode+"'");
		
	}

	public int  batchAddProductSerialcode(String prefix, Integer minValue, Integer maxValue) {
		//super.executeLocalSQL("select * from generate_productid('"+prefix+"',"+minValue+","+maxValue+")");
		ArrayList<String> inputArgmentNames= new ArrayList<String>();
		inputArgmentNames.add("prefix");
		inputArgmentNames.add("minvalue");
		inputArgmentNames.add("maxvalue");
		
		ArrayList<Class> intArgClasses = new ArrayList<Class>();
		intArgClasses.add(String.class);
		intArgClasses.add(Integer.class);
		intArgClasses.add(Integer.class);
		ArrayList<Object> inputArguments = new ArrayList<Object>();
		inputArguments.add(prefix);
		inputArguments.add(minValue);
		inputArguments.add(maxValue);
		ArrayList<String> outputArgumentNames = new ArrayList<String>();
		outputArgumentNames.add("result");
		ArrayList<Class> outputArgClasses = new ArrayList<Class>();
		outputArgClasses.add(Integer.class);
		
		List retList=super.callStoragedFucntion("generate_productid",
				inputArgmentNames,
				intArgClasses,
				inputArguments,
				outputArgumentNames,
				outputArgClasses);
		if(retList!=null){
			Integer result= (Integer)retList.get(0);
			
			System.out.println("return result="+result.intValue());
			return result;
		}
		return 0;
	}

	public void transferCode(String oldSerialCode, String serialCode) {
	  super.executeLocalSQL("update product_serialcode set in_used=false where serial_code='"+oldSerialCode+"'");
	  
	  super.executeLocalSQL("update product_serialcode set in_used=true where serial_code='"+serialCode+"'");
		
	}

	
    
}
