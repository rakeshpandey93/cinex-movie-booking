package com.cinex.cinex.service;

import com.cinex.cinex.dto.TheatreRequest;
import com.cinex.cinex.dto.TheatreResponse;
import com.cinex.cinex.model.Theatre;
import com.cinex.cinex.repository.TheatreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TheatreService {

    private final TheatreRepository theatreRepository;

    public TheatreService(TheatreRepository theatreRepository) {
        this.theatreRepository = theatreRepository;
    }

    // CREATE theatre (B2B onboarding)
    public TheatreResponse create(TheatreRequest request) {

        Theatre theatre = new Theatre(
                request.getName(),
                request.getCity()
        );

        Theatre saved = theatreRepository.save(theatre);

        return new TheatreResponse(
                saved.getId(),
                saved.getName(),
                saved.getCity()
        );
    }

    // UPDATE theatre details
    public TheatreResponse update(Integer id, TheatreRequest request) {

        Theatre theatre = theatreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Theatre not found"));

        theatre.setName(request.getName());
        theatre.setCity(request.getCity());

        Theatre updated = theatreRepository.save(theatre);

        return new TheatreResponse(
                updated.getId(),
                updated.getName(),
                updated.getCity()
        );
    }

    // DELETE theatre
    public void delete(Integer id) {
        theatreRepository.deleteById(id);
    }

    // READ theatres by city (used in browse)
    public List<TheatreResponse> getByCity(String city) {

        return theatreRepository.findByCity(city)
                .stream()
                .map(t -> new TheatreResponse(
                        t.getId(),
                        t.getName(),
                        t.getCity()))
                .toList();
    }
}