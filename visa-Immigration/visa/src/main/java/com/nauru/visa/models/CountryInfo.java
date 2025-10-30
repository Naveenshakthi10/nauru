package com.nauru.visa.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="countries")
public class CountryInfo {
	
	@Id
	@GeneratedValue
	@Column(name ="id", length=11)
	private Long id;
	
	@Column(name="country")
	private String country;
	
	@Column(name="country_code")
	private String country_code;
	
	@Column(name="is_visarequired")
	private int is_visarequired;
	
	@Column(name="is_arrival")
	private int is_arrival;

	public int getIs_arrival() {
		return is_arrival;
	}

	public void setIs_arrival(int is_arrival) {
		this.is_arrival = is_arrival;
	}

	public int getIs_visarequired() {
		return is_visarequired;
	}

	public void setIs_visarequired(int is_visarequired) {
		this.is_visarequired = is_visarequired;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getCountry_code() {
		return country_code;
	}

	public void setCountry_code(String country_code) {
		this.country_code = country_code;
	}

}
