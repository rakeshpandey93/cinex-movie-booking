package com.cinex.cinex.service;

import com.cinex.cinex.dto.ShowResponse;
import com.cinex.cinex.model.SeatStatus;
import com.cinex.cinex.model.Show;
import com.cinex.cinex.repository.SeatRepository;
import com.cinex.cinex.repository.ShowRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ShowService {

    private final ShowRepository showRepository;
    private final SeatRepository seatRepository;

    public ShowService(ShowRepository showRepository,
                       SeatRepository seatRepository) {
        this.showRepository = showRepository;
        this.seatRepository = seatRepository;
    }

    /**
     * Mandatory READ scenario:
     * Browse theatres running a selected movie in a city on a date
     */
    public List<ShowResponse> browse(
            Long movieId,
            String city,
            LocalDate date) {

        return showRepository.findShows(movieId, city, date)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private ShowResponse toResponse(Show show) {

        int availableSeats = seatRepository
                .countByScreenIdAndStatus(
                        show.getScreen().getId(),
                        SeatStatus.AVAILABLE
                );

        return new ShowResponse(
                show.getScreen().getTheatre().getName(),
                "Screen " + show.getScreen().getId(),
                show.getStartTime(),
                availableSeats
        );
    }
}