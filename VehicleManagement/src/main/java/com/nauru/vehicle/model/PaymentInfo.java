package com.nauru.vehicle.model;

import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;


@Entity
@Table(name="payment_info")
public class PaymentInfo {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "Id")
	private int Id;
	
	@Column(name="invoice_num")
	private String invoicenum;
	
	@Column(name="fees")
	private double fees;
	
	@Column(name="ins_premium")
	private double inspremium;
	
	
	@Column(name="totalOtherFees")
	private double totalOtherFees;
	
	
	@Column(name="total_amount")
	private double totalAmount;
	
	/*//private double[] otherFees;
	@Column(name="other_fees")
	private List<Double> otherFees;
	
	@Column(name = "otherfees_id")
	private List<Integer> otherFeesId;*/
	
	@Column(name="status")
	private int status;
	
	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
	private List<FeeTypes> feeTypes;
	
	@Column(name = "invoiceId")
	private int invoiceId;
	
	@Column(name="create_date")
	@CreationTimestamp
	private Date createDate;
	
	@Column(name="write_date")
	@UpdateTimestamp
	private Date writeDate;

	public int getId() {
		return Id;
	}

	public void setId(int id) {
		Id = id;
	}

	public String getInvoicenum() {
		return invoicenum;
	}

	public void setInvoicenum(String invoicenum) {
		this.invoicenum = invoicenum;
	}

	public double getFees() {
		return fees;
	}

	public void setFees(double fees) {
		this.fees = fees;
	}

	public double getTotalOtherFees() {
		return totalOtherFees;
	}

	public void setTotalOtherFees(double totalOtherFees) {
		this.totalOtherFees = totalOtherFees;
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

	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	public Date getWriteDate() {
		return writeDate;
	}

	public void setWriteDate(Date writeDate) {
		this.writeDate = writeDate;
	}

	public int getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(int invoiceId) {
		this.invoiceId = invoiceId;
	}

	public List<FeeTypes> getFeeTypes() {
		return feeTypes;
	}

	public void setFeeTypes(List<FeeTypes> feeTypes) {
		this.feeTypes = feeTypes;
	}

	public double getInspremium() {
		return inspremium;
	}

	public void setInspremium(double inspremium) {
		this.inspremium = inspremium;
	}

}
