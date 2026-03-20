<%
String user = (String) session.getAttribute("user");
if(user == null){
    response.sendRedirect("login.jsp");
}
%>

<h2>Welcome <%= user %></h2>

<form action="../BookingServlet" method="post">
Pickup: <input type="text" name="pickup"><br>
Drop: <input type="text" name="drop"><br>
Date: <input type="date" name="date"><br>
<button type="submit">Book Taxi</button>
</form>

<a href="../LogoutServlet">Logout</a>