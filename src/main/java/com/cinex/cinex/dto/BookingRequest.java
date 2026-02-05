package com.cinex.cinex.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class BookingRequest {

    @NotNull
    private Long showId;

    @NotNull
    private Long userId;

    @NotEmpty
    private List<String> seatNos;

    public Long getShowId() {
        return showId;
    }

    public Long getUserId() {
        return userId;
    }

    public List<String> getSeatNos() {
        return seatNos;
    }
}