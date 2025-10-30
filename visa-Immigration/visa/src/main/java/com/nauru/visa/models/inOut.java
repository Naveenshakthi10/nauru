package com.nauru.visa.models;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

@Entity
@Table(name="inout_info" , uniqueConstraints = {
		@UniqueConstraint(columnNames = "id")
		})
public class inOut {
	
	
	@Id
	@GeneratedValue
	@Column(name="id")
	private Long id;
	
	@Column(name="passport_id")
	private Long passport_id;
	
	@Column(name="visa_id")
	private Long visa_id;
	
	@Column(name="in_passen")
	private int in_passen;
	
	@Column(name="out_passen")
	private int out_passen;
	
	@Column(name="in_date")
	private Date in_date;
	
	@Column(name="out_date")
	private Date out_date;
	
	@Column(name="status")
	private int status;
	
	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getPassport_id() {
		return passport_id;
	}

	public void setPassport_id(Long passport_id) {
		this.passport_id = passport_id;
	}



	public int getIn_passen() {
		return in_passen;
	}

	public void setIn_passen(int in_passen) {
		this.in_passen = in_passen;
	}

	public int getOut_passen() {
		return out_passen;
	}

	public void setOut_passen(int out_passen) {
		this.out_passen = out_passen;
	}

	public Date getIn_date() {
		return in_date;
	}

	public void setIn_date(Date in_date) {
		this.in_date = in_date;
	}

	public Date getOut_date() {
		return out_date;
	}

	public void setOut_date(Date out_date) {
		this.out_date = out_date;
	}

	public Long getVisa_id() {
		return visa_id;
	}

	public void setVisa_id(Long visa_id) {
		this.visa_id = visa_id;
	}
	
	
	
	

}
