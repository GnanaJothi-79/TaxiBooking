<%@ page import="com.taxi.model.Booking" %>

<%
Booking b = (Booking) session.getAttribute("booking");
%>

<h2>Booking Successful!</h2>

<p>Pickup: <%= b.getPickup() %></p>
<p>Drop: <%= b.getDrop() %></p>
<p>Date: <%= b.getDate() %></p>

<a href="booking.jsp">Book Again</a>