package com.cinex.cinex.repository;

import com.cinex.cinex.model.Seat;
import com.cinex.cinex.model.SeatStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface SeatRepository extends JpaRepository<Seat, String> {

    int countByScreenIdAndStatus(Long screenId, SeatStatus status);
}
