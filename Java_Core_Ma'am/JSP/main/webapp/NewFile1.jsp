<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<main class="main">
    <div class="form_div">
        <h1 class="h1">Patient Registration</h1>

        <form action="NewFile.jsp" class="form">
            <table>
                <tr>
                    <td>Full Name*:</td>
                    <td><input type="text" name="full_name" id="full_name" class="text_box" autofocus required></td>
                </tr>	
                <tr>
                    <td>Date of birth*:</td>
                    <td><input type="date" name="dob" id="dob" class="text_box" required></td>
                </tr>
                <tr>
                    <td>Phone Number*:</td>
                    <td><input type="number" name="phone" id="phone" class="text_box" required></td>
                </tr>
                <tr>
                    <td>Gender*:</td>
                    <td>
                        <input type="radio" name="gender" value="Male"> Male
                        <input type="radio" name="gender" value="Female"> Female
                        <input type="radio" name="gender" value="Other"> Other
                    </td>
                </tr>
                <tr>
                    <td>Email Address*:</td>
                    <td><input type="email" name="email" id="email" class="text_box" required></td>
                </tr>
                <tr>
                    <td>Address*:</td>
                    <td><textarea type="text" name="address" id="address" class="text_box" required></textarea></td>
                </tr>
                <tr>
                    <td>Existing Medical Condition (If any)</td>
                    <td><input type="text" name="medical_conditions" id="medical_conditions" class="text_box"></td>
                </tr>
                <tr>
                    <td>Allergies (If any)</td>
                    <td><input type="text" name="allergies" id="allergies" class="text_box"></td>
                </tr>
                <tr>
                    <td>Password</td>
                    <td><input type="password" name="password" id="password" class="text_box"></td>
                </tr>
            </table>
            <button type="submit">Register</button>
        </form>
    </div>
</main>
</body>
</html>