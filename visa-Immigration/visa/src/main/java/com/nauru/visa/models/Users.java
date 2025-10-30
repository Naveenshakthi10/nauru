package com.nauru.visa.models;

import java.io.Serializable;
import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "users")
@SuppressWarnings("serial")
public class Users implements Serializable {
	
	@Id
	@GeneratedValue
	@Column(name ="id", length=11)
	private Long id;
	
	@Column(name="name",length=40)
	private String name;
	
	@Column(name="email",length=40)
	private String email;
	
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	@Column(name="password", length=40)
	private String password;
	
	@Column(name="con_password", length=40)
	private String con_password;
	
	@Column(name="new_password", length=40)
	private String new_password;
	
	
	@Column(name="issue_director")
	private int issue_director;
	
	@Column(name="signature")
	private String signature;
	
	@Column(name="designation")
	private String designation;

	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public int getIssue_director() {
		return issue_director;
	}
	public void setIssue_director(int issue_director) {
		this.issue_director = issue_director;
	}
	public String getSignature() {
		return signature;
	}
	public void setSignature(String signature) {
		this.signature = signature;
	}
	public String getCon_password() {
		return con_password;
	}
	public void setCon_password(String con_password) {
		this.con_password = con_password;
	}
	public String getNew_password() {
		return new_password;
	}
	public void setNew_password(String new_password) {
		this.new_password = new_password;
	}
	@Column(name="is_active")
	private int is_active;
	
	@Column(name="create_date")
	private Date create_date;
	
	@Column(name="write_date")
	private Date write_date;

	@Column(name="role_id")
	private Long role_id;
	
	public Long getRole_id() {
		return role_id;
	}
	public void setRole_id(Long role_id) {
		this.role_id = role_id;
	}
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	} 
	public void setName(String name) {
		this.name = name;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public int getIs_active() {
		return is_active;
	}
	public void setIs_active(int is_active) {
		this.is_active = is_active;
	}
	public Date getCreate_date() {
		return create_date;
	}
	public void setCreate_date(Date create_date) {
		this.create_date = create_date;
	}
	public Date getWrite_date() {
		return write_date;
	}
	public void setWrite_date(Date write_date) {
		this.write_date = write_date;
	}
	
	
	

}
