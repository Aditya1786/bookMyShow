package com.aditya.bookMyShow.controller;

import com.aditya.bookMyShow.model.seat.Seat;
import com.aditya.bookMyShow.model.theatre.Theatre;
import com.aditya.bookMyShow.response.dto.SeatDTO;
import com.aditya.bookMyShow.response.dto.ShowDTO;
import com.aditya.bookMyShow.response.dtoMapper.SeatDTOMapper;
import com.aditya.bookMyShow.service.ShowService;
import com.aditya.bookMyShow.service.TheatreService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/shows/api")
public class ShowController {
    private final ShowService showService;
    private final TheatreService theatreService;

    public ShowController(ShowService showService, TheatreService theatreService) {
        this.showService = showService;
        this.theatreService = theatreService;
    }

    @GetMapping("/seat/all")
    public ResponseEntity<List<SeatDTO>> getSeats(@RequestParam String showId) {
        return ResponseEntity.ok(showService.getSeats(showId).stream().map(
                SeatDTOMapper::toSeatDTO
        ).toList());
    }

//    @GetMapping("/all")
//    public ResponseEntity<List<ShowDTO>> getShowsForTheatre(String theatreId) {
//        Theatre theatre = theatreService.
//    }
}
