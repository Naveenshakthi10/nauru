package com.nauru.visa.models;
 

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name="visa_cancel",uniqueConstraints = {
		@UniqueConstraint(columnNames = "id")
})

public class CancelInfo 
{
	@Id
	@GeneratedValue
	@Column(name="id")
	private Long id;
	
	/*@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="applicant_id")
	private ApplicantInfo applicant;
	*/
	/*@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="visa_id")
	private VisaInfo visainfo;*/
	
	/*@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="passport_id")
	private PassportInfo passport_info;
	*/
	@Column(name="cancel_requestdate")
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private Date cancel_requestdate;
	
	@Column(name="reason")
	private String reason;
	
	@Column(name="cancelled_date")
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private Date cancelled_date;

	@Column(name="status")
	private String status;
	
	@Column(name="visa_id")
	private Long visa_id;
	
	@Column(name="passport_id")
	private Long passport_id;
		
	@Column(name="director_approve")
	private  int director_approve;
	
	@Column(name="officer_name")
	private String officer_name;
	
	@Column(name="remarks")
	private String remarks;
	
	@Column(name="dir_reason")
	private String dir_reason;
	
	
	
	@Column(name="applicant_id")
	private Long applicant_id;
	
	@Column(name="remark_details")
	private String remark_details;

	public String getRemark_details() {
		return remark_details;
	}

	public void setRemark_details(String remark_details) {
		this.remark_details = remark_details;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Date getCancel_requestdate() {
		return cancel_requestdate;
	}

	public void setCancel_requestdate(Date cancel_requestdate) {
		this.cancel_requestdate = cancel_requestdate;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}
	public Date getCancelled_date() {
		return cancelled_date;
	}

	public void setCancelled_date(Date cancelled_date) {
		this.cancelled_date = cancelled_date;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}


	public Long getVisa_id() {
		return visa_id;
	}

	public void setVisa_id(Long visa_id) {
		this.visa_id = visa_id;
	}

	public Long getPassport_id() {
		return passport_id;
	}

	public void setPassport_id(Long passport_id) {
		this.passport_id = passport_id;
	}

	public Long getApplicant_id() {
		return applicant_id;
	}

	public void setApplicant_id(Long applicant_id) {
		this.applicant_id = applicant_id;
	}

	public int getDirector_approve() {
		return director_approve;
	}

	public void setDirector_approve(int director_approve) {
		this.director_approve = director_approve;
	}

	public String getOfficer_name() {
		return officer_name;
	}

	public void setOfficer_name(String officer_name) {
		this.officer_name = officer_name;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getDir_reason() {
		return dir_reason;
	}

	public void setDir_reason(String dir_reason) {
		this.dir_reason = dir_reason;
	}

	
	
}