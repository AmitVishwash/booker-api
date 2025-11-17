package com.booker.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;


@JsonIgnoreProperties(ignoreUnknown = true)
public class BookingDates {
    @JsonProperty("checkin")
    private String checkin;

    @JsonProperty("checkout")
    private String checkout;

    public BookingDates() {
        // No-args constructor required for JSON deserialization
    }

    public BookingDates(String checkin, String checkout) {
        this.checkin = checkin;
        this.checkout = checkout;
    }

    public String getCheckindate() {
        return checkin;
    }

    public void setCheckindate(String checkinDate) {
        this.checkin = checkin;
    }

    public String getCheckoutdate() {
        return checkout;
    }

    public void setCheckoutdate(String checkoutDate) {
        this.checkout = checkout;
    }
}

