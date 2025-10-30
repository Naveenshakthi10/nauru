package com.nauru.visa.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

@Entity
@Table(name="visa_type" , uniqueConstraints = {
		@UniqueConstraint(columnNames = "id")
		})
public class VisaTypeInfo {
	
	@Id
	@GeneratedValue
	@Column(name="id")
	private Long id;
	
	@Column(name="visa_type")
	private String visa_type;
	
	@Column(name="category")
	private String category;
	
	@Column(name="classification")
	private String classification;
	
	
	public String getClassification() {
		return classification;
	}

	public void setClassification(String classification) {
		this.classification = classification;
	}

	@Column(name="fees")
	private float fees;
	
	@Column(name="processing_fees")
	private float processing_fees;
	
	@Column(name="visa_number_format")
	private String visa_number_format;
	
	@Column(name="renewal_format")
	private String renewal_format;
	
	@Column(name="invoice_format")
	private String invoice_format;
	
	@Column(name="visa_template")
	private int visa_template;
	
	@Column(name="invoice_template")
	private int invoice_template;
	
	/*@Column(name="reevidence_template")
	private int reevidence_template;
	

	public int getReevidence_template() {
		return reevidence_template;
	}

	public void setReevidence_template(int reevidence_template) {
		this.reevidence_template = reevidence_template;
	}*/

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	
	

	public String getVisa_type() {
		return visa_type;
	}

	public void setVisa_type(String visa_type) {
		this.visa_type = visa_type;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public float getFees() {
		return fees;
	}

	public void setFees(float fees) {
		this.fees = fees;
	}

	public float getProcessing_fees() {
		return processing_fees;
	}

	public void setProcessing_fees(float processing_fees) {
		this.processing_fees = processing_fees;
	}

	public String getVisa_number_format() {
		return visa_number_format;
	}

	public void setVisa_number_format(String visa_number_format) {
		this.visa_number_format = visa_number_format;
	}

	public String getRenewal_format() {
		return renewal_format;
	}

	public void setRenewal_format(String renewal_format) {
		this.renewal_format = renewal_format;
	}

	public String getInvoice_format() {
		return invoice_format;
	}

	public void setInvoice_format(String invoice_format) {
		this.invoice_format = invoice_format;
	}

	public int getVisa_template() {
		return visa_template;
	}

	public void setVisa_template(int visa_template) {
		this.visa_template = visa_template;
	}

	public int getInvoice_template() {
		return invoice_template;
	}

	public void setInvoice_template(int invoice_template) {
		this.invoice_template = invoice_template;
	}
	
	
	
	
	

}
