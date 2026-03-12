<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Add Product | Inventory MS</title>

<link rel="stylesheet" href="css/products.css">
<script src="js/angularjs.js"></script>
<script src="js/product.js"></script>
</head>
<body ng-app="myApp" ng-controller="prodCtrl">

	<div class="form-container">
		<h2>Product Registration</h2>

		<div class="form-group">
			<label>Product Name</label> <input type="text"
				ng-model="product.product_name" 
				placeholder="Enter Product Name">
		</div>

		<div class="form-group">
			<label>Category </label> <select 
				ng-model="product.category_id"
				ng-options="c.category_id as c.category_name for c in categories">
				<option value="">-- Select Category --</option>
			</select>
		</div>

		<div class="form-group">
			<label>Supplier</label> <select 
				ng-model="product.supplier_id"
				ng-options="s.supplier_id as s.supplier_name for s in suppliers">
				<option value="">-- Select Supplier --</option>
			</select>
		</div>

		<div class="form-group">
			<label>Price</label> <input type="number" step="0.01"
				ng-model="product.price" 
				ng-change="total()" 
				placeholder="0.00">
		</div>

		<div class="form-group">
			<label>Quantity</label> <input type="number"
				ng-model="product.quantity" 
				ng-change="total()" 
				placeholder="0">
		</div>

		<div class="form-group">
			<label>Total</label> <input type="number" 
				ng-model="product.total"
				readonly>
		</div>

		<button type="button" 
				ng-click="saveProduct()">Save Product</button>
		<br>

		<div class="form-group">
			<h3 style="text-align: center">
				<a href="dashboard.jsp">Home Page</a><br><br>
				<a href="showproduct.jsp">Show Products</a>
			</h3>
		</div>
	</div>
</body>
</html>