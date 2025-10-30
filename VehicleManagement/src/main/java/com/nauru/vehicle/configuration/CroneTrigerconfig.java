package com.nauru.vehicle.configuration;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import com.nauru.vehicle.service.ApplicationService;
import com.nauru.vehicle.service.UtilsService;

@Configuration
@EnableScheduling
public class CroneTrigerconfig {

	@Autowired
	private ApplicationService applicationService;

	@Autowired
	UtilsService utilsService;

// --methode for mid night 12 
	@Scheduled(cron = "0 1 1 * * *")
	public void resetCache() {

		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		LocalDate localDate = LocalDate.now();
		applicationService.updateExpirity(dtf.format(localDate));
		applicationService.updateRentalExpirityBydate(dtf.format(localDate));
		System.out.println(dtf.format(localDate) + "HAIIIIIIIIIIIIIII  Done");

	}

//-- methode for financial year starting day mid night
	@Scheduled(cron = "0 0 0 1 7 ?")
	// @Scheduled(cron="0 0 0 23 7 ?")
	public void resetCache3() {
		// System.out.println("haiiiiiiiiiiiiiiiiiiii");
		// DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		LocalDate localDate = LocalDate.now();
		utilsService.updateInvoiceNumber();
		System.out.println("InvoiceNumber Updated" + localDate.toString());
	}
	
}
