package com.twd.ims.bean;

public class CustomerRegistrationBean {
	private String customer_id;
	private String customer_fname;
	private String customer_lname;
	private String customer_email;
	private String customer_phoneNo;
	private String customer_password;
	private String customer_re_password;

	public String getCustomer_fname() {
		return customer_fname;
	}

	public void setCustomer_fname(String customer_fname) {
		this.customer_fname = customer_fname;
	}

	public String getCustomer_lname() {
		return customer_lname;
	}

	public void setCustomer_lname(String customer_lname) {
		this.customer_lname = customer_lname;
	}

	public String getCustomer_email() {
		return customer_email;
	}

	public void setCustomer_email(String customer_email) {
		this.customer_email = customer_email;
	}

	public String getCustomer_phoneNo() {
		return customer_phoneNo;
	}

	public void setCustomer_phoneNo(String customer_phoneNo) {
		this.customer_phoneNo = customer_phoneNo;
	}

	public String getCustomer_password() {
		return customer_password;
	}

	public void setCustomer_password(String customer_password) {
		this.customer_password = customer_password;
	}

	public String getCustomer_re_password() {
		return customer_re_password;
	}

	public void setCustomer_re_password(String customer_re_password) {
		this.customer_re_password = customer_re_password;
	}

}
