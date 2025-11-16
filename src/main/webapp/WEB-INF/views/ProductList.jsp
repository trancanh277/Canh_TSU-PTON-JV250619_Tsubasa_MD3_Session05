
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Title</title>
    <style>
        body{
            font-family: Arial, sans-serif;
            background-color: #f4f4f4;
            margin: 0;
            padding: 20px;
        }
        h1{
            color: #333;
            text-align: center;
        }
        form {
            background: white;
            padding: 15px;
            border-radius: 5px;
            box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
            max-width: 500px;
            margin: 20px auto;
        }

        input[type="text"] {
            width: calc(70% - 20px);
            padding: 10px;
            border: 1px solid #ccc;
            border-radius: 5px;
            margin-right: 10px;
        }

        select {
            padding: 10px;
            border: 1px solid #ccc;
            border-radius: 5px;
            margin-right: 10px;
        }

        button {
            background-color: #5cb85c;
            color: white;
            border: none;
            border-radius: 5px;
            padding: 10px 15px;
            cursor: pointer;
        }

        button:hover {
            background-color: #4cae4c;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
            background: white;
        }

        th, td {
            padding: 10px;
            text-align: left;
            border-bottom: 1px solid #ccc;
        }

        th {
            background-color: #f8f8f8;
        }

        a {
            text-decoration: none;
            color: #007bff;
            margin-right: 10px;
        }

        a:hover {
            text-decoration: underline;
        }

        .add-button {
            display: block;
            text-align: center;
            margin-top: 20px;
            background-color: #007bff;
            color: white;
            padding: 10px;
            border-radius: 5px;
            width: 150px;
            margin-left: auto;
            margin-right: auto;
        }

        .add-button:hover {
            background-color: #0056b3;
        }
        #formSearch {
            display: flex;
            justify-content: center;
            gap : 20px ;
        }
    </style>
</head>
<body>
<h1>
    Product List
</h1>
<table>
    <tr>
        <th>Product Name</th>
        <th>Price</th>
        <th>Stock</th>
        <th>Description</th>
        <th>Actions</th>
    </tr>
    <tr>
        <c:forEach var="product" items="${products}">
    <tr>
        <td>${product.productName}</td>
        <td>${product.price}</td>
        <td>${product.stock}</td>
        <td>${product.description}</td>
        <td>
            <a href="editProduct?id=${product.id}">Edit</a>
            <a href="deleteProduct?id=${product.id}" onclick="return confirm('Are you sure you want to delete this product?');">Delete</a>
        </td>
    </tr>
    </c:forEach>
    </tr>
</table>
<c:forEach items="${pages}" var="page">
    <a href="productList?page=${page}">${page}</a>
</c:forEach>
<a class="add-button" href="/products/addToCart/">Add New Product</a>
</body>
</html>
