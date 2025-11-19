<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>
    <title>Update Dispatcher User</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<h1>Update Dispatcher User</h1>

<form action="/users/edit/${user.id}" method="post">

    <label>Name:</label><br>
    <input type="text" name="name" value="${user.name}" required><br><br>

    <label>Rank:</label><br>
    <input type="text" name="rank" value="${user.rank}" required><br><br>

    <button type="submit">Update User</button>

</form>

<a href="/users">Back to Users</a>

</body>
</html>
