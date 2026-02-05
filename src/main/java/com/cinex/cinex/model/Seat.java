package com.cinex.cinex.model;

import jakarta.persistence.*;

@Entity
public class Seat {

    @Id
    private String seatNo;

    @ManyToOne
    private Screen screen;

    @Enumerated(EnumType.STRING)
    private SeatStatus status;

    public String getSeatNo() {
        return seatNo;
    }

    public void setSeatNo(String seatNo) {
        this.seatNo = seatNo;
    }

    public Screen getScreen() {
        return screen;
    }

    public void setScreen(Screen screen) {
        this.screen = screen;
    }

    public SeatStatus getStatus() {
        return status;
    }

    public void setStatus(SeatStatus status) {
        this.status = status;
    }
}

