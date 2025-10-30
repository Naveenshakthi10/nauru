package com.nauru.visa.scheduling;

import java.text.DateFormat;
import java.text.SimpleDateFormat;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;

import com.nauru.visa.service.VisaApplicationService;

public class CronServiceImpl implements Service{

	@Autowired
	public VisaApplicationService visaapplicationservice;
	
	protected static Logger logger = Logger.getLogger("service");
	private static final DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss sss");

	public void performService() {
		//visaapplicationservice.setApplicantExpired();
		visaapplicationservice.SetExpiredVisa();
		visaapplicationservice.checkOverStayed();
		String threadName = Thread.currentThread().getName();
		logger.debug("   " + threadName + " cron service performing important stuff..");
	}
}
