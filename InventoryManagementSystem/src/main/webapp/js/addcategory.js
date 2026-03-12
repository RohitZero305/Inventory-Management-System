var app=angular.module("addcategoryapp",[]);
//alert("ok");
app.controller("addcategorycontroller", function($scope,$http,$window){
	$scope.addcategory= function(){
		$http({
			method:"post",
			url:"LoginController",
			params:{
				action:"addcategory",
				category_Name:$scope.category.category_name,
				category_desc:$scope.category.category_desc,
			}
		}).then(function success(response){
			if(response.data.status === "success"){
				alert(response.data.message)
				$scope.category={};
			}
		},function error(response){
			console.error("server error ",error)
		});
	};
});