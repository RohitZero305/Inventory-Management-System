<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Product List | Inventory MS</title>
    
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link rel="stylesheet" href="css/show-product.css">
    
    <script href="js/angularjs.js"></script>
    <script href="js/show-product.js"></script>
</head>
<body ng-app="showProduct" ng-controller="showProductCtrl">

    <div class="content-container">
        <h2><i class="fa-solid fa-list"></i> Product List</h2>
        
		<div class="form-group">
			<h4 style="text-align: right">
				<button> <a href="dashboard.jsp">Home Page</a></button>
				<button><a href="products.jsp">Add Products</a></button>
			</h4>
		</div>

		<input type="text" class="search-box" ng-model="searchText" placeholder="Search product here...">

        <table class="table-custom">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Product Name</th>
                    <th>Category Name</th>
                    <th>Supplier Name</th>
                    <th>quantity</th>
                    <th>Price</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <tr ng-repeat="p in products | filter:searchText | startFrom:currentPage*pageSize | limitTo:pageSize">
                    <td>{{ p.Product_id }}</td>
                    <td>{{ p.product_name }}</td>

					<td>{{ p.category_name }}</td>
					<td>{{ p.supplier_name }}</td>

					<td>
                        <span class="badge bg-secondary">{{ p.quantity }}</span>
                    </td>
                    <td><p>$ {{ p.price }}</p></td>
                    <td>
                        <button class="btn-action btn-edit" title="Edit" 
                        	ng-click="editProduct(p.Product_id)">
                            <i class="fa-solid fa-pen"></i>
                        </button>
                        <button class="btn-action btn-delete" 
                        	ng-click="deleteProduct(p.Product_id)" 
                        	title="Delete">
                            <i class="fa-solid fa-trash"></i>
                        </button>
                    </td>
                </tr>
            </tbody>
        </table>
		<div style="margin-top: 15px; text-align: center;">

			<button class="btn btn-secondary btn-sm"
				ng-disabled="currentPage == 0" 
				ng-click="currentPage=currentPage-1">
				<i class="fa-solid fa-chevron-left"></i> Previous
			</button>

			<span style="margin: 0 10px; font-weight: bold;"> Page
				{{currentPage+1}} of {{numberOfPages()}} </span>

			<button class="btn btn-secondary btn-sm"
				ng-disabled="currentPage >= products.length/pageSize - 1"
				ng-click="currentPage=currentPage+1">
				Next <i class="fa-solid fa-chevron-right"></i>
			</button>

		</div>

		<div ng-if="products.length == 0" class="text-center mt-3 text-muted">
            <p>No products found.</p>
        </div>
    </div>

    <script src="https://ajax.googleapis.com/ajax/libs/angularjs/1.8.2/angular.min.js"></script>
    <script src="js/show-product.js"></script>

</body>
</html>