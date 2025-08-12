<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>crud</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f8f8f8;
        }
        .container {
            width: 350px;
            margin: 50px auto;
            background-color: #fff;
            padding: 20px;
            border: 1px solid #ccc;
            box-shadow: 2px 2px 8px rgba(0,0,0,0.2);
        }
        .form-row {
            display: flex;
            margin-bottom: 10px;
            align-items: center;
        }
        .form-row label {
            width: 100px;
            font-weight: bold;
        }
        .form-row input {
            flex: 1;
            padding: 5px;
            border: 1px solid #aaa;
            border-radius: 3px;
        }
        .button-row {
            display: flex;
            justify-content: space-between;
            margin-top: 15px;
        }
        .button-row input {
            width: 48%;
            padding: 8px;
            background: linear-gradient(#e0e0e0, #b0b0b0);
            border: 1px solid #888;
            border-radius: 3px;
            font-weight: bold;
            cursor: pointer;
        }
        .button-row input:hover {
            background: linear-gradient(#f0f0f0, #c0c0c0);
        }
    </style>
</head>
<body>

<div class="container">
    <h3 style="text-align:center;">crud operation</h3>
    
    <form action="YourServlet" method="post">
        <div class="form-row">
            <label>ID</label>
            <input type="text" name="id">
        </div>
        <div class="form-row">
            <label>FIRST NAME</label>
            <input type="text" name="firstName">
        </div>
        <div class="form-row">
            <label>LAST NAME</label>
            <input type="text" name="lastName">
        </div>
        <div class="form-row">
            <label>EMAIL</label>
            <input type="email" name="email">
        </div>
        <div class="form-row">
            <label>MOBILE</label>
            <input type="text" name="mobile">
        </div>
        
        <div class="button-row">
            <input type="submit" name="action" value="INSERT">
            <input type="submit" name="action" value="SEARCH">
        </div>
        <div class="button-row">
            <input type="submit" name="action" value="UPDATE">
            <input type="submit" name="action" value="DELETE">
        </div>
    </form>
</div>

</body>
</html>