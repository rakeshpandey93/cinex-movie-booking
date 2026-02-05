package com.cinex.cinex.service;

import com.cinex.cinex.model.Show;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalTime;

@Service
public class OfferService {

    public BigDecimal calculate(Show show, int seats) {

        BigDecimal total =
                show.getPrice().multiply(BigDecimal.valueOf(seats));

        if (seats >= 3) {
            total = total.subtract(
                    show.getPrice().multiply(BigDecimal.valueOf(0.5))
            );
        }

        if (show.getStartTime().toLocalTime()
                .isBefore(LocalTime.of(16, 0))) {
            total = total.multiply(BigDecimal.valueOf(0.8));
        }

        return total;
    }
}