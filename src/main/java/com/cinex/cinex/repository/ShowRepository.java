package com.cinex.cinex.repository;

import com.cinex.cinex.model.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ShowRepository extends JpaRepository<Show, Long> {

    @Query("""
        SELECT s FROM Show s
        WHERE s.movie.id = :movieId
          AND s.screen.theatre.city = :city
          AND DATE(s.startTime) = :date
    """)
    List<Show> findShows(Long movieId, String city, LocalDate date);
}
