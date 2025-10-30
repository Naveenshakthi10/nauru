package com.nauru.vehicle.model;

import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.CreationTimestamp;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@Table(name = "invoice_info")
@EntityListeners(AuditingEntityListener.class)
public class InvoiceInfo {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "Id")
	private Long id;
	
	@Column(name = "invoiceNum")
	private String invoiceNum;
	
	@Column(name ="totalAmount")
	private double totalAmount;
	
	@Column(name ="status")
	private int status;
	
	@Column(name="type")
	private String type;
	
	@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="owner_Id")
	private ownerDetails ownerDetails;
//	=================================================
//	@ManyToOne(cascade=CascadeType.ALL)
//	@JoinColumn(name="rent_Info")
//	private RentalInfoEdit rentInfo;
//	==========================================
	@OneToMany(cascade = CascadeType.ALL)
	private List<CustomPaymentInfo> customPaymentInfo;
	
//	@Column(name ="ownerId")
//	private int ownerId;
	
	@Column(name="cancelRemark")
	private String invoiceCancelRemark;
	
	public List<CustomPaymentInfo> getCustomPaymentInfo() {
		return customPaymentInfo;
	}

	public void setCustomPaymentInfo(List<CustomPaymentInfo> customPaymentInfo) {
		this.customPaymentInfo = customPaymentInfo;
	}

	@Column(name="receipt_num")
	private String receiptNum;
	
	
	
	public String getReceiptNum() {
		return receiptNum;
	}

	public void setReceiptNum(String receiptNum) {
		this.receiptNum = receiptNum;
	}

	@Column(name="receipt")
	private String receipt;
	
	public String getReceipt() {
		return receipt;
	}

	public void setReceipt(String receipt) {
		this.receipt = receipt;
	}

	@Column(name="createDate")
	@CreationTimestamp
	private Date CreatedDate;
	
	@Column(name = "writeDate")
	@LastModifiedDate
	private Date writeDate;
	
	@Column(name = "invoiceLetter")
	@Lob
	private String invoiceLetter;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getInvoiceNum() {
		return invoiceNum;
	}

	public void setInvoiceNum(String invoiceNum) {
		this.invoiceNum = invoiceNum;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public ownerDetails getOwnerDetails() {
		return ownerDetails;
	}

	public void setOwnerDetails(ownerDetails ownerDetails) {
		this.ownerDetails = ownerDetails;
	}

	public String getInvoiceLetter() {
		return invoiceLetter;
	}

	public void setInvoiceLetter(String invoiceLetter) {
		this.invoiceLetter = invoiceLetter;
	}

	public Date getCreatedDate() {
		return CreatedDate;
	}

	public void setCreatedDate(Date createdDate) {
		CreatedDate = createdDate;
	}

	public Date getWriteDate() {
		return writeDate;
	}

	public void setWriteDate(Date writeDate) {
		this.writeDate = writeDate;
	}
	
	
	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getInvoiceCancelRemark() {
		return invoiceCancelRemark;
	}

	public void setInvoiceCancelRemark(String invoiceCancelRemark) {
		this.invoiceCancelRemark = invoiceCancelRemark;
	}


	



	
	
	
	

}
