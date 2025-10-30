package com.nauru.visa.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "user_token")
public class UserToken {
	
	@Id
	@GeneratedValue
	@Column(name ="id", length=11)
	private Long id;
	
	@Column(name="user_id")
	private Long user_id;
	
	public Long getUser_id() {
		return user_id;
	}

	public void setUser_id(Long user_id) {
		this.user_id = user_id;
	}

	@Column(name="user_token")
	private String user_token;
	
	@Column(name="is_expired")
	private int is_expired;
	
	@Column(name="is_processed")
	private int is_processed;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUser_token() {
		return user_token;
	}

	public void setUser_token(String user_token) {
		this.user_token = user_token;
	}

	public int getIs_expired() {
		return is_expired;
	}

	public void setIs_expired(int is_expired) {
		this.is_expired = is_expired;
	}

	public int getIs_processed() {
		return is_processed;
	}

	public void setIs_processed(int is_processed) {
		this.is_processed = is_processed;
	}
	
	
	

}
