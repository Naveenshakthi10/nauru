package com.nauru.vehicle.model;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="fee_type")
public class FeeTypes {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "Id")
	private Long Id;
	
	@Column(name = "other_feeType")
	private String OtherFeeType;
	
	@Column(name = "other_fee")
	private double OtherFee;
	
	@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name = "payment_id")
	private PaymentInfo payment;

	public Long getId() {
		return Id;
	}

	public void setId(Long id) {
		Id = id;
	}

	public String getOtherFeeType() {
		return OtherFeeType;
	}

	public void setOtherFeeType(String otherFeeType) {
		OtherFeeType = otherFeeType;
	}

	public double getOtherFee() {
		return OtherFee;
	}

	public void setOtherFee(double otherFee) {
		OtherFee = otherFee;
	}

	public PaymentInfo getPayment() {
		return payment;
	}

	public void setPayment(PaymentInfo payment) {
		this.payment = payment;
	}
	
	
	

}
