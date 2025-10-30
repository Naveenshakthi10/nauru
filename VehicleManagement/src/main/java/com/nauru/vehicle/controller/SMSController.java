package com.nauru.vehicle.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nauru.vehicle.service.SMSService;

@RestController
@RequestMapping("/send")
public class SMSController {

	@Autowired
	private SMSService smsService;

	@RequestMapping(value = "/msg", method = RequestMethod.GET)
	public void sendVehicleDetailSms(@RequestParam int appid) throws Exception {
		smsService.sendVehicleDetailSms(appid);
	}

	@RequestMapping(value = "/expired-sms", method = RequestMethod.GET)
	public ResponseEntity<String> sendExpiredVehicleDetailSms(@RequestParam int appid) throws Exception {
		String smsResponse = smsService.sendExpiredVehicleDetailSms(appid);
		if ("Notification sent successfully".equals(smsResponse)) {
			return new ResponseEntity<>("Notification sent successfully", HttpStatus.OK);
		} else {
			return new ResponseEntity<>("Notification Unsuccessfull", HttpStatus.OK);
		}
	}

}
