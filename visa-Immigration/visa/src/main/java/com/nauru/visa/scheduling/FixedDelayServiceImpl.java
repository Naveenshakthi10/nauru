package com.nauru.visa.scheduling;

import java.text.DateFormat;
import java.text.SimpleDateFormat;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;

import com.nauru.visa.service.VisaApplicationService;

public class FixedDelayServiceImpl implements Service {
	
	@Autowired
	public VisaApplicationService visaapplicationservice;

	protected static Logger logger = Logger.getLogger("service");
	private static final DateFormat df = new SimpleDateFormat("dd-mm-yyyy HH:mm:ss sss");

	public void performService() {
		String threadName = Thread.currentThread().getName();
		System.out.println("   " + threadName + " fixed delay service performing important stuff..");
		logger.debug("   " + threadName + " fixed delay service performing important stuff..");
		visaapplicationservice.SetExpiredVisa();
	}
}
