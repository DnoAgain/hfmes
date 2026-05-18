package com.proiot.task;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;

import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;

public class TestJob implements Job {
    public void execute(JobExecutionContext context) throws JobExecutionException {
        System.out.println("-------Hello World! ------" + new Date());
        //do more...
        Connection connection = null;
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
    }


}