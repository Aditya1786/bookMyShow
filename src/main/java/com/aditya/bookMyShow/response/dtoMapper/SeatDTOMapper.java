package com.aditya.bookMyShow.response.dtoMapper;

import com.aditya.bookMyShow.model.seat.Seat;
import com.aditya.bookMyShow.response.dto.SeatDTO;

public class SeatDTOMapper {
    public static SeatDTO toSeatDTO(Seat seat) {
        return new SeatDTO(
                seat.getId(),
                seat.getSeatType().toString(),
                seat.getPrice(),
                seat.getStatus()
        );
    }
}
