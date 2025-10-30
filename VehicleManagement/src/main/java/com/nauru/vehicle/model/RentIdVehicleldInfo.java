package com.nauru.vehicle.model;



import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="rentalId_vehicleId_info")
public class RentIdVehicleldInfo {
	
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private int id;
	
	@Column(name="status")
	private String status;
	
	@Column(name="rentids")
	private String rentId;
	
	@Column(name="removeDate")
	private Date removeDate;
	
	@Column(name="vehicleidNew")
	private int vehicleidNew;
	
	@ManyToOne(cascade=CascadeType.ALL)
//	@JoinColumn(name="rental_id")
	private RentalInfo rentalId;
	
	@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="vehicleId")
//	@Valid
	private vehicleInfo vehicleid;
	
	
	
	@ManyToOne(cascade=CascadeType.ALL)
	private InvoiceInfo invoice;



	public int getId() {
		return id;
	}



	public void setId(int id) {
		this.id = id;
	}



	public String getStatus() {
		return status;
	}



	public void setStatus(String status) {
		this.status = status;
	}



	public String getRentId() {
		return rentId;
	}



	public void setRentId(String rentId) {
		this.rentId = rentId;
	}



	public Date getRemoveDate() {
		return removeDate;
	}



	public void setRemoveDate(Date removeDate) {
		this.removeDate = removeDate;
	}



	public RentalInfo getRentalId() {
		return rentalId;
	}



	public void setRentalId(RentalInfo rentalId) {
		this.rentalId = rentalId;
	}



	public vehicleInfo getVehicleid() {
		return vehicleid;
	}



	public void setVehicleid(vehicleInfo vehicleid) {
		this.vehicleid = vehicleid;
	}



	public InvoiceInfo getInvoice() {
		return invoice;
	}



	public void setInvoice(InvoiceInfo invoice) {
		this.invoice = invoice;
	}



	public int getVehicleidNew() {
		return vehicleidNew;
	}



	public void setVehicleidNew(int vehicleidNew) {
		this.vehicleidNew = vehicleidNew;
	}


	
	

}
