package com.nauru.vehicle.Form;

import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

public class RegistrationMetaform {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id")
	private int Id;
	
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "post_id")
	private int RegistrationId;
	@Column(name = "registerDate")
	private Date registerdate;
	@Column(name = "validupto") 
	private Date validupto;
	@Column(name = "registerType")
	private int registerType;
	@Column(name = "ownerId")
	private ownerForm ownerId;
	@Column(name = "createDate")
	private Date createDate;
	@Column(name ="writeDate")
	private Date writeDate;
	@Column(name = "createdBy")
	private int createdBy;
	@Column(name = "updatedBy")
	private int updatedBy;
	
	
	

}
