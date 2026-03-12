<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%
    String usesrname=(String) session.getAttribute("user");
    	if (usesrname == null) {
    		response.sendRedirect("index.jsp");
    		return;
    	}
    %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Add Supplier | Inventory MS</title>

<link rel="stylesheet" href="css/products.css">
<script src="js/angularjs.js"></script>
<script src="js/supplier.js"></script>
</head>
<body ng-app="supplier" ng-controller="suppliercontroller">
<div class="form-container">
		<h2>Add Supplier</h2>
		
		<div class="form-group">
			<label>category</label> <select ng-model="supplier.category_id"
				ng-options="c.category_id as c.category_name for c in categorylist">
				<option value="">-- Select Category --</option>
			</select>
		</div>

		<div class="form-group">
			<label>Supplier Name</label> <input type="text"
				ng-model="supplier.supplier_name" placeholder="Enter Supplier Name">
		</div>
		
		<div class="form-group">
			<label>Supplier Contact No</label> <input type="text"
				ng-model="supplier.supplier_CNo" placeholder="Enter Supplier Contact No">
		</div>
		
		<div class="form-group">
			<label>Supplier Email</label> <input type="text"
				ng-model="supplier.supplier_email" placeholder="Enter Supplier Email">
		</div>


		<button type="button" ng-click="addSupplier()">Add Supplier</button><br>

		<div class="form-group">
			<h3 style="text-align: center">
				<a href="dashboard.jsp">Home Page</a>
			</h3>
		</div>
	</div>

</body>
</html>