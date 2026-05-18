package com.proiot.frame.dao;

import java.io.Serializable;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.annotation.PostConstruct;
import javax.persistence.Id;
import javax.persistence.ParameterMode;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.internal.CriteriaImpl;
import org.hibernate.procedure.ProcedureCall;
import org.hibernate.transform.Transformers;
import org.hibernate.type.StandardBasicTypes;
import org.springframework.stereotype.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.orm.hibernate5.HibernateCallback;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.stereotype.Repository;

import com.proiot.frame.domain.BaseObject;
import com.proiot.stats.viewobject.ProductStatsView;
import com.proiot.utils.spring.PageUtil;
import com.proiot.utils.spring.PaginationSupport;
import com.proiot.utils.spring.Reflections;

import freemarker.template.utility.StringUtil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.core.util.StatusPrinter;

/*@Repository*/
public class BaseDao<T> {
	protected Logger logger;

	/*** 在构造函数后执行 ***/
	@PostConstruct
	public void setLogger() {
		logger = LoggerFactory.getLogger("daoLogger");
		logger.info("BaseDao is created");

	}

	/*
	 * @Autowired private SessionFactory sessionFactory;
	 */
	@Autowired
	private HibernateTemplate hibernateTemplate;
	private Class<?> entityClass;

	public BaseDao() {
		entityClass = Reflections.getClassGenricType(getClass());
	}

	public T get(Serializable id) {
		return (T) hibernateTemplate.get(entityClass, id);
	}

	/*** 该方法，不建议使用,不灵活 ***/
	/** 仅仅返回单个对象，用唯一的Code查询返回 ***/
	/*** session.createSqlQuery --本地化sql语句,createQuery-使用HSQL ***/
	public T getByCode(String code) {
		/*** 这段代码hibernateTemplate可以运行，只是增加一个HSQL-hibernate测试 **/
		/*
		 * DetachedCriteria criteria = DetachedCriteria.forClass(entityClass);
		 * String codeName = entityClass.getSimpleName().toLowerCase() + "Code";
		 * logger.debug("basedao  getByCode  codeName:" + codeName
		 * +",code:"+code); criteria.add(Restrictions.eq(codeName, code));
		 * 
		 * List list = hibernateTemplate.findByCriteria(criteria);
		 * 
		 * if (list != null && list.size() > 0) { return (T) (list.get(0)); }
		 * else { return null; }
		 */

		try {
			String querystr = "  from " + entityClass.getSimpleName()
					+ " where  " + entityClass.getSimpleName().toLowerCase()
					+ "Code=?1";
			logger.debug("basedao getByCode:" + querystr);
			// Query
			// query=sessionFactory.getCurrentSession().createQuery(querystr) ;
			Query query = getHibernateTemplate().getSessionFactory()
					.getCurrentSession().createQuery(querystr);
			query.setParameter(1, code);
			List list = query.list();
			if (list != null && list.size() > 0) {
				logger.debug("basedao  getbycode query rerurn:" + list.size());
				return (T) (list.get(0));
			} else {
				logger.debug("basedao  getbycode query return is null");
				return null;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public T getByPropertyEq(String propertyName, Object object) {
		logger.debug("basdao getByPropertyEq start: ");

		DetachedCriteria criteria = DetachedCriteria.forClass(entityClass);
		criteria.add(Restrictions.eq(propertyName, object));
		List list = hibernateTemplate.findByCriteria(criteria);
		
		if (list != null && list.size() > 0) {
			return (T) (list.get(0));
		} else {
			return null;
		}
	}
	
	
	public T getByPropertiesEq(ArrayList<String> propertyNames, ArrayList values) {
		logger.debug("basdao getByPropertiesEq start: ");

		DetachedCriteria criteria = DetachedCriteria.forClass(entityClass);
		int i=0;
		for(String propertyName: propertyNames ){
		    criteria.add(Restrictions.eq(propertyName, values.get(i)));
		    i++;
		}
		List list = hibernateTemplate.findByCriteria(criteria);
		
		if (list != null && list.size() > 0) {
			return (T) (list.get(0));
		} else {
			return null;
		}
	}
	
	public T getByPropertyEq(Class objectClass,String propertyName, Object object) {
		logger.debug("basdao getByPropertyEq start: ");

		DetachedCriteria criteria = DetachedCriteria.forClass(objectClass);
		criteria.add(Restrictions.eq(propertyName, object));
		List list = hibernateTemplate.findByCriteria(criteria);
		if (list != null && list.size() > 0) {
			return (T) (list.get(0));
		} else {
			return null;
		}
	}
	

	public List getResultListByPropertyEq(String propertyName, Object object) {
		DetachedCriteria criteria = DetachedCriteria.forClass(entityClass);
		criteria.add(Restrictions.eq(propertyName, object));
		criteria.addOrder(Order.asc("code"));
		List list = hibernateTemplate.findByCriteria(criteria);
		return list;
	}

	public List getResultListByPropertyEq(String propertyName, Object object,
			String orderProperty, String orderDirect) {
		DetachedCriteria criteria = DetachedCriteria.forClass(entityClass);
		criteria.add(Restrictions.eq(propertyName, object));

		if (!StringUtils.isBlank(orderProperty)) {
			if (orderDirect.equalsIgnoreCase("ASC"))
				criteria.addOrder(Order.asc(orderProperty));
			else
				criteria.addOrder(Order.desc(orderProperty));
		}
		List list = hibernateTemplate.findByCriteria(criteria);
		return list;
	}

	/*** add new entity ***/
	public void add(T entity) {
		try {
			for (Method method : entity.getClass().getMethods()) {
				if (method.getName().equalsIgnoreCase("setCreateDatetime"))
					method.invoke(entity, new Date());
				if (method.getName().equalsIgnoreCase("setUpdateDatetime"))
					method.invoke(entity, new Date());

			}
		} catch (Exception e) {

		}
		hibernateTemplate.save(entity);
	}

	public void update(T entity) {
		try {
			for (Method method : entity.getClass().getMethods()) {

				if (method.getName().equalsIgnoreCase("setUpdateDatetime"))
					method.invoke(entity, new Date());
				if (method.getName().equalsIgnoreCase("increaseVersion"))
					method.invoke(entity);
			}
		} catch (Exception e) {

		}
		hibernateTemplate.update(entity);
	}

	public void delete(T entity) {
		if(entity!=null)
		hibernateTemplate.delete(entity);
	}

	public HibernateTemplate getHibernateTemplate() {
		return hibernateTemplate;
	}

	@SuppressWarnings("unchecked")
	public List find(String queryString, Object... values) {
		return hibernateTemplate.find(queryString, values);
	}

	public List findByCriteria(DetachedCriteria detachedCriteria) {
		detachedCriteria.setProjection(null);
		// return hibernateTemplate.findByCriteria(detachedCriteria,10,9);
		return hibernateTemplate.findByCriteria(detachedCriteria);
	}

	public int getTotalByCriteria(DetachedCriteria dc) {
		return ((Long) hibernateTemplate.findByCriteria(
				dc.setProjection(Projections.rowCount())).get(0)).intValue();
	}

	/***
	 * @param detachedCriteria
	 * @param startIndex
	 *            -开始记录序号,单表操作。如果多表，detachedCriteria.createAlias()
	 * @param pageSize
	 *            每页记录数
	 * @return
	 */
	public PaginationSupport findByCriteriaToPage(
			DetachedCriteria detachedCriteria, int startIndex, int pageSize) {
		detachedCriteria.setProjection(null);
		int totalCount = ((Long) hibernateTemplate.findByCriteria(
				detachedCriteria.setProjection(Projections.rowCount())).get(0))
				.intValue();
		detachedCriteria.setProjection(null);
		List itemList = hibernateTemplate.findByCriteria(detachedCriteria,
				startIndex, pageSize);
		PaginationSupport page = new PaginationSupport(itemList, totalCount,
				pageSize, startIndex);
		return page;
	}

	public PaginationSupport findByCriteriaToPage(
			DetachedCriteria detachedCriteria, int startIndex, int pageSize,
			String orderProperty, String orderDirect) {
		logger.info("BaseDao findByCriteriaToPage ---startIndex:" + startIndex
				+ ",pageSzie:" + pageSize + ",orderProperty:" + ",orderDirect:"
				+ orderDirect);
		detachedCriteria.setProjection(null);
		int totalCount = ((Long) hibernateTemplate.findByCriteria(
				detachedCriteria.setProjection(Projections.rowCount())).get(0))
				.intValue();
		detachedCriteria.setProjection(null);
		if (!StringUtils.isBlank(orderProperty)) {
			if (orderDirect.equalsIgnoreCase("ASC"))
				detachedCriteria.addOrder(Order.asc(orderProperty));
			else
				detachedCriteria.addOrder(Order.desc(orderProperty));
		}
		List itemList = hibernateTemplate.findByCriteria(detachedCriteria,
				startIndex, pageSize);
		PaginationSupport page = new PaginationSupport(itemList, totalCount,
				pageSize, startIndex);
		return page;
	}
	
	/****多个排序***/
	public PaginationSupport findByCriteriaToPage(
			DetachedCriteria detachedCriteria, int startIndex, int pageSize,
			List<String> orderProperties, List<String> orderDirecties) {
		logger.info("BaseDao findByCriteriaToPage ---startIndex:" + startIndex
				+ ",pageSzie:" + pageSize );
		detachedCriteria.setProjection(null);
		int totalCount = ((Long) hibernateTemplate.findByCriteria(
				detachedCriteria.setProjection(Projections.rowCount())).get(0))
				.intValue();
		detachedCriteria.setProjection(null);
		for(int i=0;i<orderProperties.size();i++){
			String orderProperty= orderProperties.get(i);
			String orderDirect= orderDirecties.get(i);
			if (orderDirect.equalsIgnoreCase("ASC"))
				detachedCriteria.addOrder(Order.asc(orderProperty));
			else
				detachedCriteria.addOrder(Order.desc(orderProperty));
		}
		
		List itemList = hibernateTemplate.findByCriteria(detachedCriteria,
				startIndex, pageSize);
		PaginationSupport page = new PaginationSupport(itemList, totalCount,
				pageSize, startIndex);
		return page;
	}
	
	
	
	
	
	/***  sqlTotal 查询总记录数
	 *    sqlList 查询记录
	 * ***/
	
	public PaginationSupport findByLocalSQLToPage(String sqlTotal, String sqlList, Class entityClass,
			 int startIndex, int pageSize
			) {
		
		
		//int totalCount = (Integer) find(sqlTotal).listIterator().next();
		
		
		BigInteger bigInteger = (BigInteger) ExecuteLocalQuery(sqlTotal).listIterator().next();
		int totalCount= bigInteger.intValue();
		
		sqlList = sqlList+ " limit " + pageSize + " offset " + startIndex;
		List itemList = ExecuteLocalQuery(sqlList,entityClass);
		PaginationSupport page = new PaginationSupport(itemList, totalCount,
				pageSize, startIndex);
		return page;
	}
	
	
	public List  findByLocalSQLToList( String sqlList, Class entityClass
			
			) {
		
		
		List itemList = ExecuteLocalQuery(sqlList,entityClass);
		return itemList;
	}
	/**
	 * *
	 * 
	 * @param hql
	 * @param offset
	 *            ， 开始记录位置
	 * @param length
	 *            ， 取出的记录数，pageSize
	 * @param values
	 *            ， 和sql对应的参数值
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public PaginationSupport getListHqlForPage(final String hql,
			final int startIndex, final int pageSize, Object... values) {

		int totalCount = getTotalBySql(hql, values);
		List<T> itemList = getListBySql(hql, startIndex, pageSize, values);
		PaginationSupport page = new PaginationSupport(itemList, totalCount,
				pageSize, startIndex);
		return page;

	}

	/** 语句里要有select count(*) from where ,HSQL***/
	public int getTotalBySql(String sql, Object... values) {

		// Query query=sessionFactory.getCurrentSession().createQuery(sql) ;
		Query query = getHibernateTemplate().getSessionFactory()
				.getCurrentSession().createQuery(sql);
		if (values != null) {
			for (int i = 0; i < values.length; i++) {
				query.setParameter(i, values[i]);
			}
		}

		Long count = (Long) query.uniqueResult();
		return count.intValue();
	}
	
	
	/** 语句里要有select count(*) from where,执行本地化操作  ***/
	@SuppressWarnings("unchecked")
	public int getTotalByLocalSql(String sql) {		
		Object count=hibernateTemplate.executeWithNativeSession(new HibernateCallback() {
			public Object  doInHibernate(Session session)
					throws HibernateException {
				Query query = session.createSQLQuery(sql);
				BigInteger count = (BigInteger) query.uniqueResult();
				return count;
			}
		});
		return ((BigInteger)(count)).intValue();
	}

	public List findDataListByCriteria(DetachedCriteria detachedCriteria,
			String orderProperty, String orderDirect) {
		logger.debug("BaseDao findDataListByCriteria:");
		detachedCriteria.setProjection(null);
		int totalCount = ((Long) hibernateTemplate.findByCriteria(
				detachedCriteria.setProjection(Projections.rowCount())).get(0))
				.intValue();
		System.out.println("totalCount=" + totalCount);
		detachedCriteria.setProjection(null);
		if (!StringUtils.isBlank(orderProperty)) {
			if (orderDirect.equalsIgnoreCase("ASC"))
				detachedCriteria.addOrder(Order.asc(orderProperty));
			else
				detachedCriteria.addOrder(Order.desc(orderProperty));
		}
		List itemList = hibernateTemplate.findByCriteria(detachedCriteria);

		return itemList;
	}

	public List findDataListByCriteria(DetachedCriteria detachedCriteria,
			String orderProperty, String orderDirect, final int startIndex,
			final int maxRecords) {
		logger.debug("BaseDao findDataListByCriteria:");
		detachedCriteria.setProjection(null);
		int totalCount = ((Long) hibernateTemplate.findByCriteria(
				detachedCriteria.setProjection(Projections.rowCount())).get(0))
				.intValue();
		System.out.println("totalCount=" + totalCount);
		detachedCriteria.setProjection(null);
		if (!StringUtils.isBlank(orderProperty)) {
			if (orderDirect.equalsIgnoreCase("ASC"))
				detachedCriteria.addOrder(Order.asc(orderProperty));
			else
				detachedCriteria.addOrder(Order.desc(orderProperty));
		}

		List itemList = hibernateTemplate.findByCriteria(detachedCriteria,
				startIndex, maxRecords);

		return itemList;
	}

	/**
	 * *
	 * 
	 * @param hql
	 * @param offset
	 *            ， 开始记录位置
	 * @param length
	 *            ， 取出的记录数，pageSize
	 * @param values
	 *            ， 和sql对应的参数值
	 * @return
	 */
	@SuppressWarnings("unchecked")
	/*
	 * public List<T> getListBySql(final String hql, final int offset, final int
	 * length,Object... values) {
	 * 
	 * List<T> list1 = (List) hibernateTemplate .execute(new HibernateCallback()
	 * { public Object doInHibernate(Session session) throws HibernateException
	 * { List list2 = PageUtil.getList(session, hql, offset, length,values);
	 * return list2; } }); return list1; }
	 */
	public List<T> getListBySql(final String hql, final int offset,
			final int length, Object... values) {

		Query q = getHibernateTemplate().getSessionFactory()
				.getCurrentSession().createQuery(hql);
		q.setFirstResult(offset);
		q.setMaxResults(length);
		if (values != null) {
			for (int i = 0; i < values.length; i++) {
				q.setParameter(i, values[i]);
			}
		}
		Logger log = LoggerFactory
				.getLogger("com.proiot.utils.spring.PageUtil");
		log.info(hql);
		List<T> list = q.list();
		log.info("取到的每页的size" + list.size());
		return list;
	}

	@SuppressWarnings("unchecked")
	public void updatePropertyQuery(String updateSQL, Object... values) {
		hibernateTemplate.executeWithNativeSession(new HibernateCallback() {
			public Object doInHibernate(Session session)
					throws HibernateException {
				Query query = session.createQuery(updateSQL);
				logger.debug("update property in basedao:");
				for (int i = 0; i < values.length; i++) {
					logger.debug("update property in basedao:" + values[i]);
					query.setParameter(i, values[i]);
				}
				// query.setParameter(0, values[0]);
				// query.setParameter(1, values[1]);
				int i = query.executeUpdate();
				return null;
			}
		});
	}
	
	/*@SuppressWarnings("unchecked")
	public List<T> ExecuteLocalQuery(String queryString, Class entityClass ){
		return hibernateTemplate.executeWithNativeSession(new HibernateCallback<List<T>>() {
			@Override
			@SuppressWarnings("unchecked")
			public List<T> doInHibernate(Session session) throws HibernateException {
				//Query queryObject = session.createSQLQuery(queryString);
				//return queryObject.list();
				return session.createSQLQuery(queryString).addEntity(entityClass).list();
				
			}
		});
	}*/
	
	
	@SuppressWarnings("unchecked")
	public List ExecuteLocalQuery(String queryString, Class... entityClasses ){
		return hibernateTemplate.executeWithNativeSession(new HibernateCallback<List<T>>() {
			@Override
			@SuppressWarnings("unchecked")
			public List<T> doInHibernate(Session session) throws HibernateException {
				SQLQuery query= session.createSQLQuery(queryString);
				
				for (int i = 0; i < entityClasses.length; i++) {
					logger.debug("ExecuteLocalQuery:" + entityClasses[i]);
					query.addEntity(entityClasses[i]);
				}
				
				return query.list();
				
			}
		});
	}
	
	
	@SuppressWarnings("unchecked")
	public List ExecuteLocalQueryTest(String queryString, Class... entityClasses ){
		return hibernateTemplate.executeWithNativeSession(new HibernateCallback<List<T>>() {
			@Override
			@SuppressWarnings("unchecked")
			public List<T> doInHibernate(Session session) throws HibernateException {
				SQLQuery query= session.createSQLQuery(queryString);
				
				query.addScalar("workstations", StandardBasicTypes.STRING);
				
				return query.list();
				
			}
		});
	}
	
	/***自定义映射字段****/
	@SuppressWarnings("unchecked")
	public List ExecuteLocalQueryWithMaping(String queryString,   List<String> fields, List<org.hibernate.type.Type> types ){
		return hibernateTemplate.executeWithNativeSession(new HibernateCallback<List<T>>() {
			@Override
			@SuppressWarnings("unchecked")
			public List<T> doInHibernate(Session session) throws HibernateException {
				SQLQuery query= session.createSQLQuery(queryString);
				int i=0;
				for(String fieldName: fields){
				   query.addScalar(fieldName, (org.hibernate.type.Type)(types.get(i)));
				   i++;
				}
				
				return query.list();
				
			}
		});
	}
	
	/***自定义字段，返回类型的页面*/
	
	
	public PaginationSupport getCustomeredPageByLocalSql(String sqlList, String sqlTotal,
			 int startIndex, int pageSize , List<String> fields, List<org.hibernate.type.Type> types, Class resultClass
			) {
		BigInteger bigInteger = (BigInteger) ExecuteLocalQuery(sqlTotal).listIterator().next();
		int totalCount= bigInteger.intValue();
		System.out.println("getCustomeredPageByLocalSql totalCount="+totalCount);
		System.out.println("getCustomeredPageByLocalSql sqlTotal="+sqlTotal);
		sqlList = sqlList+ " limit " + pageSize + " offset " + startIndex;
		
		List itemList = ExecuteLocalQueryWithMappingResult(sqlList,fields,types,resultClass);
		//int totalCount=itemList.size();
		PaginationSupport page = new PaginationSupport(itemList, totalCount,
				pageSize, startIndex);
		return page;
	}
	
	
	/***自定义映射字段类型和返回数据包类型****/
	@SuppressWarnings("unchecked")
	public List ExecuteLocalQueryWithMappingResult(String queryString,   List<String> fields, List<org.hibernate.type.Type> types, Class resultClass ){
		return hibernateTemplate.executeWithNativeSession(new HibernateCallback<List<T>>() {
			@Override
			@SuppressWarnings("unchecked")
			public List<T> doInHibernate(Session session) throws HibernateException {
				SQLQuery query= session.createSQLQuery(queryString);
				int i=0;
				
				for(String fieldName: fields){
					System.out.println("ExecuteLocalQueryWithMappingResult field="+fieldName +","+types.get(i));
				   query.addScalar(fieldName, (org.hibernate.type.Type)(types.get(i)));
				   i++;
				}
				query.setResultTransformer(Transformers.aliasToBean(resultClass));
				return query.list();
				
			}
		});
	}
	
	@SuppressWarnings("unchecked")
	public void executeLocalSQL(String sql) {
		hibernateTemplate.executeWithNativeSession(new HibernateCallback() {
			public Object doInHibernate(Session session)
					throws HibernateException {
				
				Query query = session.createSQLQuery(sql);
				query.executeUpdate();
				
				return null;
			}
		});
	}
	/*** 调用存储过程 ,带参数返回的的***/
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public List callStoragedFucntion(String sql,List<String> inputArgumentNames, List<Class> intArgClasses,List<Object> inputArguments,
			List<String> outputArgumentNames,
			List<Class> outputArgClasses) {
		Object ret= hibernateTemplate.executeWithNativeSession(new HibernateCallback() {
			public Object doInHibernate(Session session)
					throws HibernateException {
				ProcedureCall ps= session.createStoredProcedureCall(sql);
				if(inputArgumentNames!=null) {
					for(int i=0;i<inputArgumentNames.size();i++){
					  ps.registerParameter(inputArgumentNames.get(i),intArgClasses.get(i),ParameterMode.IN).bindValue(inputArguments.get(i));
					}
				}
				
				for(int i=0;i<outputArgumentNames.size();i++){
					  ps.registerParameter(outputArgumentNames.get(i),outputArgClasses.get(i),ParameterMode.OUT);
					}
				ArrayList<Object> outputs = new ArrayList<Object>();
				for(int i=0;i<outputArgumentNames.size();i++){
				     outputs.add(ps.getOutputs().getOutputParameterValue(outputArgumentNames.get(i)));
				}
				return outputs;
			}
		});
		return (List)ret;
	}
	/*
	 * String procdure = "{Call sp_deleteInstByRootID(?)}"; CallableStatement cs
	 * = this.getHibernateTemplate().getSessionFactory().getCurrentSession().
	 * connection().prepareCall(procdure);
	 * //this.getSession().connection().prepareCall(procdure).setString(0,
	 * orgdefid); cs.setString(1, procinstid); cs.execute();
	 */
	public int queryHqlInSingleValueInteger(String hql) {
		Integer count = (Integer)getHibernateTemplate().find(hql).listIterator().next();
		return count.intValue();
	} 
}
