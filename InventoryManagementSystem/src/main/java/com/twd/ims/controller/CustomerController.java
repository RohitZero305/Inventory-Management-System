package com.twd.ims.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;
import com.twd.ims.bean.CustomerRegistrationBean;
import com.twd.ims.bean.serverResponse;
import com.twd.ims.service.customer_service;
import com.twd.ims.serviceInrerface.cstomer_service_Inrerface;

@WebServlet("/CustomerController")
public class CustomerController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public CustomerController() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Gson gson = new Gson();
		PrintWriter  out=response.getWriter();
		serverResponse res=new serverResponse();
		Map<String , String> jsonResponse=new HashMap<>();
		cstomer_service_Inrerface sercive=new customer_service();
		CustomerRegistrationBean Cbean=new CustomerRegistrationBean();
		String action = request.getParameter("action");
		System.out.println("customer controller" + action);

		switch (action) {
		case "CustomerRegistration":
			System.out.println("in controller");
			String customer_fname = request.getParameter("customer_fname");
			String customer_lname = request.getParameter("customer_lname");
			String customer_email = request.getParameter("customer_email");
			String customer_phoneNo = request.getParameter("customer_phoneNo");
			String customer_password = request.getParameter("customer_password");
			String customer_re_password = request.getParameter("customer_re_password");
			Cbean.setCustomer_fname(customer_fname);
			Cbean.setCustomer_lname(customer_lname);
			Cbean.setCustomer_email(customer_email);
			Cbean.setCustomer_phoneNo(customer_phoneNo);
			Cbean.setCustomer_password(customer_password);
			Cbean.setCustomer_re_password(customer_re_password);
			
			res=sercive.CustomerRegistration(Cbean,res);
			if(res.isSuccess()) {
			jsonResponse.put("success","success");
			jsonResponse.put("res",res.getMsg());
			out.print(gson.toJson(jsonResponse));
			}
			else {
				jsonResponse.put("success","unsuccess");
				jsonResponse.put("res",res.getMsg());
				out.print(gson.toJson(jsonResponse));
			}
			break;

		}
		out.flush();
	}

}
