package com.nauru.visa.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

@Entity
@Table(name ="in_passengers", uniqueConstraints = {
		@UniqueConstraint(columnNames = "id")
		})
@SuppressWarnings("serial")
public class PassengerInfo {
	
	@Id
	@GeneratedValue
	@Column(name="id")
	private Long id;
	
	@Column(name="passport_id")
	private Long passport_id;
	
	@Column(name="visa_id")
	private Long visa_id;
	
	@Column(name="status")
	private String status;
	
	@Column(name="create_date")
	private String created_date;
	
	/*@Column(name="create_dates")
	private Date create_dates;
	*/
	
	@Column(name="checking_officer")
	private String checking_officer;
	
	@Column(name="type")
	private int type;

	/*@Column(name="flight_no")
	private String flight_no;*/
	
	@Column(name="flight_num")
	private String flight_num;
	
	@Column(name="flight_name")
	private String flight_name;
	
	@Column(name="remark")
	private String remark;	
	
	@Column(name="hold_type")
	private int holdType;
	
	@Column(name="reason" )
	private String reason;
	
	
	
	@Column(name="document_upload")
	private String documentupload;
	
	@Column(name="visible_image")
	private String visible_image;
	
	@Column(name="uv_image")
	private String uv_image;
	
	@Column(name="ir_image")
	private String ir_image;
	
	@Column(name="delete_id")
	private int delete_id;
	
	public int getDelete_id() {
		return delete_id;
	}

	public void setDelete_id(int delete_id) {
		this.delete_id = delete_id;
	}

	public String getVisible_image() {
		return visible_image;
	}

	public void setVisible_image(String visible_image) {
		this.visible_image = visible_image;
	}

	public String getUv_image() {
		return uv_image;
	}

	public String getFlight_name() {
		return flight_name;
	}

	public void setFlight_name(String flight_name) {
		this.flight_name = flight_name;
	}

	public void setUv_image(String uv_image) {
		this.uv_image = uv_image;
	}

	public String getIr_image() {
		return ir_image;
	}

	public void setIr_image(String ir_image) {
		this.ir_image = ir_image;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getDocumentupload() {
		return documentupload;
	}

	public void setDocumentupload(String documentupload) {
		this.documentupload = documentupload;
	}

	public int getHoldType() {
		return holdType;
	}

	public void setHoldType(int holdType) {
		this.holdType = holdType;
	}

	public String getFlight_num() {
		return flight_num;
	}

	public void setFlight_num(String flight_num) {
		this.flight_num = flight_num;
	}

	public int getType() {
		return type;
	}

	public void setType(int type) {
		this.type = type;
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

	public Long getVisa_id() {
		return visa_id;
	}

	public void setVisa_id(Long visa_id) {
		this.visa_id = visa_id;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getCreated_date() {
		return created_date;
	}

	public void setCreated_date(String string) {
		this.created_date = string;
	}
	
	
	

	public String getChecking_officer() {
		return checking_officer;
	}

	

	public void setChecking_officer(String checking_officer) {
		this.checking_officer = checking_officer;
	}

	
	
	
	/*public Date getCreate_dates() {
		return create_dates;
	}

	public void setCreate_dates(Date create_dates) {
		this.create_dates = create_dates;
	}
	*/
	

}
