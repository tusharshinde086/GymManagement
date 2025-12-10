<%@ page import="java.util.*, com.gym.model.Member" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Members List</title>
</head>
<body>

<h2>Gym Members</h2>

<a href="add-member.jsp">+ Add New Member</a>
<br><br>

<table border="1" cellpadding="10">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Age</th>
        <th>Membership</th>
        <th>Actions</th>
    </tr>

<%
    List<Member> list = (List<Member>) request.getAttribute("members");

    if (list != null && !list.isEmpty()) {
        for (Member m : list) {
%>
    <tr>
        <td><%= m.getId() %></td>
        <td><%= m.getName() %></td>
        <td><%= m.getAge() %></td>
        <td><%= m.getMembership() %></td>

        <td>
            <a href="edit-member.jsp?id=<%= m.getId() %>">Edit</a> |
            <a href="delete-member?id=<%= m.getId() %>" onclick="return confirm('Delete this member?');">Delete</a>
        </td>
    </tr>
<%
        }
    } else {
%>
    <tr>
        <td colspan="5">No Members Found</td>
    </tr>
<%
    }
%>

</table>

</body>
</html>
