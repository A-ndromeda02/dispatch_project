<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Create Emergency Call</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<h1>Create Emergency Call</h1>

<form action="/calls/create" method="post">

    <label>Caller Name:</label><br>
    <input type="text" name="callerName" required><br><br>

    <label>Call Type:</label><br>
    <input type="text" name="callType" required><br><br>

    <label>Priority:</label><br>
    <input type="number" name="priority" required><br><br>

    <label>Assign Dispatcher:</label><br>
    <select name="dispatcherUser.id" required>
        <c:forEach var="u" items="${users}">
            <option value="${u.id}">${u.name}</option>
        </c:forEach>
    </select>
    <br><br>

    <button type="submit">Save Call</button>
</form>

<a href="/calls">Back to Calls</a>

</body>
</html>
