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
@Table(name="applicant_info" , uniqueConstraints = {
		@UniqueConstraint(columnNames = "id")
		})
public class ApplicantInfo {
	
	@Id
	@GeneratedValue
	@Column(name="id")
	private Long Id;
	
	@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="passport_id")
	private PassportInfo passport_info;
	
	@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="visa_id")
	private VisaInfo visainfo;
	
	
	@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="payment_id")
	private PaymentInfo paymentinfo;
	
	/*@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="renewal_id")
	private RenewalInfo renewal;*/
	
	@Column(name="phone")
	private String phone;
	
	@Column(name="email")
	//@NotEmpty
	//@Email    /*(message="Email cannot be empty")*/
	private String email;
	
	@Column(name="is_eligible")
	private boolean is_eligible;
	
	@Column(name="arrival_date")
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	//@DateTimeFormat(pattern="yyyy-MM-dd")
	private Date arrival_date;
	
	@Column(name="departure_date")
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private Date departure_date;


	@Column(name="sponsor_name")
	private String sponsor_name;
	
	@Column(name="remarks")
	private String remarks;
	
	@Column(name="officer_name")
	private String officer_name;
	
	@Column(name="status")
	private String status;
	
	@Column(name="remark_details")
	private String remark_details;
	
	@Column(name="create_date")
	private Date create_date;
	
	@Column(name="sponsor_other")
	private String sponsor_other;
	
	@Column(name="is_inactive")
	private int is_inactive;
	
	
/*	
	@OneToMany(targetEntity = DocumentsInfo.class, cascade=CascadeType.ALL)
    @JoinColumn(name = "applicant_id")
    private List<DocumentsInfo> documents;

	public List<DocumentsInfo> getDocuments() {
		return documents;
	}

	public void setDocuments(List<DocumentsInfo> documents) {
		this.documents = documents;
	}*/
/*
	public Date getSubmitted_date() {
		return submitted_date;
	}

	public void setSubmitted_date(Date submitted_date) {
		this.submitted_date = submitted_date;
	}*/



	public String getStatus() {
		return status;
	}


	public String getSponsor_other() {
		return sponsor_other;
	}


	public void setSponsor_other(String sponsor_other) {
		this.sponsor_other = sponsor_other;
	}


	public Date getCreate_date() {
		return create_date;
	}


	public void setCreate_date(Date create_date) {
		this.create_date = create_date;
	}


	public void setStatus(String status) {
		this.status = status;
	}

	public Long getId() {
		return Id;
	}

	public void setId(Long id) {
		Id = id;
	}
	public boolean isIs_eligible() {
		return is_eligible;
	}

	public void setIs_eligible(boolean is_eligible) {
		this.is_eligible = is_eligible;
	}

	public Date getArrival_date() {
		return arrival_date;
	}

	public void setArrival_date(Date arrival_date) {
		this.arrival_date = arrival_date;
	}

	public Date getDeparture_date() {
		return departure_date;
	}

	public void setDeparture_date(Date departure_date) {
		this.departure_date = departure_date;
	}

	public String getSponsor_name() {
		return sponsor_name;
	}

	public void setSponsor_name(String sponsor_name) {
		this.sponsor_name = sponsor_name;
	}

	public String getRemarks() {
		return remarks;
	}

	
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public PassportInfo getPassport_info() {
		return passport_info;
	}

	public void setPassport_info(PassportInfo passport_info) {
		this.passport_info = passport_info;
	}

	public VisaInfo getVisainfo() {
		return visainfo;
	}

	public void setVisainfo(VisaInfo visainfo) {
		this.visainfo = visainfo;
	}



	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public PaymentInfo getPaymentinfo() {
		return paymentinfo;
	}

	public void setPaymentinfo(PaymentInfo paymentinfo) {
		this.paymentinfo = paymentinfo;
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



	public int getIs_inactive() {
		return is_inactive;
	}


	public void setIs_inactive(int is_inactive) {
		this.is_inactive = is_inactive;
	}


	public void setRemark_details(String remark_details) {
		this.remark_details = remark_details;
	}

	/*public Timestamp getCreate_date() {
		return create_date;
	}

	public void setCreate_date(Timestamp create_date) {
		this.create_date = create_date;
	}
	*/

	
	






	
	  
	  
	  

	
	
/*
	public RenewalInfo getRenewal() {
		return renewal;
	}

	public void setRenewal(RenewalInfo renewal) {
		this.renewal = renewal;
	}
*/


	
}
