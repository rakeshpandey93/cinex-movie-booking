package com.cinex.cinex.controller;

import com.cinex.cinex.dto.TheatreRequest;
import com.cinex.cinex.dto.TheatreResponse;
import com.cinex.cinex.service.TheatreService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/theatres")
public class TheatreController {

    private final TheatreService theatreService;

    public TheatreController(TheatreService theatreService) {
        this.theatreService = theatreService;
    }

    // CREATE Theatre
    @PostMapping
    public TheatreResponse create(
            @Valid @RequestBody TheatreRequest request) {
        return theatreService.create(request);
    }

    // UPDATE Theatre
    @PutMapping("/{id}")
    public TheatreResponse update(
            @PathVariable Integer id,
            @Valid @RequestBody TheatreRequest request) {
        return theatreService.update(id, request);
    }

    // DELETE Theatre
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        theatreService.delete(id);
    }

    // READ theatres by city
    @GetMapping
    public List<TheatreResponse> getByCity(
            @RequestParam String city) {
        return theatreService.getByCity(city);
    }
}