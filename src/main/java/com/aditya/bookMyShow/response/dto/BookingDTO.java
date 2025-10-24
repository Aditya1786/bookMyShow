package com.aditya.bookMyShow.response.dto;

import com.aditya.bookMyShow.model.booking.BookingStatus;

import java.util.List;

public record BookingDTO(
        String id,
        List<String> bookedSeatId,
        ShowDTO showDTO,
        MovieDTO movieDTO,
        int amount,
        BookingStatus status
) {
}
