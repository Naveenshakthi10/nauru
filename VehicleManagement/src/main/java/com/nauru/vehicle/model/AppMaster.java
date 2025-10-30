package com.nauru.vehicle.model;

import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.validation.Valid;

import org.hibernate.annotations.CreationTimestamp;
import org.springframework.format.annotation.DateTimeFormat;

@Entity
public class AppMaster {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id")
	private int Id;
	
	@ManyToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="vehicleId")
	@Valid
	private vehicleInfo vehicleId;
	
	@Column(name = "create_date")
	@DateTimeFormat(pattern = "dd-MMM-yyyy")
	@CreationTimestamp
    private Date createDate;
	
	@OneToMany(mappedBy="appmaster")
	private List<AppMeta> appMeta;

	public int getId() {
		return Id;
	}

	public void setId(int id) {
		Id = id;
	}

	public vehicleInfo getVehicleId() {
		return vehicleId;
	}

	public void setVehicleId(vehicleInfo vehicleId) {
		this.vehicleId = vehicleId;
	}

	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	public List<AppMeta> getAppMeta() {
		return appMeta;
	}

	public void setAppMeta(List<AppMeta> appMeta) {
		this.appMeta = appMeta;
	}
	
	

}
