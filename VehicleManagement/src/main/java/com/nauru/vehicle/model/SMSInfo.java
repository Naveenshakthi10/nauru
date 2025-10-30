package com.nauru.vehicle.model;

public class SMSInfo {
	
	private int id;
	
	private int fromNumber;
	
	private int toNumber;
	
	private String smsTitle;
	
	private String smsContent;

	public SMSInfo(int id, int fromNumber, int toNumber, String smsTitle, String smsContent) {
		super();
		this.id = id;
		this.fromNumber = fromNumber;
		this.toNumber = toNumber;
		this.smsTitle = smsTitle;
		this.smsContent = smsContent;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getFromNumber() {
		return fromNumber;
	}

	public void setFromNumber(int fromNumber) {
		this.fromNumber = fromNumber;
	}

	public int getToNumber() {
		return toNumber;
	}

	public void setToNumber(int toNumber) {
		this.toNumber = toNumber;
	}

	public String getSmsTitle() {
		return smsTitle;
	}

	public void setSmsTitle(String smsTitle) {
		this.smsTitle = smsTitle;
	}

	public String getSmsContent() {
		return smsContent;
	}

	public void setSmsContent(String smsContent) {
		this.smsContent = smsContent;
	}
	
	

}
