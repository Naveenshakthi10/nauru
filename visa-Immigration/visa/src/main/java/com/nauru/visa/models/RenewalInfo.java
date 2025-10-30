package com.nauru.visa.models;



import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import org.springframework.format.annotation.DateTimeFormat;
@Entity
@Table(name="visa_renewals",uniqueConstraints = {
		@UniqueConstraint(columnNames = "id")
})
public class RenewalInfo {
	
	@Id
	@GeneratedValue
	@Column(name="id")
	private Long Id;
	
	@Column(name="applicant_id")
	private Long applicant_id;
	
	
	
	@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="visa_id")
	private VisaInfo visainfo;
	
	@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="payment_id")
	private PaymentInfo paymentinfo;
	
	/*@ManyToOne(cascade=CascadeType.ALL)*/
	@Column(name="passport_id")
	private Long passport_id;
	
	@Column(name="renewal_requestdate")
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private Date renewal_requestdate;
	
	@Column(name="renewal_duration")
	private String renewal_duration;
	
	@Column(name="renewed_date")
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private Date renewed_date;
	
	@Column(name="status")
	private String status;
	
	@Column(name="remarks")
	private String remarks;
	
	@Column(name="dir_approval")
	private int dir_approval;
	
	@Column(name="fin_director_approval")
	private int fin_director_approval;
	
	@Column(name="officer_name")
	private String officer_name;
	
	@Column(name="remark_details")
	private String remark_details;
	
	@Column(name="create_date")
	private Date create_date;
	
	@Column(name="sponsor_name")
	private String sponsor_name;
	
	@Column(name="sponsor_other")
	private String sponsor_other;
	
	
	public Long getId() {
		return Id;
	}
	public void setId(Long id) {
		Id = id;
	}
	
	public Date getCreate_date() {
		return create_date;
	}
	public void setCreate_date(Date create_date) {
		this.create_date = create_date;
	}
	/*public Long getApplicant_id() {
		return applicant_id;
	}
	public void setApplicant_id(Long applicant_id) {
		this.applicant_id = applicant_id;
	}*/
	public Date getRenewal_requestdate() {
		return renewal_requestdate;
	}
	public void setRenewal_requestdate(Date renewal_requestdate) {
		this.renewal_requestdate = renewal_requestdate;
	}
	public String getRenewal_duration() {
		return renewal_duration;
	}
	public void setRenewal_duration(String renewal_duration) {
		this.renewal_duration = renewal_duration;
	}
	public Date getRenewed_date() {
		return renewed_date;
	}
	public void setRenewed_date(Date renewed_date) {
		this.renewed_date = renewed_date;
	}
	
	public VisaInfo getVisainfo() {
		return visainfo;
	}
	public void setVisainfo(VisaInfo visainfo) {
		this.visainfo = visainfo;
	}
	public PaymentInfo getPaymentinfo() {
		return paymentinfo;
	}
	public void setPaymentinfo(PaymentInfo paymentinfo) {
		this.paymentinfo = paymentinfo;
	}
	/*public PassportInfo getPassport_info() {
		return passport_info;
	}
	public void setPassport_info(PassportInfo passport_info) {
		this.passport_info = passport_info;
	}*/
	public String getStatus() {
		return status;
	}
	public Long getPassport_id() {
		return passport_id;
	}
	public void setPassport_id(Long passport_id) {
		this.passport_id = passport_id;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Long getApplicant_id() {
		return applicant_id;
	}
	public void setApplicant_id(Long applicant_id) {
		this.applicant_id = applicant_id;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public int getDir_approval() {
		return dir_approval;
	}
	public void setDir_approval(int dir_approval) {
		this.dir_approval = dir_approval;
	}
	public int getFin_director_approval() {
		return fin_director_approval;
	}
	public void setFin_director_approval(int fin_director_approval) {
		this.fin_director_approval = fin_director_approval;
	}
	public String getOfficer_name() {
		return officer_name;
	}
	public void setOfficer_name(String officer_name) {
		this.officer_name = officer_name;
	}
	public String getRemark_details() {
		return remark_details;
	}
	public void setRemark_details(String remark_details) {
		this.remark_details = remark_details;
	}
	public String getSponsor_name() {
		return sponsor_name;
	}
	public void setSponsor_name(String sponsor_name) {
		this.sponsor_name = sponsor_name;
	}
	public String getSponsor_other() {
		return sponsor_other;
	}
	public void setSponsor_other(String sponsor_other) {
		this.sponsor_other = sponsor_other;
	}
	
	
	
	
	

}
