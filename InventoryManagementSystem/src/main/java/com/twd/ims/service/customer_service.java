package com.twd.ims.service;

import java.sql.Connection;

import com.twd.ims.DBConnectioin.DBConnection;
import com.twd.ims.bean.CustomerRegistrationBean;
import com.twd.ims.bean.serverResponse;
import com.twd.ims.dao.CustomerDao;
import com.twd.ims.serviceInrerface.cstomer_service_Inrerface;

public class customer_service implements cstomer_service_Inrerface{
	CustomerDao dao=new CustomerDao();
	
	@Override
	public serverResponse CustomerRegistration(CustomerRegistrationBean cbean, serverResponse res) {
		System.out.println("in  service");
		try(Connection con=DBConnection.dbconnection()) {
		if(cbean.getCustomer_fname()==null || cbean.getCustomer_lname()==null || 
		   cbean.getCustomer_email()==null || cbean.getCustomer_phoneNo()==null || 
		   cbean.getCustomer_password()==null || cbean.getCustomer_re_password()==null  ) {
			
			res.setMsg("faild to fields");
			res.setSuccess(false);
			
		}
		else if( !cbean.getCustomer_password().equals(cbean.getCustomer_re_password())) {
			res.setMsg("password do not match chack again");
			res.setSuccess(false);
		}
		else if(cbean.getCustomer_phoneNo().length()>=11) {
			res.setMsg("Phone Number Required 10 digits");
			res.setSuccess(false);
		}
		else {
			dao.CustomerRegistration(cbean,res,con);
		}
		
		} catch (Exception e) {
			System.out.println("error in Customerservice "+e);
			// TODO: handle exception
		}
		return res;
		
	}

}
