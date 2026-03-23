<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="en">
	<head>
	    <meta charset="UTF-8">
	    <meta name="viewport" content="width=device-width, initial-scale=1.0">
	    <title>Show Items</title>
	    <link rel="stylesheet" href="css/show-items.css">
	</head>
	
	<body>
		<div class="layer">
		    <table>
		        <h1>Items</h1>
		        <thead>
			        <tr>
			            <th>ID</th>
			            <th>NAME</th>
			            <th>PRICE</th>
			            <th>Amount</th>
			            <th>Action</th>
			        </tr>
		        </thead>
		        <tbody>
			        <c:forEach var="item" items="${all_Items}">
				        <tr>
				            <td>${item.id}</td>
				            <td>${item.name}</td>
				            <td>${item.price}</td>
				            <td>${item.amount}</td>
				            <td>
				                <a href="ItemController?action=Find_Item&id=${item.id}">Update</a>
				                <a href="ItemController?action=Delete&id=${item.id}">Delete</a>
				                <a href="add-item-details.jsp?id=${item.id}">ADD Details</a>
				            </td>
				        </tr>
			        </c:forEach>
		        </tbody>
		    </table>
		
		    <button class="f"><a href="add-item.html" >Add Item</a></button>
			<p><button class="f"><a href="ItemController?action=Load_Item_Details" >Show All Details</a></button></p>
		</div>
	
	</body>
</html>
