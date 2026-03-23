<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en" >
<head>
  <meta charset="UTF-8">
  <title>ADD Item Details</title>
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/meyer-reset/2.0/reset.min.css">
  <link rel="stylesheet" href="css/add-item.css">

</head>
<body>
	<!-- partial:index.partial.html -->
	<div class="container">
	  <div class="text">
	  
		    Add Item
		  </div>
			  <form action="ItemController">
			  
				    <div class="form-row">
				      <div class="input-data">
				        <input type="text" name="model" required>
				        <div class="underline"></div>
				        <label>Model</label>
				      </div>
				    </div>
			    
				    <div class="form-row">
				      <div class="input-data">
				        <input type="text" name="type" required>
				        <div class="underline"></div>
				        <label>Type</label>
				      </div>
				    </div>
			    
				    <div class="form-row">
				      <div class="input-data">
				        <input type="text" name="description" required>
				        <div class="underline"></div>
				        <label>Description</label>
				      </div>
				    </div>
				
				<input type="hidden" name="action" value="Add_Item_Details">    
			    <input type="hidden" name="id" value="${param.id}">
			    <input type="submit" value="Add" class="button">
			  </form>
		
		  <p class="back">
		    <a href="ItemController" >Back To Items</a>
		  </p>
	</div>
	<!-- partial -->

</body>
</html>