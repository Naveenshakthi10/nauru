package com.nauru.vehicle.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.validator.constraints.NotEmpty;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

@Entity
@Table(name = "vehicleDetails")
public class vehicleInfo {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id")
	private int Id;
	
	
	@Column(name = "vehicleName")
	private String vehicleName;
	
	@NotEmpty(message="Please fill this field")
	@Column(name = "vehicleMake")
	private String vehicleMake;
	
	@NotEmpty(message="Please fill this field")
	@Column(name = "vehicleModel")
	private String vehicleModel;
	
	@NotEmpty(message="Please select any option")
	@Column(name = "vehicleType")
	private String vehicleType;
	
	@NotEmpty(message="Please fill this field")
	@Column(name="bodyType")
	private String bodyType;
	
	@NotEmpty(message="Please fill this field")
	@Column(name="plateNumber")
	private String plateNumber;
	
	@NotEmpty(message="Please fill this field")
	@Column(name = "yearOfManufacture")
	private String yearOfManufacture;
	
	@NotEmpty(message="Please select any option")
	@Column(name = "classification")
	private String classification;
	
	@NotEmpty(message="Please select any option")
	@Column(name ="reg_vehicleType")
	private String reg_vehicleType;
	
	@NotEmpty(message="Please select any option")
	@Column(name ="reg_classification")
	private String reg_classification;
	
	@NotEmpty(message="Please fill this field")
	@Column(name = "color")
	private String color;
	
	@NotEmpty(message="Please select any option")
	@Column(name = "fuelType")
	private String fuelType;
	
	@Column(name = "vinNumber")
	private String vinNumber;
	

	@Column(name = "chasisNumber")
	private String chasisNumber;
	
	@NotEmpty(message="Please select any option")
	@Column(name="vehiclePurpose")
	private String vehiclePurpose;
	
	@Column(name="engineSize")
	private String engineSize;
	
	@Transient
	private String regwith;
	

	
	
	
	
	public String getRegwith() {
		return regwith;
	}
	public void setRegwith(String regwith) {
		this.regwith = regwith;
	}
	public String getVehiclePurpose() {
		return vehiclePurpose;
	}
	public void setVehiclePurpose(String vehiclePurpose) {
		this.vehiclePurpose = vehiclePurpose;
	}
	
	@Column(name = "engineNumber")
	//@Length(max=15, message="Check Engine number")
	private String engineNumber;
	
	

	@Column(name = "frameNumber")
	private String frameNumber;
	
	
	@Column(name = "createDate")
	@CreatedDate
	private Date createDate;
	
	@Column(name = "writedate")
	@LastModifiedDate
	private Date writeDate;
	
	@Column(name = "createdBy")
	@CreatedBy
	private int createdBy;
	
	@Column(name = "updatedBy")
	@LastModifiedBy
	private int updatedBy;
	
	public int getId() {
		return Id;
	}
	public void setId(int id) {
		Id = id;
	}
	public String getVehicleName() {
		return vehicleName;
	}
	public void setVehicleName(String vehicleName) {
		this.vehicleName = vehicleName;
	}
	public String getVehicleMake() {
		return vehicleMake;
	}
	public void setVehicleMake(String vehicleMake) {
		this.vehicleMake = vehicleMake;
	}
	public String getVehicleModel() {
		return vehicleModel;
	}
	public void setVehicleModel(String vehicleModel) {
		this.vehicleModel = vehicleModel;
	}
	public String getYearOfManufacture() {
		return yearOfManufacture;
	}
	public void setYearOfManufacture(String yearOfManufacture) {
		this.yearOfManufacture = yearOfManufacture;
	}
	public String getClassification() {
		return classification;
	}
	public void setClassification(String classification) {
		this.classification = classification;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public String getFuelType() {
		return fuelType;
	}
	public void setFuelType(String fuelType) {
		this.fuelType = fuelType;
	}
	public String getVinNumber() {
		return vinNumber;
	}
	public void setVinNumber(String vinNumber) {
		this.vinNumber = vinNumber;
	}
	public String getChasisNumber() {
		return chasisNumber;
	}
	public void setChasisNumber(String chasisNumber) {
		this.chasisNumber = chasisNumber;
	}
	public String getEngineNumber() {
		return engineNumber;
	}
	public void setEngineNumber(String engineNumber) {
		this.engineNumber = engineNumber;
	}
	public String getFrameNumber() {
		return frameNumber;
	}
	public void setFrameNumber(String frameNumber) {
		this.frameNumber = frameNumber;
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
	public int getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(int createdBy) {
		this.createdBy = createdBy;
	}
	public int getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(int updatedBy) {
		this.updatedBy = updatedBy;
	}
	
	public String getBodyType() {
		return bodyType;
	}
	public void setBodyType(String bodyType) {
		this.bodyType = bodyType;
	}
	
	public String getPlateNumber() {
		return plateNumber;
	}
	public void setPlateNumber(String plateNumber) {
		this.plateNumber = plateNumber;
	}
	public String getVehicleType() {
		return vehicleType;
	}
	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}
	public String getReg_vehicleType() {
		return reg_vehicleType;
	}
	public void setReg_vehicleType(String reg_vehicleType) {
		this.reg_vehicleType = reg_vehicleType;
	}
	public String getReg_classification() {
		return reg_classification;
	}
	public void setReg_classification(String reg_classification) {
		this.reg_classification = reg_classification;
	}
	
	public String getEngineSize() {
		return engineSize;
	}
	public void setEngineSize(String engineSize) {
		this.engineSize = engineSize;
	}


	
	
	
}
