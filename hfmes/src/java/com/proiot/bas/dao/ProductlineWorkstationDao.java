package com.proiot.bas.dao;
import java.util.List;

import com.proiot.frame.dao.BaseDao;
import com.proiot.bas.domain.ProductlineSequence;
import com.proiot.bas.domain.ProductlineWorkstation;
import com.proiot.security.domain.Organization;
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
public class ProductlineWorkstationDao  extends BaseDao<ProductlineWorkstation> {
	
	public int getMatchCount(String code) {
		String sqlStr = "  select  count(*) FROM ProductlineWorkstation "
				+ " WHERE code =?  ";
		Long count = (Long) super
				.find(sqlStr, new String[] { code })
				.listIterator().next();
		return count.intValue();

	}
	
	
	public int getProductlineworkstationCountByProductlineSequence(String productlineseqCode) {
		String sqlStr = "  select  count(*) FROM ProductlineWorkstation "
				+ " WHERE productlineseqCode =?0 ";
		Long count = (Long) super
				.find(sqlStr, new String[] { productlineseqCode })
				.listIterator().next();
		return count.intValue();

	}
    
    public ProductlineWorkstation getById(int id){
		return get(id);
	}
    public ProductlineWorkstation findByCode(String code){
    	return super.getByPropertyEq("code",code);
    }
    public ProductlineWorkstation findByComputerIP(String computerIP){
    	 return super.getByPropertyEq("ipAddr",computerIP);
    }
    
    
    public ProductlineWorkstation findByCodeInYihe(String code){
    	List<ProductlineWorkstation>  list=super.ExecuteLocalQuery("select * from productline_workstation where factory_code='YHDQ' and productline_code='Y001' and code='"+code+"' order by mac_addr", ProductlineWorkstation.class);
    	
    	if(list!=null && list.size()>0){
    		return  list.get(0);
    	}
    	return null;
    }
    public void updateProductlineWorkstation(ProductlineWorkstation productlineWorkstation) {
		super.update(productlineWorkstation);
	}
    public PaginationSupport findLikeCombindToPage(String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductlineWorkstation.class);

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
    
    
    public PaginationSupport findLikeCombindToPage(String productlineCode,
			String productlineSeqCode,String code ,
			String nameCn, String nameEn, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductlineWorkstation.class);
		
		
		if (!StringUtils.isBlank(productlineCode )) {
			criteria.add(Restrictions.eq("productlineCode", productlineCode
					));
		}
		
		if (!StringUtils.isBlank(productlineSeqCode ) && !productlineSeqCode.equalsIgnoreCase("ALL")) {
			criteria.add(Restrictions.eq("productlineseqCode", productlineSeqCode
					));
		}
		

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
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductlineWorkstation.class);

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
    
    
    public List getWorkstationsBySeqCode(String seqCode,String productlineCode) {
		DetachedCriteria criteria = DetachedCriteria.forClass(ProductlineWorkstation.class);

		if (!StringUtils.isBlank(seqCode )) {
			criteria.add(Restrictions.eq("productlineseqCode", seqCode));
		}
		
		if (!StringUtils.isBlank(productlineCode )) {
			criteria.add(Restrictions.eq("productlineCode", productlineCode));
		}
		
		
		String orderProperty="macAddr";
		String orderDirect="asc";

		List list = super.findDataListByCriteria(criteria,
				 orderProperty, orderDirect);
		return list;
	}

	public List getProductLineWorkstationListByNamecnPrefix(String nameCnPrefix) {
		DetachedCriteria dc = DetachedCriteria
				.forClass(ProductlineWorkstation.class);
		dc.add(Restrictions.ilike("code", nameCnPrefix, MatchMode.START));
		List<ProductlineWorkstation> productlineWorkstationList =super.findDataListByCriteria(dc, "code","ASC");
		return productlineWorkstationList;
	}

	public List getAllProductLineWorkstation() {
		// TODO Auto-generated method stub
		return super.ExecuteLocalQuery("select * from productline_workstation order by mac_addr", ProductlineWorkstation.class);
	}

	public List getplwListByNamecnPrefix(String nameCnPrefix) {
		DetachedCriteria dc = DetachedCriteria
				.forClass(ProductlineWorkstation.class);
		dc.add(Restrictions.ilike("code", nameCnPrefix, MatchMode.START));
		List<ProductlineWorkstation> plwList =super.findDataListByCriteria(dc, "code","ASC");
		return plwList;
	}
	/***根据产品序列号获取流程上的工作站***/
	public List getWorkstationByProductSerial(String productSerioCode){
		String sql= "select * from productline_workstation where code in (select workstation_code  from breaker_seqflow where node_type=3 and breaker_code=(select product_type from load_product where serial_code='"+productSerioCode+"')) order by mac_addr" ;
		return super.ExecuteLocalQuery(sql, ProductlineWorkstation.class);
		
	}
	/***为装配获得位置,需要根据现场调整，mac_addr>1, 目前就是极柱安装**/
	public List getWorkstationsForAssemble(){
		String sql= "select * from productline_workstation where (code='W8_1' or code='W8_2') and productline_code='P0001' and factory_code='SDTK' and mac_addr>1  order by mac_addr" ;
		return super.ExecuteLocalQuery(sql, ProductlineWorkstation.class);
		
	}
	
	
	/***为下线获得位置,需要根据现场调整，mac_addr>1**/
	public List getWorkstationsForOffline(){
		String sql= "select * from productline_workstation where productlineseq_code  in ('S206')  and mac_addr>1 and mac_addr<50  order by mac_addr desc" ;
		return super.ExecuteLocalQuery(sql, ProductlineWorkstation.class);
		
	}
	
	/***为环网柜下线获得位置,需要根据现场调整，mac_addr>1**/
	public List getWorkstationsForRingOffline(){
		String sql= "select * from productline_workstation where code='W16' and productline_code='Y001' and factory_code='YHDQ' and mac_addr>1  order by mac_addr desc" ;
		return super.ExecuteLocalQuery(sql, ProductlineWorkstation.class);
		
	}
    /***获取磨合工位***/
	public List getWorkstationsForMohe() {
		return super.ExecuteLocalQuery("select * from productline_workstation  where productlineseq_code='MOHE' "
				+ "and factory_code='SDTK' and productline_code='P0001' order by mac_addr", ProductlineWorkstation.class);
	}
	/**获取耐压测试工位**/
	public List getWorkstationsForWithstandVoltage() {
		return super.ExecuteLocalQuery("select * from productline_workstation  where productlineseq_code='NAIYA' "
				+ "and factory_code='SDTK' and productline_code='P0001' order by mac_addr", ProductlineWorkstation.class);
	}
	/**获取特性测试工位**/
	public List getWorkstationsForCharacterTest() {
		return super.ExecuteLocalQuery("select * from productline_workstation  where productlineseq_code='CHARTEST' "
				+ "and factory_code='SDTK' and productline_code='P0001' order by mac_addr", ProductlineWorkstation.class);
	}
	/***获取终检测试工位***/
	public List getWorkstationsForFinalTest() {
		return super.ExecuteLocalQuery("select * from productline_workstation  where productlineseq_code='FTEST' "
				+ "and factory_code='SDTK' and productline_code='P0001' order by mac_addr", ProductlineWorkstation.class);
	}
	
	public List  getWorkstationsListByFactoryAndLine(String factoryCode, String productlineCode){
		return super.ExecuteLocalQuery("select * from productline_workstation  where  "
				+ " factory_code='"+factoryCode +"' and productline_code='"+productlineCode +"' order by mac_addr", ProductlineWorkstation.class);
		
	}

   /*****display for yihe ***/
	public List<ProductlineWorkstation> getWorkstationsForDisplay() {
		return super.ExecuteLocalQuery("select * from productline_workstation where factory_code='XMHF' and productline_code='Y001' order by mac_addr", ProductlineWorkstation.class);
	}


public ProductlineWorkstation getbyMacAddr(int macAddr) {
	return super.getByPropertyEq("macAddr",macAddr);
}


public List getWorkstationsForSwitchOffline() {
	String sql= "select * from productline_workstation where code='ST14' and productline_code='Y001' and factory_code='XMHF' and mac_addr>1  order by mac_addr desc" ;
	return super.ExecuteLocalQuery(sql, ProductlineWorkstation.class);
}
    
}
