package com.proiot.quartz;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.scheduling.quartz.QuartzJobBean;

public class TaskJob extends  QuartzJobBean {
	@Autowired
	private HibernateTemplate hibernateTemplate;

	public HibernateTemplate getHibernateTemplate() {
		return hibernateTemplate;
	}

	public void setHibernateTemplate(HibernateTemplate hibernateTemplate) {
		this.hibernateTemplate = hibernateTemplate;
	}

	@Override
	protected void executeInternal(JobExecutionContext arg0)
			throws JobExecutionException {
//		 System.out.println("--com.proiot.quartz -TaskJob ----Hello World! ------" + new Date());
	        //do more...
	       /* Connection connection = null;
	        PreparedStatement ps=null;
	        ResultSet rs = null;
	        try {
				Class.forName("org.postgresql.Driver");
				connection = DriverManager.getConnection(
						"jdbc:postgresql://127.0.0.1:5432/emsprodb", "postgres",
						"123");
				ps = connection.prepareStatement("select * from worktastcreate()");
				rs = ps.executeQuery();
			} catch (Exception e) {
				e.printStackTrace();
			}
*/
		 doCall();
	}
	
	public String doCall() {
		try{
			String now=(new Date()).toString();
			System.out.println("do call  excute............now is:"+now);
			String querystr= "select * from auto_generatetask()";
		    Session session=getHibernateTemplate().getSessionFactory().openSession();
      	    session.createSQLQuery(querystr).list();
      	    session.close();
      	
		}catch(Exception e){
			e.printStackTrace();
		}
		
		
		return null;
	}		
    

}