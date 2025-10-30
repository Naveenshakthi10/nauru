package com.nauru.visa.models;

public class ChangePassword {
	
	private String current_password;
	private String new_password;
	private String confirm_newPassword;
	
	public String getCurrent_password() {
		return current_password;
	}
	public void setCurrent_password(String current_password) {
		this.current_password = current_password;
	}
	public String getNew_password() {
		return new_password;
	}
	public void setNew_password(String new_password) {
		this.new_password = new_password;
	}
	public String getConfirm_newPassword() {
		return confirm_newPassword;
	}
	public void setConfirm_newPassword(String confirm_newPassword) {
		this.confirm_newPassword = confirm_newPassword;
	}
	
	

}
