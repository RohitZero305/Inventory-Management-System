<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%
    // 1. Session Check (Security)
    // If user is not logged in, redirect to login page
    if (session.getAttribute("user") == null) {
        response.sendRedirect("index.jsp");
        return;
    }
    String username = (String) session.getAttribute("user");
%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Dashboard | Inventory MS</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
<link rel="stylesheet" href="css/dashboard.css">

<script src="js/angularjs.js"></script>
<script src="js/login.js"></script>
</head>
<body ng-app="loginApp" ng-controller="loginCtrl" >

	<div class="d-flex">

		<div class="sidebar"   >
			<div class="brand">
				<i class="fa-solid fa-boxes-stacked"></i> IMS Admin
			</div>
			<nav class="nav flex-column mt-4">
				<a href="dashboard.jsp" class="active"><i class="fa-solid fa-gauge"></i> Dashboard</a> 
					<a href="products.jsp"><i class="fa-solid fa-box-open"></i>Add Products</a> 
					<a href="showproduct.jsp"><i class="fa-solid fa-box-open"></i>Show Products</a> 
					<a href="addcategory.jsp"><i class="fa-solid fa-box-open"></i>Add Category</a> 
					<a href="addsupplier.jsp"><i class="fa-solid fa-box-open"></i>Add Supplier</a> 
					<a href="#"><i class="fa-solid fa-clipboard-list"></i> Orders</a> 
					<a href="#"><i class="fa-solid fa-users"></i> Customers</a> 
					<a href="#"><i class="fa-solid fa-truck-fast"></i> Suppliers</a> 
					<a href="#"><i class="fa-solid fa-gear"></i> Settings</a> 
					<a href="javascript:void(0);" ng-click="logout()" class="mt-5 text-danger"><i class="fa-solid fa-right-from-bracket"></i> Logout</a>
			</nav>
		</div>

		<div class="content">

			<nav
				class="navbar top-navbar d-flex justify-content-between align-items-center">
				<h4 class="mb-0 text-dark">Dashboard Overview</h4>
				<div class="d-flex align-items-center gap-3">
					<span class="text-muted">Welcome, <strong><%= username %></strong></span>
					<img
						src="https://ui-avatars.com/api/?name=<%= username %>&background=0D8ABC&color=fff"
						class="rounded-circle" width="40" height="40" alt="Profile">
				</div>
			</nav>
			<!-- ---------------------------------------------------------------------------------------------------------- -->
			
			<div>
				<div class="container mt-5">

					<div class="row">
						<div class="col-md-3">
							<div class="card-box bg-blue">
								<h3>{{ stats.totalProducts }}</h3>
								<p>Total Products</p>
								<i class="fa-solid fa-box icon"></i>
							</div>
						</div>

						<div class="col-md-3">
							<div class="card-box bg-green">
								<h3>{{ stats.totalQty }}</h3>
								<p>Total Items in Stock</p>
								<i class="fa-solid fa-layer-group icon"></i>
							</div>
						</div>

						<div class="col-md-3">
							<div class="card-box bg-orange">
								<h3>{{ stats.totalSuppliers }}</h3>
								<p>Active Suppliers</p>
								<i class="fa-solid fa-truck icon"></i>
							</div>
						</div>

						<div class="col-md-3">
							<div class="card-box bg-red">
								<h3>₹ {{ stats.totalValue }}</h3>
								<p>Total Stock Value</p>
								<i class="fa-solid fa-indian-rupee-sign icon"></i>
							</div>
						</div>
					</div>

					<div class="mt-4">
						<a href="showproduct.jsp" class="btn btn-primary btn-lg">Manage
							Products</a> <a href="products.jsp"
							class="btn btn-outline-dark btn-lg">Add New Product</a>
					</div>
				</div>
			</div>
			<!-- -------------------------------------------------------------------------------------------------------------------- -->
		</div>
	</div>

</body>
</html>