package com.nauru.visa.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

@Entity
@Table(name="sponsor_info" , uniqueConstraints = {
		@UniqueConstraint(columnNames = "id")
		})
public class Sponsorinfo {
	
	
	@Id
	@GeneratedValue
	@Column(name="id")
	private Long Id;
	
	@Column(name="sponsor_name")
	private String sponsor_name;

	public Long getId() {
		return Id;
	}

	public void setId(Long id) {
		Id = id;
	}

	public String getSponsor_name() {
		return sponsor_name;
	}

	public void setSponsor_name(String sponsor_name) {
		this.sponsor_name = sponsor_name;
	}
	
	

}
