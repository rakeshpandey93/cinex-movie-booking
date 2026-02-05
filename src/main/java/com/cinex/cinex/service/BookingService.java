package com.cinex.cinex.service;

import com.cinex.cinex.dto.BookingRequest;
import com.cinex.cinex.dto.BookingResponse;
import com.cinex.cinex.model.*;
import com.cinex.cinex.repository.BookingRepository;
import com.cinex.cinex.repository.SeatRepository;
import com.cinex.cinex.repository.ShowRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final ShowRepository showRepository;
    private final SeatRepository seatRepository;
    private final OfferService offerService;

    public BookingService(
            BookingRepository bookingRepository,
            ShowRepository showRepository,
            SeatRepository seatRepository,
            OfferService offerService) {

        this.bookingRepository = bookingRepository;
        this.showRepository = showRepository;
        this.seatRepository = seatRepository;
        this.offerService = offerService;
    }

    /**
     * Core booking operation
     * Transaction-safe & ACID compliant
     */
    @Transactional
    public BookingResponse bookTickets(BookingRequest request) {

        // 1. Fetch show
        Show show = showRepository.findById(request.getShowId())
                .orElseThrow(() -> new RuntimeException("Show not found"));

        // 2. Fetch seats
        List<Seat> seats = seatRepository.findAllById(request.getSeatNos());

        if (seats.size() != request.getSeatNos().size()) {
            throw new RuntimeException("Invalid seat selection");
        }

        // 3. Validate seat availability
        for (Seat seat : seats) {
            if (seat.getStatus() == SeatStatus.BOOKED) {
                throw new RuntimeException("Seat already booked: " + seat.getSeatNo());
            }
        }

        // 4. Apply offers & calculate price
        BigDecimal totalAmount =
                offerService.calculate(show, seats.size());

        // 5. Create booking
        Booking booking = new Booking(
                request.getUserId(),
                show,
                totalAmount,
                BookingStatus.CONFIRMED
        );

        bookingRepository.save(booking);

        // 6. Mark seats as booked
        for (Seat seat : seats) {
            seat.setStatus(SeatStatus.BOOKED);
        }

        seatRepository.saveAll(seats);

        return new BookingResponse(
                booking.getId(),
                totalAmount,
                booking.getStatus().name()
        );
    }
}