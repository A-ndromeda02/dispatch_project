<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>
    <title>Create Dispatcher User</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>

<h1>Create Dispatcher User</h1>

<form action="/users/create" method="post">

    Name: <input type="text" name="name"><br><br>

    Phone: <input type="text" name="phone"><br><br>

    Rank:
    <select name="role">
        <option value="Dispatcher">Dispatcher</option>
        <option value="Supervisor">Supervisor</option>
        <option value="Senior Dispatcher">Senior Dispatcher</option>
        <option value="Trainee">Trainee</option>
    </select>

    <br><br>

    <button type="submit">Save</button>
</form>


<a href="/users">Back to Users</a>

</body>
</html>
