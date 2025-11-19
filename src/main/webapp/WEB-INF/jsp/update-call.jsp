<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Update Emergency Call</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<h1>Update Emergency Call</h1>

<form action="/calls/edit/${call.id}" method="post">

    <label>Caller Name:</label><br>
    <input type="text" name="callerName" value="${call.callerName}" required><br><br>

    <label>Call Type:</label><br>
    <input type="text" name="callType" value="${call.callType}" required><br><br>

    <label>Priority:</label><br>
    <input type="number" name="priority" value="${call.priority}" required><br><br>

    <label>Assign Dispatcher:</label><br>
    <select name="dispatcherUser.id" required>
        <c:forEach var="u" items="${users}">
            <option value="${u.id}"
                    <c:if test="${u.id == call.dispatcherUser.id}">selected</c:if>>
                    ${u.name}
            </option>
        </c:forEach>
    </select>
    <br><br>

    <button type="submit">Update Call</button>
</form>

<a href="/calls">Back to Calls</a>

</body>
</html>
