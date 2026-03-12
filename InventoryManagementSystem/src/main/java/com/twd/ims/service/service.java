package com.twd.ims.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.twd.ims.DBConnectioin.DBConnection;
import com.twd.ims.bean.CategoryBean;
import com.twd.ims.bean.DashboardBean;
import com.twd.ims.bean.ProductBean;
import com.twd.ims.bean.SupplierBean;
import com.twd.ims.bean.serverResponse;
import com.twd.ims.dao.LoginDao;
import com.twd.ims.dao.ProductDao;
import com.twd.ims.serviceInrerface.serviceInrerface;
import com.twd.ims.bean.addcategory;

public class service implements serviceInrerface {
	LoginDao loginDao = new LoginDao();
	ProductDao dao =new ProductDao();
	@Override
	public boolean loginadmin(String username, String password) {
		
		return loginDao.loginadmin(username,password);
	}
	@Override
	public List<CategoryBean> getAllCategories() {
		return dao.getAllCategories();
	}
	@Override
	public List<SupplierBean> getAllSuppliers() {
		return dao.getAllSuppliers();
	}
	@Override
	public boolean saveProduct(ProductBean product) {
		
		return dao.saveProduct(product);
	}
	@Override
	public serverResponse addSupplier(serverResponse res, com.twd.ims.bean.addSupplier sbean) {
		String sql="select supplier_name from supplier_master where supplier_name=?";
		ResultSet rs=null;
		try(Connection con =DBConnection.dbconnection()){
			PreparedStatement ps=con.prepareStatement(sql);
			int i=1;
			ps.setString(i++, sbean.getName());
			rs=ps.executeQuery();
			if(rs.next()) {
				res.setMsg("Supplier Name allredy exists");
			}
			else {
				res=dao.addSupplier(res,sbean,con);
			}
			rs.close();
			con.close();
		} catch (SQLException e) {
			System.out.println("error in service"+e);
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
	}
	@Override
	public serverResponse addcategory(serverResponse res,addcategory  cbean) {
		String sql="select category_name from category_master where category_name=?";
		ResultSet rs=null;
		try(Connection con=DBConnection.dbconnection()) {
			PreparedStatement ps=con.prepareStatement(sql);
			int i=1;
			ps.setString(i++, cbean.getCategory_Name());
			rs=ps.executeQuery();
			if(rs.next()) {
				res.setMsg("Category allredy exists");
			}
			else {
				res=dao.addcategory(res,cbean,con);
				
			}
		} catch (Exception e) {
			System.out.println("service"+e);
			// TODO: handle exception
		}
		return res;
	}
	@Override
	public List<ProductBean> getAllProducts() {
		
		return dao.getAllProducts();
	}
	@Override
	public boolean deleteProduct(int id) {
		// TODO Auto-generated method stub
		return dao.deleteProduct(id);
	}
	@Override
	public ProductBean editProduct(int id, ProductBean pbean) {
		// TODO Auto-generated method stub
		return dao.editProduct(id,pbean);
	}
	@Override
	public boolean updateProduct(ProductBean updateBean) {
		// TODO Auto-generated method stub
		return dao.updateProduct(updateBean);
	}
	@Override
	public ProductBean getProductById(int get_id) {
		// TODO Auto-generated method stub
		return dao.getProductById(get_id);
	}
	@Override
	public List<CategoryBean> categorylist() {
		System.out.println("in service");
		return dao.categorylist();
	}
	@Override
	public DashboardBean GetDashboardStats(DashboardBean dBoardstatus) {
		
		return dao.GetDashboardStats(dBoardstatus);
	}


}
