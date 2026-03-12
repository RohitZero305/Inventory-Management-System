<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Inventory OS | Next Gen Management</title>

<link
	href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap"
	rel="stylesheet">
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
<script src="js/angularjs.js"></script>
<script src="js/login.js"></script>
<link rel="stylesheet" href="css/login.css">

<style>

</style>
</head>
<body ng-app="loginApp" ng-controller="loginCtrl">

	<nav class="navbar navbar-expand-lg sticky-top">
		<div class="container">
			<a class="navbar-brand" href="#"> <i
				class="fa-solid fa-layer-group me-2"></i> IMS<span
				style="color: #2d3748;">Portal</span>
			</a>
			<button class="navbar-toggler" type="button"
				data-bs-toggle="collapse" data-bs-target="#navbarNav">
				<span class="navbar-toggler-icon"></span>
			</button>
			<div class="collapse navbar-collapse" id="navbarNav">
				<ul class="navbar-nav ms-auto align-items-center">
					<li class="nav-item me-3"><a
						class="nav-link text-dark fw-medium" href="#">Documentation</a></li>
					<li class="nav-item me-3"><a
						class="nav-link text-dark fw-medium" href="#">Support</a></li>
					<li class="nav-item"><span
						class="badge bg-soft-primary text-primary px-3 py-2 rounded-pill"
						style="background: #ebf4ff; color: #5a67d8;">v2.4 Live</span></li>
				</ul>
			</div>
		</div>
	</nav>

	<section class="hero-section">
		<div class="shape shape-1"></div>
		<div class="shape shape-2"></div>

		<div class="container position-relative" style="z-index: 1;">
			<div class="row align-items-center">
				<div class="col-lg-6 mb-5 mb-lg-0">
					<div class="d-inline-block px-3 py-1 mb-3 rounded-pill"
						style="background: #f3f4f6; color: #4b5563; font-size: 0.85rem; font-weight: 500;">
						<i class="fa-solid fa-bolt text-warning me-1"></i> New System
						Update Available
					</div>
					<h1 class="hero-title">
						Control your stock,<br> <span>Empower your business.</span>
					</h1>
					<p class="hero-subtitle">Seamlessly manage suppliers, track
						inventory in real-time, and generate powerful reports with the
						all-new IMS Portal.</p>
					<div class="d-flex gap-3">
						<button class="btn btn-outline-dark px-4 py-2 rounded-3 fw-medium">View
							Features</button>
					</div>
				</div>

				<div class="col-lg-5 ms-auto">
					<div class="bg-white p-4 rounded-4 shadow-lg border border-light">
						<h5 class="fw-bold mb-4 text-dark">Select Login Portal</h5>

						<div class="login-card-selector" data-bs-toggle="modal"
							data-bs-target="#adminModal">
							<div class="d-flex align-items-center justify-content-between">
								<div>
									<div class="icon-box icon-admin">
										<i class="fa-solid fa-user-shield"></i>
									</div>
									<h6 class="fw-bold mb-1">Administrator</h6>
									<small class="text-muted">Full system access & settings</small>
								</div>
								<i class="fa-solid fa-chevron-right text-muted"></i>
							</div>
						</div>

						<div class="login-card-selector" data-bs-toggle="modal"
							data-bs-target="#userModal">
							<div class="d-flex align-items-center justify-content-between">
								<div>
									<div class="icon-box icon-user">
										<i class="fa-solid fa-user-tag"></i>
									</div>
									<h6 class="fw-bold mb-1">Customer Member</h6>
									<small class="text-muted">Inventory entry & reports</small>
								</div>
								<i class="fa-solid fa-chevron-right text-muted"></i>
							</div>
						</div>

					</div>
				</div>
			</div>
		</div>
	</section>

	<div class="modal fade" id="adminModal" tabindex="-1"
		aria-hidden="true">
		<div class="modal-dialog modal-dialog-centered">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title fw-bold">Admin Login</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
				<div class="modal-body p-4">
					<form ng-submit="doLogin()">
						<input type="hidden" name="action" value="adminLogin">

						<div class="form-floating mb-3">
							<input type="text" class="form-control" id="adminId"
								ng-model="user.username" placeholder="Admin ID" required>
							<label for="adminId">Enter Admin Name</label>
						</div>
						<div class="form-floating mb-4">
							<input type="password" class="form-control" id="adminPass"
								ng-model="user.password" placeholder="Password" required>
							<label for="adminPass">Enter Password</label>
						</div>

						<button type="submit" class="btn btn-gradient w-100">Access
							Dashboard</button>
					</form>
				</div>
			</div>
		</div>
	</div>

	<div class="modal fade" id="userModal" tabindex="-1" aria-hidden="true">
		<div class="modal-dialog modal-dialog-centered">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title fw-bold">Customer Portal</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
				<div class="modal-body p-4">

					<div class="form-toggle-container">
						<div class="toggle-bg" id="toggleBg"></div>
						<button class="toggle-btn active" id="loginBtn"
							onclick="showLogin()">Login</button>
						<button class="toggle-btn" id="registerBtn"
							onclick="showRegister()">Register</button>
					</div>

					<div id="loginForm" class="form-section show">
						<form action="LoginController" method="POST">
							<input type="hidden" name="action" value="userLogin">

							<div class="form-floating mb-3">
								<input type="text" class="form-control" id="userId"
									name="username" placeholder="name@company.com" required>
								<label for="userId">Email Address</label>
							</div>
							<div class="form-floating mb-4">
								<input type="password" class="form-control" id="userPass"
									name="password" placeholder="Password" required> <label
									for="userPass">Password</label>
							</div>

							<button type="submit" class="btn btn-gradient w-100"
								style="background: linear-gradient(135deg, #FF6B6B 0%, #EE5D5D 100%);">Login
								to Portal</button>
						</form>
					</div>
					
					<!-- Customer Registration -->
					
					<div id="registerForm" class="form-section">
						<form
							onsubmit="return validatePassword()">
							<input type="hidden" name="action" value="userRegister">

							<div class="row">
								<div class="col-md-6 mb-3">
									<div class="form-floating">
										<input type="text" class="form-control" 
										ng-model="customer.customer_fname"
											placeholder="First Name" required> <label>First
											Name</label>
									</div>
								</div>
								<div class="col-md-6 mb-3">
									<div class="form-floating">
										<input type="text" class="form-control" 
										ng-model="customer.customer_lname"
											placeholder="Last Name" required> <label>Last
											Name</label>
									</div>
								</div>
							</div>

							<div class="form-floating mb-3">
								<input type="email" class="form-control" 
								ng-model="customer.customer_email"
									placeholder="Email" required> <label>Email
									Address</label>
							</div>

							<div class="form-floating mb-3">
								<input type="text" class="form-control" 
								ng-model="customer.customer_phoneNo"
									placeholder="Phone" required> <label>Phone
									Number</label>
							</div>

							<div class="form-floating mb-3">
								<input type="password" class="form-control" id="regPassword"
									ng-model="customer.customer_password"
									 placeholder="Password" required> <label>Create
									Password</label>
							</div>

							<div class="form-floating mb-4">
								<input type="password" class="form-control" id="confirmPassword"
									ng-model="customer.customer_re_password" 
									placeholder="Confirm Password" required>
								<label>Re-enter Password</label>
							</div>

							<button type="submit" class="btn btn-gradient w-100"
								style="background: linear-gradient(135deg, #48c6ef 0%, #6f86d6 100%);"
								ng-click="createAccount()"
								>Create
								Account</button>
						</form>
					</div>
				</div>
			</div>
		</div>
	</div>

	<footer class="text-center py-4 bg-white border-top">
		<small class="text-muted">&copy; 2026 IMS Portal. Secure
			System.</small>
	</footer>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

	<script>
        function showLogin() {
            document.getElementById('loginForm').classList.add('show');
            document.getElementById('registerForm').classList.remove('show');
            document.getElementById('toggleBg').style.transform = 'translateX(0)';
            document.getElementById('loginBtn').classList.add('active');
            document.getElementById('registerBtn').classList.remove('active');
        }

        function showRegister() {
            document.getElementById('loginForm').classList.remove('show');
            document.getElementById('registerForm').classList.add('show');
            // Move background to the right
            document.getElementById('toggleBg').style.transform = 'translateX(100%)'; 
            document.getElementById('registerBtn').classList.add('active');
            document.getElementById('loginBtn').classList.remove('active');
        }
    </script>
</body>
</html>