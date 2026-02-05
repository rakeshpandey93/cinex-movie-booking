package com.cinex.cinex.controller;

import com.cinex.cinex.dto.ShowResponse;
import com.cinex.cinex.service.ShowService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/movies")
public class ShowController {

    private final ShowService showService;

    public ShowController(ShowService showService) {
        this.showService = showService;
    }

    /**
     * Mandatory READ API
     */
    @GetMapping("/{movieId}/shows")
    public List<ShowResponse> browseShows(
            @PathVariable Long movieId,
            @RequestParam String city,
            @RequestParam LocalDate date) {

        return showService.browse(movieId, city, date);
    }
}