package com.cinex.cinex.dto;

import java.time.LocalDateTime;

public class ShowResponse {

    /**
     * Theatre name
     * Example: PVR Orion
     */
    private String theatreName;

    /**
     * Screen name or number
     * Example: Screen 3
     */
    private String screenName;

    /**
     * Show start time
     * Example: 2026-02-10T15:00
     */
    private LocalDateTime showTime;

    /**
     * Number of seats currently available
     * Example: 42
     */
    private int availableSeats;

    public ShowResponse(
            String theatreName,
            String screenName,
            LocalDateTime showTime,
            int availableSeats) {

        this.theatreName = theatreName;
        this.screenName = screenName;
        this.showTime = showTime;
        this.availableSeats = availableSeats;
    }

    // Getters

    public String getTheatreName() {
        return theatreName;
    }

    public String getScreenName() {
        return screenName;
    }

    public LocalDateTime getShowTime() {
        return showTime;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }
}