package com.nauru.visa.models;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name ="templates", uniqueConstraints = {
		@UniqueConstraint(columnNames = "id")
		})
public class TemplatesInfo {
	
	
	@Id
	@GeneratedValue
	@Column(name ="id", length=11)
	private Long id;
	
	@Column(name="type")
	private String type;
	
	@Column(name="template_name")
	private String template_name;
	
	@Column(name="template")
	private String template;
	
	@Column(name="create_date")
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private Date create_date;
	
	@Column(name="write_date")
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private Date write_date;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTemplate_name() {
		return template_name;
	}

	public void setTemplate_name(String template_name) {
		this.template_name = template_name;
	}

	public String getTemplate() {
		return template;
	}

	public void setTemplate(String template) {
		this.template = template;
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

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}
	
	
	
	
	

}
