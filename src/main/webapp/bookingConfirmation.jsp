
<%@ page import="com.moviebooking.Booking" %>

<!DOCTYPE html>
<html>
<head>
    <title>Booking Confirmation</title>
</head>
<body>

    <h2>Booking Successful!</h2>

    <%
        Booking b = (Booking) request.getAttribute("booking");
    %>

    <h3>Booking Details</h3>

    Customer Name: <%= b.getCustomerName() %>
    <br><br>

    Mobile Number: <%= b.getMobileNumber() %>
    <br><br>

    Movie Name: <%= b.getMovieName() %>
    <br><br>

    Show Date: <%= b.getShowDate() %>
    <br><br>

    Show Time: <%= b.getShowTime() %>
    <br><br>

    Number of Tickets: <%= b.getTickets() %>
    <br><br>

    Seat Category: <%= b.getSeatCategory() %>
    <br><br>

    <h3>Total Amount: Rs. <%= b.getTotalAmount() %></h3>

    <a href="booking.html">Book Another Ticket</a>
    <br><br>

    <a href="viewBookings.jsp">View All Bookings</a>

</body>
</html>
