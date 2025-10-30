package com.nauru.visa.models;



import java.math.BigDecimal;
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

import org.springframework.format.annotation.NumberFormat;



@Entity
@Table(name="payment_info" , uniqueConstraints = {
		@UniqueConstraint(columnNames = "id")
		})
public class PaymentInfo {
	
	@Id
	@GeneratedValue
	@Column(name="id")
	private Long id;
	
	
	@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="bank_id")
	private BankInfo bankinfo;
	
	@Column(name="due_date")
	private Date due_date;
	
	@Column(name="total_amount")
	@NumberFormat(pattern = "#,###,###,###.##")
	private BigDecimal total_amount;
	

	@Column(name="comment")
	private String comment;
	
	@Column(name="receipt")
	private String receipt;
	
	
	@Column(name="status")
	private String status;
	
	@Column(name="receipt_no")
	private String receipt_no;
	
	@Column(name="processing_fee")
	@NumberFormat(pattern = "#,###,###,###.##")
	private BigDecimal processing_fee;
	
	
	/*@Column(name="processing_fee")
	//@NumberFormat(pattern = "#,###,###,###.##")
	private float processing_fee;
	*/

	@Column(name="is_invoiced")
	@NumberFormat(pattern = "#,###,###,###.##")
	private int is_invoiced;
	
	@Column(name="special_fee")
	@NumberFormat(pattern = "#,###,###,###.##")
	private BigDecimal special_fee;
	
	@Column(name="is_special_fee")
	private boolean is_special_fee;
	
	@Column(name="invoice_no")
	private String invoice_no;
	
	@Column(name="invoice_letter")
	private String invoice_letter;
	

	
	public String getInvoice_letter() {
		return invoice_letter;
	}
	public void setInvoice_letter(String invoice_letter) {
		this.invoice_letter = invoice_letter;
	}
	public BigDecimal getTotal_amount() {
		return total_amount;
	}
	public void setTotal_amount(BigDecimal total_amount) {
		this.total_amount = total_amount;
	}
	public String getInvoice_no() {
		return invoice_no;
	}
	public void setInvoice_no(String invoice_no) {
		this.invoice_no = invoice_no;
	}
	public boolean isIs_special_fee() {
		return is_special_fee;
	}
	public void setIs_special_fee(boolean is_special_fee) {
		this.is_special_fee = is_special_fee;
	}
	
	
	
	public BigDecimal getSpecial_fee() {
		return special_fee;
	}
	public void setSpecial_fee(BigDecimal special_fee) {
		this.special_fee = special_fee;
	}
	public BigDecimal getProcessing_fee() {
		return processing_fee;
	}
	public void setProcessing_fee(BigDecimal processing_fee) {
		this.processing_fee = processing_fee;
	}
	public Date getDue_date() {
		return due_date;
	}
	public void setDue_date(Date due_date) {
		this.due_date = due_date;
	}
	

	
		public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
		
		public String getComment() {
		return comment;
	}
	public void setComment(String comment) {
		this.comment = comment;
	}
	
	
	/*public BigDecimal getTotal_amount() {
		return total_amount;
	}
	public void setTotal_amount(BigDecimal total_amount) {
		this.total_amount = total_amount;
	}*/
	public String getReceipt() {
		return receipt;
	}
	public void setReceipt(String receipt) {
		this.receipt = receipt;
	}
	
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public BankInfo getBankinfo() {
		return bankinfo;
	}
	public void setBankinfo(BankInfo bankinfo) {
		this.bankinfo = bankinfo;
	}
	public String getReceipt_no() {
		return receipt_no;
	}
	public void setReceipt_no(String receipt_no) {
		this.receipt_no = receipt_no;
	}
	public int getIs_invoiced() {
		return is_invoiced;
	}
	public void setIs_invoiced(int is_invoiced) {
		this.is_invoiced = is_invoiced;
	}
	
	
	

}
