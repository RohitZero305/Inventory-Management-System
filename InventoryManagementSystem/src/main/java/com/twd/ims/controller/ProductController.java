package com.twd.ims.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.google.gson.Gson;
import com.twd.ims.bean.CategoryBean;
import com.twd.ims.bean.DashboardBean;
import com.twd.ims.bean.ProductBean;
import com.twd.ims.bean.ProductFormInitData;
import com.twd.ims.bean.SupplierBean;
import com.twd.ims.bean.addSupplier;
import com.twd.ims.bean.addcategory;
import com.twd.ims.bean.serverResponse;
import com.twd.ims.service.service;
import com.twd.ims.serviceInrerface.serviceInrerface;

/**
 * Servlet implementation class InventoryController
 */
@WebServlet("/LoginController")
public class ProductController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	serviceInrerface service = new service();
    public ProductController() {
        super();
    }
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		DashboardBean DBoardstatus=new DashboardBean();
		addcategory cbean=new addcategory();
    	addSupplier sbean=new addSupplier();
    	ProductBean pbean =new ProductBean();
    	serverResponse res=new serverResponse();
    	HttpSession session = request.getSession();
        // 1. Setup Response Type
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");      
        PrintWriter out = response.getWriter();
        Gson gson = new Gson();
        Map<String, String> jsonResponse = new HashMap<>();       
        // 2. Get Action
        String action = request.getParameter("action");
        System.out.println("Action received: " + action);   
        
        if(action != null) {
		switch (action) {
		
		case "login":
			String username = request.getParameter("username");
			String password = request.getParameter("password");
			boolean success = service.loginadmin(username, password);
			if (success) {
				session.setAttribute("user", username);
				jsonResponse.put("status", "success");
				jsonResponse.put("message", "Login Successful");
			} else {
				jsonResponse.put("status", "error");
				jsonResponse.put("message", "Invalid Username or Password");
			}
			out.print(gson.toJson(jsonResponse));
			break;

			
			
		case"ProductCategoryList":
			List<CategoryBean> cats=service.getAllCategories();
			List<SupplierBean> sups=service.getAllSuppliers();
			ProductFormInitData data=new ProductFormInitData(cats,sups);
			out.print(new Gson().toJson(data));
			break;
		
		case"AddProduct":
			
			String product_name=request.getParameter("product_name");
			String category=request.getParameter("category_id");
			if(category==null) {
				category="0";
			}
			int category_id=Integer.parseInt(category);
			
			String supplier=request.getParameter("supplier_id");
			if(supplier==null) {
				supplier="0";
			}
			int supplier_id=Integer.parseInt(supplier);
			
			String quantity=request.getParameter("quantity");
			if(quantity==null) {
				quantity="0";
			}
			int quantity1=Integer.parseInt(quantity);
			
			String price=request.getParameter("price");
			if(price==null) {
				price="0";
			}
			double price1=Double.parseDouble(price);
			
			String total_price1=request.getParameter("total_price");
			if(total_price1 == null) {
				System.out.println("total_price is null");
			}
			int total_price=Integer.parseInt(total_price1);
			
			ProductBean product =new ProductBean();
			product.setProduct_name(product_name);
			product.setCategory_id(category_id);
			product.setSupplier_id(supplier_id);
			product.setQuantity(quantity1);
			product.setPrice(price1);
			product.setTotal_price(total_price);
			
			
			boolean status=service.saveProduct(product);
			if(status) {
                jsonResponse.put("status", "success");
                jsonResponse.put("message", "Product Saved");
            } else {
                jsonResponse.put("status", "error");
                jsonResponse.put("message", "Database Insert Failed");
            }
            out.print(gson.toJson(jsonResponse));
			break;
			
		case"logout":
			String username1=(String) session.getAttribute("user");
			if(username1!=null) {
				session.invalidate();
				jsonResponse.put("status","success");
			}
			else {
				jsonResponse.put("message", "session is null");
			}
			out.print(gson.toJson(jsonResponse));
			break;
			
		case"suppierList2":
			System.out.println("in controller");
			List<CategoryBean> categorylist=service.categorylist();
			System.out.println(categorylist);
			out.print(gson.toJson(categorylist));
			break;
			
		case"addSupplier":
			String sName=request.getParameter("supplierName");
			String sCNo=request.getParameter("supplierCNo");
			String sEmail=request.getParameter("supplierEmail");
			int categoryid=Integer.parseInt(request.getParameter("category_id"));
			
			System.out.println(categoryid);
			
			sbean.setName(sName);
			sbean.setContact(sCNo);
			sbean.setEmail(sEmail);
			sbean.setCategory_id(categoryid);
			
			res=service.addSupplier(res,sbean); 
			if(res.getMsg()!=null) {
				jsonResponse.put("status","success");
				jsonResponse.put("message", res.getMsg());
			}
			else {
				jsonResponse.put("message",res.getMsg());
			}
			out.print(gson.toJson(jsonResponse));
			break;
		
		case"addcategory":
			String category_Name=request.getParameter("category_Name");
			String category_desc=request.getParameter("category_desc");
			cbean.setCategory_Name(category_Name);
			cbean.setCategory_desc(category_desc);
			res=service.addcategory(res,cbean);
			if(res.getMsg()!=null) {
				jsonResponse.put("status", "success");
				jsonResponse.put("message", res.getMsg());
			}
			else {
				jsonResponse.put("message", res.getMsg());
			}
			out.print(gson.toJson(jsonResponse));
			break;
			
			// switch (action) च्या आत हे जोडा:

		case "ProductList":
		    List<ProductBean> list = service.getAllProducts(); // ही मेथड Service/Dao मध्ये बनवा
		    out.print(gson.toJson(list));
		    break;

		case "DeleteProduct":
			String id1 = request.getParameter("id");
			int id = Integer.parseInt(id1);
			System.out.println(id);
			boolean isDeleted = service.deleteProduct(id);
			if (isDeleted) {
				jsonResponse.put("status", "success");
				jsonResponse.put("message", "Deleted");
			} else {
				jsonResponse.put("status", "error");
				jsonResponse.put("message", "Failed");
			}

			out.print(gson.toJson(jsonResponse));
			break;

		case "GetProductById":
			int get_id = Integer.parseInt(request.getParameter("product_id"));
			ProductBean pBean = service.getProductById(get_id);
			out.print(gson.toJson(pBean));
			break;
			
		case "GetDashboardStats":
			DBoardstatus=service.GetDashboardStats(DBoardstatus);
			out.print(gson.toJson(DBoardstatus));
			break;

		// 2.Update Data
		case "UpdateProduct":
			int up_id = Integer.parseInt(request.getParameter("product_id"));
			String up_name = request.getParameter("product_name");
			int up_cat = Integer.parseInt(request.getParameter("category_id"));
			int up_sup = Integer.parseInt(request.getParameter("supplier_id"));
			String up_qty_str = request.getParameter("quantity");
			int up_qty = (up_qty_str != null) ? Integer.parseInt(up_qty_str) : 0;

			String up_price_str = request.getParameter("price");
			double up_price = (up_price_str != null) ? Double.parseDouble(up_price_str) : 0.0;

			// Bean तयार करणे
			ProductBean updateBean = new ProductBean();
			updateBean.setProduct_id(up_id);
			updateBean.setProduct_name(up_name);
			updateBean.setCategory_id(up_cat);
			updateBean.setSupplier_id(up_sup);
			updateBean.setQuantity(up_qty);
			updateBean.setPrice(up_price);

			// Service ला कॉल करणे (Dao मध्ये UPDATE query हवी)
			boolean upStatus = service.updateProduct(updateBean);

			if (upStatus) {
				jsonResponse.put("status", "success");
				jsonResponse.put("message", "Product Updated Successfully");
			} else {
				jsonResponse.put("status", "error");
				jsonResponse.put("message", "Failed to Update");
			}
			out.print(gson.toJson(jsonResponse));
			break;
 
		default:
			jsonResponse.put("status", "error");
			jsonResponse.put("message", "Unknown Action");
			break;
		}
		out.flush();
        }
		else {
			System.out.println("action is empty");
		}
	}

}
