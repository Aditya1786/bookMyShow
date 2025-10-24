package com.aditya.bookMyShow.response.dtoMapper;

import com.aditya.bookMyShow.model.screen.Screen;
import com.aditya.bookMyShow.model.seat.Seat;
import com.aditya.bookMyShow.model.seat.SeatType;
import com.aditya.bookMyShow.response.dto.ScreenDTO;

import java.util.List;

public class ScreenDTOMapper {
    public static ScreenDTO toScreenDTO(Screen screen) {
        List<Seat> seats = screen.getSeat();
        int regularSeats = seats.stream().filter(
                seat -> seat.getSeatType().equals(SeatType.REGULAR)
        ).toList().size();
        int reclinerSeats = seats.size() - regularSeats;
        return new ScreenDTO(screen.getId(), regularSeats, reclinerSeats);
    }
}
