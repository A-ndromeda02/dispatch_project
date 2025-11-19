<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Emergency Calls</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<h1>Emergency Calls</h1>

<a href="/calls/create" class="button">Add New Call</a>

<table border="1" cellpadding="8" cellspacing="0">
    <tr>
        <th>ID</th>
        <th>Caller Name</th>
        <th>Call Type</th>
        <th>Priority</th>
        <th>Assigned Dispatcher</th>
        <th>Actions</th>
    </tr>

    <c:forEach var="c" items="${calls}">
        <tr>
            <td>${c.id}</td>
            <td>${c.callerName}</td>
            <td>${c.callType}</td>
            <td>${c.priority}</td>
            <td>${c.dispatcherUser.name}</td>
            <td>
                <a href="/calls/edit/${c.id}">Edit</a>
            </td>
        </tr>
    </c:forEach>

</table>

<a href="/users">View Users</a>

</body>
</html>
