package com.cinex.cinex.repository;

import com.cinex.cinex.model.Theatre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TheatreRepository extends JpaRepository<Theatre,Integer> {

    List<Theatre> findByCity(String city);
}
