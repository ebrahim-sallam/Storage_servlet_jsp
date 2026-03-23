<!DOCTYPE html>
<html lang="en" >
	<head>
	  <meta charset="UTF-8">
	  <title>Update Item</title>
	  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/meyer-reset/2.0/reset.min.css">
	  <link rel="stylesheet" href="css/add-item.css">
	</head>
	<body>
		<!-- partial:index.partial.html -->
		<div class="container">
		  <div class="text">
		    Update Item
		  </div>
		  <form action="ItemController">
		    <div class="form-row">
		    
		      <div class="input-data">
		        <input type="text" name="name" value="${existed_Item.name}" required>
		        <div class="underline"></div>
		        <label>Name</label>
		      </div>
		      
		      <div class="input-data">
		        <input type="text" name="price" value="${existed_Item.price}" required>
		        <div class="underline"></div>
		        <label>Price</label>
		      </div>
		      
		    </div>
		    
		    <div class="form-row">
		      <div class="input-data">
		        <input type="text" name="amount" value="${existed_Item.amount}" required>
		        <div class="underline"></div>
		        <label>Amount</label>
		      </div>
		
		    </div>
		    
		    <input type="hidden" name="id" value="${existed_Item.id}">
		    <input type="hidden" name="action" value="Update">
		    
		    <input type="submit" value="Update" class="button">
		  </form>
		
		  <p class="back">
		    <a href="ItemController" >Back To Items</a>
		  </p>
		</div>
		<!-- partial -->
	
	</body>
</html>
