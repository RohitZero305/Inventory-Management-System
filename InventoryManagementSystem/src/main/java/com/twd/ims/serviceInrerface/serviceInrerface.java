package com.twd.ims.serviceInrerface;

import java.sql.SQLException;
import java.util.List;

import com.twd.ims.bean.CategoryBean;
import com.twd.ims.bean.DashboardBean;
import com.twd.ims.bean.ProductBean;
import com.twd.ims.bean.SupplierBean;
import com.twd.ims.bean.addSupplier;
import com.twd.ims.bean.addcategory;
import com.twd.ims.bean.serverResponse;

public interface serviceInrerface {

	boolean loginadmin(String username, String password);

	List<CategoryBean> getAllCategories();

	List<SupplierBean> getAllSuppliers();

	boolean saveProduct(ProductBean product);

	serverResponse addSupplier(serverResponse res, addSupplier sbean);

	serverResponse addcategory(serverResponse res, addcategory cbean);

	List<ProductBean> getAllProducts();

	boolean deleteProduct(int id);

	ProductBean editProduct(int id, ProductBean pbean);

	boolean updateProduct(ProductBean updateBean);

	ProductBean getProductById(int get_id);

	List<CategoryBean> categorylist();

	DashboardBean GetDashboardStats(DashboardBean dBoardstatus);



}
