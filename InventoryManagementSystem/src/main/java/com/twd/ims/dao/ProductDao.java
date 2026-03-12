package com.twd.ims.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.twd.ims.DBConnectioin.DBConnection;
import com.twd.ims.bean.CategoryBean;
import com.twd.ims.bean.DashboardBean;
import com.twd.ims.bean.ProductBean;
import com.twd.ims.bean.SupplierBean;
import com.twd.ims.bean.addSupplier;
import com.twd.ims.bean.addcategory;
import com.twd.ims.bean.serverResponse;

public class ProductDao {

	public List<CategoryBean> getAllCategories() {
		List<CategoryBean> list=new ArrayList<>();
		String sql1="SELECT category_id, category_name FROM category_master";
		try(Connection con =DBConnection.dbconnection()){
			PreparedStatement ps=con.prepareStatement(sql1);
			ResultSet rs=ps.executeQuery();
			
			while(rs.next()) {
				list.add(new CategoryBean(rs.getInt("category_id"), rs.getString("category_name")));
			}
			rs.close();
		} catch (SQLException e) {
			System.out.println(e);
			e.printStackTrace();
		}
		return list;
	}

	public List<SupplierBean> getAllSuppliers() {
		List<SupplierBean> list=new ArrayList<>();
		String sql2="SELECT supplier_id, supplier_name FROM supplier_master";
		try(Connection con=DBConnection.dbconnection()){
			PreparedStatement ps=con.prepareStatement(sql2);
			ResultSet rs=ps.executeQuery();
			
			while(rs.next()) {
				list.add(new SupplierBean(rs.getInt("supplier_id"), rs.getString("supplier_name")));
			}
			rs.close();
		} catch (SQLException e) {
			System.out.println(e);
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		return list;
	}

	public boolean saveProduct(ProductBean product) {
        String sql = "INSERT INTO product_inventory (active, total_price, product_name, quantity, price, category_id, supplier_id) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.dbconnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
        	int i=1;
        	ps.setString(i++,"a");
        	ps.setInt(i++, product.getTotal_price());
            ps.setString(i++, product.getProduct_name());
            ps.setInt(i++, product.getQuantity());
            ps.setDouble(i++, product.getPrice());
            ps.setInt(i++, product.getCategory_id());
            ps.setInt(i++, product.getSupplier_id());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
        	System.out.println(e);
            e.printStackTrace();
            return false;
        }
	}

	public serverResponse addSupplier(serverResponse res, addSupplier sbean, Connection con) {
		String sql2="insert into supplier_master(category_id,supplier_name,contact_no,email) values(?,?,?,?)";
		try(PreparedStatement ps1=con.prepareStatement(sql2)){
			int i2=1;
			ps1.setInt(i2++, sbean.getCategory_id());
			ps1.setString(i2++, sbean.getName());
			ps1.setString(i2++, sbean.getContact());
			ps1.setString(i2++, sbean.getEmail());
			
			int n=ps1.executeUpdate();
		    if(n>0) {			
		    	res.setMsg("supplier added successfully....");
		    }
		} catch (SQLException e) {
			System.out.println("error in dao"+e);
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
	}

	public serverResponse addcategory(serverResponse res, addcategory cbean, Connection con) {
	    String sql1="insert into category_master(category_name,category_desc) values(?,?)";
		try(PreparedStatement ps=con.prepareStatement(sql1)) {
			int i=1;
			ps.setString(i++, cbean.getCategory_Name());
			ps.setString(i++, cbean.getCategory_desc());
			int n=ps.executeUpdate();
			if(n>0) {
				res.setMsg("category added....");
			}
			else {
				res.setMsg("fail to add....");
			}
		} catch (Exception e) {
			System.out.println("error in dao.."+e);
			// TODO: handle exception
		}
		return res;
	}

	public List<ProductBean> getAllProducts() {
		List<ProductBean> list = new ArrayList<>();

// --- जुनी Query काढून ही नवीन JOIN Query टाका ---
		String sql = "SELECT p.product_id, p.product_name, p.quantity, p.price, " 
		           + "c.category_name, s.supplier_name "
		           + "FROM product_inventory p " 
		           + "JOIN category_master c ON p.category_id = c.category_id "
		           + "JOIN supplier_master s ON p.supplier_id = s.supplier_id " 
		           + "WHERE p.active = 'a' "
		           + "ORDER BY p.product_id DESC";

		try {
			Connection con = DBConnection.dbconnection();
			PreparedStatement ps = con.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				ProductBean p = new ProductBean();

				p.setProduct_id(rs.getInt("product_id"));
				p.setProduct_name(rs.getString("product_name"));
				p.setQuantity(rs.getInt("quantity"));
				p.setPrice(rs.getDouble("price"));

				p.setCategory_name(rs.getString("category_name"));
				p.setSupplier_name(rs.getString("supplier_name"));

				list.add(p);
			}
			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	public boolean deleteProduct(int id) {
		boolean status = false;
        try (Connection con = DBConnection.dbconnection()) {
            PreparedStatement ps = con.prepareStatement("update product_inventory set active='d' WHERE product_id = ?");
            ps.setInt(1, id);
            
            int val = ps.executeUpdate();
            if(val > 0) {
                status = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
	}

	public ProductBean editProduct(int id, ProductBean pbean) {
		
		try(Connection con = DBConnection.dbconnection()) {
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		return pbean;
	}

	public boolean updateProduct(ProductBean product) {
		boolean status = false;
        try {
            Connection con = DBConnection.dbconnection();
            
            String sql = "UPDATE product_inventory SET product_name=?, category_id=?, supplier_id=?, quantity=?, price=? WHERE product_id=?";
            System.out.println(" product id= "+product.getProduct_id());
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, product.getProduct_name());
            ps.setInt(2, product.getCategory_id());
            ps.setInt(3, product.getSupplier_id());
            ps.setInt(4, product.getQuantity());
            ps.setDouble(5, product.getPrice());
            ps.setInt(6, product.getProduct_id()); // WHERE condition

            int val = ps.executeUpdate();
            if(val > 0) {
                status = true;
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
	}

	public ProductBean getProductById(int get_id) {
		ProductBean p = null;
        try {
            Connection con = DBConnection.dbconnection();
            // Table Name: product_inventory
            String sql = "SELECT * FROM product_inventory WHERE product_id = ?";
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, get_id);
            
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                p = new ProductBean();
                p.setProduct_id(rs.getInt("product_id"));
                p.setProduct_name(rs.getString("product_name"));
                p.setCategory_id(rs.getInt("category_id"));
                p.setSupplier_id(rs.getInt("supplier_id"));
                p.setQuantity(rs.getInt("quantity"));
                p.setPrice(rs.getDouble("price"));
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return p;
	}
	public List<CategoryBean> categorylist() {
		System.out.println("in dao");
		List <CategoryBean> list=new ArrayList<>();
		String sql="select category_id,category_name from category_master";
		ResultSet rs=null;
		try(Connection  con=DBConnection.dbconnection()){
			PreparedStatement ps=con.prepareStatement(sql);
			rs=ps.executeQuery();
			while(rs.next()) {
				String cname=rs.getString("category_name");
				int cid=rs.getInt("category_id");
				list.add(new CategoryBean(cid,cname));
			}
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		return list;
	}

	public DashboardBean GetDashboardStats(DashboardBean dBoardstatus) {
		try (Connection con = DBConnection.dbconnection()) {
	        
	        // 1. Total Products & Stock Value
	        String sql1 = "SELECT COUNT(*) as cnt, SUM(quantity) as qty, SUM(price * quantity) as val FROM product_inventory WHERE active='a'";
	        PreparedStatement ps1 = con.prepareStatement(sql1);
	        ResultSet rs1 = ps1.executeQuery();
	        if (rs1.next()) {
	        	dBoardstatus.setTotalProducts(rs1.getInt("cnt"));
	        	dBoardstatus.setTotalQty(rs1.getInt("qty"));
	        	dBoardstatus.setTotalValue(rs1.getDouble("val"));
	        }

	        // 2. Total Suppliers
	        String sql2 = "SELECT COUNT(*) FROM supplier_master";
	        PreparedStatement ps2 = con.prepareStatement(sql2);
	        ResultSet rs2 = ps2.executeQuery();
	        if (rs2.next()) {
	        	dBoardstatus.setTotalSuppliers(rs2.getInt(1));
	        }

	        // 3. Total Categories
	        String sql3 = "SELECT COUNT(*) FROM category_master";
	        PreparedStatement ps3 = con.prepareStatement(sql3);
	        ResultSet rs3 = ps3.executeQuery();
	        if (rs3.next()) {
	        	dBoardstatus.setTotalCategories(rs3.getInt(1));
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return dBoardstatus;
	}

}


















