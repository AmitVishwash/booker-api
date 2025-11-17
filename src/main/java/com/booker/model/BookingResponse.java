package com.booker.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BookingResponse {
    @JsonProperty("bookingid")
    private int bookingid;

    @JsonProperty("booking")
    private BookingDetails booking;

    public BookingResponse() {

    }

    public BookingResponse(int bookingid, BookingDetails booking) {
        this.bookingid = bookingid;
        this.booking = booking;
    }

    public int getBookingid() {
        return bookingid;
    }

    public void setBookingid() {
        this.bookingid =  bookingid;
    }

    public BookingDetails getBooking() {
        return booking;
    }

    public void setBooking(BookingDetails booking) {
        this.booking = booking;
    }


}
