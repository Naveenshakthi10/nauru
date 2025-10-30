package com.nauru.vehicle.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class RentalInfoEdit {
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private int id;
	
	@Column(name="name_bussiness_transfer")
	private String name_bussiness_transfer;
	
	@Column(name="current_owner_transfer")
	private String current_owner_transfer;
	
	@Column(name="license_no_transfer")
	private String license_no_transfer;

	@Column(name="cessation_date_transfer")
	private  String cessation_date_transfer;
	
	@Column(name="reason_cessation_transfer")
	private String reason_cessation_transfer;
	
	@Column(name="permit_period_transfer")
	private String permit_period_transfer;
	
	

	
	@Column(name="type_changes_permit")
	private  String type_changes_permit;
	
	@Column(name="reason_permit")
	private String reason_permit;
	
	@Column(name="details_permit")
	private String details_permit;
	



}
