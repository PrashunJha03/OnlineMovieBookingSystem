// POJO Class 
package com.moviebooking;

public class Booking {

    private String customerName;
    private String mobileNumber;
    private String movieName;
    private String showDate;
    private String showTime;
    private int tickets;
    private String seatCategory;
    private double totalAmount;

    public Booking(String customerName, String mobileNumber,
            String movieName, String showDate, String showTime,
            int tickets, String seatCategory, double totalAmount) {

        this.customerName = customerName;
        this.mobileNumber = mobileNumber;
        this.movieName = movieName;
        this.showDate = showDate;
        this.showTime = showTime;
        this.tickets = tickets;
        this.seatCategory = seatCategory;
        this.totalAmount = totalAmount;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public String getMovieName() {
        return movieName;
    }

    public String getShowDate() {
        return showDate;
    }

    public String getShowTime() {
        return showTime;
    }

    public int getTickets() {
        return tickets;
    }

    public String getSeatCategory() {
        return seatCategory;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
}
