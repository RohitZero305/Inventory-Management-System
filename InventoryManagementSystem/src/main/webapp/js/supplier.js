var app = angular.module("supplier", []);

app.controller("suppliercontroller",function($scope,$http){
	
	$scope.init=function(){
		$http({
			method:"post",
			url:"LoginController",
			params:{
				action:"suppierList2"	
			}
		}).then(function success(response){
			$scope.categorylist=response.data;
		},function error(response){
			alert("error "+response);
		});
	};
	$scope.init();
	
	$scope.addSupplier = function(){
		
		if(!$scope.supplier.supplier_name || !$scope.supplier.supplier_CNo || !$scope.supplier.supplier_email) {
		    alert("Please fill in all required fields.");
		    return;
		}
		$http({
			method:"post",
			url:"LoginController",
			params:{
				action : "addSupplier",
				supplierName:$scope.supplier.supplier_name,
				supplierCNo:$scope.supplier.supplier_CNo,
				supplierEmail:$scope.supplier.supplier_email,
				category_id:$scope.supplier.category_id			
			}
		}).then(function success(response){
			if(response.data.status === "success"){
				alert(response.data.message);
			}
		},function error(response){
			console.error("system error "+response.data.message);
		});
	};
	
});