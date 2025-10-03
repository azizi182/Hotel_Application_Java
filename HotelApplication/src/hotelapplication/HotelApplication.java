/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hotelapplication;

import java.util.ArrayList;

class HotelApplication {
    private ArrayList<Booking> bookings;

    public HotelApplication() {
        bookings = new ArrayList<>();
    }

    public void addBooking(Booking booking) {
        bookings.add(booking);
    }

    public Booking getBookingById(String bookingId) {
        for (Booking booking : bookings) {
            if (booking.getBookingID().trim().equalsIgnoreCase(bookingId.trim())) {
                return booking;
            }
        }
        return null;
    }

    public boolean deleteBooking(String bookingId) {
        Booking booking = getBookingById(bookingId);
        if (booking != null) {
            bookings.remove(booking);
            return true;
        }
        return false;
    }

    public ArrayList<Booking> getBookings() {
        return bookings;
    }

    public String displayBookings(ArrayList<Booking> bookings) {
    String result = "CUSTOMER'S INFORMATION\n";
    result += "=================================\n";
    
    for (Booking booking : bookings) {
        result += "Booking ID: " + booking.getBookingID() + "\n";
        result += "Customer Name: " + booking.getName() + "\n";
        result += "IC: " + booking.getIc() + "\n";
        result += "Phone: " + booking.getPhoneNo() + "\n";
        result += "Check-In Date: " + booking.getCheckInDate() + "\n";
        result += "Check-Out Date: " + booking.getCheckOutDate() + "\n";
        result += "Payment: " + booking.getPaymentMethod() + "\n";
        result += "=================================\n";
    }
    
    return result;
}
}




