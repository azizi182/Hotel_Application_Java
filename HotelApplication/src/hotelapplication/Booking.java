/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotelapplication;

public class Booking {
    private String bookingID;
    private String name;
    private String ic;
    private String phoneNo;
    private String checkInDate;
    private String checkOutDate;
    private String paymentMethod;

    // Constructor
    public Booking(String bookingID, String name, String ic, String phoneNo, String checkInDate, String checkOutDate, String paymentMethod) {
        this.bookingID = bookingID;
        this.name = name;
        this.ic = ic;
        this.phoneNo = phoneNo;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.paymentMethod = paymentMethod;
    }

    // Getters
    public String getBookingID() {
        return bookingID;
    }

    public String getName() {
        return name;
    }

    public String getIc() {
        return ic;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public String getCheckInDate() {
        return checkInDate;
    }

    public String getCheckOutDate() {
        return checkOutDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    // Setters
    public void setBookingID(String bookingID) {
        this.bookingID = bookingID;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setIc(String ic) {
        this.ic = ic;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public void setCheckInDate(String checkInDate) {
        this.checkInDate = checkInDate;
    }

    public void setCheckOutDate(String checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    // Override toString method to display booking information
    @Override
    public String toString() {
        return "Booking ID: " + bookingID +
                ", Name: " + name +
                ", IC: " + ic +
                ", Phone No: " + phoneNo +
                ", Check-In Date: " + checkInDate +
                ", Check-Out Date: " + checkOutDate +
                ", Payment Method: " + paymentMethod;
    }
}






