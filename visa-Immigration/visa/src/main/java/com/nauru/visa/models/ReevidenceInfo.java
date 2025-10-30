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
@Table(name="reevidence_info",uniqueConstraints = {
		@UniqueConstraint(columnNames = "id")
})
public class ReevidenceInfo {

	
		
		@Id
		@GeneratedValue
		@Column(name="id")
		private Long Id;
		
		@Column(name="applicant_id")
		private Long applicant_id;
		
		
		@ManyToOne(cascade=CascadeType.ALL)
		@JoinColumn(name="payment_id")
		private PaymentInfo paymentinfo;
		
		@ManyToOne(cascade=CascadeType.ALL)
		@JoinColumn(name="visa_id")
		private VisaInfo visainfo;
		

	
		@ManyToOne(cascade=CascadeType.ALL)
		@JoinColumn(name="passport_id")
		private PassportInfo passport_info ;
		
		
		
		public Date getReevidence_requestdate() {
			return reevidence_requestdate;
		}
		public void setReevidence_requestdate(Date reevidence_requestdate) {
			this.reevidence_requestdate = reevidence_requestdate;
		}
		public Date getReevidenced_date() {
			return reevidenced_date;
		}
		public void setReevidenced_date(Date reevidenced_date) {
			this.reevidenced_date = reevidenced_date;
		}
		@Column(name="reevidence_requestdate")
		@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
		private Date reevidence_requestdate;
		
		
		
		@Column(name="reevidenced_date")
		@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
		private Date reevidenced_date;
		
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
		
		@Column(name="re_visaid")
		private Long re_visaid;
		
		@Column(name="re_passid")
		private Long re_passid;
		
		@Column(name="reevidence_letter")
		private String reevidence_letter;
		
		@Column(name="create_date")
		private Date create_date;
		
		
		
		
		public String getReevidence_letter() {
			return reevidence_letter;
		}
		public void setReevidence_letter(String reevidence_letter) {
			this.reevidence_letter = reevidence_letter;
		}
		public Date getCreate_date() {
			return create_date;
		}
		public void setCreate_date(Date create_date) {
			this.create_date = create_date;
		}
		public Long getId() {
			return Id;
		}
		public void setId(Long id) {
			Id = id;
		}
		/*public Long getApplicant_id() {
			return applicant_id;
		}
		public void setApplicant_id(Long applicant_id) {
			this.applicant_id = applicant_id;
		}*/
		public Date getRenewal_requestdate() {
			return reevidence_requestdate;
		}
		public void setRenewal_requestdate(Date renewal_requestdate) {
			this.reevidence_requestdate = renewal_requestdate;
		}
		
		public Date getRenewed_date() {
			return reevidenced_date;
		}
		public void setRenewed_date(Date renewed_date) {
			this.reevidenced_date = renewed_date;
		}
		
		public PaymentInfo getPaymentinfo() {
			return paymentinfo;
		}
		public void setPaymentinfo(PaymentInfo paymentinfo) {
			this.paymentinfo = paymentinfo;
		}
		public PassportInfo getPassport_info() {
			return passport_info;
		}
		public void setPassport_info(PassportInfo passport_info) {
			this.passport_info = passport_info;
		}
		public String getStatus() {
			return status;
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
		public VisaInfo getVisainfo() {
			return visainfo;
		}
		public void setVisainfo(VisaInfo visainfo) {
			this.visainfo = visainfo;
		}
		public Long getRe_visaid() {
			return re_visaid;
		}
		public void setRe_visaid(Long re_visaid) {
			this.re_visaid = re_visaid;
		}
		public Long getRe_passid() {
			return re_passid;
		}
		public void setRe_passid(Long re_passid) {
			this.re_passid = re_passid;
		}
		
		
		
	
}
