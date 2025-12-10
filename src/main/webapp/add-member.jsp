<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Member</title>
</head>
<body>

<h2>Add Gym Member</h2>

<form action="add-member" method="post">
    Name: <input type="text" name="name" required><br><br>

    Age: <input type="number" name="age" required><br><br>

    Membership:
    <select name="membership">
        <option>Monthly</option>
        <option>Quarterly</option>
        <option>Yearly</option>
    </select>
    <br><br>

    <button type="submit">Save</button>
</form>

<br>
<a href="list-members">Back to List</a>

</body>
</html>
