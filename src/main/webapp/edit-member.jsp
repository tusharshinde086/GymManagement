<%@ page import="com.gym.dao.MemberDAO, com.gym.model.Member" %>

<%
    int id = Integer.parseInt(request.getParameter("id"));
    Member m = MemberDAO.getMemberById(id);
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Member</title>
</head>
<body>

<h2>Edit Member</h2>

<% if (m != null) { %>

<form action="update-member" method="post">

    <input type="hidden" name="id" value="<%= m.getId() %>">

    Name:
    <input type="text" name="name" value="<%= m.getName() %>" required><br><br>

    Age:
    <input type="number" name="age" value="<%= m.getAge() %>" required><br><br>

    Membership:
    <select name="membership">
        <option <%= m.getMembership().equals("Monthly") ? "selected" : "" %>>Monthly</option>
        <option <%= m.getMembership().equals("Quarterly") ? "selected" : "" %>>Quarterly</option>
        <option <%= m.getMembership().equals("Yearly") ? "selected" : "" %>>Yearly</option>
    </select>
    <br><br>

    <button type="submit">Update</button>
</form>

<% } else { %>

<p>Member not found.</p>

<% } %>

<br>
<a href="list-members">Back to List</a>

</body>
</html>
