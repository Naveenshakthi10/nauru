package com.nauru.visa.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

@Entity
@Table(name="applicant_docs" , uniqueConstraints = {
		@UniqueConstraint(columnNames = "id")
		})
public class DocumentsInfo {
	
	@Id
	@GeneratedValue
	@Column(name="id")
	private Long Id;
	
	@Column(name="doc_type")
	private String doc_type;
	
	@Column(name="file_name")
	private String file_name;
	
	@Column(name="applicant_id")
	private Long applicant_id;
	
	@Column(name="renewal_id")
	private Long renewal_id;
	
	@Column(name="reevidence_id")
	private Long reevidence_id;
	
	
	@Column(name="cancel_id")
	private Long cancel_id;
	
	
	
	
	public Long getReevidence_id() {
		return reevidence_id;
	}
	public void setReevidence_id(Long reevidence_id) {
		this.reevidence_id = reevidence_id;
	}
	public String getDoc_type() {
		return doc_type;
	}
	public void setDoc_type(String doc_type) {
		this.doc_type = doc_type;
	}
	public String getFile_name() {
		return file_name;
	}
	public void setFile_name(String file_name) {
		this.file_name = file_name;
	}
	public Long getId() {
		return Id;
	}
	public void setId(Long id) {
		Id = id;
	}

	public Long getApplicant_id() {
		return applicant_id;
	}
	public void setApplicant_id(Long applicant_id) {
		this.applicant_id = applicant_id;
	}
	public Long getRenewal_id() {
		return renewal_id;
	}
	public void setRenewal_id(Long renewal_id) {
		this.renewal_id = renewal_id;
	}
	public Long getCancel_id() {
		return cancel_id;
	}
	public void setCancel_id(Long cancel_id) {
		this.cancel_id = cancel_id;
	}
	

	
	
}
