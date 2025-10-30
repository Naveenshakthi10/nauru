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
@Table(name ="visa_info", uniqueConstraints = {
		@UniqueConstraint(columnNames = "id")
		})
public class VisaInfo {
	
	@Id
	@GeneratedValue
	@Column(name="id")
	private Long Id;
	
	/*@Column(name="visa_type", length=11)
	private Long visa_type;*/
	
	
	@Column(name="visa_type", length=11)
	private String visa_type;

	/*@Column(name="category", length=250)
	private String category;
	*/
	
	@Column(name="category", length=250)
	private Long category;
	
	@Column(name="duration")
	private Long duration;
	
	@Column(name="request_date")
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private Date request_date;
	
	@Column(name="issued_date")
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private Date issued_date;
	
	@Column(name="issued_officer")
	private String issued_officer;
	
	@Column(name="visa_letter")
	private String visa_letter;
	
	@Column(name="request_type", length=250)
	private String request_type;
	
	@Column(name="visa_waiver")
	private String visa_waiver;
	
	@Column(name="fee_waiver")
	private int fee_waiver;
	
	@Column(name="director_approval")
	private int director_approval;
	
	@Column(name="fin_director_approval")
	private int fin_director_approval;
	
	@Column(name="months")
    private Long months;
	
	@Column(name="duration_type")
	private Long duration_type;
	
	@Column(name="apply_type")
	private int apply_type;
	
	@Column(name="classification")
	private String classification;
	
	@Column(name="is_cancelled")
	private int is_cancelled;
	
	@Column(name="is_expired")
	private int is_expired;
	
	/*@Column(name="status")
	private String status;*/
	
	@Column(name="director_id")
	private Long director_id;
	
	@Column(name="is_entered")
	private int isEntered;

	public  int getIs_cancelled() {
		return is_cancelled;
	}



	public void setIs_cancelled(int is_cancelled) {
		this.is_cancelled = is_cancelled;
	}



	public String getClassification() {
		return classification;
	}



	public void setClassification(String classification) {
		this.classification = classification;
	}



	public int getApply_type() {
		return apply_type;
	}



	public void setApply_type(int apply_type) {
		this.apply_type = apply_type;
	}



	public int getFin_director_approval() {
		return fin_director_approval;
	}



	public void setFin_director_approval(int fin_director_approval) {
		this.fin_director_approval = fin_director_approval;
	}

	@Column(name="expiry_date")
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private Date expiry_date;
	
	@Column(name="new_expiry_date")
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private Date new_expiry_date;
	
	// for deactivate boolean
	@Column(name="renewal")
	private boolean renewal;
	
    
	@Column(name="is_renewed")
     private int is_renewed;

	public boolean isRenewal() {
		return renewal;
	}



	public void setRenewal(boolean renewal) {
		this.renewal = renewal;
	}



	public Date getExpiry_date() {
		return expiry_date;
	}



	public void setExpiry_date(Date expiry_date) {
		this.expiry_date = expiry_date;
	}

	@Column(name="visa_number",unique=true)
    private String visa_number; 


	public String getVisa_waiver() {
		return visa_waiver;
	}



	public void setVisa_waiver(String visa_waiver) {
		this.visa_waiver = visa_waiver;
	}



	public int getFee_waiver() {
		return fee_waiver;
	}



	public void setFee_waiver(int fee_waiver) {
		this.fee_waiver = fee_waiver;
	}



	public int getDirector_approval() {
		return director_approval;
	}



	public void setDirector_approval(int director_approval) {
		this.director_approval = director_approval;
	}

	@Column(name="reason")
	private String reason;
	

	public Long getId() {
		return Id;
	}

	

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public void setId(Long id) {
		Id = id;
	}

	/*public Long getVisa_type() {
		return visa_type;
	}

	public void setVisa_type(Long visa_type) {
		this.visa_type = visa_type;
	}*/

	
	
	
	

	public String getVisa_type() {
		return visa_type;
	}



	public void setVisa_type(String visa_type) {
		this.visa_type = visa_type;
	}

	/*public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}*/
	
	
	

	public Long getDuration() {
		return duration;
	}

	public Long getCategory() {
		return category;
	}



	public void setCategory(Long category) {
		this.category = category;
	}



	public void setDuration(Long duration) {
		this.duration = duration;
	}

	public Date getRequest_date() {
		return request_date;
	}

	public void setRequest_date(Date request_date) {
		this.request_date = request_date;
	}

	public Date getIssued_date() {
		return issued_date;
	}

	public void setIssued_date(Date issued_date) {
		this.issued_date = issued_date;
	}

	public String getIssued_officer() {
		return issued_officer;
	}

	public void setIssued_officer(String issued_officer) {
		this.issued_officer = issued_officer;
	}

	public String getVisa_letter() {
		return visa_letter;
	}

	public void setVisa_letter(String visa_letter) {
		this.visa_letter = visa_letter;
	}

	public String getRequest_type() {
		return request_type;
	}

	public void setRequest_type(String request_type) {
		this.request_type = request_type;
	}



	public String getVisa_number() {
		return visa_number;
	}



	public void setVisa_number(String visa_number) {
		this.visa_number = visa_number;
	}



	public Date getNew_expiry_date() {
		return new_expiry_date;
	}



	public void setNew_expiry_date(Date new_expiry_date) {
		this.new_expiry_date = new_expiry_date;
	}



	public Long getMonths() {
		return months;
	}



	public void setMonths(Long months) {
		this.months = months;
	}



	public Long getDuration_type() {
		return duration_type;
	}



	public void setDuration_type(Long duration_type) {
		this.duration_type = duration_type;
	}



	public int getIs_renewed() {
		return is_renewed;
	}



	public void setIs_renewed(int is_renewed) {
		this.is_renewed = is_renewed;
	}



	public int getIs_expired() {
		return is_expired;
	}



	public void setIs_expired(int is_expired) {
		this.is_expired = is_expired;
	}



	public Long getDirector_id() {
		return director_id;
	}



	public void setDirector_id(Long director_id) {
		this.director_id = director_id;
	}



	public int getIsEntered() {
		return isEntered;
	}



	public void setIsEntered(int isEntered) {
		this.isEntered = isEntered;
	}
	
	



	/*public String getStatus() {
		return status;
	}



	public void setStatus(String status) {
		this.status = status;
	}

	*/
	
	
	
	
	/*public Long getMonth() {
		return month;
	}



	public void setMonth(Long month) {
		this.month = month;
	}

	public String getYear() {
		return year;
	}



	public void setYear(String year) {
		this.year = year;
	}

	private Long month;
	
	private String year;
*/
	
	
	                                                                                                                           
	






	
	

}
