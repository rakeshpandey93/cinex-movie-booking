package com.cinex.cinex.controller;

import com.cinex.cinex.dto.BookingRequest;
import com.cinex.cinex.dto.BookingResponse;
import com.cinex.cinex.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public BookingResponse bookTickets(
            @Valid @RequestBody BookingRequest request) {

        return bookingService.bookTickets(request);
    }
}