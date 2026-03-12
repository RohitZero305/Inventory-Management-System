var app = angular.module("myApp", []);

app.controller("prodCtrl", function($scope, $http, $window) {
    
    // Initialize variables
    $scope.product = {};
    $scope.categories = [];
    $scope.suppliers = [];

    function getUrlParameter(name) {
        name = name.replace(/[\[]/, '\\[').replace(/[\]]/, '\\]');
        var regex = new RegExp('[\\?&]' + name + '=([^&#]*)');
        var results = regex.exec(location.search);
        return results === null ? '' : decodeURIComponent(results[1].replace(/\+/g, ' '));
    }

    $scope.init = function() {
        $http({
			method: "POST",
			url: "LoginController",
			params: { action: "ProductCategoryList" }
		}).then(function(response) {
            if(response.data) {
                $scope.categories = response.data.categories;
                $scope.suppliers = response.data.suppliers;
                var editId = getUrlParameter('id');
                if(editId) {
                    $scope.loadProductData(editId);
                }
            }
        }, function(error) {
            console.error("Error loading dropdown data:", error);
        });
    };

    $scope.loadProductData = function(id) {
        $http({
            method: "POST",
            url: "LoginController",
            params: {
                action: "GetProductById", 
                product_id: id
            }
        }).then(function(response) {
            $scope.product = response.data;
            $scope.total();
        }, function(error) {
            console.error("Error fetching product data:", error);
        });
    };

    // 2. Save / Update Function
	$scope.saveProduct = function() {
        // Validation
        if(!$scope.product.product_name || !$scope.product.category_id || !$scope.product.supplier_id) {
            alert("Please fill in all required fields.");
            return;
        }

        // --- ACTION DECISION: हे New आहे की Update? ---
        // जर product_id असेल तर 'UpdateProduct', नसेल तर 'AddProduct'

        var actionType = $scope.product.Product_id ? "UpdateProduct" : "AddProduct";

        // Sending Data
        $http({
            method: "POST",
            url: "LoginController",
            params: {
                action: actionType, // डायनॅमिक ॲक्शन
                
                // Update साठी ID लागतो
                product_id: $scope.product.Product_id, 
                
                product_name: $scope.product.product_name,
                category_id: $scope.product.category_id,
                supplier_id: $scope.product.supplier_id,
                quantity: $scope.product.quantity,
                price: $scope.product.price,
                total_price: $scope.product.total
            }
        }).then(function(response) {
            
            if(response.data.status === "success") {
                var msg = actionType === "UpdateProduct" ? "Product Updated Successfully!" : "Product Saved Successfully!";
                alert(msg);
                
                // काम झाल्यावर लिस्ट पेजवर परत जा
                $window.location.href = "showproduct.jsp"; 

            } else {
                alert("Failed: " + (response.data.message || "Unknown error"));
            }
        }, function(error) {
            console.error("Server Error:", error);
            alert("Server connection failed.");
        });
    };
		
    // Total Calculation
    $scope.total = function(){
        var qty = $scope.product.quantity ? parseFloat($scope.product.quantity) : 0;
        var price = $scope.product.price ? parseFloat($scope.product.price) : 0;
        
        $scope.product.total = price * qty ;
    }

    // Call Init
    $scope.init();
});