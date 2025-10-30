package com.nauru.vehicle.service;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.jsmpp.InvalidResponseException;
import org.jsmpp.PDUException;
import org.jsmpp.bean.Alphabet;
import org.jsmpp.bean.BindType;
import org.jsmpp.bean.ESMClass;
import org.jsmpp.bean.GeneralDataCoding;
import org.jsmpp.bean.MessageClass;
import org.jsmpp.bean.NumberingPlanIndicator;
import org.jsmpp.bean.RegisteredDelivery;
import org.jsmpp.bean.SMSCDeliveryReceipt;
import org.jsmpp.bean.TypeOfNumber;
import org.jsmpp.extra.NegativeResponseException;
import org.jsmpp.extra.ResponseTimeoutException;
import org.jsmpp.extra.SessionState;
import org.jsmpp.session.SMPPSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.nauru.vehicle.model.AppMeta;

@Service("smsService")
public class SMSServiceImpl implements SMSService {

	private final Logger logger = LoggerFactory.getLogger(this.getClass());

	@Value("${jsm.host}")
	private String HOST;
	@Value("${jsm.port}")
	private int PORT;
	@Value("${jsm.system.id}")
	private String SYSTEMID;
	@Value("${jsm.password}")
	private String PASSWORD;
	@Value("${jsm.system.type}")
	private String SYSTEMTYPE;
	@Value("${jsm.source.address}")
	private String SOURCEADDRESS;
	@Value("${jsm.country.code}")
	private String COUNTRYCODE;
	@Value("${jsm.service.type}")
	private String SERVICETYPE;

	private SMPPSession session;

	@Autowired
	private ApplicationService appservice;

	String vehicleMake = null;
	String vehicleModel = null;
	String phoneNumber = null;
	String ownerName = null;
	String plateNumber = null;
	String validStartDate = null;
	String validEndDate = null;
	Date startDate = null;
	Date endDate = null;
	String destinationAddress = null;
	String vin_Frame_Engine_No = null;

	String smsResponse = null;

	String message = null;

	@Override
	public void sendVehicleDetailSms(int appid) throws Exception {
		logger.debug("Send Vehicle Detail Smsservice");

		AppMeta appStatus = appservice.findOne(appid);
		if (appStatus.getStatus() == 5) {

			if (!(appStatus.getOwnerId().getPhoneNumber()).equals(null)) {
				destinationAddress = COUNTRYCODE + appStatus.getOwnerId().getPhoneNumber();
			}

			ownerName = appStatus.getOwnerId().getName();

			if (!(appStatus.getAppmaster().getVehicleId().getVinNumber()).equals("")) {
				vin_Frame_Engine_No = appStatus.getAppmaster().getVehicleId().getVinNumber();
			} else if (!(appStatus.getAppmaster().getVehicleId().getEngineNumber()).equals("")) {
				vin_Frame_Engine_No = appStatus.getAppmaster().getVehicleId().getEngineNumber();
			} else {
				vin_Frame_Engine_No = appStatus.getAppmaster().getVehicleId().getFrameNumber();
			}
			plateNumber = appStatus.getAppmaster().getVehicleId().getPlateNumber();

			startDate = appStatus.getStartDate();
			SimpleDateFormat startDateFormat = new SimpleDateFormat("dd-MMM-yyyy");
			validStartDate = startDateFormat.format(startDate).toUpperCase();

			endDate = appStatus.getEnddate();
			SimpleDateFormat endDateFormat = new SimpleDateFormat("dd-MMM-yyyy");
			validEndDate = endDateFormat.format(endDate).toUpperCase();

			message = "Your vehicle (Rego: " + plateNumber + ") is registered to " + ownerName + "."
					+ " VIN/Frame/Engine No: " + vin_Frame_Engine_No + "." + " Registered on: " + validStartDate + "."
					+ " Rego expires on: " + validEndDate + "." + " Keep this info safe.";

//			logger.info("The message is :" + message);
			sendSMS(message);

		} else {
			logger.info("Status is not invalid");
		}

	}

	@Override
	public String sendExpiredVehicleDetailSms(int appid) throws Exception {
		logger.debug("Send Expired Vehicle Detail Sms");
		AppMeta appStatus = appservice.findOne(appid);
		if (appStatus.getStatus() == 6) {
			if (!(appStatus.getOwnerId().getPhoneNumber()).equals(null)) {
				destinationAddress = COUNTRYCODE + appStatus.getOwnerId().getPhoneNumber();
			}
			vehicleMake = appStatus.getAppmaster().getVehicleId().getVehicleMake();
			vehicleModel = appStatus.getAppmaster().getVehicleId().getVehicleModel();
			ownerName = appStatus.getOwnerId().getName();

			if (!(appStatus.getAppmaster().getVehicleId().getVinNumber()).equals("")) {
				vin_Frame_Engine_No = appStatus.getAppmaster().getVehicleId().getVinNumber();
			} else if (!(appStatus.getAppmaster().getVehicleId().getEngineNumber()).equals("")) {
				vin_Frame_Engine_No = appStatus.getAppmaster().getVehicleId().getEngineNumber();
			} else {
				vin_Frame_Engine_No = appStatus.getAppmaster().getVehicleId().getFrameNumber();
			}
			plateNumber = appStatus.getAppmaster().getVehicleId().getPlateNumber();

			startDate = appStatus.getStartDate();
			SimpleDateFormat startDateFormat = new SimpleDateFormat("dd-MMM-yyyy");
			validStartDate = startDateFormat.format(startDate).toUpperCase();

			endDate = appStatus.getEnddate();
			SimpleDateFormat endDateFormat = new SimpleDateFormat("dd-MMM-yyyy");
			validEndDate = endDateFormat.format(endDate).toUpperCase();

			if (vehicleModel == null) {
				message = "Alert: Your " + vehicleMake + " (Rego: " + plateNumber + ")" + "," + " Owner: " + ownerName
						+ "," + " VIN/Frame/Engine: " + vin_Frame_Engine_No + "," + " registered on " + validStartDate
						+ "," + " has expired on " + validEndDate + ".";
			} else {
				message = "Alert: Your " + vehicleMake + " " + vehicleModel + " (Rego: " + plateNumber + ")" + ","
						+ " Owner: " + ownerName + "," + " VIN/Frame/Engine: " + vin_Frame_Engine_No + ","
						+ " registered on " + validStartDate + "," + " has expired on " + validEndDate + ".";
			}
//			logger.info("sendExpiredVehicleDetailSms" + message);
			sendSMS(message);
		} else {
			logger.info("Status is not staisfied");
		}
		return smsResponse;
	}

	private String sendSMS(String message) throws Exception {
		logger.debug("Send SMS");
		try {
			if (session == null || !session.getSessionState().equals(SessionState.BOUND_TRX)) {
				session = new SMPPSession();
				session.connectAndBind(HOST, PORT, BindType.BIND_TRX, SYSTEMID, PASSWORD, SYSTEMTYPE,
						TypeOfNumber.ALPHANUMERIC, NumberingPlanIndicator.ISDN, null);
			}
			System.out.println("Session Connected and session id is" + session.getSessionId());

			String messageId = session.submitShortMessage(SERVICETYPE, TypeOfNumber.ALPHANUMERIC,
					NumberingPlanIndicator.UNKNOWN, SOURCEADDRESS, TypeOfNumber.INTERNATIONAL,
					NumberingPlanIndicator.UNKNOWN, destinationAddress, new ESMClass(), (byte) 0, (byte) 1, null, null,
					new RegisteredDelivery(SMSCDeliveryReceipt.DEFAULT), (byte) 0,
					new GeneralDataCoding(Alphabet.ALPHA_DEFAULT, MessageClass.CLASS1, false), (byte) 0,
					message.getBytes());

			System.out.println("Message submitted, message_id is " + messageId);
			if (messageId != null) {
				smsResponse = "Notification sent successfully";
			} else {
				smsResponse = "Notification unsuccessfull";
			}

		} catch (PDUException | ResponseTimeoutException | InvalidResponseException | NegativeResponseException
				| IOException e) {
			System.out.println("An error occurred " + e.getLocalizedMessage());
			throw new Exception(e.getMessage());
			
		}
		return smsResponse;
	}

}
