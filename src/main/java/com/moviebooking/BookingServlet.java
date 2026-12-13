
package com.moviebooking;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/BookingServlet")
public class BookingServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("username") == null) {

            response.sendRedirect("login.html");
            return;
        }

        String customerName = request.getParameter("customerName");
        String mobileNumber = request.getParameter("mobileNumber");
        String movieName = request.getParameter("movieName");
        String showDate = request.getParameter("showDate");
        String showTime = request.getParameter("showTime");
        String seatCategory = request.getParameter("seatCategory");

        int tickets = Integer.parseInt(
                request.getParameter("tickets"));

        double price = 0;

        if (seatCategory.equals("Silver")) {
            price = 150;
        } else if (seatCategory.equals("Gold")) {
            price = 250;
        } else if (seatCategory.equals("Platinum")) {
            price = 350;
        }

        double totalAmount = tickets * price;

        Booking booking = new Booking(
                customerName,
                mobileNumber,
                movieName,
                showDate,
                showTime,
                tickets,
                seatCategory,
                totalAmount
        );

        ArrayList<Booking> bookings =
                (ArrayList<Booking>) getServletContext()
                .getAttribute("bookings");

        if (bookings == null) {
            bookings = new ArrayList<Booking>();

            getServletContext().setAttribute(
                    "bookings", bookings);
        }

        synchronized (bookings) {
            bookings.add(booking);
        }

        request.setAttribute("booking", booking);

        request.getRequestDispatcher(
                "bookingConfirmation.jsp")
                .forward(request, response);
                
    }
}
