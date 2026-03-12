<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%--     <%
    String username = (String) session.getAttribute("user");
    if (username == null) {
    	response.sendRedirect("index.jsp");
    	return;
    }
    %> --%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<link rel="stylesheet" href="css/products.css">
<title>Add Category || Inventory MS</title>
<script src="js/angularjs.js"></script>
<script src="js/addcategory.js"></script>
</head>
<body ng-app="addcategoryapp" ng-controller="addcategorycontroller">
	<div class="form-container">
		<h2>Add Category</h2>

		<div class="form-group">
			<label> Category Name</label> <input type="text"
				ng-model="category.category_name" placeholder="Enter category name">
		</div>

		<div class="form-group">
			<label>Enter Category Desc</label> <input type="text"
				ng-model="category.category_desc" placeholder="Enter catagory desc">
		</div>

		<button type="button" ng-click="addcategory()">Add Category</button><br>
		
		<div class="form-group">
			<h3 style="text-align: center">
				<a href="dashboard.jsp">Home Page</a>
			</h3>
		</div>

	</div>
</body>
</html>