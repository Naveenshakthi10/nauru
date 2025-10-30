package com.nauru.vehicle.model;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.Table;


@Entity
@Table(name = "licenseinfo")
public class LicenseInfo {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;

	@Column(name = "license_reg_no")
//    @NotEmpty(message = "*Please provide your  licenseRegNo")
	private String licenseRegNo;

	@Column(name = "license_fee")
//    @NotEmpty(message = "*Please provide your  license Fee")
	private int licenseFee;

	@Column(name = "application_level")
	private String applicationLevel;

	@Column(name = "learner_reg_no")
//    @NotEmpty(message = "*Please provide your  Learner's RegNo")
	private String learnerRegNo;

	@Column(name = "larner_fee")
//    @NotEmpty(message = "*Please provide your  learner's Fee")
	private int learnerFee;

	@Column(name = "name")
//    @NotEmpty(message = "*Please provide your  name")
	private String name;

	@Column(name = "age")
//    @NotEmpty(message = "*Please provide your age")
	private String age;

	@Column(name = "dateOfBirth")
//    @NotEmpty(message = "*Please provide your Date of Birth")
	private String dateOfBirth;

	@Column(name = "email")
//    @Email(message = "*Please provide a valid Email")
//	@NotEmpty(message = "*Please provide an email")
	private String email;

	@Column(name = "bloodGroup")
//    @NotEmpty(message = "*Please provide your blood group")
	private String bloodGroup;

	@Column(name = "mobileNo")
//    @NotEmpty(message = "*Please provide your mobile number")
	private String mobileNo;

	@Column(name = "address")
//    @NotEmpty(message = "*Please provide your Address")
	private String address;

	@Column(name = "regDate")
	private String regDate;

	@Column(name = "status")
	private String status;

	@Column(name = "type")
	private String type;

	@Column(name = "exam_paper")
//    @NotEmpty(message = "*Please provide your Exam Paper")
	private String examPaper;

	@ManyToOne(cascade=CascadeType.ALL,targetEntity=LicenseCertificate.class)
	private LicenseCertificate licenseCert;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getLicenseRegNo() {
		return licenseRegNo;
	}

	public void setLicenseRegNo(String licenseRegNo) {
		this.licenseRegNo = licenseRegNo;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		this.age = age;
	}

	public String getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(String dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getBloodGroup() {
		return bloodGroup;
	}

	public void setBloodGroup(String bloodGroup) {
		this.bloodGroup = bloodGroup;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getLearnerRegNo() {
		return learnerRegNo;
	}

	public void setLearnerRegNo(String learnerRegNo) {
		this.learnerRegNo = learnerRegNo;
	}

	public String getApplicationLevel() {
		return applicationLevel;
	}

	public void setApplicationLevel(String applicationLevel) {
		this.applicationLevel = applicationLevel;
	}

	public int getLicenseFee() {
		return licenseFee;
	}

	public void setLicenseFee(int licenseFee) {
		this.licenseFee = licenseFee;
	}

	public int getLearnerFee() {
		return learnerFee;
	}

	public void setLearnerFee(int learnerFee) {
		this.learnerFee = learnerFee;
	}

	public String getRegDate() {
		return regDate;
	}

	public void setRegDate(String regDate) {
		this.regDate = regDate;
	}

	public String getStatus() {
		return status;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}


	public void setStatus(String status) {
		this.status = status;
	}

	public String getExamPaper() {
		return examPaper;
	}

	public void setExamPaper(String examPaper) {
		this.examPaper = examPaper;
	}

	public LicenseCertificate getLicenseCert() {
		return licenseCert;
	}

	public void setLicenseCert(LicenseCertificate licenseCert) {
		this.licenseCert = licenseCert;
	}

	

}
