package com.nauru.visa.models;

import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "user-roles")
public class UserRoles {
	
	@Id
	@GeneratedValue
	@Column(name ="id", length=11)
	private Long Id;
	
	@Column(name = "user_id", length=11)
	private Long user_id;
	
	@Column(name="role_id", length=11)
	private Long role_id;
	
	@Column(name="create_date")
	private Date create_date;
	
	@Column(name="write_date")
	private Date write_date;

	public Long getId() {
		return Id;
	}

	public void setId(Long id) {
		Id = id;
	}

	public Long getUser_id() {
		return user_id;
	}

	public void setUser_id(Long user_id) {
		this.user_id = user_id;
	}

	public Long getRole_id() {
		return role_id;
	}

	public void setRole_id(Long role_id) {
		this.role_id = role_id;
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
