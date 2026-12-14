<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page import="ru.javawebinar.topjava.util.TimeUtil" %>

<html lang="ru">
<head>
    <title>Meals</title>
    <style>
        .red{
            color:red;
        }
        .green{
            color:green;
        }
        table{
            border-collapse: collapse;
        }
        td{
            border: 1px solid #000;
            padding: 3px 5px;
        }
    </style>
</head>
<body>
    <h3><a href="index.html">Home</a></h3>
    <hr>
    <h2>Meals</h2>
    <table>
        <tr>
            <td>Date</td>
            <td>Desctiption</td>
            <td>Calories</td>
            <td></td>
            <td></td>
        </tr>
        <c:forEach items="${mealsTo}" var="meal">
            <tr class="${meal.excess ? 'red' : 'green'}">
                <td>${TimeUtil.toString(meal.getDateTime())}</td>
                <td>${meal.getDescription()}</td>
                <td>${meal.getCalories()}</td>
                <td><a href="#">Update</a></td>
                <td><a href="#">Delete</a></td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>