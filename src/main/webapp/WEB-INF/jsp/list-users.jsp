<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>


<html>
<head>
    <title>Dispatcher Users</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<h1>Dispatcher Users</h1>

<a href="/users/create" class="button">Add New User</a>

<table border="1" cellpadding="8" cellspacing="0">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Rank</th>
        <th>Actions</th>
    </tr>

    <c:forEach var="u" items="${users}">
        <tr>
            <td>${u.id}</td>
            <td>${u.name}</td>
            <td>${u.role}</td>
            <td>
                <a href="/users/edit/${u.id}">Edit</a>
            </td>
        </tr>
    </c:forEach>

</table>

</body>
</html>
