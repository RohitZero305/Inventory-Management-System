var app = angular.module("showProduct", []);

// --- 1. Pagination साठी Custom Filter ---
app.filter('startFrom', function() {
    return function(input, start) {
        if (!input || !input.length) 
        { 
			return; 
		}
        start = +start; // string to int conversion
        return input.slice(start);
    }
});

app.controller("showProductCtrl", function($scope, $http, $window) {
    
    $scope.products = [];
    
    // --- 2. Pagination Variables ---
    $scope.currentPage = 0;
    $scope.pageSize = 5; // एका पेजवर किती रेकॉर्ड्स दिसावेत (5, 10, etc.)

    // --- 3. Load Data ---
    $scope.init = function() {
        $http({
            method: "POST",
            url: "LoginController",
            params: { action: "ProductList" }
        }).then(function(response) {
            $scope.products = response.data;
        });
    };

    // --- 4. Total Pages Calculation ---
    $scope.numberOfPages = function() {
        return Math.ceil($scope.products.length / $scope.pageSize);
    };

    // --- 5. Edit & Delete Functions (Same as before) ---
    $scope.editProduct = function(productId) {
        $window.location.href = "products.jsp?id=" + productId;
    };

    $scope.deleteProduct = function(productId) {
        if(confirm("Are you sure?")) {
            $http({
                method: "POST",
                url: "LoginController",
                params: { action: "DeleteProduct", id: productId }
            }).then(function(response) {
                if (response.data.status === "success") {
                    $scope.init();
                }
            });
        }
    };


    // Call init function
    $scope.init();
});













/*	$scope.editProduct = function(editid){
		var name= $scope.product.product_name;
		alert("name= "+name);
		$http({
			method:"post",
			url:"LoginController",
			params:{
				action:"editProduct",
				editid:editid
			}
		}).then(function success(response){
			if(response.data.status==="success"){
				$scope.editdata=response.data;
				$window.location.href="products.jsp";
			}
		},function error(error){
			alert("error"+error);
		});
	};*/


/*var app = angular.module("showProduct", []);
app.controller("showProductCtrl", function($scope, $http, $window) {
    
    $scope.products = [];

    // 1. Load All Products on Page Load
    $scope.init = function() {
        $http({
            method: "POST",
            url: "LoginController", // तुमचा Servlet URL
            params: {
                action: "ProductList" // Java मध्ये ही case बनवावी लागेल
            }
        }).then(function(response) {
            $scope.products = response.data; // List of Products
        }, function(error) {
            console.error("Error fetching data:", error);
        });
    };

    // 2. Delete Product Function
    $scope.deleteProduct = function(productId) {
        var confirmDelete = $window.confirm("Are you sure you want to delete this product?");
        if (confirmDelete) {
            $http({
                method: "POST",
                url: "LoginController",
                params: {
                    action: "DeleteProduct",
                    id: productId
                }
            }).then(function(response) {
                if (response.data.status === "success") {
                    alert("Product Deleted Successfully");
                    $scope.init(); // Refresh the table
                } else {
                    alert("Delete Failed");
                }
            }, function(error) {
                alert("Server Error",error);
            });
        }
    };*/
    

