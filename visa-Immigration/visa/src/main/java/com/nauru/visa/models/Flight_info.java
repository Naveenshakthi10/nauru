package com.nauru.visa.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

@Entity
@Table(name="flight_info" , uniqueConstraints = {
		@UniqueConstraint(columnNames = "id")
		})
public class Flight_info {
	
	
	@Id
	@GeneratedValue
	@Column(name="id")
	private Long Id;
	
	
	@Column(name="flight_no")
	private String flight_no;
	
	@Column(name="flight_name")
	private String flight_name;
	
	@Column(name="type")
	private Long type;

	public Long getId() {
		return Id;
	}

	public void setId(Long id) {
		Id = id;
	}

	public String getFlight_no() {
		return flight_no;
	}

	public void setFlight_no(String flight_no) {
		this.flight_no = flight_no;
	}

	public String getFlight_name() {
		return flight_name;
	}

	public void setFlight_name(String flight_name) {
		this.flight_name = flight_name;
	}

	public Long getType() {
		return type;
	}

	public void setType(Long type) {
		this.type = type;
	}

	
	

}
