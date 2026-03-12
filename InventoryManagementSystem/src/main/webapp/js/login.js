var app = angular.module('loginApp', []);

app.controller('loginCtrl', function($scope, $http, $window) {
    
    $scope.user = {
        username: "",
        password: ""
    };

    $scope.doLogin = function() {
        if (!$scope.user.username || !$scope.user.password) {
            alert("Please enter both username and password.");
            return;
        }

        // FIXED: Changed "InventoryController" to "LoginController"
        $http({
			method :"POST",
			url : "LoginController", 
			params:{
				action:"login",
				username :$scope.user.username,
				password :$scope.user.password,
				}
		}).then(function success(response) {
            
            if (response.data.status === "success") {
                $window.location.href = 'dashboard.jsp';
            } else {
                alert("Login Failed: " + response.data.message);
            }
            
        }, function error(response) {
            console.error("System Error:", response);
            alert("Server connection failed. Check console for details.");
        });
    };
	$scope.logout= function(){
		$http({
			method:"post",
			url:"LoginController",
			params:{
				action:"logout"
			}
		}).then(function success(response){
			if(response.data.status === "success"){
				$window.location.href='index.jsp';
			}else{
				alert("logout fail "+ response.data.message);
			}
		},function error(response){
			alert("logout fail... "+ response.data.message);
		});
	};
	$scope.init=function(){
	    $http({
			method:"POST",
			url:"LoginController",
			params:{
				action:"GetDashboardStats"
			}
		}).then(function success(response){
				$scope.stats=response.data;
		});
	};
	$scope.init();
	
	
	// Customer 
	
	
	$scope.createAccount=function (){
		$http({
			method:"POST",
			url:"CustomerController",
			params:{
				action:"CustomerRegistration",
				customer_fname:$scope.customer.customer_fname,
				customer_lname:$scope.customer.customer_lname,
				customer_email:$scope.customer.customer_email,
				customer_phoneNo:$scope.customer.customer_phoneNo,
				customer_password:$scope.customer.customer_password,
				customer_re_password:$scope.customer.customer_re_password,
			}
			
		}).then(function success(response){
			if(response.data.success==="success"){
				alert(response.data.res);
			}else{
		     	alert(response.data.res);
			}
		}, function error(response){
			alert("System Error "+response);
			console.error("system error"+response);
		});
	};
	
	
});


