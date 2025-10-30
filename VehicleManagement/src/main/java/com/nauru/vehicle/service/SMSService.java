package com.nauru.vehicle.service;

public interface SMSService {

	void sendVehicleDetailSms(int appid) throws Exception;

	String sendExpiredVehicleDetailSms(int appid) throws Exception;


}
