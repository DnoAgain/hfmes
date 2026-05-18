package com.proiot.utils.spring;



import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.DetachedCriteria;
import org.springframework.orm.hibernate5.HibernateTemplate;
/**
 *本工具类主要用来实现分页
 */
public class PageUtil {
/**
     * @param            session :一个会话
     * @param            hql:是需要执行的hql语句，
     * @param            offset 设置开始位置
     * @param            length:读取记录条数
     * return             返回结果集List<?>表示一个泛型的List
     */
    public static List<?> getList( Session session , String hql ,  int offset, int length,Object... values){
       Query q = session.createQuery(hql);
       q.setFirstResult(offset);
       q.setMaxResults(length);
       if (values != null) {
			for (int i = 0; i < values.length; i++) {
				q.setParameter(i, values[i]);
			}
		}
       Logger log = LoggerFactory.getLogger("com.proiot.utils.spring.PageUtil");
	   log.info(hql);
       List<?> list = q.list();
       log.info("取到的每页的size"+list.size());
       return list;
    }
    
    
}
