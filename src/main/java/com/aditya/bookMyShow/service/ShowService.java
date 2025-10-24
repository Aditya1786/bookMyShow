package com.aditya.bookMyShow.service;

import com.aditya.bookMyShow.model.seat.Seat;
import com.aditya.bookMyShow.model.show.Show;
import com.aditya.bookMyShow.repository.SeatRepository;
import com.aditya.bookMyShow.repository.ShowRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ShowService {
    private final ShowRepository showRepository;
    private final SeatRepository seatRepository;

    public ShowService(ShowRepository showRepository, SeatRepository seatRepository) {
        this.showRepository = showRepository;
        this.seatRepository = seatRepository;
    }

    public List<Seat> getSeats(String showId) {
        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new NoSuchElementException("Show not found"));

        return show.getScreen().getSeat();
    }
}
