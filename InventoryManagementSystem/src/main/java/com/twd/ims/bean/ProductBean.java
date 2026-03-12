package com.twd.ims.bean;

public class ProductBean {
	private int Product_id;
    private String product_name;
    private int quantity;
    private double price;
    private int category_id;
    private int supplier_id;
    
    private int total_price;

    private String category_name;
    private String supplier_name;
    // Getters and Setters
    
    public int getProduct_id() {return Product_id;}
    public String getCategory_name() {
		return category_name;
	}
	public void setCategory_name(String category_name) {
		this.category_name = category_name;
	}
	public String getSupplier_name() {
		return supplier_name;
	}
	public void setSupplier_name(String supplier_name) {
		this.supplier_name = supplier_name;
	}
	public int getTotal_price() {
		return total_price;
	}
	public void setTotal_price(int total_price) {
		this.total_price = total_price;
	}
	public void setProduct_id(int product_id) {Product_id = product_id;}
    public String getProduct_name() { return product_name; }
	public void setProduct_name(String product_name) { this.product_name = product_name; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getCategory_id() { return category_id; }
    public void setCategory_id(int category_id) { this.category_id = category_id; }
    public int getSupplier_id() { return supplier_id; }
    public void setSupplier_id(int supplier_id) { this.supplier_id = supplier_id; }
}
