package com.aditya.bookMyShow.controller;

import com.aditya.bookMyShow.requests.MovieShowAddRequest;
import com.aditya.bookMyShow.response.dto.ShowDTO;
import com.aditya.bookMyShow.response.dto.TheatreAllDTO;
import com.aditya.bookMyShow.response.dto.TheatreDTO;
import com.aditya.bookMyShow.response.dtoMapper.TheatreDTOMapper;
import com.aditya.bookMyShow.model.theatre.Theatre;
import com.aditya.bookMyShow.service.TheatreService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/theatre/api")
public class TheatreController {
    private final TheatreService theatreService;

    public TheatreController(TheatreService theatreService) {
        this.theatreService = theatreService;
    }


    @PostMapping("/add")
    public ResponseEntity<TheatreDTO> addTheatre(@RequestParam String name) {
        Theatre theatre = theatreService.addTheatre(name);
        return ResponseEntity.ok(TheatreDTOMapper.toTheatreDTO(theatre));
    }

    @GetMapping("/all")
    public ResponseEntity<List<TheatreAllDTO>> getAll() {
        List<Theatre> theatres = theatreService.getAll();
        return ResponseEntity.ok(theatres.stream().map(TheatreDTOMapper::toTheatreAllDTO).toList());
    }

    @PostMapping("/add/shows")
    public ResponseEntity<List<ShowDTO>> addShowsForMovie(@RequestBody MovieShowAddRequest movieShowAddRequest) {
        List<ShowDTO> shows = theatreService.addShowsForMovie(movieShowAddRequest);
        return ResponseEntity.ok(shows);
    }
}
