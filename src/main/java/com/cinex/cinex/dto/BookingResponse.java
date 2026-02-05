package com.cinex.cinex.dto;

import java.math.BigDecimal;

public class BookingResponse {

    private Long bookingId;
    private BigDecimal totalAmount;
    private String status;

    public BookingResponse(Long bookingId, BigDecimal totalAmount, String status) {
        this.bookingId = bookingId;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public String getStatus() {
        return status;
    }
}