package com.twd.ims.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.twd.ims.bean.CustomerRegistrationBean;
import com.twd.ims.bean.serverResponse;

public class CustomerDao {

	public serverResponse CustomerRegistration(CustomerRegistrationBean cbean, serverResponse res, Connection con) {
		System.out.println("in in dao");
		String sql = "insert into CustomerRegistration ( customer_fname,customer_lname,customer_email,customer_phoneNo,customer_password ) values(?,?,?,?,?)";
		try (PreparedStatement ps1 = con.prepareStatement(sql)) {
			int i = 1;
			ps1.setString(i++, cbean.getCustomer_fname());
			ps1.setString(i++, cbean.getCustomer_lname());
			ps1.setString(i++, cbean.getCustomer_email());
			ps1.setString(i++, cbean.getCustomer_phoneNo());
			ps1.setString(i++, cbean.getCustomer_password());
			int data=ps1.executeUpdate();
			if(data>0) {
				res.setMsg("Registration Successfully........");
				res.setSuccess(true);
			}
			else {
				res.setMsg("Fail to Registration");
				res.setSuccess(false);
			}
		} catch (Exception e) {
			System.out.println("Customerdao-CustomerRegistration "+e);
			res.setMsg(""+e);
			// TODO: handle exception
		}
		return res;
	}

}
