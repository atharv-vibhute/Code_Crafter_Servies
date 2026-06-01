<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
    <h1>Proudct Registration</h1>
    <form action="Product_Registration" method="post">
        <p>Enter the product Name: <input type="text" name="name" id="name" autofocus required></p>
        <p>Enter the product Price: <input type="number" name="price" id="price" oninput="calcuation()" required></p>
        <p>Enter the product Quantity <input type="number" name="quantity" id="quantity" oninput="calcuation()"  required></p>
        <p>Total Price: <input type="number" name="total_price" id="total_price" readonly></p>
        <button>Submit</button>
    </form>

    <script>
        function calcuation() {
        var price = parseFloat(document.getElementById('price').value);
        var quantity = parseFloat(document.getElementById('quantity').value);
        var total_price = price * quantity;
        document.getElementById('total_price').value = total_price;
        }
    </script>
</body>
</html>