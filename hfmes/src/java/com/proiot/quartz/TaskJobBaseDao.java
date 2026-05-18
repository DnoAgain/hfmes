package com.proiot.quartz;

import org.hibernate.Query;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTemplate;
/**ccccddd  eee fff*/
/***cidy rao***/
/* eeeeee */
public class TaskJobBaseDao {
		@Autowired
		private HibernateTemplate hibernateTemplate;

		public HibernateTemplate getHibernateTemplate() {
			return hibernateTemplate;
		}

		public void setHibernateTemplate(HibernateTemplate hibernateTemplate) {
			this.hibernateTemplate = hibernateTemplate;
		}

		public String getByCode() {
			try{
				System.out.println("TaskJobBaseDao excute............");
			String querystr= "select * from worktastcreate()";
//			Query query=getHibernateTemplate().getSessionFactory().getCurrentSession()
//					.createQuery(querystr) ;
			if(getHibernateTemplate()==null)System.out.println("getHibernateTemplate()==null");
//			Session session=getHibernateTemplate().getSessionFactory().getCurrentSession();
//			System.out.println("current session="+session.isConnected());
			}catch(Exception e){
				e.printStackTrace();
			}
			return null;
		}		
	}
