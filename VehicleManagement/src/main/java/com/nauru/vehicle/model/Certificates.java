package com.nauru.vehicle.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;

@Entity
@Table(name="certificates")
public class Certificates {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "Id")
	private int Id;
	
	@Lob
	@Column(name = "register_certificate")
	private String registerCertificate;
	
	@Lob
	@Column(name = "insurance_certificate")
	private String insuranceCertificate;

	public int getId() {
		return Id;
	}

	public void setId(int id) {
		Id = id;
	}

	public String getRegisterCertificate() {
		return registerCertificate;
	}

	public void setRegisterCertificate(String registerCertificate) {
		this.registerCertificate = registerCertificate;
	}

	public String getInsuranceCertificate() {
		return insuranceCertificate;
	}

	public void setInsuranceCertificate(String insuranceCertificate) {
		this.insuranceCertificate = insuranceCertificate;
	}
}
