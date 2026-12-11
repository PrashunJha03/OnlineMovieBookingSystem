
<%@ page import="java.util.ArrayList" %>
<%@ page import="com.moviebooking.Booking" %>

<!DOCTYPE html>
<html>
<head>
    <title>All Bookings</title>
</head>
<body>

    <h2>All Movie Bookings</h2>

    <%
        ArrayList<Booking> bookings =
            (ArrayList<Booking>) application.getAttribute("bookings");
    %>

    <table border="1" cellpadding="10">

        <tr>
            <th>Customer Name</th>
            <th>Mobile</th>
            <th>Movie</th>
            <th>Date</th>
            <th>Time</th>
            <th>Tickets</th>
            <th>Category</th>
            <th>Total Amount</th>
        </tr>

        <%
            if (bookings != null) {
                synchronized (bookings) {
                    for (Booking b : bookings) {
        %>

        <tr>
            <td><%= b.getCustomerName() %></td>
            <td><%= b.getMobileNumber() %></td>
            <td><%= b.getMovieName() %></td>
            <td><%= b.getShowDate() %></td>
            <td><%= b.getShowTime() %></td>
            <td><%= b.getTickets() %></td>
            <td><%= b.getSeatCategory() %></td>
            <td>Rs. <%= b.getTotalAmount() %></td>
        </tr>

        <%
                    }
                }
            }
        %>

    </table>

    <br>

    <a href="booking.html">Back to Booking</a>

</body>
</html>
