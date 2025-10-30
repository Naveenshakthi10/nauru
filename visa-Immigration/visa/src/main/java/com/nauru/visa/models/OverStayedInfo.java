
package com.nauru.visa.models;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

@Entity
@Table(name="overstayed_info" , uniqueConstraints = {
		@UniqueConstraint(columnNames = "id")
		})
public class OverStayedInfo {
	
	@Id
	@GeneratedValue
	@Column(name="id")
	private Long id;
	
	@Column(name="passport_id")
	private Long passport_id;
	
	@Column(name="visa_id")
	private Long visa_id;
	
	@Column(name="status")
	private int status;
	
	@Column(name="remarks")
	private String remarks;
	
	@Column(name="removal_date" )
	private Date removal_date;
		
	@Column(name="removal_reason")
	private String removal_reason;
		
	@Column(name="removal_filename")
	private String removal_filename;
	
	@Column(name="create_date")
	private Date createDate;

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

	public Long getVisa_id() {
		return visa_id;
	}

	public void setVisa_id(Long visa_id) {
		this.visa_id = visa_id;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Date getRemoval_date() {
		return removal_date;
	}

	public void setRemoval_date(Date removal_date) {
		this.removal_date = removal_date;
	}

	public String getRemoval_reason() {
		return removal_reason;
	}

	public void setRemoval_reason(String removal_reason) {
		this.removal_reason = removal_reason;
	}

	public String getRemoval_filename() {
		return removal_filename;
	}

	public void setRemoval_filename(String removal_filename) {
		this.removal_filename = removal_filename;
	}

	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	/*public String getCreateDate() {
		return createDate;
	}

	public void setCreateDate(String createDate) {
		this.createDate = createDate;
	}*/
	
	

}
