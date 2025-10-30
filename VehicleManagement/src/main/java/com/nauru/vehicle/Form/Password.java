package com.nauru.vehicle.Form;

import org.hibernate.validator.constraints.Length;

public class Password {
	
	private String oldPassword;
	@Length(min = 5, message = "*password must have at least 5 characters")
	private String newPassword;
	@Length(min = 5, message = "*password must have at least 5 characters")
	private String confirmPassword;
	public String getOldPassword() {
		return oldPassword;
	}
	public void setOldPassword(String oldPassword) {
		this.oldPassword = oldPassword;
	}
	public String getNewPassword() {
		return newPassword;
	}
	public void setNewPassword(String newPassword) {
		this.newPassword = newPassword;
	}
	public String getConfirmPassword() {
		return confirmPassword;
	}
	public void setConfirmPassword(String confirmPassword) {
		this.confirmPassword = confirmPassword;
	}
	public Password() {
		super();
	}
	public Password(String oldPassword, String newPassword, String confirmPassword) {
		super();
		this.oldPassword = oldPassword;
		this.newPassword = newPassword;
		this.confirmPassword = confirmPassword;
	}
	
	

}
