package com.proiot.quartz;

import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.scheduling.quartz.QuartzJobBean;

public class CheckTaskJob extends QuartzJobBean {
	private int timeout;
	/**
	* Setter called after the ExampleJob is instantiated
	* with the value from the JobDetailFactoryBean (5)
	*/
	public void setTimeout(int timeout) {
	this.timeout = timeout;
	}
	@Override
	protected void executeInternal(JobExecutionContext arg0)
			throws JobExecutionException {
//		System.err.println("Hello!  CheckTaskJob  is executing.");

	}

}
